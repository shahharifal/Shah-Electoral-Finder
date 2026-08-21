package com.shah.electoralfinder.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shah.electoralfinder.model.ElectoralArea

@Composable
fun DetailScreen(
    area: ElectoralArea
) {

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {

            Text(
                text = "Electoral Area Details",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    // S.No
                    Text(
                        text = "S.No",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.sno.toString())

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(12.dp))

                    // English Name
                    Text(
                        text = "English Name",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.areaEnglish)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Urdu Name
                    Text(
                        text = "Urdu Name",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.areaUrdu)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Male Voters
                    Text(
                        text = "Male Voters",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.maleVoters.toString())

                    Spacer(modifier = Modifier.height(12.dp))

                    // Female Voters
                    Text(
                        text = "Female Voters",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.femaleVoters.toString())

                    Spacer(modifier = Modifier.height(12.dp))

                    // Total Voters
                    Text(
                        text = "Total Voters",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.totalVoters.toString())

                    Spacer(modifier = Modifier.height(12.dp))

                    // UCs Name
                    Text(
                        text = "UCs Name",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.ucsName)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Wards Name
                    Text(
                        text = "Wards Name",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.wardsName)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Block Code
                    Text(
                        text = "Block Code",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.blockCode)

                    Spacer(modifier = Modifier.height(12.dp))

                    // Patwar Circle
                    Text(
                        text = "Patwar Circle",
                        fontWeight = FontWeight.Bold
                    )
                    Text(area.patwarCircle)
                }
            }
        }
    }
}