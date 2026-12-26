package com.example.ripple.ui.model

enum class Status(val mark: String, val label: String) {
    Waiting("◷", "Waiting"), Sent("✓", "Sent"), Delivered("✓✓", "Delivered"), Read("✓✓", "Read"),
    Unconfirmed("✓·", "Sent not confirmed"), NotSent("⊘", "Not sent"), Failed("!", "Failed")
}
data class ChatItem(val id: String, val name: String, val preview: String,
                    val time: String, val distance: String, val status: Status)

sealed interface ChatsState {
    data object Loading : ChatsState
    data class Error(val message: String) : ChatsState
    data class Content(val chats: List<ChatItem>) : ChatsState
}

val sampleChats = listOf(
    ChatItem("1", "Pajji", "Meet at the east entrance?", "09:41", "12m away", Status.Delivered),
    ChatItem("2", "Son", "I’m by the coffee cart.", "09:32", "34m away", Status.Delivered),
    ChatItem("3", "DR DOOM", "Signal loud and clear.", "09:26", "48m away", Status.Sent),
    ChatItem("4", "Mina Park", "I saved you a seat.", "09:15", "63m away", Status.Waiting),
    ChatItem("5", "Theo Brooks", "See you in a bit.", "08:57", "82m away", Status.Sent),
    ChatItem("6", "Leila Chen", "Sent the meetup pin.", "08:44", "96m away", Status.Delivered),
    ChatItem("7", "Nia Patel", "That works for me.", "08:31", "110m away", Status.Delivered),
)
