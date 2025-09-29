package com.example.meditation.recadapters

import com.example.meditation.R

data class feel(val image: Int, val name_feel:String)
class MyFeel{val list = arrayListOf(feel(R.drawable.inyan, "Спокойным"),
    feel(R.drawable.raslablenniy2, "Расслабленным",),
    feel(R.drawable.sosr, "Сосредоточеным"),
    feel(R.drawable.vzvoln, "Взволнованным"),
    feel(R.drawable.raslablenniy2, "test!"))
}

data class state(val title: String, val text_state:String, val image_state: Int)
class MyState
{ val state_list = arrayListOf(state("Заголовок статьи 1", "Краткое описание", R.drawable.state_image_1),
    "Заголовок статьи 2", "Краткое описание", R.drawable.state_image_2)

}