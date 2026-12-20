package aa;

import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class l implements i, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final int f542a;

    public l(int i10) {
        this.f542a = i10;
    }

    @Override // aa.i
    public int c() {
        return this.f542a;
    }

    public String toString() {
        String h10 = v.h(this);
        k.e(h10, "renderLambdaToString(this)");
        return h10;
    }
}
