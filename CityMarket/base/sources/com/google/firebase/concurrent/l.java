package com.google.firebase.concurrent;

import android.os.StrictMode;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p261q7.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements N7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21467a;

    public /* synthetic */ l(int i10) {
        this.f21467a = i10;
    }

    @Override // N7.b
    public final Object get() {
        switch (this.f21467a) {
            case 0:
                n<ScheduledExecutorService> nVar = ExecutorsRegistrar.f21415a;
                return new i(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new a("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), ExecutorsRegistrar.f21418d.get());
            case 1:
                E e10 = FirebaseMessaging.f22232n;
                return null;
            case 2:
                return Collections.emptySet();
            default:
                return null;
        }
    }
}
