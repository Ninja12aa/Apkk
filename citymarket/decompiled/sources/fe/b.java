package fe;

import java.lang.reflect.Array;

/* loaded from: classes3.dex */
class b implements g0 {

    /* renamed from: a, reason: collision with root package name */
    private final d0 f27986a = new d0();

    /* renamed from: b, reason: collision with root package name */
    private final g0 f27987b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f27988c;

    public b(g0 g0Var, Class cls) {
        this.f27987b = g0Var;
        this.f27988c = cls;
    }

    private Object b(String[] strArr, int i10) {
        Object newInstance = Array.newInstance((Class<?>) this.f27988c, i10);
        for (int i11 = 0; i11 < i10; i11++) {
            Object a10 = this.f27987b.a(strArr[i11]);
            if (a10 != null) {
                Array.set(newInstance, i11, a10);
            }
        }
        return newInstance;
    }

    @Override // fe.g0
    public Object a(String str) {
        String[] a10 = this.f27986a.a(str);
        return b(a10, a10.length);
    }
}
