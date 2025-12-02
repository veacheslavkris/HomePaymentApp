package com.example.homepaymentapp.data

class InvoiceThermo : Invoice()
{
    /* IKagentResource */

    override val resId: Int
        get() = 7

    override val resDescr: String
        get() = "Thermo"

    override val resKagent: String
        get() = "TermoCom"

    /* IConsuming */

    override val unitMeasurement : String = "Gcal"
}