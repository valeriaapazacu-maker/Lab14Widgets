package com.example.lab14widgets

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

private val estadoKey = intPreferencesKey("estado_reserva")
private val estados = listOf("Pendiente de pago", "Pago confirmado", "Check-in mañana")

class HotelWidgetContent : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            GlanceTheme { HotelContent() }
        }
    }

    @Composable
    private fun HotelContent() {
        val indice = currentState(key = estadoKey) ?: 0

        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(GlanceTheme.colors.widgetBackground)
                .padding(16.dp)
        ) {
            Text(
                text = "Mi Hotel",
                style = TextStyle(
                    color = GlanceTheme.colors.primary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(GlanceModifier.height(8.dp))

            Column(
                modifier = GlanceModifier.fillMaxWidth()
                    .background(GlanceTheme.colors.secondaryContainer)
                    .cornerRadius(12.dp)
                    .padding(12.dp)
            ) {
                Text(
                    text = "Reserva de ejemplo",
                    style = TextStyle(color = GlanceTheme.colors.onSecondaryContainer)
                )
                Text(
                    text = estados[indice],
                    style = TextStyle(
                        color = GlanceTheme.colors.onSecondaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            Spacer(GlanceModifier.height(8.dp))

            Button(
                text = "Actualizar estado",
                onClick = actionRunCallback<ActualizarEstado>(),
                modifier = GlanceModifier.fillMaxWidth()
            )
            Spacer(GlanceModifier.height(8.dp))

            Row(modifier = GlanceModifier.fillMaxWidth()) {
                Button(
                    text = "Reservas",
                    onClick = actionStartActivity<ReservasActivity>(),
                    modifier = GlanceModifier.defaultWeight()
                )
                Spacer(GlanceModifier.width(4.dp))
                Button(
                    text = "Pagos",
                    onClick = actionStartActivity<PagosActivity>(),
                    modifier = GlanceModifier.defaultWeight()
                )
                Spacer(GlanceModifier.width(4.dp))
                Button(
                    text = "Puntos",
                    onClick = actionStartActivity<PuntosActivity>(),
                    modifier = GlanceModifier.defaultWeight()
                )
            }
        }
    }
}

class ActualizarEstado : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        updateAppWidgetState(context, glanceId) { prefs ->
            prefs[estadoKey] = ((prefs[estadoKey] ?: 0) + 1) % estados.size
        }
        HotelWidgetContent().update(context, glanceId)
    }
}