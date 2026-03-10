package com.example.myapplication

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

private val YsDisplayFontFamily = FontFamily(Font(R.font.ys_display_medium_regular))

class SettingsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                SettingsScreen(onBackClick = { finish() })
            }
        }
    }
}

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val shareText = stringResource(id = R.string.share_app_message)
    val supportEmail = stringResource(id = R.string.support_email)
    val supportSubject = stringResource(id = R.string.support_email_subject)
    val supportBody = stringResource(id = R.string.support_email_body)
    val agreementUrl = stringResource(id = R.string.user_agreement_url)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .padding(vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = null,
                tint = Color(0xFF1A1B22),
                modifier = Modifier
                    .size(28.dp)
                    .clickable(onClick = onBackClick)
            )
            Text(
                text = stringResource(id = R.string.settings_button_title),
                fontFamily = YsDisplayFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 25.sp,
                color = Color(0xFF1A1B22),
                modifier = Modifier.padding(start = 20.dp)
            )
        }

        Spacer(modifier = Modifier.height(36.dp))

        SettingsRow(
            title = stringResource(id = R.string.settings_dark_theme_title),
            onClick = null,
            trailing = {
                Switch(
                    checked = false,
                    onCheckedChange = {},
                    enabled = false
                )
            }
        )

        SettingsRow(
            title = stringResource(id = R.string.settings_share_app_title),
            onClick = { shareApp(context, shareText) },
            trailing = {
                Icon(
                    imageVector = Icons.Default.Share,
                    contentDescription = null,
                    tint = Color(0xFFA0A2A6)
                )
            }
        )

        SettingsRow(
            title = stringResource(id = R.string.settings_contact_developers_title),
            onClick = {
                contactDevelopers(
                    context = context,
                    email = supportEmail,
                    subject = supportSubject,
                    body = supportBody
                )
            },
            trailing = {
                Icon(
                    imageVector = Icons.Default.SupportAgent,
                    contentDescription = null,
                    tint = Color(0xFFA0A2A6)
                )
            }
        )

        SettingsRow(
            title = stringResource(id = R.string.settings_user_agreement_title),
            onClick = { openAgreement(context, agreementUrl) },
            trailing = {
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = null,
                    tint = Color(0xFFA0A2A6),
                    modifier = Modifier.size(32.dp)
                )
            }
        )
    }
}

@Composable
private fun SettingsRow(
    title: String,
    onClick: (() -> Unit)?,
    trailing: @Composable () -> Unit
) {
    val rowModifier = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .height(61.dp)
            .clickable(onClick = onClick)
    } else {
        Modifier
            .fillMaxWidth()
            .height(61.dp)
    }

    Row(
        modifier = rowModifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontFamily = YsDisplayFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 18.sp,
            color = Color(0xFF1A1B22)
        )
        Box(
            modifier = Modifier.size(32.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            trailing()
        }
    }
}

private fun shareApp(context: Context, message: String) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    context.startActivity(Intent.createChooser(shareIntent, null))
}

private fun contactDevelopers(context: Context, email: String, subject: String, body: String) {
    val sendToIntent = Intent(
        Intent.ACTION_SENDTO,
        Uri.parse("mailto:${Uri.encode(email)}?subject=${Uri.encode(subject)}&body=${Uri.encode(body)}")
    )

    try {
        context.startActivity(Intent.createChooser(sendToIntent, null))
    } catch (_: ActivityNotFoundException) {
        val fallbackIntent = Intent(Intent.ACTION_SEND).apply {
            type = "message/rfc822"
            putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        context.startActivity(Intent.createChooser(fallbackIntent, null))
    }
}

private fun openAgreement(context: Context, url: String) {
    val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    context.startActivity(browserIntent)
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
fun SettingsScreenPreview() {
    MyApplicationTheme {
        SettingsScreen(onBackClick = {})
    }
}
