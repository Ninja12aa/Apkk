package ac;

import java.util.Hashtable;

/* loaded from: classes3.dex */
class b extends a {

    /* renamed from: c, reason: collision with root package name */
    Hashtable f658c;

    b(int i10) {
        this.f658c = new Hashtable((i10 * 2) + 1);
        this.f656a = new c[i10];
    }

    @Override // ac.a
    c a(String str) {
        return (c) this.f658c.get(str);
    }

    @Override // ac.a
    void c(String str, c cVar) {
        this.f658c.put(str, cVar);
        c[] cVarArr = this.f656a;
        int i10 = this.f657b;
        this.f657b = i10 + 1;
        cVarArr[i10] = cVar;
    }
}
