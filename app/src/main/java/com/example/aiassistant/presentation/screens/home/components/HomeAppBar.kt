package com.example.aiassistant.presentation.screens.home.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.aiassistant.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeAppBar(
    isSearchActive: Boolean,
    searchQuery: String,
    onMenuClick: () -> Unit,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    onToggleSearch: () -> Unit
) {
    TopAppBar(
        title = {
            AnimatedContent(targetState = isSearchActive) { active ->
                if (active) {
                    SearchBar(
                        query = searchQuery,
                        onQueryChange = onQueryChange,
                        onClear = onClear,
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    IconButton(onClick = onMenuClick) {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = stringResource(R.string.open_menu)
                        )
                    }
                }
            }
        },
        actions = {
            IconButton(onClick = onToggleSearch) {
                Icon(
                    if (isSearchActive) Icons.Default.Close else Icons.Default.Search,
                    contentDescription = null
                )
            }
        }
    )
}