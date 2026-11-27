package com.example.lab14widgets

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver

class HotelWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = HotelWidgetContent()
}