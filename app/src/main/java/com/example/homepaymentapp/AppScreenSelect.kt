package com.example.homepaymentapp

import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController

//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.material3.TextField
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.homepaymentapp.data.MonthOfPayment
import com.example.homepaymentapp.uiApp.BaseScreenInvoice
import com.example.homepaymentapp.uiApp.CameraGallTest
import com.example.homepaymentapp.uiApp.ViewModelOfInvoices
import com.example.homepaymentapp.uiApp.ScreenStart

//import java.io.FileInputStream


enum class AppScreens(val screenName: String)
{
    MainScreen("MainScreen"),
    ElectricityScreen("ElectricityScreen"),
    GazScreen("GazScreen"),
    ThermoScreen("ThermoScreen"),
    WaterScreen("WaterScreen"),
    ZhekScreen("ZhekScreen"),
    TestScreen("TestScreen");


}

/**
 * Composable that displays the topBar and displays back button if back navigation is possible.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar(currentScreen: AppScreens, canNavigateBack: Boolean, navigateUp: () -> Unit, modifier: Modifier = Modifier )
{
    TopAppBar(
        title = { Text(currentScreen.screenName) },
        colors = TopAppBarDefaults.mediumTopAppBarColors( containerColor = MaterialTheme.colorScheme.primaryContainer ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack)
            {
                IconButton(onClick = navigateUp)
                {
                    Icon( imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "back_button" )
                }
            }
        }
    )
}

private fun LoadMonthOfPayment(context: Context):MonthOfPayment?
{
    Log.d("InvoiceTag", "LoadMonthOfPayment: try to load file")

//    val fileName = File("fileMonth.dat")
//
//    var fis : FileInputStream = context.openFileInput("fileName.dat")
//    var bytes: ByteArray = ByteArray(fis.available())
//
//    fis.read(bytes)
//    fis.close()

    return null
}

//private fun SaveMonthOfPayment(context: Context, month: MonthOfPayment)
//{
//    Log.d("InvoiceTag", "SaveMonthOfPayment: try to save file")
//    val fileName = File("fileMonth.dat")
//
////    var fos : FileOutputStream = context.openFileOutput("fileName.dat", MODE_PRIVATE)
//
//}

@Composable
fun AppScreenSelect(viewModel: ViewModelOfInvoices = viewModel(), navHostController: NavHostController = rememberNavController())
{
    Log.d("InvoiceTag", "AppScreenSelect call")

    if(viewModel.HasMonthInit)
    {
        Log.d("InvoiceTag", "viewModel: Has Month Initiated")

    }
    else
    {
        Log.d("InvoiceTag", "viewModel: DO NOT has Month")
        val context: Context = LocalContext.current

        val month = LoadMonthOfPayment(context)

        if(month == null)
        {
            viewModel.resetInternalMonth()
            Log.d("InvoiceTag", "viewModel: resetInternalMonth()")

        }
    }

    // Get current back stack entry
    val backStackEntry: NavBackStackEntry? by navHostController.currentBackStackEntryAsState()

    // Get the name of the current screen
    val currentScreen: AppScreens = AppScreens.valueOf( backStackEntry?.destination?.route ?: AppScreens.MainScreen.name )

    Scaffold(
        topBar = {
            MyAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navHostController.previousBackStackEntry != null,
                navigateUp = { navHostController.navigateUp() }
            )
        }
    )
    {
        innerPadding ->

//        val uiState by viewModel.rdUiState.collectAsState()

        NavHost(
            navController = navHostController,
            startDestination = AppScreens.MainScreen.name,
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding) )
        {
            composable(route = AppScreens.MainScreen.name)
            {
                ScreenStart(
                        viewModel.GetMonthOfPayment(),
                           onPM = {
                                    navHostController.navigate(AppScreens.ElectricityScreen.name)
                           },
                           onGaz = {
                                    navHostController.navigate(AppScreens.GazScreen.name)
                           },
                           onTermo = {
                                       navHostController.navigate(AppScreens.ThermoScreen.name)
                           },
                           onWater = {
                                        navHostController.navigate(AppScreens.WaterScreen.name)
                           },
                           onZhek = {
                                        navHostController.navigate(AppScreens.ZhekScreen.name)
                           },
//                           onTest = {
//                               navController.navigate(AppScreens.TestScreen.name)
//                           },

                )

            }
            composable(route = AppScreens.ElectricityScreen.name)
            {
                BaseScreenInvoice(inv =  viewModel.getInvoicePremEnergy(), onCancelButtonClicked = { cancelOrderAndNavigateToStart(viewModel, navHostController) })
            }
            composable(route = AppScreens.GazScreen.name)
            {
                BaseScreenInvoice(inv =  viewModel.getInvoiceMoldovaGaz(), onCancelButtonClicked = { cancelOrderAndNavigateToStart(viewModel, navHostController) })
            }
            composable(route = AppScreens.ThermoScreen.name)
            {
                BaseScreenInvoice(inv =  viewModel.getInvoiceThermo(), onCancelButtonClicked = { cancelOrderAndNavigateToStart(viewModel, navHostController) })
            }
            composable(route = AppScreens.WaterScreen.name)
            {
                BaseScreenInvoice(inv =  viewModel.getInvoiceWater(), onCancelButtonClicked = { cancelOrderAndNavigateToStart(viewModel, navHostController) })
            }
            composable(route = AppScreens.ZhekScreen.name)
            {
                BaseScreenInvoice(inv =  viewModel.getInvoiceZhek(), onCancelButtonClicked = { cancelOrderAndNavigateToStart(viewModel, navHostController) })
            }
            composable(route = AppScreens.TestScreen.name)
            {
                CameraGallTest()
            }




        }
    }
}

/**
 * Resets the [OrderUiState] and pops up to [CupcakeScreen.Start]
 */
private fun cancelOrderAndNavigateToStart(viewModel: ViewModelOfInvoices, navController: NavHostController )
{
    //viewModel.resetInternalMonth()
    navController.popBackStack(AppScreens.MainScreen.name, inclusive = false)
}

/**
 * Creates an intent to share order details
 */
private fun shareOrder(context: Context, subject: String, summary: String)
{
    // Create an ACTION_SEND implicit intent with order details in the intent extras
    val intentActionSend = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, summary)
    }

    var chooserIntent = Intent.createChooser( intentActionSend, "NewDataForSending" )

    context.startActivity( chooserIntent )
}