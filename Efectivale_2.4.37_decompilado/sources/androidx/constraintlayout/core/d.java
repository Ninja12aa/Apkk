package androidx.constraintlayout.core;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class d implements Pools$Pool {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f1938a;

    /* renamed from: b, reason: collision with root package name */
    private int f1939b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(int i6) {
        if (i6 > 0) {
            this.f1938a = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    @Override // androidx.constraintlayout.core.Pools$Pool
    public boolean a(Object obj) {
        int i6 = this.f1939b;
        Object[] objArr = this.f1938a;
        if (i6 < objArr.length) {
            objArr[i6] = obj;
            this.f1939b = i6 + 1;
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.Pools$Pool
    public Object b() {
        int i6 = this.f1939b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f1938a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f1939b = i6 - 1;
        return obj;
    }

    @Override // androidx.constraintlayout.core.Pools$Pool
    public void c(Object[] objArr, int i6) {
        if (i6 > objArr.length) {
            i6 = objArr.length;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            Object obj = objArr[i7];
            int i8 = this.f1939b;
            Object[] objArr2 = this.f1938a;
            if (i8 < objArr2.length) {
                objArr2[i8] = obj;
                this.f1939b = i8 + 1;
            }
        }
    }
}
