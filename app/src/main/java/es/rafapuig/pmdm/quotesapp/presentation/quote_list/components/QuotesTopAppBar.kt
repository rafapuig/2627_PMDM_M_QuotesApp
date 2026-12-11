package es.rafapuig.pmdm.quotesapp.presentation.quote_list.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuotesTopAppBar(
    modifier: Modifier = Modifier,
    toggleFavorite: Boolean = false,
    onToggleFavorite: () -> Unit = {}
) {

    MediumTopAppBar(
        title = {
            Text(
                text = "Citas de Programación",
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        },
        actions = {
            IconButton(onClick = onToggleFavorite) {

                val iconId =
                    if (toggleFavorite) R.drawable.favorite_24
                    else R.drawable.favorite_border_24
                Icon(
                    painter = painterResource(iconId),
                    contentDescription = "Citas favoritas"
                )

            }
        }
    )
}

@Preview
@Composable
private fun QuotesTopAppBarPreview() {
    QuotesAppTheme(darkTheme = true) {
        QuotesTopAppBar(
            toggleFavorite = false
        )
    }
}