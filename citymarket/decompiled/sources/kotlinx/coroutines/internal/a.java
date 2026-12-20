package kotlinx.coroutines.internal;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f30324a = new Object[16];

    /* renamed from: b, reason: collision with root package name */
    private int f30325b;

    /* renamed from: c, reason: collision with root package name */
    private int f30326c;

    private final void b() {
        Object[] objArr = this.f30324a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        o9.j.f(objArr, objArr2, 0, this.f30325b, 0, 10, null);
        Object[] objArr3 = this.f30324a;
        int length2 = objArr3.length;
        int i10 = this.f30325b;
        o9.j.f(objArr3, objArr2, length2 - i10, 0, i10, 4, null);
        this.f30324a = objArr2;
        this.f30325b = 0;
        this.f30326c = length;
    }

    public final void a(Object obj) {
        Object[] objArr = this.f30324a;
        int i10 = this.f30326c;
        objArr[i10] = obj;
        int length = (objArr.length - 1) & (i10 + 1);
        this.f30326c = length;
        if (length == this.f30325b) {
            b();
        }
    }

    public final boolean c() {
        return this.f30325b == this.f30326c;
    }

    public final Object d() {
        int i10 = this.f30325b;
        if (i10 == this.f30326c) {
            return null;
        }
        Object[] objArr = this.f30324a;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f30325b = (i10 + 1) & (objArr.length - 1);
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type T of kotlinx.coroutines.internal.ArrayQueue");
    }
}
