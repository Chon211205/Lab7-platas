// NotificationsAll.kt
package com.luislee241203.lab7

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

//Clasificacion de tipos de notificaciones
enum class NotificationType { Primary, Secondary }
enum class NotificationFilter { All, Primary, Secondary }

//Atributos de las notificaciones
data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val type: NotificationType
)

//Funcion de filtrado por tipo de notificaciones.
fun filterNotificationsByType(
    notifications: List<AppNotification>,
    filter: NotificationFilter
): List<AppNotification> = when (filter) {
    NotificationFilter.All -> notifications
    NotificationFilter.Primary -> notifications.filter { it.type == NotificationType.Primary }
    NotificationFilter.Secondary -> notifications.filter { it.type == NotificationType.Secondary }
}

//Funcion para generar 50 notificaciones.
object NotificationSource {
    fun generateFakeNotifications(): List<AppNotification> {
        return List(50) { index ->
            val isPrimary = index % 2 == 0
            //Constructor de la notificacion
            AppNotification(
                id = index.toString(),
                title = if (isPrimary) "Nueva versión disponible"

                else if (index % 3 == 0) "¡Mañana capacitación de Intecap!"

                else "Nueva capacitación",
                message = if (isPrimary)
                    "La aplicación ha sido actualizada a v1.${1 + (index % 3)}.0. Ve a PlayStore y actualízala."

                else if (index % 3 == 0)
                    "No te olvides de asistir mañana a las 6pm en el INTECAP."

                else
                    "El Martes ${15 + (index % 10)} de agosto tendremos nueva capacitación en el INTECAP."
                ,
                type = if (isPrimary) NotificationType.Primary else NotificationType.Secondary
            )
        }
    }
}

//Interfez de Usaro de las notificaciones

//Asignacion de colores para los disenios
private val CardBg = Color(0xFFEFF7E8)
private val IconCircleBell = Color(0xFFFFE39C)
private val IconCircleDoc = Color(0xFFBDE3FF)
private val TitleColor = Color(0xFF0C0C0C)
private val BodyColor = Color(0xFF1F2A27)

//Compatibilidad con material you, light mode y dark mode.
private fun contrastFor(bg: Color): Color =
    if (bg.luminance() > 0.5f) Color.Black else Color.White

//Creacion de iconos para las notificaciones.
@Composable
private fun circleSpec(type: NotificationType): Triple<Color, String, Color> = when (type) {
    NotificationType.Primary   -> Triple(IconCircleBell, "🔔", contrastFor(IconCircleBell))
    NotificationType.Secondary -> Triple(IconCircleDoc, "📄", contrastFor(IconCircleDoc))
}

//Creacion del cuerpo de la notificacion.
@Composable
private fun NotificationItemClassic(notif: AppNotification) {
    val (circleBg, emoji, emojiTint) = circleSpec(notif.type)

    //Card del cuerpo de la notificacion
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        //Row principal de la informacion de la notificacion
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            //Box para almacenar el logo de la notificacion
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(circleBg),
                contentAlignment = Alignment.Center
            ) { Text(text = emoji, fontSize = 18.sp, color = emojiTint) }

            Spacer(Modifier.width(12.dp))

            //Columna de texto para la informacion.
            Column(Modifier.weight(1f)) {

                //Titulos de las notificaciones
                Text(
                    text = notif.title,
                    color = TitleColor,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(4.dp))

                //Informacion de las notificaciones
                Text(
                    text = notif.message,
                    color = BodyColor,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight
                )
            }
        }
    }
}

//Funcion para almacenar las notificaciones en un contenedor y se pueda hacer scroll para ver las 50.
@Composable
fun NotificationsContainer(
    modifier: Modifier = Modifier,
    heightDp: Int = 400,
    notifications: List<AppNotification> = NotificationSource.generateFakeNotifications()
) {
    //Card del cuerpo del contenedor
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(heightDp.dp)
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5FFF0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = MaterialTheme.shapes.large
    ) {
        //Utilizacion de lazyColumn para scroll.
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(notifications, key = { it.id }) { notif ->
                NotificationItemClassic(notif)
            }
        }
    }
}

//Preview
@Preview(showBackground = true)
@Composable
private fun NotificationsContainerPreview() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Notificaciones", fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        NotificationsContainer()
    }
}
