package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import com.google.common.collect.AbstractC2396u;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Nb extends AbstractC1967yb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f17591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bc f17592d;

    public Nb(String str, String str2, InterfaceC1833qc interfaceC1833qc) {
        super("com.google.android.gms.measurement", str2, interfaceC1833qc);
        this.f17591c = -1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.gms.internal.measurement.wc] */
    @Override // com.google.android.gms.internal.measurement.AbstractC1967yb
    public final Object b(final C1898ua c1898ua) {
        C1816pc c1816pcA;
        Object objA;
        p080f0.h hVar;
        int i10 = this.f17591c;
        if (i10 == -1 || i10 < this.f17592d.f17308a.get()) {
            synchronized (this) {
                try {
                    int i11 = this.f17591c;
                    Object objD = null;
                    if (i11 == -1) {
                        C1898ua.b();
                        c1898ua.getClass();
                        c1816pcA = ((C1849rc) this.f18497b).a(c1898ua);
                        this.f17592d = c1816pcA.f18240g;
                    } else {
                        c1816pcA = null;
                    }
                    int i12 = this.f17592d.f17308a.get();
                    if (i11 < i12) {
                        C1898ua.b();
                        c1898ua.getClass();
                        com.google.common.base.m mVarA = C1797oa.a(c1898ua.f18416b);
                        if (mVarA.b()) {
                            C1780na c1780na = (C1780na) mVarA.a();
                            Uri uriB = C1814pa.b();
                            String str = this.f18496a;
                            if (uriB != null) {
                                hVar = (p080f0.h) c1780na.f18184a.get(uriB.toString());
                            } else {
                                c1780na.getClass();
                                hVar = null;
                            }
                            String str2 = hVar == null ? null : (String) hVar.get(str);
                            if (str2 == null) {
                                objA = null;
                            } else {
                                try {
                                    objA = c(str2);
                                } catch (IOException | IllegalArgumentException e10) {
                                    Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f18496a), e10);
                                    objA = null;
                                }
                            }
                        } else {
                            objA = null;
                        }
                        if (c1816pcA == null) {
                            c1816pcA = ((C1849rc) this.f18497b).a(c1898ua);
                        }
                        final String str3 = c1816pcA.f18236c;
                        if (!c1898ua.f18416b.getPackageName().equals("com.android.vending") && !c1898ua.f18416b.getPackageName().equals("com.google.android.wearable.app.cn") && !str3.startsWith("com.google.android.gms.measurement#")) {
                            ListenableFuture listenableFutureW = c1898ua.a().W(new Runnable() { // from class: com.google.android.gms.internal.measurement.wc
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Context context = c1898ua.f18416b;
                                    com.google.common.collect.W w10 = C1968yc.f18499c;
                                    if (w10 == null) {
                                        synchronized (C1968yc.f18498b) {
                                            w10 = C1968yc.f18499c;
                                            if (w10 == null) {
                                                AbstractC2396u.a aVar = new AbstractC2396u.a();
                                                try {
                                                    String[] list = context.getAssets().list("phenotype");
                                                    if (list != null) {
                                                        for (String str4 : list) {
                                                            if (str4.endsWith("_package_metadata.binarypb")) {
                                                                try {
                                                                    AssetManager assets = context.getAssets();
                                                                    StringBuilder sb2 = new StringBuilder(str4.length() + 10);
                                                                    sb2.append("phenotype/");
                                                                    sb2.append(str4);
                                                                    InputStream inputStreamOpen = assets.open(sb2.toString());
                                                                    try {
                                                                        A1 a10 = A1.f17265b;
                                                                        int i13 = C1585c1.f17929a;
                                                                        C1968yc c1968yc = new C1968yc(context, Ac.B(inputStreamOpen, A1.f17266c));
                                                                        aVar.b(c1968yc.f18500a, c1968yc);
                                                                        if (inputStreamOpen != null) {
                                                                            inputStreamOpen.close();
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        if (inputStreamOpen != null) {
                                                                            try {
                                                                                inputStreamOpen.close();
                                                                            } catch (Throwable th2) {
                                                                                th.addSuppressed(th2);
                                                                            }
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (C1603d2 e11) {
                                                                    StringBuilder sb3 = new StringBuilder(str4.length() + 45);
                                                                    sb3.append("Unable to read Phenotype PackageMetadata for ");
                                                                    sb3.append(str4);
                                                                    Log.e("PackageInfo", sb3.toString(), e11);
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (IOException e12) {
                                                    Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e12);
                                                }
                                                com.google.common.collect.W wA = aVar.a(true);
                                                C1968yc.f18499c = wA;
                                                w10 = wA;
                                            }
                                        }
                                    }
                                    String str5 = str3;
                                    if (w10.containsKey(str5)) {
                                        return;
                                    }
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str5).length() + 173);
                                    sb4.append("Config package ");
                                    sb4.append(str5);
                                    sb4.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                                    Log.e("FilePhenotypeFlags", sb4.toString());
                                }
                            });
                            listenableFutureW.c(new Fc(listenableFutureW), com.google.common.util.concurrent.C.a());
                        }
                        Object obj = c1816pcA.a().f17915d.get(this.f18496a);
                        if (obj != null) {
                            try {
                                objD = d(obj);
                            } catch (IOException | ClassCastException e11) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f18496a), e11);
                            }
                        }
                        if (true != mVarA.b()) {
                            objA = objD;
                        }
                        if (objA == null) {
                            objA = a();
                        }
                        if (objA != null) {
                            f(objA);
                            this.f17591c = i12;
                        }
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e();
    }

    public abstract Object e();

    public abstract void f(Object obj);
}
