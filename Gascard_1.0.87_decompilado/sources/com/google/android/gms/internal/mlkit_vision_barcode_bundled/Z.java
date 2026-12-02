package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: c, reason: collision with root package name */
    public static final Z f6789c = new Z(0);

    /* renamed from: a, reason: collision with root package name */
    public final L0 f6790a = new L0();

    /* renamed from: b, reason: collision with root package name */
    public boolean f6791b;

    public Z() {
    }

    public static int a(AbstractC0833f0 abstractC0833f0, Object obj) {
        abstractC0833f0.getClass();
        U.r(0 << 3);
        if (W0.zzj == null) {
            Charset charset = AbstractC0851o0.f6879a;
        }
        X0 x02 = X0.zza;
        throw null;
    }

    public static boolean h(Map.Entry entry) {
        ((AbstractC0833f0) entry.getKey()).getClass();
        throw null;
    }

    public static final int i(Map.Entry entry) {
        AbstractC0833f0 abstractC0833f0 = (AbstractC0833f0) entry.getKey();
        entry.getValue();
        abstractC0833f0.getClass();
        throw null;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Z clone() {
        Z z3 = new Z();
        L0 l02 = this.f6790a;
        int i6 = l02.f6742L;
        for (int i7 = 0; i7 < i6; i7++) {
            M0 c6 = l02.c(i7);
            z3.e((AbstractC0833f0) c6.f6752H, c6.f6753L);
        }
        for (Map.Entry entry : l02.a()) {
            z3.e((AbstractC0833f0) entry.getKey(), entry.getValue());
        }
        return z3;
    }

    public final Iterator c() {
        L0 l02 = this.f6790a;
        if (l02.isEmpty()) {
            return Collections.emptyIterator();
        }
        return ((Y.a) l02.entrySet()).iterator();
    }

    public final void d() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.f6791b) {
            return;
        }
        L0 l02 = this.f6790a;
        int i6 = l02.f6742L;
        for (int i7 = 0; i7 < i6; i7++) {
            Object obj = l02.c(i7).f6753L;
            if (obj instanceof AbstractC0837h0) {
                AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) obj;
                abstractC0837h0.getClass();
                D0.f6711c.a(abstractC0837h0.getClass()).b(abstractC0837h0);
                abstractC0837h0.g();
            }
        }
        if (!l02.f6744Q) {
            for (int i8 = 0; i8 < l02.f6742L; i8++) {
                ((AbstractC0833f0) l02.c(i8).f6752H).getClass();
            }
            Iterator it = l02.a().iterator();
            while (it.hasNext()) {
                ((AbstractC0833f0) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        if (!l02.f6744Q) {
            if (l02.f6743M.isEmpty()) {
                unmodifiableMap = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap = Collections.unmodifiableMap(l02.f6743M);
            }
            l02.f6743M = unmodifiableMap;
            if (l02.f6746Y.isEmpty()) {
                unmodifiableMap2 = Collections.EMPTY_MAP;
            } else {
                unmodifiableMap2 = Collections.unmodifiableMap(l02.f6746Y);
            }
            l02.f6746Y = unmodifiableMap2;
            l02.f6744Q = true;
        }
        this.f6791b = true;
    }

    public final void e(AbstractC0833f0 abstractC0833f0, Object obj) {
        abstractC0833f0.getClass();
        Charset charset = AbstractC0851o0.f6879a;
        obj.getClass();
        W0 w02 = W0.zza;
        X0 x02 = X0.zza;
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        return this.f6790a.equals(((Z) obj).f6790a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0030, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() {
        L0 l02 = this.f6790a;
        int i6 = l02.f6742L;
        int i7 = 0;
        while (true) {
            if (i7 < i6) {
                if (!h(l02.c(i7))) {
                    break;
                }
                i7++;
            } else {
                Iterator it = l02.a().iterator();
                while (it.hasNext()) {
                    if (!h((Map.Entry) it.next())) {
                    }
                }
                return true;
            }
        }
    }

    public final void g(Map.Entry entry) {
        AbstractC0833f0 abstractC0833f0 = (AbstractC0833f0) entry.getKey();
        entry.getValue();
        abstractC0833f0.getClass();
        throw null;
    }

    public final int hashCode() {
        return this.f6790a.hashCode();
    }

    public Z(int i6) {
        d();
        d();
    }
}
