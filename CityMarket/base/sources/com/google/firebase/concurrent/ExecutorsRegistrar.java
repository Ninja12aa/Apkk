package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p261q7.n;
import p261q7.s;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n<ScheduledExecutorService> f21415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n<ScheduledExecutorService> f21416b = new n<>((N7.b) new l(0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n<ScheduledExecutorService> f21417c = new n<>((N7.b) new m());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n<ScheduledExecutorService> f21418d;

    static {
        final int i10 = 0;
        f21415a = new n<>(new N7.b() { // from class: com.google.firebase.concurrent.k
            @Override // N7.b
            public final Object get() {
                switch (i10) {
                    case 0:
                        n<ScheduledExecutorService> nVar = ExecutorsRegistrar.f21415a;
                        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                        builderDetectNetwork.detectResourceMismatches();
                        builderDetectNetwork.detectUnbufferedIo();
                        return new i(Executors.newFixedThreadPool(4, new a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), ExecutorsRegistrar.f21418d.get());
                    default:
                        n<ScheduledExecutorService> nVar2 = ExecutorsRegistrar.f21415a;
                        return Executors.newSingleThreadScheduledExecutor(new a("Firebase Scheduler", 0, null));
                }
            }
        });
        final int i11 = 1;
        f21418d = new n<>(new N7.b() { // from class: com.google.firebase.concurrent.k
            @Override // N7.b
            public final Object get() {
                switch (i11) {
                    case 0:
                        n<ScheduledExecutorService> nVar = ExecutorsRegistrar.f21415a;
                        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                        builderDetectNetwork.detectResourceMismatches();
                        builderDetectNetwork.detectUnbufferedIo();
                        return new i(Executors.newFixedThreadPool(4, new a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), ExecutorsRegistrar.f21418d.get());
                    default:
                        n<ScheduledExecutorService> nVar2 = ExecutorsRegistrar.f21415a;
                        return Executors.newSingleThreadScheduledExecutor(new a("Firebase Scheduler", 0, null));
                }
            }
        });
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<p261q7.a<?>> getComponents() {
        q7.a.b bVar = new q7.a.b(new s(p245p7.a.class, ScheduledExecutorService.class), new s[]{new s(p245p7.a.class, ExecutorService.class), new s(p245p7.a.class, Executor.class)});
        bVar.f35217f = new android.support.v4.media.session.c(9);
        p261q7.a aVarB = bVar.b();
        q7.a.b bVar2 = new q7.a.b(new s(p245p7.b.class, ScheduledExecutorService.class), new s[]{new s(p245p7.b.class, ExecutorService.class), new s(p245p7.b.class, Executor.class)});
        bVar2.f35217f = new androidx.camera.camera2.pipe.internal.j(13);
        p261q7.a aVarB2 = bVar2.b();
        q7.a.b bVar3 = new q7.a.b(new s(p245p7.c.class, ScheduledExecutorService.class), new s[]{new s(p245p7.c.class, ExecutorService.class), new s(p245p7.c.class, Executor.class)});
        bVar3.f35217f = new C1443e(10);
        p261q7.a aVarB3 = bVar3.b();
        q7.a.b bVarB = p261q7.a.b(new s(p245p7.d.class, Executor.class));
        bVarB.f35217f = new android.support.v4.media.session.c(10);
        return Arrays.asList(aVarB, aVarB2, aVarB3, bVarB.b());
    }
}
