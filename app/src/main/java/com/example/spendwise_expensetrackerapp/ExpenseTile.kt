import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spendwise_expensetrackerapp.R
import com.example.spendwise_expensetrackerapp.entity.TransactionEntity


@Composable
fun ExpenseTile(transaction: TransactionEntity) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xfff5f5f5), shape = RoundedCornerShape(7)
            )
            .padding(horizontal = 10.dp, vertical = 15.dp)
    ) {


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(55.dp), contentAlignment = Alignment.BottomEnd
                ) {
                    // Main Circle Icon
                    Box(
                        modifier = Modifier.size(55.dp), contentAlignment = Alignment.BottomEnd
                    ) {
                        // Main Circle with Drawable Icon
                        Box(
                            modifier = Modifier
                                .size(55.dp)
                                .clip(CircleShape)
                                .background(Color(transaction.colorHex.toULong())),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = transaction.iconRes),
                                contentDescription = "Main Icon",
                                tint = Color.White,
                                modifier = Modifier.size(25.dp)
                            )
                        }

                        // Small Overlay Drawable Icon
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(
                                    if (transaction.type == "CREDIT") Color(0xFF4CAF50)
                                    else Color(0xffD22B2B)
                                ),

                            contentAlignment = Alignment.Center
                        ) {
                            Icon(

                                painter = if (transaction.type == "CREDIT") painterResource(id = R.drawable.receive)
                                else painterResource(id = R.drawable.send),
                                contentDescription = "Overlay Icon",
                                tint = Color.White,
                                modifier = Modifier.size(10.dp)
                            )
                        }
                    }
                }


                Spacer(modifier = Modifier.width(14.dp))


                Column {
                    Text(
                        transaction.title, style = TextStyle(
                            color = Color.Black, fontSize = 17.sp, fontWeight = FontWeight.W600
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))


                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            transaction.date, style = TextStyle(
                                color = Color.Black.copy(alpha = 0.6f),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.W400
                            )
                        )
                        Spacer(modifier = Modifier.width(5.dp))

                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .clip(shape = RoundedCornerShape(100))
                                .background(Color.Black.copy(alpha = 0.2f))
                        )

                        Spacer(modifier = Modifier.width(5.dp))


                        Text(
                            "09:40 AM", style = TextStyle(
                                color = Color.Black.copy(alpha = 0.6f),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.W400
                            )
                        )
                    }


                }


            }


            Text(
                if (transaction.type == "CREDIT") "+${transaction.amount}"
                else "-${transaction.amount}", style = TextStyle(
                    color = if (transaction.type == "CREDIT") Color(0xff008000)
                    else Color(0xffD22B2B), fontSize = 16.sp, fontWeight = FontWeight.W500
                )
            )


        }


    }
}
