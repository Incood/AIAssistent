package com.example.aiassistant.presentation.screens.home

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.aiassistant.R
import com.example.aiassistant.presentation.screens.home.components.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val pagingChats = uiState.pagingChats?.collectAsLazyPagingItems()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp),
                drawerContainerColor = Color(0xFF121212)
            ) {
                DrawerContent(
                    navController = navController,
                    onOpenCreateChatDialog = viewModel::showCreateChatDialog,
                    onCloseDrawer = {
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                HomeAppBar(
                    isSearchActive = uiState.isSearchActive,
                    searchQuery = uiState.searchQuery,
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    },
                    onQueryChange = viewModel::onSearchQueryChange,
                    onClear = viewModel::clearSearch,
                    onToggleSearch = viewModel::toggleSearch
                )
            },
            floatingActionButton = {
                AnimatedVisibility(
                    visible = !uiState.isSearchActive,
                    enter = fadeIn() + scaleIn(),
                    exit = fadeOut() + scaleOut()
                ) {
                    FloatingActionButton(
                        onClick = viewModel::showCreateChatDialog,
                        containerColor = MaterialTheme.colorScheme.primary
                    ) {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = stringResource(R.string.new_chat)
                        )
                    }
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when {
                    pagingChats == null -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }

                    pagingChats.itemCount == 0 && !uiState.isSearchActive -> {
                        EmptyChatsScreen(modifier = Modifier.fillMaxSize())
                    }

                    pagingChats.itemCount == 0 && uiState.isSearchActive -> {
                        EmptySearchResultsScreen(
                            modifier = Modifier.fillMaxSize(),
                            query = uiState.searchQuery
                        )
                    }

                    else -> {
                        LazyColumn(
                            contentPadding = PaddingValues(vertical = 8.dp)
                        ) {
                            items(
                                count = pagingChats.itemCount,
                                key = { index -> pagingChats[index]?.id ?: index }
                            ) { index ->
                                val chat = pagingChats[index]
                                chat?.let {
                                    ChatItem(
                                        chat = it,
                                        onClick = { navController.navigate("chat/${it.id}") },
                                        onDelete = { viewModel.deleteChat(it.id) },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }

                            if (pagingChats.loadState.append is LoadState.Loading) {
                                item {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (pagingChats?.loadState?.refresh is LoadState.Error) {
                    val error = pagingChats.loadState.refresh as LoadState.Error
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = error.error.message ?: "Error loading chats",
                                color = MaterialTheme.colorScheme.error
                            )
                            Button(onClick = { pagingChats.retry() }) {
                                Text("Retry")
                            }
                        }
                    }
                }
            }
        }

        if (uiState.showCreateChatDialog) {
            CreateChatDialog(
                navController = navController,
                onDismiss = viewModel::dismissCreateChatDialog,
                onCreate = { title ->
                    scope.launch {
                        val chatId = viewModel.createNewChat(title)
                        chatId?.let {
                            navController.navigate("chat/$it")
                        }
                    }
                }
            )
        }
    }
}