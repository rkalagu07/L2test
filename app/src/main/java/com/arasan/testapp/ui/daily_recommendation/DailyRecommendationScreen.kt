package com.arasan.testapp.ui.daily_recommendation

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.arasan.testapp.ui.home.ProfileViewModel
import com.arasan.testapp.R
import com.arasan.testapp.data.local.entity.Profile
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyRecommendationScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Recommendations") },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.baseline_arrow_back_24),
                            contentDescription = "Back"
                        )
                    }
                },
            )
        },

        content = { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.TopCenter
            ) {
                StackedProfilesScreen()
            }
        }
    )
}

@Composable
fun StackedProfilesScreen() {
    val context = LocalContext.current
    val viewModel: ProfileViewModel = hiltViewModel()
    val profiles by viewModel.profiles.observeAsState(emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (profiles.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No Profiles",
                    fontSize = 18.sp,
                    color = Color.DarkGray,
                    fontWeight = FontWeight.SemiBold
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(470.dp)
            ) {
                val visibleProfiles = profiles.take(3)

                visibleProfiles.forEachIndexed { index, profile ->
                    ProfileCardStacked(
                        profile = profile,
                        position = index,
                        onDelete = {
                            viewModel.deleteProfile(profile) {
                                CoroutineScope(Dispatchers.Main).launch {
                                    Toast.makeText(
                                        context,
                                        "Deleted Successfully",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}



@Composable
fun ProfileCardStacked(
    profile: Profile,
    position: Int,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val verticalOffset = when (position) {
        0 -> 20.dp
        1 -> 10.dp
        2 -> 0.dp
        else -> 0.dp
    }

    val widthReduction = when (position) {
        0 -> 0.dp
        1 -> 15.dp
        2 -> 25.dp
        else -> 0.dp
    }

    val zIndex = (10 - position).toFloat()
    val elevation = when (position) {
        0 -> 4.dp
        1 -> 8.dp
        2 -> 12.dp
        else -> 0.dp
    }

    Box(
        modifier = modifier
            .zIndex(zIndex)
            .offset(y = verticalOffset)
            .padding(horizontal = widthReduction)
    ) {
        DailyRecommendationProfileCard(profile = profile, onDelete = onDelete, elevation = elevation)
    }
}

@Composable
fun DailyRecommendationProfileCard(profile: Profile, onDelete: () -> Unit, elevation: Dp = 10.dp) {
    Card(
        modifier = Modifier
            .fillMaxSize()
            .height(400.dp)
            .padding(12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(elevation)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.6f)
                ) {
                    Image(
                        painter = painterResource(id = profile.imageRes),
                        contentDescription = "Profile Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(
                                RoundedCornerShape(
                                    topStart = 16.dp,
                                    topEnd = 16.dp,
                                    bottomStart = 0.dp,
                                    bottomEnd = 0.dp
                                )
                            )
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.Top
                ) {
                    Row (verticalAlignment = Alignment.CenterVertically){
                        Image(painter = painterResource(id = R.drawable.verified), contentDescription = "Verified", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(text = "Verified", fontSize = 12.sp, fontWeight = FontWeight.SemiBold,color = Color(0xFF788dde))
                        Spacer(modifier = Modifier.width(2.dp))
                        Image(painter = painterResource(id = R.drawable.premium), contentDescription = "Premium", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(text = "Premium", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFc6afdf))
                    }
                    Text(
                        profile.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${profile.age} Yrs, ${profile.height}, ${profile.language}, ${profile.caste}\n" +
                                "${profile.degree}, ${profile.occupation}, ${profile.location}",
                        fontSize = 14.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Start,
                        lineHeight = 14.sp
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { }
                ) {
                    Icon(
                        imageVector = Icons.Default.StarBorder,
                        contentDescription = "Shortlist",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Shortlist", fontSize = 14.sp)
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Like her?",
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp
                )

                OutlinedButton(
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(width = 45.dp, height = 30.dp),
                    onClick = onDelete,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.LightGray
                    ),
                    border = BorderStroke(1.dp, Color.LightGray),
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Dislike",
                        tint = Color.LightGray
                    )
                }
                Button(
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(width = 45.dp, height = 30.dp),
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA000))
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Like",
                        tint = Color.White
                    )
                }
            }
        }
    }
}





