package com.rama.lunchtray.datasource

import com.rama.lunchtray.model.MenuItem.AccompanimentItem
import com.rama.lunchtray.model.MenuItem.EntreeItem
import com.rama.lunchtray.model.MenuItem.SideDishItem

object DataSource {

    val entreeMenuItems = listOf(
        EntreeItem(
            name = "Ayam Bakar",
            description = "Ayam yang dibumbui dan dipanggang dengan baluran kecap manis pedas.",
            price = 2.8,
        ),
        EntreeItem(
            name = "Nasi Uduk Komplit",
            description = "Nasi yang dimasak dengan santan dan rempah, disajikan dengan lauk pauk komplit.",
            price = 2.5,
        ),
        EntreeItem(
            name = "Ikan Goreng Sambal Matah",
            description = "Ikan gurame atau nila goreng renyah disajikan dengan sambal matah khas Bali.",
            price = 6.2,
        ),
        EntreeItem(
            name = "Gulai Kambing",
            description = "Masakan daging kambing berkuah kental dari santan dengan bumbu kuning.",
            price = 4.5,
        )
    )

    val sideDishMenuItems = listOf(
        SideDishItem(
            name = "Tempe Orek",
            description = "Tempe yang dipotong kecil-kecil dan dimasak dengan kecap dan cabai.",
            price = 2.2,
        ),
        SideDishItem(
            name = "Perkedel Kentang",
            description = "Kentang tumbuk yang dicampur bumbu, dibentuk bulat, dan digoreng.",
            price = 1.5,
        ),
        SideDishItem(
            name = "Telur Dadar Sayur",
            description = "Telur yang dikocok dengan daun bawang dan cabai, kemudian didadar.",
            price = 1.5,
        ),
        SideDishItem(
            name = "Tahu Goreng",
            description = "Potongan tahu yang digoreng hingga kuning keemasan.",
            price = 1.0,
        )
    )

    val accompanimentMenuItems = listOf(
        AccompanimentItem(
            name = "Nasi Putih",
            description = "Nasi putih hangat porsi standar.",
            price = 1.0,
        ),
        AccompanimentItem(
            name = "Es Teh Manis",
            description = "Minuman teh dingin yang menyegarkan dengan gula.",
            price = 1.0,
        ),
        AccompanimentItem(
            name = "Kerupuk Udang",
            description = "Kerupuk renyah dengan rasa udang.",
            price = 1.5,
        )
    )
}