package es.rafapuig.pmdm.quotesapp.presentation.quote_list.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuotesTopAppBar(
    modifier: Modifier = Modifier,
    toggleFavorite: Boolean = false,
    onToggleFavorite: () -> Unit = {},
    onMenu: () -> Unit = {},
    onRandom: () -> Unit = {},
    onSearch: () -> Unit = {},
    onSettings: () -> Unit = {},
    onAbout: () -> Unit = {},
    scrollBehavior: TopAppBarScrollBehavior? = null
) {
    var moreVertMenuExpanded by remember { mutableStateOf(false) }

    MediumTopAppBar(
        scrollBehavior = scrollBehavior,
        title = {
            Text(
                text = "Citas de Programación",
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenu) {
                Icon(
                    painter = painterResource(R.drawable.outline_menu_24),
                    contentDescription = "Cita aleatoria"
                )
            }
        },
        actions = {
            IconButton(onClick = onRandom) {
                Icon(
                    painter = painterResource(R.drawable.outline_casino_24),
                    contentDescription = "Cita aleatoria"
                )
            }

            IconButton(onClick = onToggleFavorite) {
                val iconId =
                    if (toggleFavorite) R.drawable.favorite_24
                    else R.drawable.favorite_border_24
                Icon(
                    painter = painterResource(iconId),
                    contentDescription = "Citas favoritas"
                )
            }
            IconButton(onClick = onSearch) {
                Icon(
                    painter = painterResource(R.drawable.outline_search_24),
                    contentDescription = "Cita aleatoria"
                )
            }
            Box {
                IconButton(onClick = { moreVertMenuExpanded = true }) {
                    Icon(
                        painter = painterResource(R.drawable.outline_more_vert_24),
                        contentDescription = "Cita aleatoria"
                    )
                }

                DropdownMenu(
                    expanded = moreVertMenuExpanded,
                    onDismissRequest = { moreVertMenuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Configuración") },
                        onClick = onSettings
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.about)) },
                        onClick = onAbout
                    )
                }
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun QuotesTopAppBarPreview() {

    var toggleFav by remember { mutableStateOf(false) }

    QuotesAppTheme(darkTheme = true) {
        QuotesTopAppBar(
            toggleFavorite = toggleFav,
            onToggleFavorite = { toggleFav = !toggleFav }
        )
    }
}