package com.phoenix.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val PhoenixGold = Color(0xFFD4AF37)
private val PhoenixBackground = Color(0xFF17191D)
private val PhoenixCard = Color(0xFF252930)

private val departments = listOf(
    "Interface", "Intelligence", "Vision", "Shield",
    "Control", "Communication", "Power", "Storage",
    "Sound", "Connect", "Market", "Gaming",
    "Lifestyle", "Studio", "Core"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = PhoenixGold,
                    background = PhoenixBackground,
                    surface = PhoenixCard,
                    onPrimary = Color.Black,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                PhoenixHome()
            }
        }
    }
}

@Composable
private fun PhoenixHome() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PhoenixBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "✦ PHOENIX",
                color = PhoenixGold,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "RISE. EVOLVE. TRANSCEND.",
                color = Color.LightGray,
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Your integrated Android experience",
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(departments) { department ->
                    DepartmentCard(department)
                }
            }
        }
    }
}

@Composable
private fun DepartmentCard(name: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(92.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = PhoenixCard
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "✧",
                color = PhoenixGold,
                fontSize = 20.sp
            )

            Text(
                text = name,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }
    }
}
