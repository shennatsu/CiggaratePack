package com.tugas2.ciggarate_pack.model

import com.tugas2.ciggarate_pack.R

object CigaretteData {
    val packs = listOf(
        CigarettePack(
            name = "Lesser Panda",
            brand = "Huize Cigarette Factory / Hongyun Tobacco",
            origin = CountryOrigin.CHINA,
            year = 1972,
            description = "Iconic teal pack featuring the red panda (小熊猫), produced by Hongyun Tobacco Group in Yunnan. A beloved classic among Chinese cigarette collectors.",
            imageRes = R.drawable.lesser_panda
        ),
        CigarettePack(
            name = "Nanjing",
            brand = "Nanjing Tobacco Group",
            origin = CountryOrigin.CHINA,
            year = 1960,
            description = "Light blue pack adorned with a red dragon and Chinese border motifs. Named after the historic city of Nanjing, one of China's most recognizable cigarette brands.",
            imageRes = R.drawable.nanjing
        ),
        CigarettePack(
            name = "Seven Stars",
            brand = "Japan Tobacco Inc.",
            origin = CountryOrigin.JAPAN,
            year = 1969,
            description = "Iconic white pack with charcoal filter, covered in silver and gold star patterns. One of Japan's best-selling cigarette brands for over five decades.",
            imageRes = R.drawable.seven_stars
        ),
        CigarettePack(
            name = "He Hua (Lotus)",
            brand = "Hebei Tobacco Industry Co.",
            origin = CountryOrigin.CHINA,
            year = 1980,
            description = "Vibrant green and yellow pack featuring a detailed lotus flower illustration. Produced in Hebei province, the lotus symbolizes purity in Chinese culture.",
            imageRes = R.drawable.he_hua
        ),
        CigarettePack(
            name = "Liqun",
            brand = "Hangzhou Tobacco Factory",
            origin = CountryOrigin.CHINA,
            year = 1975,
            description = "Premium gold pack with a bold royal blue band and peony engravings. One of China's most prestigious cigarette brands, popular among government officials.",
            imageRes = R.drawable.liqun
        )
    )
}