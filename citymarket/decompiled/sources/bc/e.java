package bc;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private static final d[] f5313a = new d[10];

    static {
        for (int i10 = 0; i10 < 10; i10++) {
            f5313a[i10] = new d(i10);
        }
    }

    public final d a(int i10) {
        if (i10 >= 0) {
            d[] dVarArr = f5313a;
            if (i10 < dVarArr.length) {
                return dVarArr[i10];
            }
        }
        return new d(i10);
    }
}
