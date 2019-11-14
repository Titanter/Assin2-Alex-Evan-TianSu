package com.example.event_alex_evan_tiansu

class CategoryInfo {
    companion object Factory {
        fun create(): CategoryInfo = CategoryInfo()
    }

    var category: String = ""
    var image: String = ""
    var key : String = ""
}