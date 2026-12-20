package p3;

import u3.g0;

/* loaded from: classes.dex */
public final class q extends r3.k {
    public final int N0() {
        int i10 = 0;
        for (String str : P()) {
            String r10 = g0.f34456a.getDefinition().r(str);
            if (r10 != null) {
                String A0 = A0(str, null);
                aa.k.c(A0);
                if (ha.q.n(A0, r10, true)) {
                    i10++;
                }
            }
            return -1;
        }
        return i10;
    }

    public Object clone() {
        return super.clone();
    }
}
