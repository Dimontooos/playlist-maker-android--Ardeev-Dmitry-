package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.practicum.playlistmaker.presentation.SearchState
import com.practicum.playlistmaker.presentation.SearchViewModel

private val YsDisplayFontFamily = FontFamily(Font(R.font.ys_display_medium_regular))

class SearchActivity : ComponentActivity() {
    private val viewModel by viewModels<SearchViewModel> { SearchViewModel.getViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                SearchScreen(onBackClick = { finish() }, viewModel = viewModel)
            }
        }
    }
}

@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    viewModel: SearchViewModel,
    onTrackClick: (Long) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var query by rememberSaveable { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current
    val historyList by viewModel.historyList.collectAsState()
    val screenState by viewModel.searchScreenState.collectAsState()
    val isHistoryVisible = screenState is SearchState.Initial && query.isEmpty() && historyList.isNotEmpty()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color(0xFF1A1B22),
                modifier = Modifier
                    .size(22.dp)
                    .clickable(onClick = onBackClick),
            )
            Text(
                text = stringResource(id = R.string.search_button_title),
                fontFamily = YsDisplayFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 24.sp,
                color = Color(0xFF1A1B22),
                modifier = Modifier.padding(start = 20.dp),
            )
        }

        if (isHistoryVisible) {
            SearchHistoryPanel(
                value = query,
                historyList = historyList,
                onValueChange = {
                    query = it
                    viewModel.updateQuery(it)
                },
                onSearchIconClick = { viewModel.search(query) },
                onClearClick = {
                    query = ""
                    viewModel.clearSearch()
                    focusManager.clearFocus(force = true)
                    keyboardController?.hide()
                },
                onHistoryClick = { selected ->
                    query = selected
                    viewModel.updateQuery(selected)
                    viewModel.search(selected)
                },
            )
        } else {
            SearchInput(
                value = query,
                onValueChange = {
                    query = it
                    viewModel.updateQuery(it)
                },
                onSearchIconClick = { viewModel.search(query) },
                onClearClick = {
                    query = ""
                    viewModel.clearSearch()
                    focusManager.clearFocus(force = true)
                    keyboardController?.hide()
                },
            )
        }

        when (screenState) {
            is SearchState.Initial -> {
                if (!isHistoryVisible) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(stringResource(id = R.string.search_enter_prompt))
                    }
                }
            }

            is SearchState.Searching -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is SearchState.Success -> {
                val tracks = (screenState as SearchState.Success).list
                if (tracks.isEmpty()) {
                    SearchNothingFoundPlaceholder()
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(tracks.size) { index ->
                            val track = tracks[index]
                            TrackListItem(track = track, onClick = { onTrackClick(track.id) })
                        }
                    }
                }
            }

            is SearchState.Fail -> {
                SearchNoInternetPlaceholder(
                    onRetryClick = { viewModel.retryLastRequest() },
                )
            }
        }
    }
}

@Composable
private fun SearchNothingFoundPlaceholder() {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 114.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(id = R.drawable.smile),
                contentDescription = null,
                modifier = Modifier.size(120.dp),
            )
            Text(
                text = stringResource(id = R.string.search_nothing_found),
                color = Color(0xFF1A1B22),
                fontFamily = YsDisplayFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 19.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(312.dp)
                    .padding(top = 16.dp),
            )
        }
    }
}

@Composable
private fun SearchNoInternetPlaceholder(
    onRetryClick: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 114.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(
                painter = painterResource(id = R.drawable.not_wifi),
                contentDescription = null,
                modifier = Modifier.size(120.dp),
            )
            Text(
                text = stringResource(id = R.string.search_no_internet_title),
                color = Color(0xFF1A1B22),
                fontFamily = YsDisplayFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 19.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(312.dp)
                    .padding(top = 16.dp),
            )
            Text(
                text = stringResource(id = R.string.search_no_internet_message),
                color = Color(0xFF1A1B22),
                fontFamily = YsDisplayFontFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 19.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .width(312.dp)
                    .padding(top = 16.dp),
            )
            Button(
                onClick = onRetryClick,
                modifier = Modifier.padding(top = 16.dp),
            ) {
                Text(text = stringResource(id = R.string.search_retry))
            }
        }
    }
}

@Composable
private fun SearchPlaceholder(
    title: String,
    imageResId: Int = R.drawable.ic_music,
    actionTitle: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = imageResId),
                contentDescription = null,
                modifier = Modifier.size(90.dp),
            )
            Text(
                text = title,
                color = Color(0xFF1A1B22),
                modifier = Modifier.padding(top = 12.dp),
            )
            if (!actionTitle.isNullOrEmpty() && onActionClick != null) {
                Button(
                    onClick = onActionClick,
                    modifier = Modifier.padding(top = 12.dp),
                ) {
                    Text(actionTitle)
                }
            }
        }
    }
}

@Composable
private fun SearchHistoryPanel(
    value: String,
    historyList: List<String>,
    onValueChange: (String) -> Unit,
    onSearchIconClick: () -> Unit,
    onClearClick: () -> Unit,
    onHistoryClick: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color(0xFFD9DBDE), shape = RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 8.dp),
    ) {
        SearchInput(
            value = value,
            onValueChange = onValueChange,
            onSearchIconClick = onSearchIconClick,
            onClearClick = onClearClick,
            flatBackground = true,
        )
        HorizontalDivider(
            modifier = Modifier.padding(top = 4.dp, bottom = 6.dp),
            thickness = 1.dp,
            color = Color(0xFFC9CCD2),
        )
        HistoryRequests(
            historyList = historyList,
            onClick = onHistoryClick,
        )
    }
}

@Composable
fun HistoryRequests(
    historyList: List<String>,
    onClick: (String) -> Unit,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 200.dp),
    ) {
        items(historyList.size) { index ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(historyList[index]) }
                    .padding(vertical = 9.dp, horizontal = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Filled.History,
                    contentDescription = null,
                    tint = Color(0xFF9F9F9F),
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = historyList[index],
                    color = Color(0xFF1A1B22),
                    fontSize = 17.sp,
                )
            }
        }
    }
}

@Composable
private fun SearchInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSearchIconClick: () -> Unit,
    onClearClick: () -> Unit,
    flatBackground: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(36.dp)
            .background(
                color = if (flatBackground) Color.Transparent else Color(0xFFD9DBDE),
                shape = RoundedCornerShape(8.dp),
            )
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = null,
            tint = Color(0xFF9F9F9F),
            modifier = Modifier
                .size(20.dp)
                .clickable(onClick = onSearchIconClick),
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            if (value.isEmpty()) {
                Text(
                    text = stringResource(id = R.string.search_button_title),
                    fontFamily = YsDisplayFontFamily,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF9F9F9F),
                    fontSize = 16.sp,
                    lineHeight = 20.sp,
                )
            }

            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontFamily = YsDisplayFontFamily,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF1A1B22),
                    fontSize = 16.sp,
                    lineHeight = 20.sp,
                ),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                modifier = Modifier.fillMaxWidth(),
            )
        }

        if (value.isNotEmpty()) {
            Icon(
                imageVector = Icons.Default.Clear,
                contentDescription = null,
                tint = Color(0xFF9F9F9F),
                modifier = Modifier
                    .size(20.dp)
                    .clickable(onClick = onClearClick),
            )
        } else {
            Spacer(modifier = Modifier.size(20.dp))
        }
    }
}
