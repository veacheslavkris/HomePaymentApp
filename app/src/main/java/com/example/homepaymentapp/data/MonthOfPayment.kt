package com.example.homepaymentapp.data

final class MonthOfPayment
{
    var invoiceMoldovaGaz : InvoiceMoldovaGaz
    var invoicePremEnergy : InvoicePremEnergy
    var invoiceZhek : InvoiceZhek
    var invoiceThermo : InvoiceThermo
    var invoiceWater : InvoiceWater

    init {
        invoiceMoldovaGaz = InvoiceMoldovaGaz()
        invoicePremEnergy = InvoicePremEnergy()
        invoiceZhek = InvoiceZhek()
        invoiceThermo = InvoiceThermo()
        invoiceWater = InvoiceWater()

    }
}

