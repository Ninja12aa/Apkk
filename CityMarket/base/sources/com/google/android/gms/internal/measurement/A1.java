package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile A1 f17265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A1 f17266c = new A1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f17267a;

    public A1() {
        this.f17267a = new HashMap();
    }

    public A1(boolean z10) {
        this.f17267a = Collections.emptyMap();
    }

    public static A1 a() {
        A1 a10 = f17265b;
        if (a10 != null) {
            return a10;
        }
        synchronized (A1.class) {
            try {
                A1 a11 = f17265b;
                if (a11 != null) {
                    return a11;
                }
                int i10 = C1585c1.f17929a;
                A1 a1B = H1.b();
                f17265b = a1B;
                return a1B;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final N1 b(int i10, InterfaceC1806p2 interfaceC1806p2) {
        return (N1) this.f17267a.get(new C1974z1(interfaceC1806p2, i10));
    }
}
