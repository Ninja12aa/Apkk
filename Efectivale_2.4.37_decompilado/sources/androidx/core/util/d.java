package androidx.core.util;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Pools$Pool {

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f2894a;

    /* renamed from: b, reason: collision with root package name */
    private int f2895b;

    public d(int i6) {
        if (i6 > 0) {
            this.f2894a = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    private boolean c(Object obj) {
        for (int i6 = 0; i6 < this.f2895b; i6++) {
            if (this.f2894a[i6] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.util.Pools$Pool
    public boolean a(Object obj) {
        if (!c(obj)) {
            int i6 = this.f2895b;
            Object[] objArr = this.f2894a;
            if (i6 < objArr.length) {
                objArr[i6] = obj;
                this.f2895b = i6 + 1;
                return true;
            }
            return false;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    @Override // androidx.core.util.Pools$Pool
    public Object b() {
        int i6 = this.f2895b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f2894a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f2895b = i6 - 1;
        return obj;
    }
}
