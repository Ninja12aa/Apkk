package g3;

import h0.C1434e;
import java.util.HashSet;

/* renamed from: g3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1353c extends G1 {

    /* renamed from: V, reason: collision with root package name */
    public String f9452V;

    /* renamed from: W, reason: collision with root package name */
    public HashSet f9453W;

    /* renamed from: X, reason: collision with root package name */
    public C1434e f9454X;

    /* renamed from: Y, reason: collision with root package name */
    public Long f9455Y;

    /* renamed from: Z, reason: collision with root package name */
    public Long f9456Z;

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final java.util.ArrayList G(java.lang.String r35, java.util.List r36, java.util.List r37, java.lang.Long r38, java.lang.Long r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 2805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1353c.G(java.lang.String, java.util.List, java.util.List, java.lang.Long, java.lang.Long, boolean):java.util.ArrayList");
    }

    public final W1 H(Integer num) {
        if (this.f9454X.containsKey(num)) {
            return (W1) this.f9454X.get(num);
        }
        W1 w12 = new W1(this, this.f9452V);
        this.f9454X.put(num, w12);
        return w12;
    }

    @Override // g3.G1
    public final void F() {
    }
}
