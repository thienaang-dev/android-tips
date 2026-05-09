package com.example.tipsfor30days.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.tipsfor30days.R

data class Tip(
    val dayNumber: Number,
    @StringRes val titleRes: Int,
    @DrawableRes val imageRes: Int,
    @StringRes val contentRes: Int
)

// TODO: Get data
val Tips = mutableListOf(
    Tip(1, R.string.day_1_title, R.drawable.day_1, R.string.day_1_content),
    Tip(2, R.string.day_2_title, R.drawable.day_1, R.string.day_2_content),
    Tip(3, R.string.day_3_title, R.drawable.day_1, R.string.day_3_content),
    Tip(4, R.string.day_4_title, R.drawable.day_1, R.string.day_5_content),
    Tip(5, R.string.day_5_title, R.drawable.day_1, R.string.day_6_content),
    Tip(6, R.string.day_6_title, R.drawable.day_1, R.string.day_6_content),
    Tip(7, R.string.day_7_title, R.drawable.day_1, R.string.day_7_content),
    Tip(8, R.string.day_8_title, R.drawable.day_1, R.string.day_8_content),
    Tip(9, R.string.day_9_title, R.drawable.day_1, R.string.day_9_content),
    Tip(10, R.string.day_10_title, R.drawable.day_1, R.string.day_10_content),
    Tip(11, R.string.day_11_title, R.drawable.day_1, R.string.day_11_content),
    Tip(12, R.string.day_12_title, R.drawable.day_1, R.string.day_12_content),
    Tip(13, R.string.day_13_title, R.drawable.day_1, R.string.day_13_content),
    Tip(14, R.string.day_14_title, R.drawable.day_1, R.string.day_14_content),
    Tip(15, R.string.day_15_title, R.drawable.day_1, R.string.day_15_content),
    Tip(16, R.string.day_16_title, R.drawable.day_1, R.string.day_16_content),
    Tip(17, R.string.day_17_title, R.drawable.day_1, R.string.day_17_content),
    Tip(18, R.string.day_18_title, R.drawable.day_1, R.string.day_18_content),
    Tip(19, R.string.day_19_title, R.drawable.day_1, R.string.day_19_content),
    Tip(20, R.string.day_20_title, R.drawable.day_1, R.string.day_20_content),
    Tip(21, R.string.day_21_title, R.drawable.day_1, R.string.day_21_content),
    Tip(22, R.string.day_22_title, R.drawable.day_1, R.string.day_22_content),
    Tip(23, R.string.day_23_title, R.drawable.day_1, R.string.day_23_content),
    Tip(24, R.string.day_24_title, R.drawable.day_1, R.string.day_24_content),
    Tip(25, R.string.day_25_title, R.drawable.day_1, R.string.day_25_content),
    Tip(26, R.string.day_26_title, R.drawable.day_1, R.string.day_26_content),
    Tip(27, R.string.day_27_title, R.drawable.day_1, R.string.day_27_content),
    Tip(28, R.string.day_28_title, R.drawable.day_1, R.string.day_28_content),
    Tip(29, R.string.day_29_title, R.drawable.day_1, R.string.day_29_content),
    Tip(30, R.string.day_30_title, R.drawable.day_1, R.string.day_30_content),
)