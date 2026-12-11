package com.google.firebase.perf.injection.modules;

import Y2.AbstractC0429h0;
import com.google.firebase.perf.session.SessionManager;
import p4.InterfaceC1684b;

/* loaded from: classes.dex */
public final class FirebasePerformanceModule_ProvidesSessionManagerFactory implements InterfaceC1684b {
    private final FirebasePerformanceModule module;

    private FirebasePerformanceModule_ProvidesSessionManagerFactory(FirebasePerformanceModule firebasePerformanceModule) {
        this.module = firebasePerformanceModule;
    }

    public static FirebasePerformanceModule_ProvidesSessionManagerFactory create(FirebasePerformanceModule firebasePerformanceModule) {
        return new FirebasePerformanceModule_ProvidesSessionManagerFactory(firebasePerformanceModule);
    }

    public static SessionManager providesSessionManager(FirebasePerformanceModule firebasePerformanceModule) {
        SessionManager providesSessionManager = firebasePerformanceModule.providesSessionManager();
        AbstractC0429h0.a(providesSessionManager);
        return providesSessionManager;
    }

    @Override // E4.a
    public SessionManager get() {
        return providesSessionManager(this.module);
    }
}
