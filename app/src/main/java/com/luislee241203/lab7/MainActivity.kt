package com.luislee241203.lab7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                lab7()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun lab7() {
    //Remeber para recordas la cadena de notificaciones que son los 50.
    val allNotifications = remember { NotificationSource.generateFakeNotifications() }

    // Si no se tiene ninguna opcion seleccionada, muestra todas.
    var filter: NotificationFilter? by remember { mutableStateOf(null) }

    val shown = remember(filter, allNotifications) {
        if (filter == null) allNotifications
        else filterNotificationsByType(allNotifications, filter!!)
    }

    //Columna principal
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF7E8))
    ) {
        // Row donde se encuentra la flecha y el texto de Notificaciones
        Row(
            Modifier
                .fillMaxWidth()
                .background(Color(0xFF146B2E))
                .height(50.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(20.dp))

            //Flecha de retroceso
            Text("<-", color = Color.White, fontSize = 20.sp)

            Spacer(Modifier.width(20.dp))

            //Texto de notificaciones
            Text("Notificaciones", color = Color.White, fontSize = 20.sp)
        }

        // Box que contiene las notificaciones, textos y botones de filtrado
        Box(
            Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            //Columna principal de box
            Column {

                //Texto de Tipos de notificaciones
                Text(
                    text = "Tipos de notificaciones",
                    fontWeight = FontWeight.Bold)

                Spacer(Modifier.height(8.dp))

                //Row de botones de filtrado
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    //Aplicacion de state
                    //Filtro de notificaciones de informativos
                    FilterChip(
                        selected = filter == NotificationFilter.Primary,
                        //Al apachar filtra solo las notificaciones que tienen campana.
                        onClick = {
                            filter = if (filter == NotificationFilter.Primary) null
                            else NotificationFilter.Primary
                        },
                        label = { Text("Informativos") }
                    )

                    //Filtro de notificacoines de capacitaciones
                    FilterChip(
                        selected = filter == NotificationFilter.Secondary,
                        //Al apachar filtra solo las notificacoines que tienen papelito.
                        onClick = {
                            filter = if (filter == NotificationFilter.Secondary) null
                            else NotificationFilter.Secondary
                        },
                        label = { Text("Capacitaciones") }
                    )
                }

                Spacer(Modifier.height(12.dp))

                // Lista con scroll interno
                NotificationsContainer(
                    modifier = Modifier.fillMaxWidth(),
                    heightDp = 400,
                    notifications = shown
                )
            }
        }
    }
}
