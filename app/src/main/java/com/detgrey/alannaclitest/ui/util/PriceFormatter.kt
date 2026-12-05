package com.detgrey.alannaclitest.ui.util

import java.text.NumberFormat
import java.util.Locale

private val danishKroner: NumberFormat = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("da-DK"))

/** Formats an amount in øre as Danish kroner, e.g. 17800 -> "178,00 kr.". */
fun formatKroner(amountInOre: Long): String = danishKroner.format(amountInOre / 100.0)
