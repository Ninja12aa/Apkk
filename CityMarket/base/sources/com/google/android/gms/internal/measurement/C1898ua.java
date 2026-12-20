package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.Suppliers;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ua, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1898ua {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f18411j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReference f18412k = new AtomicReference();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile C1898ua f18413l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.common.base.A f18414m = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.za
        @Override // com.google.common.base.A
        public final Object get() {
            Object obj = C1898ua.f18411j;
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.google.android.gms.internal.measurement.ya
                @Override // java.util.concurrent.ThreadFactory
                public final /* synthetic */ Thread newThread(Runnable runnable) {
                    Object obj2 = C1898ua.f18411j;
                    return new Thread(runnable, "ProcessStablePhenotypeFlag");
                }
            });
            return scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof com.google.common.util.concurrent.A ? (com.google.common.util.concurrent.A) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new com.google.common.util.concurrent.C.b(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tb f18415a = new Tb();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f18416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.base.A f18417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.A f18418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.A f18419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.A f18420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1834qd f18421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.common.base.A f18422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Nc f18423i;

    public C1898ua(Context context, com.google.common.base.A a10, com.google.common.base.A a11, final com.google.common.base.A a12, com.google.common.base.A a13, com.google.common.base.A a14, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        a10.getClass();
        a11.getClass();
        a12.getClass();
        a13.getClass();
        a14.getClass();
        com.google.common.base.A a15 = Suppliers.a(a10);
        com.google.common.base.A a16 = Suppliers.a(a11);
        com.google.common.base.A a17 = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.Aa
            @Override // com.google.common.base.A
            public final /* synthetic */ Object get() {
                Object obj = C1898ua.f18411j;
                return (Uc) ((com.google.common.base.m) a12.get()).e();
            }
        });
        com.google.common.base.A a18 = Suppliers.a(a13);
        com.google.common.base.A a19 = Suppliers.a(a14);
        this.f18416b = applicationContext;
        this.f18417c = a15;
        this.f18418d = a16;
        this.f18419e = a17;
        this.f18420f = a18;
        this.f18421g = new C1834qd(applicationContext, a15, a16);
        this.f18422h = a19;
        this.f18423i = new Nc(applicationContext, a15, a17, a16);
    }

    public static void b() {
        synchronized (Ca.f17321a) {
        }
        if (f18412k.get() == null && Ca.f17322b == null) {
            Ca.f17322b = new Ba(null);
        }
    }

    public final com.google.common.util.concurrent.A a() {
        return (com.google.common.util.concurrent.A) this.f18417c.get();
    }
}
