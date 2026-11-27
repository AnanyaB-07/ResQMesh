
package com.resqmesh.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.resqmesh.app.ui.theme.ResQMeshTheme

private val Navy = Color(0xFF101D32)
private val Blue = Color(0xFF247BA0)
private val Background = Color(0xFFF3F6FA)
private val Green = Color(0xFF176B58)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ResQMeshTheme {
                ResQMeshApp()
            }
        }
    }
}

@Composable
fun ResQMeshApp() {

    var selectedTab by remember { mutableStateOf("Home") }
    var discoveryMessage by remember { mutableStateOf("No devices discovered yet.") }
    var showSosDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = Background,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                val tabs = listOf(
                    "Home", "Messages", "Network"
                )

                val symbols = listOf("⌂", "✉", "◎")

                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = {
                            Text(
                                text = symbols[index],
                                fontSize = 21.sp
                            )
                        },
                        label = { Text(tab) }
                    )
                }
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = Navy,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "RQ",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Column {
                    Text(
                        text = "ResQMesh",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )
                    Text(
                        text = "Disaster-resilient communication",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }

            when (selectedTab) {

                "Home" -> {

                    Text(
                        text = "Welcome back!",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Navy
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "NETWORK STATUS",
                                color = Color.LightGray,
                                fontSize = 12.sp
                            )

                            Text(
                                text = "Not connected",
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Discover nearby ResQMesh devices to establish a connection.",
                                color = Color.LightGray,
                                fontSize = 14.sp
                            )
                        }
                    }

                    Text(
                        text = "Connect",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    Button(
                        onClick = {
                            discoveryMessage =
                                "Device discovery will be implemented next."
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Green
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "⌕   Discover Nearby Devices",
                            modifier = Modifier.padding(8.dp),
                            fontSize = 16.sp
                        )
                    }

                    Text(
                        text = discoveryMessage,
                        fontSize = 13.sp,
                        color = Color.Gray
                    )

                    Text(
                        text = "Quick Access",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        QuickCard(
                            title = "Messages",
                            description = "Your conversations",
                            modifier = Modifier.weight(1f),
                            onClick = { selectedTab = "Messages" }
                        )

                        QuickCard(
                            title = "Network",
                            description = "Nearby devices",
                            modifier = Modifier.weight(1f),
                            onClick = { selectedTab = "Network" }
                        )
                    }

                    Button(
                        onClick = { showSosDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(65.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFB8323C)
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "SOS  |  EMERGENCY",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = "ResQMesh • Stay connected when it matters.",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                "Messages" -> {
                    Text(
                        text = "Messages",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    EmptySection(
                        title = "No messages yet",
                        description = "Your conversations will appear here once messaging is implemented."
                    )
                }

                "Network" -> {
                    Text(
                        text = "Network",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = Navy
                    )

                    EmptySection(
                        title = "No nearby devices",
                        description = "Nearby ResQMesh devices will appear here when discovery is implemented."
                    )
                }
            }
        }
    }

    if (showSosDialog) {
        AlertDialog(
            onDismissRequest = { showSosDialog = false },
            title = { Text("Emergency SOS") },
            text = {
                Text("SOS functionality is not connected yet. We will implement emergency messaging in a later development stage.")
            },
            confirmButton = {
                TextButton(
                    onClick = { showSosDialog = false }
                ) {
                    Text("Got it")
                }
            }
        )
    }
}

@Composable
fun QuickCard(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Navy
            )

            Text(
                text = description,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun EmptySection(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "◎",
                fontSize = 40.sp,
                color = Blue
            )

            Text(
                text = title,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = Navy
            )

            Text(
                text = description,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}
