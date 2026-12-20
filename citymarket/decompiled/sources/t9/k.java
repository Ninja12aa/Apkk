package t9;

import aa.v;

/* loaded from: classes3.dex */
public abstract class k extends j implements aa.i {

    /* renamed from: b, reason: collision with root package name */
    private final int f34269b;

    public k(int i10, r9.d dVar) {
        super(dVar);
        this.f34269b = i10;
    }

    @Override // aa.i
    public int c() {
        return this.f34269b;
    }

    @Override // t9.a
    public String toString() {
        if (d() != null) {
            return super.toString();
        }
        String g10 = v.g(this);
        aa.k.e(g10, "renderLambdaToString(this)");
        return g10;
    }
}
