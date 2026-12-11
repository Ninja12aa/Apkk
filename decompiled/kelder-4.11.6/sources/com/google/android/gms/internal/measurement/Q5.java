package com.google.android.gms.internal.measurement;

import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public final class Q5 {

    /* renamed from: c, reason: collision with root package name */
    public static final Q5 f7093c = new Q5(O5.f7058b, K5.A());

    /* renamed from: a, reason: collision with root package name */
    public final O5 f7094a;

    /* renamed from: b, reason: collision with root package name */
    public final K5 f7095b;

    public Q5(O5 o52, K5 k52) {
        o52.getClass();
        this.f7094a = o52;
        this.f7095b = k52;
    }

    public static Q5 a(X x6, boolean z2) {
        O5 a3;
        int D5 = x6.D();
        if (D5 > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(D5).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(D5);
            sb.append(". Current version is: 1");
            throw new C0974v0(sb.toString());
        }
        x6.D();
        int b2 = x6.b(x6.B());
        C0783b0 c0783b0 = C0783b0.f7248a;
        int i5 = O.f7054a;
        K5 z6 = K5.z(x6, C0783b0.f7249b);
        x6.c(b2);
        M5 m52 = new M5();
        Inflater inflater = m52.f7038S;
        try {
            if (!z2) {
                inflater.setInput(x6.A());
                try {
                    a3 = O5.a(X.i(new L5(m52), 4096));
                    m52.close();
                    return new Q5(a3, z6);
                } finally {
                }
            }
            int b4 = x6.b(x6.B());
            int d4 = x6.d();
            try {
                a3 = O5.a(X.i(new InflaterInputStream(new L5(m52, x6), inflater, d4 < 0 ? 4096 : Math.min(d4, 4096)), 4096));
                inflater.reset();
                if (x6.d() != 0) {
                    throw new C0974v0("Unexpected bytes remaining after FlagsBlob parsing.");
                }
                x6.c(b4);
                m52.close();
                return new Q5(a3, z6);
            } finally {
            }
        } finally {
            try {
                m52.close();
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }
}
