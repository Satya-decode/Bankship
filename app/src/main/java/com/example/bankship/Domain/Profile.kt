package com.example.bankship.Domain

import java.io.Serializable
import java.util.ArrayList

data class Profile(
    var profileName: String="",
    var profileImage: String="",
    var totalbalance: String="",
    var income: String="",
    var outcome: String="",
    var banner: String="",
    var friend: ArrayList<Friend> = ArrayList(),
    var transaction: ArrayList<Transaction> = ArrayList()
): Serializable{
    constructor(): this("",
        "",
        "",
        "",
        "",
        "",
        ArrayList(),ArrayList())
}

data class Friend(
    var imageUrl: String = "",
    var name: String=""
): Serializable{

    constructor(): this(",")
}

data class Transaction(
    var ImageUrl: String="",
    var name: String="",
    var date: String="",
    var amount: String=""
): Serializable{
    constructor():this("","","","")
}