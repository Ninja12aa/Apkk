package T1;

/* loaded from: classes.dex */
public abstract class l extends k {

    /* renamed from: a, reason: collision with root package name */
    public L.e[] f6470a;

    /* renamed from: b, reason: collision with root package name */
    public String f6471b;

    /* renamed from: c, reason: collision with root package name */
    public int f6472c;

    public l() {
        this.f6470a = null;
        this.f6472c = 0;
    }

    public L.e[] getPathData() {
        return this.f6470a;
    }

    public String getPathName() {
        return this.f6471b;
    }

    public void setPathData(L.e[] eVarArr) {
        L.e[] eVarArr2 = this.f6470a;
        boolean z8 = false;
        if (eVarArr2 != null && eVarArr != null && eVarArr2.length == eVarArr.length) {
            int i9 = 0;
            while (true) {
                if (i9 >= eVarArr2.length) {
                    z8 = true;
                    break;
                }
                L.e eVar = eVarArr2[i9];
                char c3 = eVar.f4125a;
                L.e eVar2 = eVarArr[i9];
                if (c3 != eVar2.f4125a || eVar.f4126b.length != eVar2.f4126b.length) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        if (!z8) {
            this.f6470a = s8.k.f(eVarArr);
            return;
        }
        L.e[] eVarArr3 = this.f6470a;
        for (int i10 = 0; i10 < eVarArr.length; i10++) {
            eVarArr3[i10].f4125a = eVarArr[i10].f4125a;
            int i11 = 0;
            while (true) {
                float[] fArr = eVarArr[i10].f4126b;
                if (i11 < fArr.length) {
                    eVarArr3[i10].f4126b[i11] = fArr[i11];
                    i11++;
                }
            }
        }
    }

    public l(l lVar) {
        this.f6470a = null;
        this.f6472c = 0;
        this.f6471b = lVar.f6471b;
        this.f6470a = s8.k.f(lVar.f6470a);
    }
}
