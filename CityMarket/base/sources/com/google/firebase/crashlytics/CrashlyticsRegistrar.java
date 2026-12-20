package com.google.firebase.crashlytics;

import O7.e;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.api.SessionSubscriber;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.f;
import p245p7.a;
import p245p7.b;
import p245p7.c;
import p261q7.i;
import p261q7.s;

/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f21468d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s<ExecutorService> f21469a = new s<>(a.class, ExecutorService.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s<ExecutorService> f21470b = new s<>(b.class, ExecutorService.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s<ExecutorService> f21471c = new s<>(c.class, ExecutorService.class);

    static {
        SessionSubscriber.Name subscriberName = SessionSubscriber.Name.CRASHLYTICS;
        com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f22443a;
        Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        Map<SessionSubscriber.Name, com.google.firebase.sessions.api.a.C0277a> dependencies = com.google.firebase.sessions.api.a.f22444b;
        if (dependencies.containsKey(subscriberName)) {
            Log.d("FirebaseSessions", "Dependency " + subscriberName + " already added.");
            return;
        }
        Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        dependencies.put(subscriberName, new com.google.firebase.sessions.api.a.C0277a(new CountDownLatch(1), null, 2, null));
        StringBuilder sb2 = new StringBuilder("Dependency to ");
        sb2.append(subscriberName);
        p246p8.a.l(" added.", "FirebaseSessions", sb2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List<p261q7.a<?>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(FirebaseCrashlytics.class);
        bVarA.f35212a = "fire-cls";
        bVarA.a(i.e(f.class));
        bVarA.a(i.e(e.class));
        bVarA.a(i.f(this.f21469a));
        bVarA.a(i.f(this.f21470b));
        bVarA.a(i.f(this.f21471c));
        bVarA.a(i.a(p293s7.a.class));
        bVarA.a(i.a(p213n7.a.class));
        bVarA.a(i.a(X7.a.class));
        bVarA.f35217f = new p277r7.a(this);
        bVarA.d(2);
        return Arrays.asList(bVarA.b(), W7.f.a("fire-cls", "21.0.1"));
    }
}
