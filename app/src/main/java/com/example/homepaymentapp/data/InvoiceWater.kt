package com.example.homepaymentapp.data

class InvoiceWater : Invoice()
{
    /* IKagentResource */

    override val resId: Int
        get() = 5

    override val resDescr: String
        get() = "Water"

    override val resKagent: String
        get() = "Apa Canal"

    /* IConsuming */

    override val unitMeasurement : String = "m3"
}