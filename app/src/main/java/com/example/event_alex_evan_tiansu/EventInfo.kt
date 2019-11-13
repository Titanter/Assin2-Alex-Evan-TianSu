package com.example.event_alex_evan_tiansu

class EventInfo {
    companion object Factory {
        fun create(): EventInfo = EventInfo()
    }

    var key : String = ""
    var date : String = ""
    var imageUrl : String = ""
    var longDesc : String = ""
    var title : String = ""
    var shortenDesc : String = ""
}