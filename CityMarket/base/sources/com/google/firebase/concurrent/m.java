package com.google.firebase.concurrent;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p261q7.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements N7.b {
    @Override // N7.b
    public final Object get() {
        n<ScheduledExecutorService> nVar = ExecutorsRegistrar.f21415a;
        return new i(Executors.newCachedThreadPool(new a("Firebase Blocking", 11, null)), ExecutorsRegistrar.f21418d.get());
    }
}
