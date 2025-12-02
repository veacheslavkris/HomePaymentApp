package com.example.homepaymentapp.data

interface IPayment
{
    var requestedDebt : Double
    var requestedMonth : Double
    var toBePaidMonth : Double
    var toBePaidDebt : Double
    fun totalToBePaid() : Double
}