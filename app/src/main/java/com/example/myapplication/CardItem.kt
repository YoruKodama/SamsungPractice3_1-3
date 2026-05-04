package com.example.myapplication

import androidx.annotation.DrawableRes

data class CardItem(
    @DrawableRes val imageResource: Int,
    val title: String,
    val description: String
)

val cardList = listOf(
    CardItem(R.drawable.img1, "Дом", "Уютное место для жизни"),
    CardItem(R.drawable.img2, "Ракета", "Покоряем космические просторы"),
    CardItem(R.drawable.img3, "Планета", "Далёкие миры и галактики"),
    CardItem(R.drawable.img1, "Дом на закате", "Тёплый свет в окнах"),
    CardItem(R.drawable.img2, "Запуск", "Отрыв от земли"),
    CardItem(R.drawable.img3, "Марс", "Красная планета"),
    CardItem(R.drawable.img1, "Уют", "Место где хочется вернуться"),
    CardItem(R.drawable.img2, "Орбита", "Вокруг Земли за 90 минут"),
    CardItem(R.drawable.img3, "Сатурн", "Кольца из льда и камня"),
    CardItem(R.drawable.img1, "Крыша", "Вид сверху на город"),
    CardItem(R.drawable.img2, "Миссия", "Путь к звёздам"),
    CardItem(R.drawable.img3, "Юпитер", "Гигант солнечной системы"),
)