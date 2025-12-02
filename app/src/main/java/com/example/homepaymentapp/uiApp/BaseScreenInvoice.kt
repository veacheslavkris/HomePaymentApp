package com.example.homepaymentapp.uiApp


import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homepaymentapp.data.Invoice
import com.example.homepaymentapp.data.InvoiceMoldovaGaz
import com.example.homepaymentapp.ui.theme.HomePaymentAppTheme


@Composable
//fun ScreenGaz(ivm: InvoiceViewModel?, onCancelButtonClicked: () -> Unit = {},)
fun BaseScreenInvoice(inv: Invoice, onCancelButtonClicked: () -> Unit = {},)
{
    val TAG: String = "InvoiceTag";
    Log.d(TAG, "BaseScreenInvoice is called")

    //var localDebt:String = inv.mtbDebt.value.toString()
    var localReqDebt by remember { mutableStateOf(inv.requestedDebt.toString()) }
    var localReqMonth by remember { mutableStateOf(inv.requestedMonth.toString()) }

    var localToDebt by remember { mutableStateOf(inv.toBePaidDebt.toString()) }
    var localToMonth by remember { mutableStateOf(inv.toBePaidMonth.toString()) }

    //val localStateDescription = remember { mutableStateOf("...") }
    var localStateDescription by remember { mutableStateOf("Ожидание ввода данных ...") }




    val txtFontSize: Int = 25
    val otFieldWidth: Int = 130

    val isEditReadOnly  by remember { mutableStateOf(false) }

//    var isChanged  by remember { mutableStateOf(false) }


    Column(horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxSize()
    )
    {
        Text(inv.resKagent, fontSize = 28.sp, color = Color.Blue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 20.dp, bottom = 30.dp))

        Text("Квитанция:", fontSize = 25.sp, textDecoration = TextDecoration.Underline, fontWeight = FontWeight.Bold, textAlign = TextAlign.Start, modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 10.dp))

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 10.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
        {
            Text("Долг: ${inv.requestedDebt}", fontSize = txtFontSize.sp)

            OutlinedTextField(
                localReqDebt,
                {
                    localReqDebt = it
                    localStateDescription = "ввод кв. долга"
                },
                textStyle = TextStyle(fontSize =  30.sp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.width(otFieldWidth.dp)
            )

        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 20.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("За месяц: ${inv.requestedMonth}", fontSize = txtFontSize.sp)

            OutlinedTextField(
                localReqMonth,
                {
                    localReqMonth = it
                    localStateDescription = "ввод кв. месяца"
                },
                textStyle = TextStyle(fontSize =  30.sp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.width(otFieldWidth.dp)
            )
        }

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 20.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
        {
            Text("К оплате:", fontSize = 25.sp, textDecoration = TextDecoration.Underline, fontWeight = FontWeight.Bold, modifier = Modifier
                .padding(start = 20.dp))

            Button(onClick = {
                    localToDebt = localReqDebt
                    localToMonth = localReqMonth
                    localStateDescription = "авто ввод оплаты"
                }, shape = RectangleShape)
            { Text("АВТО") }
        }

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 10.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically)
        {
            Text("По долгу: ${inv.toBePaidDebt}", fontSize = txtFontSize.sp)

            OutlinedTextField(
                localToDebt,
                {
                    localToDebt = it
                    localStateDescription = "ввод оплаты долга"
                },
                textStyle = TextStyle(fontSize =  30.sp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                readOnly = isEditReadOnly,
                modifier = Modifier.width(otFieldWidth.dp)
            )

        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, bottom = 10.dp, end = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("По месяцу: ${inv.toBePaidMonth}", fontSize = txtFontSize.sp)

            OutlinedTextField(
                localToMonth,
                {
                    localToMonth = it
                    localStateDescription = "ввод оплаты месяца"
                },
                textStyle = TextStyle(fontSize =  30.sp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                readOnly = isEditReadOnly,
                modifier = Modifier.width(otFieldWidth.dp)
            )
        }

        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, top = 20.dp, end = 20.dp), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically)
        {

            OutlinedButton( onClick = onCancelButtonClicked, modifier = Modifier.padding(end = 30.dp) )
            {
                Text("Cancel")
            }

            Button( onClick = {
                try
                {
                    inv.requestedDebt = localReqDebt.toDouble()
                    inv.requestedMonth = localReqMonth.toDouble()

                    inv.toBePaidDebt = localToDebt.toDouble()
                    inv.toBePaidMonth = localToMonth.toDouble()

                    localStateDescription = "Данные успешно применены"

                }
                catch(e: Exception)
                {
                    localStateDescription = "Ошибка ввода данных"
                }
            },shape = RectangleShape)
            {
                Text("Save")
            }


        }


        Text(localStateDescription, fontSize = 20.sp, modifier = Modifier.padding(30.dp))


    }

}

@Preview
@Composable
fun BaseScreenInvoicePreview()
{
    HomePaymentAppTheme {
        BaseScreenInvoice( inv = InvoiceMoldovaGaz() )
    }
}