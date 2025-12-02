package com.example.homepaymentapp.data

class InvoiceZhek() : Invoice()
{
    /* IKagentResource */

    override val resId: Int
        get() = 9

    override val resDescr: String
        get() = "Услуги ЖЭКа"

    override val resKagent: String
        get() = "ЖЭК MD-2009"

    /* IConsuming */

    override val unitMeasurement : String = "ЖЭК услуга"

    /* IPayment */

}