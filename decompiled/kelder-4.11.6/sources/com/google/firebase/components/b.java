package com.google.firebase.components;

import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.local.IidStore;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Provider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8045a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8046b;

    public /* synthetic */ b(int i5, Object obj) {
        this.f8045a = i5;
        this.f8046b = obj;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ComponentRegistrar instantiate;
        IidStore lambda$new$0;
        switch (this.f8045a) {
            case 0:
                instantiate = ComponentDiscovery.instantiate((String) this.f8046b);
                return instantiate;
            default:
                lambda$new$0 = FirebaseInstallations.lambda$new$0((FirebaseApp) this.f8046b);
                return lambda$new$0;
        }
    }
}
