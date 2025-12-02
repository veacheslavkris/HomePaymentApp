package com.example.homepaymentapp.data

open class Invoice() : IKagentResource, IPayment, IConsuming
{
    /* IKagentResource */
    override val resId : Int
        get() = -1

    override val resDescr : String
        get() = "Empty resource description"

    override val resKagent: String
        get() = "Empty kagent"

    /* IPayment */
    override  var requestedDebt : Double = 0.0
    override  var requestedMonth : Double = 0.0
    override  var toBePaidMonth : Double = 0.0
    override  var toBePaidDebt : Double = 0.0

    override  fun totalToBePaid() : Double
    {
        return toBePaidMonth + toBePaidDebt
    }

    /* IConsuming */

    override val unitMeasurement : String = "???"

    override var startConsumption: String = ""
    override var endConsumption: String = ""
    override var wasConsumed: Double = 0.0

}