package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import n3.C1645B;

/* renamed from: com.google.android.gms.internal.measurement.v6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0980v6 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7612S = 1;

    /* renamed from: T, reason: collision with root package name */
    public Object f7613T;

    /* renamed from: U, reason: collision with root package name */
    public Object f7614U;

    public /* synthetic */ RunnableC0980v6() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7612S) {
            case 0:
                Context context = ((C0952s5) this.f7613T).f7551b;
                C1645B c1645b = C0989w6.f7648V;
                if (c1645b == null) {
                    synchronized (C0989w6.f7647U) {
                        c1645b = C0989w6.f7648V;
                        if (c1645b == null) {
                            B4.a aVar = new B4.a(4, 6);
                            try {
                                String[] list = context.getAssets().list("phenotype");
                                if (list != null) {
                                    for (String str : list) {
                                        if (str.endsWith("_package_metadata.binarypb")) {
                                            try {
                                                AssetManager assets = context.getAssets();
                                                StringBuilder sb = new StringBuilder(str.length() + 10);
                                                sb.append("phenotype/");
                                                sb.append(str);
                                                InputStream open = assets.open(sb.toString());
                                                try {
                                                    C0783b0 c0783b0 = C0783b0.f7248a;
                                                    int i5 = O.f7054a;
                                                    C0989w6 c0989w6 = new C0989w6(context, C0998x6.v(open, C0783b0.f7249b));
                                                    aVar.i(c0989w6.f7650T, c0989w6);
                                                    if (open != null) {
                                                        open.close();
                                                    }
                                                } catch (Throwable th) {
                                                    if (open != null) {
                                                        try {
                                                            open.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                    }
                                                    throw th;
                                                    break;
                                                }
                                            } catch (C0974v0 e6) {
                                                StringBuilder sb2 = new StringBuilder(str.length() + 45);
                                                sb2.append("Unable to read Phenotype PackageMetadata for ");
                                                sb2.append(str);
                                                Log.e("PackageInfo", sb2.toString(), e6);
                                            }
                                        }
                                    }
                                }
                            } catch (IOException e7) {
                                Log.e("PackageInfo", "Unable to read Phenotype PackageMetadata from assets.", e7);
                            }
                            C1645B e8 = aVar.e(true);
                            C0989w6.f7648V = e8;
                            c1645b = e8;
                        }
                    }
                }
                String str2 = (String) this.f7614U;
                if (c1645b.containsKey(str2)) {
                    return;
                }
                StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 173);
                sb3.append("Config package ");
                sb3.append(str2);
                sb3.append(" cannot use FILE backing without declarative registration. See go/phenotype-android-integration#phenotype for more information. This will lead to stale flags.");
                Log.e("FilePhenotypeFlags", sb3.toString());
                return;
            default:
                this.f7613T = null;
                this.f7614U = null;
                return;
        }
    }

    public /* synthetic */ RunnableC0980v6(C0952s5 c0952s5, String str) {
        this.f7613T = c0952s5;
        this.f7614U = str;
    }
}
