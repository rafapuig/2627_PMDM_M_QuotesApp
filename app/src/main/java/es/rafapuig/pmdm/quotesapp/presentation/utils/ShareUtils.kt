package es.rafapuig.pmdm.quotesapp.presentation.utils

import android.content.Context
import android.content.Intent
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.domain.model.Quote


fun Quote.share(context: Context) {
    val title = context.getString(R.string.share_quote)
    context.share(title, "$text - $author")
}


fun Context.share(title: String, message: String) {
    val sendIntent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, message)
        type = "text/plain"
    }
    val shareIntent = Intent.createChooser(sendIntent, title)
    this.startActivity(shareIntent)
}
