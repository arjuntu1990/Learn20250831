package com.arjuntu90.learn20250831.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.arjuntu90.books.BooksScreen
import com.arjuntu90.chapters.ChaptersScreen
import com.arjuntu90.learn20250831.R
import com.arjuntu90.model.BOOK_ID
import com.arjuntu90.model.TRANSLATION_ID
import com.arjuntu90.translations.TranslationsScreen

enum class BibleScreen {
    Translations,
    Books,
    Chapters,
    Verses
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BibleAppBar(
    currentScreen: String,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(currentScreen) },
        colors = TopAppBarDefaults.topAppBarColors(MaterialTheme.colorScheme.primaryContainer),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        }
    )
}

@Composable
fun BibleApp(
    navController: NavHostController = rememberNavController()
) {
    val currentScreen by navController.currentBackStackEntryAsState()
    val currentScreenName =
        currentScreen?.destination?.route?.substringBefore("/") ?: BibleScreen.Translations.name

    Scaffold(
        topBar = {
            BibleAppBar(
                currentScreen = currentScreenName,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->

        NavHost(
            navController,
            BibleScreen.Translations.name,
            Modifier.padding(innerPadding)
        ) {
            composable(BibleScreen.Translations.name) {
                TranslationsScreen({ translation ->
                    navController.navigate("${BibleScreen.Books.name}/${translation.identifier}")
                })
            }

            composable(
                route = "${BibleScreen.Books.name}/{$TRANSLATION_ID}",
                arguments = listOf(navArgument(TRANSLATION_ID) { type = NavType.StringType })
            ) {
                BooksScreen({ translation, bookId ->
                    navController.navigate("${BibleScreen.Chapters.name}/${translation}/${bookId}")
                })
            }

            composable(
                route = "${BibleScreen.Chapters.name}/{$TRANSLATION_ID}/{$BOOK_ID}",
                arguments = listOf(
                    navArgument(TRANSLATION_ID) { type = NavType.StringType },
                    navArgument(BOOK_ID) { type = NavType.StringType }
                )
            ) {
                ChaptersScreen({ chapterId ->
                })
            }
        }
    }
}
