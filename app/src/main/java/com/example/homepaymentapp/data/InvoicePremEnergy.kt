package com.example.homepaymentapp.data

class InvoicePremEnergy() : Invoice()
{
    /* IKagentResource */

    override val resId: Int
        get() = 1

    override val resDescr: String
        get() = "Electricity"

    override val resKagent: String
        get() = "Premier Energy"

    /* IConsuming */

    override val unitMeasurement : String = "kWh"

}