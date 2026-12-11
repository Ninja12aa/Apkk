package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.measurement.d1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0804d1 implements m3.d {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ C0804d1 f7289T = new C0804d1(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ C0804d1 f7290U = new C0804d1(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ C0804d1 f7291V = new C0804d1(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ C0804d1 f7292W = new C0804d1(3);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7293S;

    public /* synthetic */ C0804d1(int i5) {
        this.f7293S = i5;
    }

    @Override // m3.d
    public final Object apply(Object obj) {
        switch (this.f7293S) {
            case 0:
                Context context = (Context) obj;
                String str = AbstractC0814e1.f7309b;
                if (str == null) {
                    synchronized (AbstractC0814e1.class) {
                        try {
                            str = AbstractC0814e1.f7309b;
                            if (str == null) {
                                String b2 = AbstractC0935q5.b(context, "com.google.android.gms.measurement");
                                AbstractC0814e1.f7309b = b2;
                                str = b2;
                            }
                        } finally {
                        }
                    }
                }
                return str;
            case 1:
                P2 p22 = C0962t6.f7572i;
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            case 2:
                D5 d52 = (D5) obj;
                M6 z2 = N6.z();
                if (d52 == null) {
                    return (N6) z2.h();
                }
                for (F5 f52 : d52.x()) {
                    O6 z6 = P6.z();
                    String t3 = f52.t();
                    z6.e();
                    ((P6) z6.f7348T).A(t3);
                    int H5 = f52.H();
                    int i5 = H5 - 1;
                    if (H5 == 0) {
                        throw null;
                    }
                    if (i5 == 0) {
                        long u3 = f52.u();
                        z6.e();
                        ((P6) z6.f7348T).B(u3);
                    } else if (i5 == 1) {
                        boolean v3 = f52.v();
                        z6.e();
                        ((P6) z6.f7348T).C(v3);
                    } else if (i5 == 2) {
                        double w3 = f52.w();
                        z6.e();
                        ((P6) z6.f7348T).D(w3);
                    } else if (i5 == 3) {
                        String x6 = f52.x();
                        z6.e();
                        ((P6) z6.f7348T).E(x6);
                    } else {
                        if (i5 != 4) {
                            throw new IllegalStateException("No known flag type");
                        }
                        U y6 = f52.y();
                        z6.e();
                        ((P6) z6.f7348T).F(y6);
                    }
                    P6 p6 = (P6) z6.h();
                    z2.e();
                    ((N6) z2.f7348T).F(p6);
                }
                String w6 = d52.w();
                z2.e();
                ((N6) z2.f7348T).D(w6);
                String t6 = d52.t();
                z2.e();
                ((N6) z2.f7348T).B(t6);
                long y7 = d52.y();
                z2.e();
                ((N6) z2.f7348T).E(y7);
                if (d52.u()) {
                    U v4 = d52.v();
                    z2.e();
                    ((N6) z2.f7348T).C(v4);
                }
                return (N6) z2.h();
            default:
                G5 g52 = (G5) obj;
                if (g52.f6851S != 29514) {
                    throw g52;
                }
                W5 w7 = X5.w();
                S5 G5 = T5.G();
                long currentTimeMillis = System.currentTimeMillis();
                G5.e();
                ((T5) G5.f7348T).I(currentTimeMillis);
                w7.e();
                ((X5) w7.f7348T).x((T5) G5.h());
                return (X5) w7.h();
        }
    }
}
