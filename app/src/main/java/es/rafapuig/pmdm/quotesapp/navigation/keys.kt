package es.rafapuig.pmdm.quotesapp.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object AboutKey : NavKey

@Serializable
data object QuoteListKey : NavKey

@Serializable
data class QuoteDetailsKey(val quoteId: Int) : NavKey