package com.example.homepaymentapp.uiApp

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.homepaymentapp.data.InvoiceMoldovaGaz
import com.example.homepaymentapp.data.InvoicePremEnergy
import com.example.homepaymentapp.data.InvoiceThermo
import com.example.homepaymentapp.data.InvoiceWater
import com.example.homepaymentapp.data.InvoiceZhek
import com.example.homepaymentapp.data.MonthOfPayment
import java.lang.NullPointerException

//class InvoiceViewModel(monthOfPayment: MonthOfPayment) : ViewModel()
class ViewModelOfInvoices : ViewModel {

    private var _monthOfPayment: MonthOfPayment? = null

    constructor() : super() {
        Log.d("InvoiceTag", "ViewModelOfInvoices :: constructor ")
    }

    var HasMonthInit : Boolean
        get() = _monthOfPayment != null
        set(value) = TODO()

    fun resetExternalMonth(monthOfPayment: MonthOfPayment)
    {
        resetDataInternal(monthOfPayment)
    }

    fun resetInternalMonth()
    {
        var monthOfPayment = MonthOfPayment()
        resetDataInternal(monthOfPayment)
    }

    private fun resetDataInternal(monthOfPayment: MonthOfPayment)
    {
        _monthOfPayment = monthOfPayment
    }

    private fun ReadMonthOfPayment() : MonthOfPayment?
    {
        return null;
    }

//    @Throws(NullPointerException::class)
//    private fun checkMonthOfPayment()
//    {
//        if(_monthOfPayment == null)
//        {
//            throw NullPointerException("_monthOfPayment is null")
//        }
//    }

    fun GetMonthOfPayment():MonthOfPayment?
    {
        return _monthOfPayment
    }

    private val innerMonthOfPayment: MonthOfPayment
        get() {

            if(_monthOfPayment == null)
            {
                throw NullPointerException("_monthOfPayment is null")
            }

            return _monthOfPayment as MonthOfPayment
        }

    fun getInvoiceMoldovaGaz(): InvoiceMoldovaGaz
    {
//        return _monthOfPayment!!.invoiceMoldovaGaz
        return innerMonthOfPayment.invoiceMoldovaGaz
    }

    fun getInvoicePremEnergy(): InvoicePremEnergy
    {
//        return _monthOfPayment!!.invoicePremEnergy
        return innerMonthOfPayment.invoicePremEnergy
    }

    fun getInvoiceThermo(): InvoiceThermo
    {
//        return _monthOfPayment!!.invoiceThermo
        return innerMonthOfPayment.invoiceThermo
    }

    fun getInvoiceWater(): InvoiceWater
    {
//        return _monthOfPayment!!.invoiceWater
        return innerMonthOfPayment.invoiceWater
    }

    fun getInvoiceZhek(): InvoiceZhek
    {
//        return _monthOfPayment!!.invoiceZhek
        return innerMonthOfPayment.invoiceZhek
    }
}