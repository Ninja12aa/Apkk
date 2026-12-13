package x4;

/* loaded from: classes.dex */
public final class o0 extends AbstractC1461W {

    /* renamed from: v, reason: collision with root package name */
    public static final Object[] f17580v;

    /* renamed from: w, reason: collision with root package name */
    public static final o0 f17581w;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f17582d;

    /* renamed from: e, reason: collision with root package name */
    public final transient int f17583e;

    /* renamed from: f, reason: collision with root package name */
    public final transient Object[] f17584f;

    /* renamed from: t, reason: collision with root package name */
    public final transient int f17585t;

    /* renamed from: u, reason: collision with root package name */
    public final transient int f17586u;

    static {
        Object[] objArr = new Object[0];
        f17580v = objArr;
        f17581w = new o0(objArr, 0, objArr, 0, 0);
    }

    public o0(Object[] objArr, int i9, Object[] objArr2, int i10, int i11) {
        this.f17582d = objArr;
        this.f17583e = i9;
        this.f17584f = objArr2;
        this.f17585t = i10;
        this.f17586u = i11;
    }

    @Override // x4.AbstractC1445F
    /* renamed from: A */
    public final x0 iterator() {
        return i().listIterator(0);
    }

    @Override // x4.AbstractC1461W
    public final AbstractC1451L E() {
        return AbstractC1451L.B(this.f17586u, this.f17582d);
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f17584f;
            if (objArr.length != 0) {
                int r9 = AbstractC1484t.r(obj);
                while (true) {
                    int i9 = r9 & this.f17585t;
                    Object obj2 = objArr[i9];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    r9 = i9 + 1;
                }
            }
        }
        return false;
    }

    @Override // x4.AbstractC1461W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f17583e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17586u;
    }

    @Override // x4.AbstractC1445F
    public final int v(int i9, Object[] objArr) {
        Object[] objArr2 = this.f17582d;
        int i10 = this.f17586u;
        System.arraycopy(objArr2, 0, objArr, i9, i10);
        return i9 + i10;
    }

    @Override // x4.AbstractC1445F
    public final Object[] w() {
        return this.f17582d;
    }

    @Override // x4.AbstractC1461W, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final int x() {
        return this.f17586u;
    }

    @Override // x4.AbstractC1445F
    public final int y() {
        return 0;
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return false;
    }
}
