import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.spendwise_expensetrackerapp.R
import com.example.spendwise_expensetrackerapp.database.AppDatabase
import com.example.spendwise_expensetrackerapp.entity.TransactionEntity

@Composable
fun HomeScreen(navController: NavHostController) {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val transactiondao = db.transactionDao()
    val transactionList = remember { mutableStateListOf<TransactionEntity>() }

    LaunchedEffect(Unit) {
        transactiondao.getAllTransactions().collect { transactions ->
            transactionList.clear()
            transactionList.addAll(transactions)
        }
    }


    val totalBalance by produceState(initialValue = 0.0, transactiondao) {
        value = transactiondao.getTotalBalance() ?: 0.0
    }


    val lastUpdated by produceState(initialValue = "Loading...", key1 = transactiondao) {
        value = try {
            val date = transactiondao.getLastUpdatedDate() ?: ""
            if (date.isNotEmpty()) {
                val parts = date.split("/")
                if (parts.size == 3) {
                    val day = parts[0]
                    val month = when (parts[1].toIntOrNull()) {
                        1 -> "Jan"; 2 -> "Feb"; 3 -> "Mar"; 4 -> "Apr"; 5 -> "May"; 6 -> "Jun"
                        7 -> "Jul"; 8 -> "Aug"; 9 -> "Sep"; 10 -> "Oct"; 11 -> "Nov"; 12 -> "Dec"
                        else -> ""
                    }
                    val year = parts[2]
                    "$day $month $year"
                } else {
                    date
                }
            } else "No Data"
        } catch (e: Exception) {
            "No Data"
        }
    }


    var isVisible by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        // Header Box with gradient, balance, and buttons
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(430.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF8E2DE2), Color(0xFF4A00E0))
                    )
                )
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(70.dp))

                // Top Row: profile + icons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Profile
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(45.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img),
                                contentDescription = "Profile",
                                modifier = Modifier
                                    .size(45.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, Color.White, CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                "Hi, Jay Rajput",
                                style = TextStyle(
                                    color = Color.White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.W600
                                )
                            )
                            Spacer(modifier = Modifier.height(5.dp))
                            Text(
                                "Today is a sunny day 🌤",
                                style = TextStyle(
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.W400
                                )
                            )
                        }
                    }

                    // Icons
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.scan),
                            contentDescription = "Scan",
                            modifier = Modifier.size(25.dp),
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.notification),
                            contentDescription = "Notification",
                            modifier = Modifier.size(35.dp),
                            tint = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(25.dp))

                // INR Box
                Box(
                    modifier = Modifier
                        .height(50.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(50))
                        .background(Color(0x66FFFFFF))
                        .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(50)),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(start = 10.dp, end = 12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.flag),
                            contentDescription = "Flag",
                            modifier = Modifier
                                .size(30.dp)
                                .clip(CircleShape)
                                .border(1.dp, Color.White, CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            "INR - Indian Rupee",
                            style = TextStyle(
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.W600
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Balance Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = if (isVisible) "${totalBalance}" else "*********",
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontSize = 50.sp, fontWeight = FontWeight.Bold, color = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Icon(
                        painter = painterResource(
                            id = if (isVisible) R.drawable.eye else R.drawable.eye_off
                        ),
                        contentDescription = "Toggle Visibility",
                        modifier = Modifier
                            .size(30.dp)
                            .clickable { isVisible = !isVisible },
                        tint = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "Updated at ${lastUpdated}",
                    style = TextStyle(
                        color = Color.White,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.W400
                    )
                )

                Spacer(modifier = Modifier.height(30.dp))

                // Add Expense / Add Money Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { navController.navigate("AddExpenseScreen") }
                            .background(Color(0xFF9D50FF), shape = RoundedCornerShape(50))
                            .padding(horizontal = 20.dp, vertical = 17.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.send),
                                contentDescription = "Send",
                                modifier = Modifier.size(25.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Add Expense",
                                style = TextStyle(
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.W600
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { navController.navigate("AddMoneyScreen") }
                            .background(Color(0xFF9D50FF), shape = RoundedCornerShape(50))
                            .padding(horizontal = 20.dp, vertical = 17.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.receive),
                                contentDescription = "Send",
                                modifier = Modifier.size(25.dp),
                                tint = Color.White
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Add Money",
                                style = TextStyle(
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.W600
                                )
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Transaction History Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Transaction History",
                style = TextStyle(
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W600
                )
            )
            Text(
                "See all",
                style = TextStyle(
                    color = Color(0xFF4A00E0),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.W400
                ),
                modifier = Modifier.clickable { navController.navigate("SeeAllScreen") }
            )
        }

        Spacer(modifier = Modifier.height(15.dp))


        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val latestTransactions = transactionList.sortedBy { it.id }.takeLast(4)
            items(latestTransactions) { transaction ->
                ExpenseTile(transaction)
            }
        }
    }
}
