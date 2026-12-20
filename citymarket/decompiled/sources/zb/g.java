package zb;

import he.m;
import he.n;

/* loaded from: classes3.dex */
public class g implements m {

    /* renamed from: a, reason: collision with root package name */
    he.a[] f37008a;

    public g(he.a[] aVarArr) {
        this.f37008a = aVarArr;
    }

    @Override // he.m
    public n d(int i10) {
        if (i10 >= 0 || i10 <= getLength()) {
            return this.f37008a[i10];
        }
        return null;
    }

    @Override // he.m
    public n e(n nVar) {
        throw new he.e((short) 9, "Method not supported");
    }

    @Override // he.m
    public n f(n nVar) {
        throw new he.e((short) 9, "Method not supported");
    }

    @Override // he.m
    public n g(String str) {
        int i10 = 0;
        while (true) {
            he.a[] aVarArr = this.f37008a;
            if (i10 >= aVarArr.length) {
                return null;
            }
            if (aVarArr[i10].getName().equals(str)) {
                return this.f37008a[i10];
            }
            i10++;
        }
    }

    @Override // he.m
    public int getLength() {
        return this.f37008a.length;
    }
}
