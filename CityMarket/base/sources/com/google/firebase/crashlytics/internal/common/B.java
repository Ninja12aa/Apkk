package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: classes.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f21477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f21478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C f21480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C f21481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f21482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2449q f21483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final M f21484i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final A7.i f21485j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p325u7.b f21486k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p309t7.a f21487l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2444l f21488m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p293s7.a f21489n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p293s7.i f21490o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p341v7.f f21491p;

    public B(p183l7.f fVar, M m10, p293s7.a aVar, H h10, p325u7.b bVar, p309t7.a aVar2, A7.i iVar, C2444l c2444l, p293s7.i iVar2, p341v7.f fVar2) {
        this.f21477b = h10;
        fVar.a();
        this.f21476a = fVar.f33069a;
        this.f21484i = m10;
        this.f21489n = aVar;
        this.f21486k = bVar;
        this.f21487l = aVar2;
        this.f21485j = iVar;
        this.f21488m = c2444l;
        this.f21490o = iVar2;
        this.f21491p = fVar2;
        this.f21479d = System.currentTimeMillis();
        this.f21478c = new S();
    }

    public final void a(com.google.firebase.crashlytics.internal.settings.f fVar) {
        p341v7.f.a();
        p341v7.f.a();
        this.f21480e.a();
        p293s7.f fVar2 = p293s7.f.f35828b;
        fVar2.f("Initialization marker file was created.");
        try {
            try {
                this.f21486k.a(new p325u7.a() { // from class: com.google.firebase.crashlytics.internal.common.w
                    @Override // p325u7.a
                    public final void a(String str) {
                        B b10 = this.f21631a;
                        b10.getClass();
                        b10.f21491p.f36690a.b(new CallableC2456y(b10, System.currentTimeMillis() - b10.f21479d, str));
                    }
                });
                this.f21483h.l();
                if (!fVar.b().f22067b.f22073a) {
                    fVar2.b("Collection of crash reports disabled in Crashlytics settings.", null);
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f21483h.h(fVar)) {
                    fVar2.g("Previous sessions could not be finalized.", null);
                }
                this.f21483h.n(fVar.f22089i.get().f8920a);
                c();
            } catch (Exception e10) {
                p293s7.f.f35828b.c("Crashlytics encountered a problem during asynchronous initialization.", e10);
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    public final void b(com.google.firebase.crashlytics.internal.settings.f fVar) {
        Future<?> futureSubmit = this.f21491p.f36690a.f36686a.submit(new RunnableC2453v(this, fVar, 0));
        p293s7.f.f35828b.b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            p293s7.f.f35828b.c("Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            p293s7.f.f35828b.c("Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            p293s7.f.f35828b.c("Crashlytics timed out during initialization.", e12);
        }
    }

    public final void c() {
        p341v7.f.a();
        try {
            C c10 = this.f21480e;
            A7.i iVar = c10.f21493b;
            iVar.getClass();
            if (new File(iVar.f164c, c10.f21492a).delete()) {
                return;
            }
            p293s7.f.f35828b.g("Initialization marker file was not properly removed.", null);
        } catch (Exception e10) {
            p293s7.f.f35828b.c("Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }

    public final void d(Boolean bool) {
        Boolean boolA;
        H h10 = this.f21477b;
        synchronized (h10) {
            if (bool != null) {
                try {
                    h10.f21514f = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bool != null) {
                boolA = bool;
            } else {
                p183l7.f fVar = h10.f21510b;
                fVar.a();
                boolA = h10.a(fVar.f33069a);
            }
            h10.f21515g = boolA;
            SharedPreferences.Editor editorEdit = h10.f21509a.edit();
            if (bool != null) {
                editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                editorEdit.remove("firebase_crashlytics_collection_enabled");
            }
            editorEdit.apply();
            synchronized (h10.f21511c) {
                try {
                    if (h10.b()) {
                        if (!h10.f21513e) {
                            h10.f21512d.d(null);
                            h10.f21513e = true;
                        }
                    } else if (h10.f21513e) {
                        h10.f21512d = new C1246k<>();
                        h10.f21513e = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void e(String str, String str2) {
        this.f21491p.f36690a.a(new RunnableC2455x(this, str, str2, 0));
    }
}
