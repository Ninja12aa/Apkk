package kotlinx.coroutines.internal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f13407a = new Object[16];

    /* renamed from: b, reason: collision with root package name */
    private int f13408b;

    /* renamed from: c, reason: collision with root package name */
    private int f13409c;

    private final void b() {
        Object[] objArr = this.f13407a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        kotlin.collections.g.g(objArr, objArr2, 0, this.f13408b, 0, 10, null);
        Object[] objArr3 = this.f13407a;
        int length2 = objArr3.length;
        int i6 = this.f13408b;
        kotlin.collections.g.g(objArr3, objArr2, length2 - i6, 0, i6, 4, null);
        this.f13407a = objArr2;
        this.f13408b = 0;
        this.f13409c = length;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f13407a;
        int i6 = this.f13409c;
        objArr[i6] = obj;
        int length = (objArr.length - 1) & (i6 + 1);
        this.f13409c = length;
        if (length == this.f13408b) {
            b();
        }
    }

    public final boolean c() {
        if (this.f13408b == this.f13409c) {
            return true;
        }
        return false;
    }

    public final Object d() {
        int i6 = this.f13408b;
        if (i6 == this.f13409c) {
            return null;
        }
        Object[] objArr = this.f13407a;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f13408b = (i6 + 1) & (objArr.length - 1);
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
