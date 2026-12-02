package K2;

import O2.S0;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends e {

    /* renamed from: X, reason: collision with root package name */
    public static final f f1660X = new f(0, new Object[0]);

    /* renamed from: M, reason: collision with root package name */
    public final transient Object[] f1661M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f1662Q;

    public f(int i6, Object[] objArr) {
        this.f1661M = objArr;
        this.f1662Q = i6;
    }

    @Override // K2.a
    public final Object[] d() {
        return this.f1661M;
    }

    @Override // K2.a
    public final int e() {
        return 0;
    }

    @Override // K2.a
    public final int f() {
        return this.f1662Q;
    }

    @Override // K2.e, K2.a
    public final int g(Object[] objArr) {
        Object[] objArr2 = this.f1661M;
        int i6 = this.f1662Q;
        System.arraycopy(objArr2, 0, objArr, 0, i6);
        return i6;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        S0.a(i6, this.f1662Q);
        Object obj = this.f1661M[i6];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1662Q;
    }
}
