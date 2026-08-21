package com.shah.electoralfinder.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.shah.electoralfinder.R
import com.shah.electoralfinder.model.ElectoralArea

@Composable
fun HomeScreen(
    areas: List<ElectoralArea>,
    onSearch: (String) -> Unit = {}
) {

    var searchText by remember {
        mutableStateOf("")
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(16.dp)
        ) {

            // App Logo
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Shah Electoral Finder Logo",
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.CenterHorizontally),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(12.dp))

            // App Title
            Text(
                text = "Shah Electoral Finder",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(4.dp))

            // District
            Text(
                text = "District Sherani",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Search Box
            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                    onSearch(it)
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Search Electoral Area")
                },
                placeholder = {
                    Text("English / Urdu / Block Code / Patwar Circle")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Empty Search Message
            if (searchText.isBlank()) {

                Text(
                    text = "Search to find Electoral Area",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            } else {

                // Search Results Count
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "Search Results",
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = areas.size.toString(),
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Search Results
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {

                    items(areas) { area ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 12.dp),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                // English Name
                                Text(
                                    text = area.areaEnglish,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                // Urdu Name
                                Text(
                                    text = area.areaUrdu,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                HorizontalDivider()

                                Spacer(modifier = Modifier.height(12.dp))

                                // S.No
                                Text(
                                    text = "S.No",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.sno.toString()
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Male Voters
                                Text(
                                    text = "Male Voters",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.maleVoters.toString()
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Female Voters
                                Text(
                                    text = "Female Voters",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.femaleVoters.toString()
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Total Voters
                                Text(
                                    text = "Total Voters",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.totalVoters.toString()
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // UCs Name
                                Text(
                                    text = "UCs Name",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.ucsName
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Wards Name
                                Text(
                                    text = "Wards Name",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.wardsName
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Block Code
                                Text(
                                    text = "Block Code",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.blockCode
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                // Patwar Circle
                                Text(
                                    text = "Patwar Circle",
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = area.patwarCircle
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

