package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.f;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.common.g;
import com.google.firebase.crashlytics.internal.common.l;
import com.google.firebase.crashlytics.internal.common.p;
import com.google.firebase.crashlytics.internal.common.r;
import com.google.firebase.crashlytics.internal.common.t;
import com.google.firebase.crashlytics.internal.settings.d;
import com.google.firebase.inject.Deferred;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import n3.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final l f10363a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.firebase.crashlytics.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0099a implements Continuation {
        C0099a() {
        }

        @Override // com.google.android.gms.tasks.Continuation
        public Object a(c cVar) {
            if (!cVar.n()) {
                e.f().e("Error fetching settings.", cVar.i());
                return null;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f10364b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ l f10365e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ d f10366f;

        b(boolean z6, l lVar, d dVar) {
            this.f10364b = z6;
            this.f10365e = lVar;
            this.f10366f = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (this.f10364b) {
                this.f10365e.g(this.f10366f);
                return null;
            }
            return null;
        }
    }

    private a(l lVar) {
        this.f10363a = lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, Deferred deferred, Deferred deferred2) {
        Context j6 = firebaseApp.j();
        String packageName = j6.getPackageName();
        e.f().g("Initializing Firebase Crashlytics " + l.i() + " for " + packageName);
        p pVar = new p(firebaseApp);
        t tVar = new t(j6, packageName, firebaseInstallationsApi, pVar);
        n3.d dVar = new n3.d(deferred);
        m3.d dVar2 = new m3.d(deferred2);
        l lVar = new l(firebaseApp, tVar, dVar, pVar, dVar2.e(), dVar2.d(), r.c("Crashlytics Exception Handler"));
        String c7 = firebaseApp.m().c();
        String n6 = g.n(j6);
        e.f().b("Mapping file ID is: " + n6);
        try {
            com.google.firebase.crashlytics.internal.common.a a7 = com.google.firebase.crashlytics.internal.common.a.a(j6, tVar, c7, n6, new x3.a(j6));
            e.f().i("Installer package name is: " + a7.f10373c);
            ExecutorService c8 = r.c("com.google.firebase.crashlytics.startup");
            d l6 = d.l(j6, c7, tVar, new r3.b(), a7.f10375e, a7.f10376f, pVar);
            l6.p(c8).g(c8, new C0099a());
            f.c(c8, new b(lVar.n(a7, l6), lVar, l6));
            return new a(lVar);
        } catch (PackageManager.NameNotFoundException e6) {
            e.f().e("Error retrieving app package info.", e6);
            return null;
        }
    }
}
