package com.google.firebase.crashlytics.internal;

import A.f;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import m2.j;
import s2.g;
import t2.C1745e;
import t2.C1748h;
import u2.InterfaceC1789b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements Deferred.DeferredHandler, InterfaceC1789b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ long f8091S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8092T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f8093U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f8094V;

    public /* synthetic */ a(String str, String str2, long j, StaticSessionData staticSessionData) {
        this.f8092T = str;
        this.f8093U = str2;
        this.f8091S = j;
        this.f8094V = staticSessionData;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        g gVar = (g) this.f8092T;
        C1748h c1748h = (C1748h) gVar.f11735c;
        c1748h.getClass();
        Iterable iterable = (Iterable) this.f8093U;
        if (iterable.iterator().hasNext()) {
            c1748h.d(new f(19, c1748h, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C1748h.m(iterable)));
        }
        c1748h.d(new C1745e(gVar.f11739g.a() + this.f8091S, (j) this.f8094V));
        return null;
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        CrashlyticsNativeComponentDeferredProxy.lambda$prepareNativeSession$1((String) this.f8092T, (String) this.f8093U, this.f8091S, (StaticSessionData) this.f8094V, provider);
    }

    public /* synthetic */ a(g gVar, Iterable iterable, j jVar, long j) {
        this.f8092T = gVar;
        this.f8093U = iterable;
        this.f8094V = jVar;
        this.f8091S = j;
    }
}
