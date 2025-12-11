package com.agenda.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner


@Composable
inline fun <reified T : AndroidViewModel> getViewModel(): T {
    val owner = LocalContext.current as ViewModelStoreOwner
    return ViewModelProvider(owner)[T::class.java]
}