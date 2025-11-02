package com.example.flightscry27

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.dp
import net.skyscanner.backpack.compose.card.BpkCard
import net.skyscanner.backpack.compose.theme.BpkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BpkTheme {
                val sampleFlight = Flight(
                    airline = "SkyJet Airways",
                    flightNumber = "SJ 482",
                    departure = "London (LHR)",
                    arrival = "New York (JFK)",
                    time = "08:45 - 12:05",
                    duration = "7h 20m",
                    gate = "B12",
                    seat = "21A"
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF001F3F), Color(0xFF004080))
                            )
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    BoardingPassCard(flight = sampleFlight)
                }
            }
        }
    }
}

data class Flight(
    val airline: String,
    val flightNumber: String,
    val departure: String,
    val arrival: String,
    val time: String,
    val duration: String,
    val gate: String,
    val seat: String
)

@Composable
fun BoardingPassCard(flight: Flight, modifier: Modifier = Modifier) {
    BpkCard(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight(0.8f)
            .clip(RoundedCornerShape(30.dp))
            .padding(8.dp),
        onClick = {}
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFE3F2FD), Color(0xFFFFFFFF), Color(0xFFE0F7FA))
                    )
                )
                .padding(20.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = flight.airline,
                    style = BpkTheme.typography.heading4,
                    color = Color(0xFF001F3F)
                )
                Text(
                    text = flight.flightNumber,
                    style = BpkTheme.typography.label1,
                    color = Color(0xFF0077B6)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Route
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.Start) {
                    Text(text = flight.departure, style = BpkTheme.typography.heading5, color = Color(0xFF001F3F))
                    Text(text = "Departure", style = BpkTheme.typography.caption, color = Color.Gray)
                }

                Text(text = "✈️", style = BpkTheme.typography.heading3)

                Column(horizontalAlignment = Alignment.End) {
                    Text(text = flight.arrival, style = BpkTheme.typography.heading5, color = Color(0xFF001F3F))
                    Text(text = "Arrival", style = BpkTheme.typography.caption, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ✂️ Decorative cutouts + dotted divider
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
            ) {
                // Left and right cutouts
                Canvas(modifier = Modifier.fillMaxSize()) {
                    // left semicircle
                    drawArc(
                        color = Color.White,
                        startAngle = 90f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(-20f, size.height / 2 - 20f),
                        size = Size(40f, 40f)
                    )

                    // right semicircle
                    drawArc(
                        color = Color.White,
                        startAngle = -90f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(size.width - 20f, size.height / 2 - 20f),
                        size = Size(40f, 40f)
                    )

                    // dotted line
                    drawLine(
                        color = Color(0xFFB0BEC5),
                        start = Offset(0f, size.height / 2),
                        end = Offset(size.width, size.height / 2),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(20f, 15f), 0f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Time & Duration
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "🕒 ${flight.time}", style = BpkTheme.typography.bodyDefault, color = Color(0xFF0A192F))
                Text(text = "⏱ ${flight.duration}", style = BpkTheme.typography.bodyDefault, color = Color(0xFF0A192F))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Gate & Seat
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = "Gate", style = BpkTheme.typography.caption, color = Color.Gray)
                    Text(text = flight.gate, style = BpkTheme.typography.heading5, color = Color(0xFF0077B6))
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "Seat", style = BpkTheme.typography.caption, color = Color.Gray)
                    Text(text = flight.seat, style = BpkTheme.typography.heading5, color = Color(0xFF0077B6))
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Footer bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color(0xFF0077B6))
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}
