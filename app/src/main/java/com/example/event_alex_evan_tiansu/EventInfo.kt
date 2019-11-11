package com.example.event_alex_evan_tiansu

class EventInfo {
    companion object Factory {
        fun create(): EventInfo = EventInfo()
    }

    var event: String? = null
    var image: String? = null
    var desc: String? = null

}