package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lb f17831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile String f17832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ob f17833c;

    static {
        C1866sc c1866sc = new C1866sc(new com.google.common.base.g() { // from class: com.google.android.gms.internal.measurement.X2
            @Override // com.google.common.base.g
            public final Object apply(Object obj) {
                Context context = (Context) obj;
                String str = Y2.f17832b;
                if (str == null) {
                    synchronized (Y2.class) {
                        try {
                            str = Y2.f17832b;
                            if (str == null) {
                                String strC = C1814pa.c(context, "com.google.android.gms.measurement");
                                Y2.f17832b = strC;
                                str = strC;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return str;
            }
        });
        Ob ob2 = new Ob("com.google.android.gms.measurement", new C1849rc(new Vb(c1866sc.f18358a, false, false, true, false, c1866sc.f18359b), null));
        f17833c = ob2;
        f17831a = new Lb("com.google.android.gms.measurement", "__phenotype_server_token", ob2.f17619a, "");
        f17832b = null;
    }

    private Y2() {
    }

    public static String a() {
        return (String) f17831a.get();
    }
}
