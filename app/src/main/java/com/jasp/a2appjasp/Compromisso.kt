package com.jasp.a2appjasp

import androidx.compose.runtime.mutableStateOf

data class Compromisso(
    val titulo: String,
    val local: String,        // antes era 'autor'
    val descricao: String,
    var importante: Boolean = false
) {
    var importanteState = mutableStateOf(importante)
}
