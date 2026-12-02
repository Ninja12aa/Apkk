package kotlinx.coroutines.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f13410a = new Object[16];

    /* renamed from: b, reason: collision with root package name */
    private int f13411b;

    /* renamed from: c, reason: collision with root package name */
    private int f13412c;

    private final void b() {
        Object[] objArr = this.f13410a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        kotlin.collections.g.g(objArr, objArr2, 0, this.f13411b, 0, 10, null);
        Object[] objArr3 = this.f13410a;
        int length2 = objArr3.length;
        int i6 = this.f13411b;
        kotlin.collections.g.g(objArr3, objArr2, length2 - i6, 0, i6, 4, null);
        this.f13410a = objArr2;
        this.f13411b = 0;
        this.f13412c = length;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f13410a;
        int i6 = this.f13412c;
        objArr[i6] = obj;
        int length = (objArr.length - 1) & (i6 + 1);
        this.f13412c = length;
        if (length == this.f13411b) {
            b();
        }
    }

    public final boolean c() {
        if (this.f13411b == this.f13412c) {
            return true;
        }
        return false;
    }

    public final Object d() {
        int i6 = this.f13411b;
        if (i6 == this.f13412c) {
            return null;
        }
        Object[] objArr = this.f13410a;
        Object obj = objArr[i6];
        objArr[i6] = null;
        this.f13411b = (i6 + 1) & (objArr.length - 1);
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
