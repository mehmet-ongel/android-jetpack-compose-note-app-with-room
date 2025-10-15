package com.oakacademy.noteapp.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.oakacademy.noteapp.enums.NoteEnums
import com.oakacademy.noteapp.ui.screens.AddUpdateNotePage
import com.oakacademy.noteapp.ui.screens.NoteListingPage

@Composable
fun NoteNavigations(){

    val navHostController = rememberNavController()

    NavHost(
        navController = navHostController,
        startDestination = NoteEnums.NOTE_LISTING_PAGE.route
    ){

        composable(route = NoteEnums.NOTE_LISTING_PAGE.route) {
            NoteListingPage(navController = navHostController)
        }

        composable(route = NoteEnums.ADD_NOTE_PAGE.route) {
            AddUpdateNotePage(
                id = -1,
                navController = navHostController
            )
        }

        composable(
            route = NoteEnums.UPDATE_NOTE_PAGE.route + "/{id}",
            ) { backStackEntry ->

            AddUpdateNotePage(
                id = backStackEntry.arguments?.getString("id")?.toLong() ?: -1,
                navController = navHostController
            )

        }

    }

}