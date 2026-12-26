package com.example.ripple.di

import com.example.ripple.data.GroupStore
import com.example.ripple.data.IncomingStore
import com.example.ripple.data.OutgoingStore
import com.example.ripple.domain.ChatActions
import com.example.ripple.domain.GroupActions
import com.example.ripple.domain.MessageNotifier
import com.example.ripple.domain.MessagingEngine
import com.example.ripple.domain.Outbox
import com.example.ripple.domain.Receiver
import com.example.ripple.domain.SessionManager
import com.example.ripple.service.DeliverySink
import org.koin.dsl.module

val domainModule = module {
    single { OutgoingStore(get(), get(), get()) }
    single { IncomingStore(get(), get()) }
    single { GroupStore(get(), get(), get()) }
    single { SessionManager(get(), get(), get(), get(), get()) }
    single { Outbox(get(), get(), get(), get(), get()) }
    single<MessageNotifier> { MessageNotifier { } }
    single<DeliverySink> { Receiver(get(), get(), get(), get(), get(), get(), get(), get()) }
    single { MessagingEngine(get(), get(), get(), get(), get(), get(), get(), get(), get()) }
    single { ChatActions(get(), get(), get(), get()) }
    single { GroupActions(get(), get()) }
}
