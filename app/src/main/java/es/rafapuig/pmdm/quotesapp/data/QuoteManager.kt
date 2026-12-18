package es.rafapuig.pmdm.quotesapp.data

import androidx.compose.runtime.mutableStateListOf

object QuoteManager {

    val quotes = mutableStateListOf(
        *QuoteProvider.programmingQuotes.toTypedArray()
    )

    fun getRandomQuote() = quotes.random()


    fun toggleFavorite(quoteId: Int) =
        quotes.indexOfFirst {
            it.id == quoteId
        }.also { index ->
            if (index != -1) {
                quotes[index].let {
                    quotes[index] = it.copy(isFavorite = !it.isFavorite)
                }
            }
        }


    fun getQuoteById(quoteId: Int) =
        quotes.firstOrNull {
            it.id == quoteId
        }
}