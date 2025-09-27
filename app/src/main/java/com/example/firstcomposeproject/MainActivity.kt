package com.example.firstcomposeproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

data class Contact(
    val name: String,
    val patronymicName: String? = null,
    val surname: String,
    val imageRes: Int? = null,
    val isFavorite: Boolean = false,
    val phone: String,
    val address: String,
    val email: String? = null,
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val demoContact = Contact(

            name = getString(R.string.name),
            patronymicName = getString(R.string.patronimic),
            surname = getString(R.string.surname),
            phone = getString(R.string.phone),
            address = getString(R.string.address),
            email = getString(R.string.email),
            isFavorite = true,
            imageRes = R.drawable.house
        )

        setContent {
            MaterialTheme {
                ContactCard(contact = demoContact)
            }
        }
    }
}

@Composable
fun ContactCard(contact: Contact) {

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        if (contact.imageRes != null) {
            AsyncImage(
                model = contact.imageRes,
                contentDescription = stringResource(R.string.contact_photo),
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
        } else {
            CircleWithLetters(
                text = "${contact.name.first()}${contact.surname.first()}",
                size = 60.dp,
                textSize = 20.dp
            )
        }

        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    ) {
                        append(contact.name)
                        append(" ")
                        if (!contact.patronymicName.isNullOrEmpty()) {
                            append(contact.patronymicName)
                            append(" ")
                        }
                    }
                }
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                fontWeight = FontWeight.Normal,
                                fontSize = 22.sp
                            )
                        ) {
                            append(contact.surname)
                        }
                    }
                )

                if (contact.isFavorite) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = stringResource(R.string.selected_contact),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.phone_word) + ": ${contact.phone}",
//            text = "Телефон: ${contact.phone}",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        Text(
//            text = stringResource(R.string.label_address) + ": ${contact.address}"
            text = stringResource(R.string.address_word) + ": ${contact.address}",
//                    text = "Адрес: ${contact.address}",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )

        contact.email?.let {
            Text(
                text = stringResource(R.string.email_word) + ": $it",
//                text = "E-mail: $it",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun CircleWithLetters(

    text: String,
    size: Dp,
    textSize: Dp

) {
    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = stringResource(R.string.circle),
            tint = Color.Gray,
            modifier = Modifier.fillMaxSize()
        )

        Text(
            text = text,
            fontSize = textSize.value.sp,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewContactFull() {
    ContactCard(
        contact = Contact(
            name = stringResource(R.string.name),
            patronymicName = stringResource(R.string.patronimic),
            surname = stringResource(R.string.surname),
            phone = stringResource(R.string.phone),
            address = stringResource(R.string.address),
            email = stringResource(R.string.email),
            isFavorite = true,
        )
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewContactMinimal() {
    ContactCard(
        contact = Contact(
            name = stringResource(R.string.name),
            surname = stringResource(R.string.surname),
            phone = stringResource(R.string.phone),
            address = stringResource(R.string.address),
            isFavorite = false
        )
    )
}
