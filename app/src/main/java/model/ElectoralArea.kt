package com.shah.electoralfinder.model

data class ElectoralArea(
    val sno: Int,
    val areaEnglish: String,
    val areaUrdu: String,
    val maleVoters: Int,
    val femaleVoters: Int,
    val totalVoters: Int,
    val ucsName: String,
    val wardsName: String,
    val blockCode: String,
    val patwarCircle: String
)