package com.example.ripple.di

import com.example.ripple.AppConfig
import com.example.ripple.fake.DemoPeers
import com.example.ripple.fake.FakeBackendService
import com.example.ripple.fake.FakeIdentityService
import com.example.ripple.fake.FakeMeshService
import com.example.ripple.fake.FakeSignInService
import com.example.ripple.service.BackendService
import com.example.ripple.service.IdentityService
import com.example.ripple.service.MeshService
import com.example.ripple.service.SignInService
import org.koin.dsl.module

/** Debug wiring. Everything here is simulated. */
val serviceModule = module {
    single { AppConfig(aiPeerId = DemoPeers.AI_PC) }
    single {
        FakeMeshService(get()).also { mesh ->
            mesh.autoDeliver = true
            DemoPeers(mesh, get(), get()).start()
        }
    }
    single<MeshService> { get<FakeMeshService>() }
    single { FakeIdentityService() }
    single<IdentityService> { get<FakeIdentityService>() }
    single<BackendService> { FakeBackendService() }
    single<SignInService> { FakeSignInService() }
}
