package com.example.homepaymentapp.data

class InvoiceMoldovaGaz() : Invoice()
{
    /* IKagentResource */

    override val resId: Int
        get() = 2

    override val resDescr: String
        get() = "Gaz"

    override val resKagent: String
        get() = "MoldovaGaz"

    /* IConsuming */

    override val unitMeasurement : String = "m3"
}