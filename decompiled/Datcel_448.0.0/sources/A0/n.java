package A0;

import java.io.EOFException;
import java.util.HashMap;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class n implements g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f63a;

    /* renamed from: b, reason: collision with root package name */
    public int f64b;

    /* renamed from: c, reason: collision with root package name */
    public int f65c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f66d;

    /* renamed from: e, reason: collision with root package name */
    public Object f67e;

    public n(Z5.b bVar, V5.o[] oVarArr, boolean z8, int i9, int i10) {
        this.f66d = bVar;
        this.f67e = oVarArr;
        this.f63a = z8;
        this.f64b = i9;
        this.f65c = i10;
    }

    public int a(int i9) {
        int i10;
        int i11 = 0;
        this.f65c = 0;
        do {
            int i12 = this.f65c;
            int i13 = i9 + i12;
            v1.e eVar = (v1.e) this.f66d;
            if (i13 >= eVar.f17061c) {
                break;
            }
            int[] iArr = eVar.f17064f;
            this.f65c = i12 + 1;
            i10 = iArr[i12 + i9];
            i11 += i10;
        } while (i10 == 255);
        return i11;
    }

    public boolean b(a1.n nVar) {
        int i9;
        AbstractC1506a.i(nVar != null);
        boolean z8 = this.f63a;
        C1521p c1521p = (C1521p) this.f67e;
        if (z8) {
            this.f63a = false;
            c1521p.G(0);
        }
        while (!this.f63a) {
            int i10 = this.f64b;
            v1.e eVar = (v1.e) this.f66d;
            if (i10 < 0) {
                if (eVar.b(nVar, -1L) && eVar.a(nVar, true)) {
                    int i11 = eVar.f17062d;
                    if ((eVar.f17059a & 1) == 1 && c1521p.f17719c == 0) {
                        i11 += a(0);
                        i9 = this.f65c;
                    } else {
                        i9 = 0;
                    }
                    try {
                        nVar.k(i11, false);
                        this.f64b = i9;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int a2 = a(this.f64b);
            int i12 = this.f64b + this.f65c;
            if (a2 > 0) {
                c1521p.c(c1521p.f17719c + a2);
                nVar.d(c1521p.f17717a, c1521p.f17719c, a2, false);
                c1521p.I(c1521p.f17719c + a2);
                this.f63a = eVar.f17064f[i12 + (-1)] != 255;
            }
            if (i12 == eVar.f17061c) {
                i12 = -1;
            }
            this.f64b = i12;
        }
        return true;
    }

    public void c(HashMap hashMap) {
        l lVar = (l) this.f66d;
        synchronized (lVar) {
            lVar.f51c = null;
            ((HashMap) lVar.f50b).clear();
            ((HashMap) lVar.f50b).putAll(hashMap);
        }
    }

    @Override // A0.g
    public h t() {
        return new q((String) this.f67e, this.f64b, this.f65c, this.f63a, (l) this.f66d);
    }

    public n(int i9) {
        switch (i9) {
            case 2:
                this.f66d = new v1.e();
                this.f67e = new C1521p(new byte[65025], 0);
                this.f64b = -1;
                break;
            default:
                this.f66d = new l(1);
                this.f64b = 8000;
                this.f65c = 8000;
                break;
        }
    }
}
