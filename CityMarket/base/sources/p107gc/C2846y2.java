package p107gc;

import java.util.Map;

/* JADX INFO: renamed from: gc.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2846y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2817t3 f28518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28520c;

    public C2846y2(int i10, int i11, InterfaceC2821u1 interfaceC2821u1) {
        this.f28519b = i10;
        this.f28520c = i11;
        if (i10 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i10 % i11 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i12 = i10 / i11;
        if (i12 == 1) {
            throw new IllegalArgumentException("height / layers must be greater than 1");
        }
        C2817t3 c2817t3 = new C2817t3(i12, interfaceC2821u1);
        this.f28518a = c2817t3;
        Z0 z10 = c2817t3.f28427a;
        String strA = z10.f28106a.f28308a.a();
        int iA = c2817t3.a();
        C2762k1 c2762k1 = z10.f28106a;
        int i13 = c2762k1.f28310c;
        int i14 = c2762k1.f28311d;
        if (strA != null) {
            W0.f28059b.get(W0.a(iA, strA, i13, i14, i10, i11));
        } else {
            Map<String, W0> map = W0.f28059b;
            throw new NullPointerException("algorithmName == null");
        }
    }
}
