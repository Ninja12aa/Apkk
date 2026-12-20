package t9;

import aa.v;

/* loaded from: classes3.dex */
public abstract class l extends d implements aa.i {

    /* renamed from: d, reason: collision with root package name */
    private final int f34270d;

    public l(int i10, r9.d dVar) {
        super(dVar);
        this.f34270d = i10;
    }

    @Override // aa.i
    public int c() {
        return this.f34270d;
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
