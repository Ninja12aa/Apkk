package com.google.firebase.perf.injection.modules;

import Y2.AbstractC0429h0;
import com.google.firebase.FirebaseApp;
import p4.InterfaceC1684b;

/* loaded from: classes.dex */
public final class FirebasePerformanceModule_ProvidesFirebaseAppFactory implements InterfaceC1684b {
    private final FirebasePerformanceModule module;

    private FirebasePerformanceModule_ProvidesFirebaseAppFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.module = firebasePerformanceModule;
    }

    public static FirebasePerformanceModule_ProvidesFirebaseAppFactory create(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesFirebaseAppFactory(firebasePerformanceModule);
    }

    public static FirebaseApp providesFirebaseApp(FirebasePerformanceModule firebasePerformanceModule) {
        FirebaseApp providesFirebaseApp = firebasePerformanceModule.providesFirebaseApp();
        AbstractC0429h0.a(providesFirebaseApp);
        return providesFirebaseApp;
    }

    @Override // E4.a
    public FirebaseApp get() {
        return providesFirebaseApp(this.module);
    }
}
