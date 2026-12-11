package com.google.android.gms.internal.measurement;

import D.C0102q0;
import X2.AbstractC0264j;
import k3.C1504q;
import r3.C1697a;

/* loaded from: classes.dex */
public final class I5 {

    /* renamed from: a, reason: collision with root package name */
    public final C0818e5 f6890a;

    public I5(C0818e5 c0818e5) {
        this.f6890a = c0818e5;
    }

    public static C1697a b(C1504q c1504q) {
        C0878k5 c0878k5 = new C0878k5();
        c0878k5.f7417Z = c1504q;
        r3.C c6 = r3.C.f11609S;
        c1504q.b(c6, new P2(10, c0878k5));
        return r3.K.a(c0878k5, D2.d.class, H5.f6874b, c6);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [C2.d[], java.io.Serializable] */
    public final C1697a a(D6 d6) {
        String sb;
        String simpleName = C0838g5.class.getSimpleName();
        C0818e5 c0818e5 = this.f6890a;
        C2.k a3 = AbstractC0264j.a(d6, c0818e5.f1206g, simpleName);
        String b2 = L2.d.b();
        if (b2 == null) {
            sb = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = b2.length() + 1;
            int identityHashCode = System.identityHashCode(C0838g5.class);
            StringBuilder sb2 = new StringBuilder(length + String.valueOf(identityHashCode).length());
            sb2.append(b2);
            sb2.append("|");
            sb2.append(identityHashCode);
            sb = sb2.toString();
        }
        B.B0 b02 = new B.B0((Object) c0818e5, sb, (Object) a3, 22);
        C0833g0 c0833g0 = C0833g0.f7334W;
        C0102q0 c0102q0 = new C0102q0();
        c0102q0.f1159W = a3;
        c0102q0.f1157U = b02;
        c0102q0.f1158V = c0833g0;
        c0102q0.f1160X = new C2.d[]{AbstractC0842h.f7344b};
        c0102q0.f1155S = false;
        return b(c0818e5.b(c0102q0.b()));
    }
}
