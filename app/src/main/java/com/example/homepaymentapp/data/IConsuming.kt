package com.example.homepaymentapp.data

interface IConsuming
{
    var startConsumption : String
    var endConsumption : String
    val unitMeasurement : String
    var wasConsumed : Double
}