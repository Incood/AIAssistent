package com.example.aiassistant.presentation.screens.chat.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.aiassistant.R
import com.example.aiassistant.domain.models.Message
import com.example.aiassistant.domain.models.MessageRole
import com.example.aiassistant.domain.models.MessageStatus
import com.example.aiassistant.domain.models.MessageType
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AiAssistantMessage(
    modifier: Modifier = Modifier,
    message: Message
) {
    val isUserMessage = message.role == MessageRole.USER

    MessageAlignmentContainer(
        isUserMessage = isUserMessage
    ) {
        MessageContent(
            message = message,
            isUserMessage = isUserMessage
        )
    }
}

@Composable
private fun MessageContent(
    modifier: Modifier = Modifier,
    message: Message,
    isUserMessage: Boolean
) {
    val context = LocalContext.current
    val clipboardManager = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

    Column(
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .align(if (isUserMessage) Alignment.End else Alignment.Start)
                .combinedClickable(
                    onClick = {},
                    onLongClick = {
                        if (!isUserMessage && message.content.isNotEmpty()) {
                            shareText(context, message.content)
                        }
                    }
                )
                .background(
                    color = when {
                        isUserMessage -> colorResource(R.color.drop_filling_color)
                        message.status == MessageStatus.SENDING -> Color(0xFFE0E0E0)
                        message.status == MessageStatus.ERROR -> Color(0xFFFFCDD2)
                        else -> colorResource(R.color.ai_message_background)
                    },
                    shape = RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp,
                        bottomStart = if (isUserMessage) 24.dp else 0.dp,
                        bottomEnd = if (isUserMessage) 0.dp else 24.dp
                    )
                )
        ) {
            if (message.status == MessageStatus.SENDING && message.content.isEmpty()) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        strokeWidth = 2.dp,
                        color = Color.Gray
                    )
                    Text(
                        modifier = Modifier.padding(start = 8.dp),
                        text = stringResource(R.string.typing),
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            } else {
                if (message.type == MessageType.IMAGE && message.imageUrl != null) {
                    Image(
                        painter = rememberAsyncImagePainter(File(message.imageUrl)),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(16.dp)
                            .size(200.dp)
                    )
                } else {
                    Text(
                        modifier = Modifier.padding(16.dp),
                        text = message.content,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = when {
                            isUserMessage -> Color.White
                            message.status == MessageStatus.ERROR -> Color.Red
                            else -> Color.Black
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row {
            if (!isUserMessage && message.status != MessageStatus.ERROR && message.content.isNotEmpty()) {
                Icon(
                    painter = painterResource(R.drawable.ic_copy),
                    contentDescription = stringResource(R.string.copy),
                    tint = colorResource(R.color.ai_message_time),
                    modifier = Modifier
                        .size(18.dp)
                        .clickable {
                            val clip = ClipData.newPlainText("message", message.content)
                            clipboardManager.setPrimaryClip(clip)
                        }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Icon(
                    painter = painterResource(R.drawable.ic_share),
                    contentDescription = stringResource(R.string.share),
                    tint = colorResource(R.color.ai_message_time),
                    modifier = Modifier
                        .size(18.dp)
                        .clickable { shareText(context, message.content) }
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = formatTime(message.createdAt),
                fontSize = 12.sp,
                color = when (message.status) {
                    MessageStatus.SENDING -> Color.Gray
                    MessageStatus.ERROR -> Color.Red
                    else -> colorResource(R.color.ai_message_time)
                }
            )
        }
    }
}

private fun shareText(context: Context, text: String) {
    val intent = android.content.Intent().apply {
        action = android.content.Intent.ACTION_SEND
        type = "text/plain"
        putExtra(android.content.Intent.EXTRA_TEXT, text)
    }
    context.startActivity(
        android.content.Intent.createChooser(intent, context.getString(R.string.share))
    )
}

@Composable
fun MessageAlignmentContainer(
    modifier: Modifier = Modifier,
    isUserMessage: Boolean,
    content: @Composable () -> Unit
) {
    Row(
        modifier = modifier
    ) {
        when {
            isUserMessage -> {
                Spacer(modifier = Modifier.weight(0.2f))
                Box(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .padding(vertical = 8.dp)
                ) {
                    content.invoke()
                }
            }
            else -> {
                Box(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .padding(vertical = 8.dp)
                ) {
                    content.invoke()
                }
                Spacer(modifier = Modifier.weight(0.2f))
            }
        }
    }
}

private fun formatTime(date: Date): String {
    return SimpleDateFormat("HH:mm", Locale.getDefault()).format(date)
}

@Preview(backgroundColor = 0xFFFFFFFF, showBackground = true)
@Composable
private fun PreviewAssistantMessage() {
    AiAssistantMessage(
        modifier = Modifier.fillMaxWidth(),
        message = Message(
            id = "1",
            chatId = "chat1",
            content = "Привет, как дела?",
            role = MessageRole.ASSISTANT,
            createdAt = Date(),
            status = MessageStatus.SENT
        )
    )
}