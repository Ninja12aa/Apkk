package com.google.android.gms.internal.measurement;

import h0.C1439j;

/* loaded from: classes.dex */
public abstract class S7 {

    /* renamed from: d, reason: collision with root package name */
    public static final Q7 f7116d = new Q7();

    /* renamed from: a, reason: collision with root package name */
    public final S7 f7117a;

    /* renamed from: b, reason: collision with root package name */
    public final C1439j f7118b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7119c = false;

    public /* synthetic */ S7(S7 s7, C1439j c1439j) {
        if (s7 != null) {
            X2.E4.b(s7.f7119c);
        }
        this.f7117a = s7;
        this.f7118b = c1439j;
    }

    public static S7 a(S7 s7, S7 s72) {
        s7.getClass();
        S7 s73 = R7.f7109e;
        if (s7 == s73) {
            return s72;
        }
        s72.getClass();
        if (s72 == s73) {
            return s7;
        }
        n3.m<S7> p6 = n3.m.p(2, s7, s72);
        if (p6.isEmpty()) {
            return s73;
        }
        if (p6.size() == 1) {
            return (S7) p6.iterator().next();
        }
        int i5 = 0;
        for (S7 s74 : p6) {
            do {
                i5 += s74.f7118b.f9899U;
                s74 = s74.f7117a;
            } while (s74 != null);
        }
        if (i5 == 0) {
            return R7.f7109e;
        }
        C1439j c1439j = new C1439j(i5);
        for (S7 s75 : p6) {
            do {
                int i6 = 0;
                while (true) {
                    C1439j c1439j2 = s75.f7118b;
                    if (i6 >= c1439j2.f9899U) {
                        break;
                    }
                    X2.E4.c(c1439j.put((Q7) c1439j2.f(i6), c1439j2.i(i6)) == null, "Duplicate bindings: %s", c1439j2.f(i6));
                    i6++;
                }
                s75 = s75.f7117a;
            } while (s75 != null);
        }
        return new R7(null, c1439j).b();
    }

    public final S7 b() {
        if (this.f7119c) {
            throw new IllegalStateException("Already frozen");
        }
        this.f7119c = true;
        S7 s7 = this.f7117a;
        return (s7 == null || !this.f7118b.isEmpty()) ? this : s7;
    }

    public final boolean c() {
        if (this.f7118b.containsKey(f7116d)) {
            return true;
        }
        S7 s7 = this.f7117a;
        return s7 != null && s7.c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (S7 s7 = this; s7 != null; s7 = s7.f7117a) {
            for (int i5 = 0; i5 < s7.f7118b.f9899U; i5++) {
                sb.append("[");
                sb.append(this.f7118b.i(i5));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }
}
