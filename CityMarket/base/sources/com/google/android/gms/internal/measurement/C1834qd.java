package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Log;
import com.google.common.base.Suppliers;
import com.google.common.collect.AbstractC2395t;
import com.google.common.io.Files;
import com.google.common.util.concurrent.AbstractRunnableC2402a;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.qd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1834qd {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f18276i = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f18277j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f18278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.base.A f18279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.base.A f18280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.base.A f18281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.A f18282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.common.base.A f18283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile C1848rb f18284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.common.base.A f18285h;

    public C1834qd(final Context context, final com.google.common.base.A a10, com.google.common.base.A a11) {
        this.f18278a = context;
        this.f18280c = a10;
        this.f18279b = a11;
        final String str = "storage-info.pb";
        this.f18283f = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.pd
            @Override // com.google.common.base.A
            public final Object get() {
                Boolean bool = C1814pa.f18230a;
                Context context2 = context;
                File filesDir = context2.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context2.getFilesDir();
                    if (filesDir == null) {
                        throw new IllegalStateException("getFilesDir returned null twice.");
                    }
                }
                String strValueOf = String.valueOf(filesDir);
                String str2 = File.separator;
                int length = strValueOf.length();
                int length2 = String.valueOf(str2).length();
                int length3 = length + length2 + 22 + String.valueOf(str2).length() + 6 + String.valueOf(str2).length();
                String str3 = str;
                StringBuilder sb2 = new StringBuilder(str3.length() + length3);
                Dc.a.q(sb2, strValueOf, str2, "phenotype_storage_info", str2);
                return Dc.a.m(sb2, "shared", str2, str3);
            }
        });
        context = context.isDeviceProtectedStorage() ? context : context.createDeviceProtectedStorageContext();
        final String str2 = "device-encrypted-storage-info.pb";
        this.f18285h = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.pd
            @Override // com.google.common.base.A
            public final Object get() {
                Boolean bool = C1814pa.f18230a;
                Context context2 = context;
                File filesDir = context2.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context2.getFilesDir();
                    if (filesDir == null) {
                        throw new IllegalStateException("getFilesDir returned null twice.");
                    }
                }
                String strValueOf = String.valueOf(filesDir);
                String str3 = File.separator;
                int length = strValueOf.length();
                int length2 = String.valueOf(str3).length();
                int length3 = length + length2 + 22 + String.valueOf(str3).length() + 6 + String.valueOf(str3).length();
                String str4 = str2;
                StringBuilder sb2 = new StringBuilder(str4.length() + length3);
                Dc.a.q(sb2, strValueOf, str3, "phenotype_storage_info", str3);
                return Dc.a.m(sb2, "shared", str3, str4);
            }
        });
        this.f18281d = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.id
            @Override // com.google.common.base.A
            public final Object get() {
                final C1834qd c1834qd = this.f18080a;
                com.google.common.util.concurrent.A a12 = (com.google.common.util.concurrent.A) c1834qd.f18280c.get();
                a12.getClass();
                Ua ua2 = (Ua) c1834qd.f18279b.get();
                ua2.getClass();
                AbstractRunnableC2402a.C0241a c0241aZzd = ua2.zzd();
                int i10 = com.google.common.util.concurrent.o.f21077h;
                C1732kd c1732kd = new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.kd
                    @Override // com.google.common.base.g
                    public final Object apply(Object obj) {
                        Va va2 = (Va) obj;
                        if (va2.f17767a != 29514) {
                            throw va2;
                        }
                        C1933wb c1933wbB = C1950xb.B();
                        C1832qb c1832qbN = C1848rb.N();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c1832qbN.m();
                        ((C1848rb) c1832qbN.f17495b).P(jCurrentTimeMillis);
                        c1933wbB.m();
                        ((C1950xb) c1933wbB.f17495b).C((C1848rb) c1832qbN.p());
                        return (C1950xb) c1933wbB.p();
                    }
                };
                int i11 = AbstractRunnableC2402a.f21018l;
                AbstractRunnableC2402a.b bVar = new AbstractRunnableC2402a.b(c0241aZzd, Va.class, c1732kd);
                c0241aZzd.c(bVar, com.google.common.util.concurrent.C.b(a12, bVar));
                final com.google.common.util.concurrent.g.b bVarE = com.google.common.util.concurrent.t.e(bVar, new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.ld
                    @Override // com.google.common.base.g
                    public final /* synthetic */ Object apply(Object obj) {
                        C1834qd c1834qd2 = c1834qd;
                        C1950xb c1950xb = (C1950xb) obj;
                        c1834qd2.getClass();
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                        try {
                            try {
                                synchronized (C1834qd.f18276i) {
                                    C1834qd.c((String) c1834qd2.f18283f.get(), c1950xb.y(), "ce-tmp");
                                    c1834qd2.f18284g = c1950xb.y();
                                }
                                synchronized (C1834qd.f18277j) {
                                    C1834qd.c((String) c1834qd2.f18285h.get(), c1950xb.z(), "de-tmp");
                                    c1950xb.z();
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                return null;
                            } catch (IOException e10) {
                                throw new RuntimeException(e10);
                            }
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            throw th;
                        }
                    }
                }, a12);
                bVarE.c(new Runnable() { // from class: com.google.android.gms.internal.measurement.md
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        try {
                            com.google.common.util.concurrent.t.b(bVarE);
                        } catch (Exception e10) {
                            if (Log.isLoggable("StorageInfoHandler", 3)) {
                                Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e10);
                            }
                        }
                    }
                }, a12);
                return bVarE;
            }
        });
        this.f18282e = Suppliers.a(new com.google.common.base.A() { // from class: com.google.android.gms.internal.measurement.jd
            @Override // com.google.common.base.A
            public final Object get() {
                com.google.common.util.concurrent.A a12 = (com.google.common.util.concurrent.A) a10.get();
                a12.getClass();
                return a12.schedule((Callable) new Callable() { // from class: com.google.android.gms.internal.measurement.od
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return null;
                    }
                }, 10000L, TimeUnit.MILLISECONDS);
            }
        });
    }

    public static void c(String str, O1 o10, String str2) throws IOException {
        File file = new File(str);
        Files.a(file);
        File fileCreateTempFile = File.createTempFile(str2, ".pb", file.getParentFile());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                o10.c(fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (fileCreateTempFile.renameTo(file)) {
                    return;
                }
                String strValueOf = String.valueOf(fileCreateTempFile);
                String string = file.toString();
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25 + string.length());
                sb2.append(strValueOf);
                sb2.append(" could not be renamed to ");
                sb2.append(string);
                throw new IOException(sb2.toString());
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            fileCreateTempFile.delete();
            throw e10;
        }
    }

    public final void a() {
        if (C1696ia.b(this.f18278a)) {
            if (TimeUnit.HOURS.toMillis(24L) + d().C() < System.currentTimeMillis()) {
                com.google.common.util.concurrent.A a10 = (com.google.common.util.concurrent.A) this.f18280c.get();
                a10.getClass();
                ListenableFuture listenableFutureD = com.google.common.util.concurrent.t.d((ListenableFuture) this.f18282e.get());
                int i10 = com.google.common.util.concurrent.o.f21077h;
                com.google.common.util.concurrent.t.f(listenableFutureD instanceof com.google.common.util.concurrent.o ? (com.google.common.util.concurrent.o) listenableFutureD : new com.google.common.util.concurrent.p(listenableFutureD), new com.google.common.util.concurrent.j() { // from class: com.google.android.gms.internal.measurement.nd
                    @Override // com.google.common.util.concurrent.j
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return com.google.common.util.concurrent.t.d((ListenableFuture) this.f18186a.f18281d.get());
                    }
                }, a10);
                return;
            }
        }
        com.google.common.util.concurrent.x xVar = com.google.common.util.concurrent.x.f21085b;
    }

    public final Vc b() {
        C1848rb c1848rbD = d();
        return new Vc(c1848rbD.A(), AbstractC2395t.q(c1848rbD.F()), c1848rbD.z(), c1848rbD.B(), (c1848rbD.G() && c1848rbD.H().z() == ((long) Build.VERSION.SDK_INT)) ? c1848rbD.H().y() : "", AbstractC2395t.q(c1848rbD.D()), AbstractC2395t.q(c1848rbD.E()), c1848rbD.y(), c1848rbD.J(), c1848rbD.I(), c1848rbD.K());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.os.StrictMode$ThreadPolicy] */
    public final C1848rb d() {
        C1848rb c1848rbO;
        C1848rb c1848rbO2 = this.f18284g;
        if (c1848rbO2 == null) {
            synchronized (f18276i) {
                c1848rbO2 = this.f18284g;
                if (c1848rbO2 == null) {
                    StrictMode.ThreadPolicy threadPolicyB = C1696ia.b(this.f18278a);
                    if (threadPolicyB != 0) {
                        try {
                            threadPolicyB = StrictMode.allowThreadDiskWrites();
                            try {
                                FileInputStream fileInputStream = new FileInputStream((String) this.f18283f.get());
                                try {
                                    A1 a10 = A1.f17265b;
                                    int i10 = C1585c1.f17929a;
                                    c1848rbO = C1848rb.M(fileInputStream, A1.f17266c);
                                    fileInputStream.close();
                                    StrictMode.setThreadPolicy(threadPolicyB);
                                    this.f18284g = c1848rbO;
                                    c1848rbO2 = c1848rbO;
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException | IllegalStateException unused) {
                                c1848rbO = C1848rb.O();
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyB);
                            throw th3;
                        }
                    } else {
                        c1848rbO2 = C1848rb.O();
                    }
                }
            }
        }
        return c1848rbO2;
    }
}
