package com.tugas2.ciggarate_pack.model

data class CigarettePack (
    val name: String,
    val brand: String,
    val origin: CountryOrigin,
    val year: Int,
    val description: String,
    val imageRes: Int
    )