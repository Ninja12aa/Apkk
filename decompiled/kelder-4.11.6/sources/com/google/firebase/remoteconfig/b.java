package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8215b;

    public /* synthetic */ b(int i5, Object obj) {
        this.f8214a = i5;
        this.f8215b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Void lambda$reset$6;
        switch (this.f8214a) {
            case 0:
                lambda$reset$6 = ((FirebaseRemoteConfig) this.f8215b).lambda$reset$6();
                return lambda$reset$6;
            case 1:
                return ((FirebaseRemoteConfig) this.f8215b).getInfo();
            default:
                return ((RemoteConfigComponent) this.f8215b).getDefault();
        }
    }
}
