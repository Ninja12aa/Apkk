package ac;

/* loaded from: classes3.dex */
abstract class a {

    /* renamed from: a, reason: collision with root package name */
    c[] f656a;

    /* renamed from: b, reason: collision with root package name */
    int f657b = 0;

    a() {
    }

    static a b(int i10) {
        return i10 > 5 ? new b(i10) : new d(i10);
    }

    abstract c a(String str);

    abstract void c(String str, c cVar);
}
