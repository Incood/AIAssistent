package com.example.aiassistant.presentation.screens.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.aiassistant.R
import com.example.aiassistant.navigation.Routes

@Composable
fun DrawerContent(
    navController: NavController,
    onOpenCreateChatDialog: () -> Unit,
    onCloseDrawer: () -> Unit,
) {
    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .padding(vertical = 16.dp)
        .fillMaxHeight()) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it},
            placeholder = { Text(stringResource(R.string.search), color = Color.Gray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            shape = RoundedCornerShape(28.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF2A2A2A),
                unfocusedContainerColor = Color(0xFF2A2A2A),

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(Modifier.height(16.dp))

        DrawerMenuItem(painterResource(
            R.drawable.ic_edit),
            stringResource(R.string.new_chat),
            onClick = {
                onOpenCreateChatDialog()
                onCloseDrawer()
            }
        )
        DrawerMenuItem(
            painterResource(R.drawable.ic_image),
            stringResource(R.string.images),
            onClick = {}
        )
        DrawerMenuItem(painterResource(
            R.drawable.ic_menu),
            stringResource(R.string.apps),
            onClick = {}
        )

        Spacer(Modifier.height(16.dp))

        DrawerMenuItem(
            painterResource(R.drawable.ic_new_folder),
            stringResource(R.string.new_project),
            onClick = {}
        )

        Spacer(Modifier.weight(1F))

        DrawerMenuItem(
            painterResource(R.drawable.ic_profile),
            stringResource(R.string.profile),
            onClick = {
                onCloseDrawer()
                navController.navigate(Routes.PROFILE)
            }
        )
    }
}

@Composable
fun DrawerMenuItem(
    icon: Painter,
    label: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
        Text(label, modifier = Modifier.padding(start = 16.dp), color = Color.White)
    }
}