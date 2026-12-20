package ac;

/* loaded from: classes3.dex */
class d extends a {

    /* renamed from: c, reason: collision with root package name */
    String[] f663c;

    d(int i10) {
        this.f663c = new String[i10];
        this.f656a = new c[i10];
    }

    @Override // ac.a
    c a(String str) {
        for (int i10 = 0; i10 < this.f657b; i10++) {
            if (this.f663c[i10].equals(str)) {
                return this.f656a[i10];
            }
        }
        return null;
    }

    @Override // ac.a
    void c(String str, c cVar) {
        String[] strArr = this.f663c;
        int i10 = this.f657b;
        strArr[i10] = str;
        c[] cVarArr = this.f656a;
        this.f657b = i10 + 1;
        cVarArr[i10] = cVar;
    }
}
