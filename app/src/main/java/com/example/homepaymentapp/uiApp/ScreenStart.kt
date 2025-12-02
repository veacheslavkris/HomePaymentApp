package com.example.homepaymentapp.uiApp

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homepaymentapp.data.Invoice
import com.example.homepaymentapp.data.MonthOfPayment
import com.example.homepaymentapp.ui.theme.HomePaymentAppTheme
import java.io.File
import java.io.FileInputStream


@Composable
fun ScreenStart(monthOfPayment: MonthOfPayment?, onPM: ()->Unit, onGaz: ()-> Unit, onTermo: ()-> Unit, onWater: ()-> Unit, onZhek: ()-> Unit)
{
    val TAG: String = "InvoiceTag";
    Log.d(TAG, "ScreenStart is called")

    if(monthOfPayment == null)
    {
        throw NullPointerException("monthOfPayment")
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize())
    {
        Text("The Start Screen", fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 10.dp))

        InvoiceCart(onPM, monthOfPayment.invoicePremEnergy)
        Divider(modifier = Modifier.padding(vertical = 10.dp))

        InvoiceCart(onGaz, monthOfPayment.invoiceMoldovaGaz)
        Divider(modifier = Modifier.padding(vertical = 10.dp))

        InvoiceCart(onTermo, monthOfPayment.invoiceThermo)
        Divider(modifier = Modifier.padding(vertical = 10.dp))

        InvoiceCart(onWater, monthOfPayment.invoiceWater)
        Divider(modifier = Modifier.padding(vertical = 10.dp))

        InvoiceCart(onZhek, monthOfPayment.invoiceZhek)
        Divider(modifier = Modifier.padding(vertical = 10.dp))
    }
}

@Composable
fun InvoiceCart(onBtnClick: ()->Unit, inv: Invoice)
{
    val btnWidth:Int = 250
    val btnFontSize: Int = 20

    val invFontSize: Int = 20

    Button(onClick = onBtnClick, shape = RectangleShape, modifier = Modifier.padding(bottom = 5.dp).width(btnWidth.dp) ) {
        Text(text = inv.resKagent, fontSize = btnFontSize.sp)
    }

    Text("Долг: ${inv.requestedDebt} Месяц: ${inv.requestedMonth}", fontSize = invFontSize.sp, fontWeight = FontWeight.Normal, modifier = Modifier.padding(bottom = 5.dp))
    Text("К оплате: ${inv.totalToBePaid()} ", fontSize = invFontSize.sp, fontWeight = FontWeight.Normal, modifier = Modifier.padding(bottom = 0.dp))

}


fun testClick(context: Context):Unit
{
    val pathExt = context.getExternalFilesDir(null)
    //val letDirectory = File(pathExt, "data").apply { mkdirs() }
    val letDirectory = File(pathExt, "data").also { it.mkdirs() }

//    letDirectory.mkdirs()

    val file = File(letDirectory, "my_file.txt")
    file.appendText("You are best  ")

    val inputAsString = FileInputStream(file).bufferedReader().use { it.readText() }
    Log.d("InvoiceTag", "We read it from our file=  inputAsString=$inputAsString")
}



@Preview
@Composable
fun StartScreenPreview()
{
    HomePaymentAppTheme {
        ScreenStart(monthOfPayment = null, onPM = {}, onGaz = {}, onTermo = {}, onWater = {}, onZhek = {})
    }
}
