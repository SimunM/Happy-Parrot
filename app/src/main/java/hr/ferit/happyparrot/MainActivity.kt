package hr.ferit.happyparrot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hr.ferit.happyparrot.ui.theme.HappyParrotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HappyParrotTheme {
                HomeScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {

    var selectedTab by remember { mutableIntStateOf(0) }

    val green = Color(0xFF438B63)
    val lightGreen = Color(0xFFEAF4E9)
    val darkGreen = Color(0xFF28583D)

    Scaffold(
        containerColor = Color(0xFFF8FAF6),
        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {
                val tabs = listOf(
                    "Početna" to "⌂",
                    "Vrste" to "🦜",
                    "Njega" to "♡",
                    "Profil" to "♙"
                )

                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Text(
                                text = tab.second,
                                fontSize = 21.sp
                            )
                        },
                        label = {
                            Text(tab.first, fontSize = 11.sp)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = green,
                            selectedTextColor = green,
                            indicatorColor = lightGreen
                        )
                    )
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            // HEADER

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Happy Parrot",
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen
                    )

                    Text(
                        text = "Sve za sretnu i zdravu papigu!",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )
                }

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(lightGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text("🦜", fontSize = 29.sp)
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // WELCOME CARD

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = green
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp)
                ) {
                    Text(
                        text = "Dobrodošli u Happy Parrot! 🦜",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Otkrijte svijet papiga i naučite kako svojim pernatim prijateljima pružiti najbolju moguću njegu.",
                        fontSize = 14.sp,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "ISTRAŽI SVIJET PAPIGA  →",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = darkGreen,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White)
                            .clickable {
                                selectedTab = 1
                            }
                            .padding(
                                horizontal = 16.dp,
                                vertical = 11.dp
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(27.dp))

            // QUICK ACCESS

            Text(
                text = "Istraži aplikaciju",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = darkGreen
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureCard(
                    emoji = "🦜",
                    title = "Vrste papiga",
                    description = "Upoznaj različite vrste",
                    modifier = Modifier.weight(1f)
                )

                FeatureCard(
                    emoji = "🎵",
                    title = "Zvukovi",
                    description = "Poslušaj njihovo glasanje",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FeatureCard(
                    emoji = "🥕",
                    title = "Prehrana",
                    description = "Saznaj što papige jedu",
                    modifier = Modifier.weight(1f)
                )

                FeatureCard(
                    emoji = "🎓",
                    title = "Trening",
                    description = "Nauči ih trikovima",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(27.dp))

            // DAILY CARE

            Text(
                text = "Dnevna briga",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = darkGreen
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(17.dp)
                ) {
                    Text(
                        text = "Ne zaboravi na svoje pernate prijatelje!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = darkGreen
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    var food by remember { mutableStateOf(false) }
                    var water by remember { mutableStateOf(false) }
                    var cleaning by remember { mutableStateOf(false) }
                    var enrichment by remember { mutableStateOf(false) }

                    CareItem("Provjeriti i pripremiti hranu", food) {
                        food = it
                    }

                    CareItem("Promijeniti vodu", water) {
                        water = it
                    }

                    CareItem("Očistiti posudice", cleaning) {
                        cleaning = it
                    }

                    CareItem("Osigurati igru i obogaćivanje", enrichment) {
                        enrichment = it
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    val completed = listOf(
                        food, water, cleaning, enrichment
                    ).count { it }

                    Text(
                        text = "$completed / 4 obaveze izvršene",
                        fontSize = 12.sp,
                        color = green,
                        fontWeight = FontWeight.Bold
                    )

                    LinearProgressIndicator(
                        progress = { completed / 4f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .height(7.dp)
                            .clip(CircleShape),
                        color = green,
                        trackColor = lightGreen
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // TIP OF THE DAY

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = lightGreen
                )
            ) {
                Row(
                    modifier = Modifier.padding(17.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("💡", fontSize = 30.sp)

                    Spacer(modifier = Modifier.width(13.dp))

                    Column {
                        Text(
                            text = "Savjet dana",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = darkGreen
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Papigama je potrebna svakodnevna mentalna stimulacija, igra i druženje.",
                            fontSize = 13.sp,
                            color = darkGreen
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

@Composable
fun FeatureCard(
    emoji: String,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(145.dp)
            .clickable { },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = emoji,
                fontSize = 29.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF28583D)
            )

            Text(
                text = description,
                fontSize = 11.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun CareItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCheckedChange(!checked)
            }
            .padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF438B63)
            )
        )

        Text(
            text = title,
            fontSize = 13.sp,
            color = Color(0xFF444444)
        )
    }
}
