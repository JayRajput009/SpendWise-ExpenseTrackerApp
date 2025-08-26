import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.spendwise_expensetrackerapp.R
import com.example.spendwise_expensetrackerapp.database.AppDatabase
import com.example.spendwise_expensetrackerapp.entity.TransactionEntity
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun AddMoneyScreen(navController: NavHostController) {
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    val db = AppDatabase.getDatabase(context)
    val trasactiondao = db.transactionDao()
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }

    // Colors
    val availableColors = listOf(
        Color(0xFF00E676),
        Color(0xFFFFC107),
        Color(0xFF03A9F4),
        Color(0xFFE91E63),
        Color(0xFF9C27B0),
        Color(0xFFFF5722),
        Color(0xFF4CAF50)
    )
    var selectedColor by remember { mutableStateOf(availableColors.first()) }

    // Money Types
    val moneyTypes = listOf(
        "Salary" to R.drawable.salaryicon,
        "Business" to R.drawable.businessicon,
        "Gift" to R.drawable.gifticon,
        "Investment" to R.drawable.investmenticon
    )

    var selectedType by remember { mutableStateOf(moneyTypes.first()) }

    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }



    Scaffold(modifier = Modifier
        .fillMaxSize()
        .systemBarsPadding(),
        snackbarHost = { }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
                .padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(10.dp))

            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.arrow_back),
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(25.dp)

                        .clickable {
                            navController.popBackStack()
                        },
                    tint = Color.Black
                )
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Add Money", style = TextStyle(
                            color = Color.Black, fontSize = 16.sp, fontWeight = FontWeight.W600
                        ), modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Title
            Text("Title", style = TextStyle(color = Color.Black, fontSize = 15.sp))
            CustomInputField(value = title, onValueChange = { title = it }, hint = "Enter title")

            // Amount
            Text("Amount", style = TextStyle(color = Color.Black, fontSize = 15.sp))
            CustomInputField(value = amount, onValueChange = { amount = it }, hint = "Enter amount")

            // Money Type Selector
            Text("Select Type", style = TextStyle(color = Color.Black, fontSize = 15.sp))


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                moneyTypes.forEach { (label, icon) ->
                    Box( // outer box with border & background
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(
                                color = if (selectedType.first == label) Color(0xFF4A00E0).copy(0.2f) else Color(
                                    0xfff5f5f5
                                )
                            )
                            .border(
                                width = if (selectedType.first == label) 1.5.dp else 1.dp,
                                color = if (selectedType.first == label) Color(0xFF4A00E0) else Color.Gray.copy(
                                    alpha = 0.2f
                                ),
                                shape = RoundedCornerShape(6.dp)
                            )
                            .clickable { selectedType = label to icon }) {
                        Row( // inner content with padding
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        ) {

                            Icon(
                                painter = painterResource(id = icon),
                                contentDescription = label,
                                tint = if (selectedType.first == label) Color(0xFF4A00E0) else Color.Black,
                                modifier = Modifier.size(20.dp)
                            )

                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                label, style = TextStyle(
                                    color = if (selectedType.first == label) Color(0xFF4A00E0)
                                    else Color.Black, fontSize = 14.sp, fontWeight = FontWeight.W500
                                )
                            )
                        }
                    }
                }
            }


            // Color Selector
            Text("Pick Color", style = TextStyle(color = Color.Black, fontSize = 15.sp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                availableColors.forEach { color ->
                    Box(modifier = Modifier
                        .size(40.dp)
                        .background(color, shape = RoundedCornerShape(8.dp))
                        .border(
                            width = if (color == selectedColor) 1.6.dp else 1.dp,
                            color = if (color == selectedColor) Color.Black else Color.Gray.copy(
                                alpha = 0.3f
                            ),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { selectedColor = color })
                }
            }

            // Date Picker
            Text("Select Date", style = TextStyle(color = Color.Black, fontSize = 15.sp))
            OutlinedTextField(value = selectedDate,
                onValueChange = {},
                placeholder = { Text("Pick a date", color = Color.Gray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDatePicker(context) { date -> selectedDate = date } },
                singleLine = true,
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledBorderColor = Color.LightGray,
                    disabledTextColor = Color.Black,
                    disabledPlaceholderColor = Color.Gray
                )
            )

            // Time Picker
            Text("Select Time", style = TextStyle(color = Color.Black, fontSize = 15.sp))
            OutlinedTextField(value = selectedTime,
                onValueChange = {},
                placeholder = { Text("Pick a time", color = Color.Gray) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showTimePicker(context) { time -> selectedTime = time } },
                singleLine = true,
                enabled = false,
                colors = OutlinedTextFieldDefaults.colors(
                    disabledBorderColor = Color.LightGray,
                    disabledTextColor = Color.Black,
                    disabledPlaceholderColor = Color.Gray
                )
            )

            // Add Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(Color(0xFF4A00E0), RoundedCornerShape(5.dp))
                    .clickable {
                        scope.launch {
                            trasactiondao.insertTransaction(
                                TransactionEntity(
                                    title = title,
                                    amount = amount.toDouble(),
                                    type = "CREDIT",
                                    category = selectedType.first,
                                    iconRes = selectedType.second,
                                    colorHex = selectedColor.value.toLong(),
                                    date = selectedDate,
                                    time = selectedTime
                                )
                            )

                            navController.popBackStack()
                        }
                    }, contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("+ Add Money", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}

// Date picker
private fun showDatePicker(context: Context, onDateSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            // Convert month number to short month name
            val monthName = calendar.getDisplayName(
                Calendar.MONTH, Calendar.SHORT, Locale.getDefault()
            ) ?: ""
            // Update calendar to selected date to get correct month name
            calendar.set(year, month, dayOfMonth)
            val formattedMonth =
                calendar.getDisplayName(Calendar.MONTH, Calendar.SHORT, Locale.getDefault())
            onDateSelected("$dayOfMonth $formattedMonth $year")
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).show()
}

// Time picker
private fun showTimePicker(context: Context, onTimeSelected: (String) -> Unit) {
    val calendar = Calendar.getInstance()
    TimePickerDialog(
        context, { _, hourOfDay, minute ->

            calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
            calendar.set(Calendar.MINUTE, minute)

            val timeFormat = java.text.SimpleDateFormat("hh:mm a", Locale.getDefault())
            val formattedTime = timeFormat.format(calendar.time)
            onTimeSelected(formattedTime)
        }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), false
    ).show()
}


// Custom input field
@Composable
fun CustomInputField(
    value: String, onValueChange: (String) -> Unit, hint: String, modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(hint, color = Color.Gray) },
        label = null,
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.Gray.copy(alpha = 0.3f),
            unfocusedBorderColor = Color.LightGray,
            cursorColor = Color.Black,
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black
        )
    )
}

