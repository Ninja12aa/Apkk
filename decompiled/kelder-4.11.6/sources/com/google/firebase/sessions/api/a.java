package com.google.firebase.sessions.api;

import F4.p;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ FirebaseSessionsDependencies.Dependency f8231S;

    public /* synthetic */ a(FirebaseSessionsDependencies.Dependency dependency) {
        this.f8231S = dependency;
    }

    @Override // R4.a
    public final Object invoke() {
        p registeredSubscribers$lambda$2$lambda$1;
        registeredSubscribers$lambda$2$lambda$1 = FirebaseSessionsDependencies.getRegisteredSubscribers$lambda$2$lambda$1(this.f8231S);
        return registeredSubscribers$lambda$2$lambda$1;
    }
}
