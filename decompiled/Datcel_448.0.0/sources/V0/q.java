package V0;

import v0.C1353P;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final C1353P f7015a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f7016b;

    public q(C1353P c1353p, int[] iArr) {
        if (iArr.length == 0) {
            AbstractC1506a.n("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f7015a = c1353p;
        this.f7016b = iArr;
    }
}
