package com.google.firebase.heartbeatinfo;

import A0.m;
import L7.d;
import L7.e;
import L7.g;
import L7.j;
import L7.k;
import N7.b;
import W5.K;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p183l7.f;
import p261q7.n;
import p261q7.s;
import p261q7.t;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements g, HeartBeatInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<k> f22147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f22148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<W7.g> f22149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<e> f22150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f22151e;

    public a(b<k> bVar, Set<e> set, Executor executor, b<W7.g> bVar2, Context context) {
        this.f22147a = bVar;
        this.f22150d = set;
        this.f22151e = executor;
        this.f22149c = bVar2;
        this.f22148b = context;
    }

    private a(final Context context, final String str, Set<e> set, b<W7.g> bVar, Executor executor) {
        this(new n(new b() { // from class: L7.b
            @Override // N7.b
            public final Object get() {
                return new k(context, str);
            }
        }), set, executor, bVar, context);
    }

    public static a c(s sVar, t tVar) {
        return new a((Context) tVar.get(Context.class), ((f) tVar.get(f.class)).g(), (Set<e>) tVar.e(s.a(e.class)), (b<W7.g>) tVar.b(W7.g.class), (Executor) tVar.f(sVar));
    }

    @Override // L7.g
    public final K a() {
        if (!m.a(this.f22148b)) {
            return W5.m.e("");
        }
        return W5.m.c(this.f22151e, new d(this, 0));
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    @NonNull
    public final synchronized HeartBeatInfo.HeartBeat b() {
        boolean zE;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.f22147a.get();
        synchronized (kVar) {
            zE = kVar.e(k.f4566b, jCurrentTimeMillis);
        }
        if (!zE) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        synchronized (kVar) {
            kVar.f4569a.a(new j(kVar, k.b(System.currentTimeMillis())));
        }
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    public final void d() {
        if (this.f22150d.size() <= 0) {
            W5.m.e(null);
        } else if (!m.a(this.f22148b)) {
            W5.m.e(null);
        } else {
            W5.m.c(this.f22151e, new Callable() { // from class: L7.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.firebase.heartbeatinfo.a aVar = this.f4556a;
                    synchronized (aVar) {
                        k kVar = aVar.f22147a.get();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strA = aVar.f22149c.get().a();
                        synchronized (kVar) {
                            kVar.f4569a.a(new h(kVar, k.b(jCurrentTimeMillis), strA, T0.h.d(strA)));
                        }
                    }
                    return null;
                }
            });
        }
    }
}
