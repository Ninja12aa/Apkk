package B;

import J5.B;
import java.util.ArrayList;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public class c {

    /* renamed from: d, reason: collision with root package name */
    public b f189d;

    /* renamed from: a, reason: collision with root package name */
    public k f186a = null;

    /* renamed from: b, reason: collision with root package name */
    public float f187b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f188c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f190e = false;

    public c(B b9) {
        this.f189d = new a(this, b9);
    }

    public final void a(e eVar, int i9) {
        this.f189d.h(eVar.i(i9), 1.0f);
        this.f189d.h(eVar.i(i9), -1.0f);
    }

    public final void b(k kVar, k kVar2, k kVar3, int i9) {
        boolean z8 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z8 = true;
            }
            this.f187b = i9;
        }
        if (z8) {
            this.f189d.h(kVar, 1.0f);
            this.f189d.h(kVar2, -1.0f);
            this.f189d.h(kVar3, -1.0f);
        } else {
            this.f189d.h(kVar, -1.0f);
            this.f189d.h(kVar2, 1.0f);
            this.f189d.h(kVar3, 1.0f);
        }
    }

    public final void c(k kVar, k kVar2, k kVar3, int i9) {
        boolean z8 = false;
        if (i9 != 0) {
            if (i9 < 0) {
                i9 *= -1;
                z8 = true;
            }
            this.f187b = i9;
        }
        if (z8) {
            this.f189d.h(kVar, 1.0f);
            this.f189d.h(kVar2, -1.0f);
            this.f189d.h(kVar3, 1.0f);
        } else {
            this.f189d.h(kVar, -1.0f);
            this.f189d.h(kVar2, 1.0f);
            this.f189d.h(kVar3, -1.0f);
        }
    }

    public k d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final k e(boolean[] zArr, k kVar) {
        int i9;
        int f9 = this.f189d.f();
        k kVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < f9; i10++) {
            float a2 = this.f189d.a(i10);
            if (a2 < 0.0f) {
                k i11 = this.f189d.i(i10);
                if ((zArr == null || !zArr[i11.f218b]) && i11 != kVar && (((i9 = i11.l) == 3 || i9 == 4) && a2 < f10)) {
                    f10 = a2;
                    kVar2 = i11;
                }
            }
        }
        return kVar2;
    }

    public final void f(k kVar) {
        k kVar2 = this.f186a;
        if (kVar2 != null) {
            this.f189d.h(kVar2, -1.0f);
            this.f186a = null;
        }
        float d4 = this.f189d.d(kVar, true) * (-1.0f);
        this.f186a = kVar;
        if (d4 == 1.0f) {
            return;
        }
        this.f187b /= d4;
        this.f189d.j(d4);
    }

    public final void g(k kVar, boolean z8) {
        if (kVar.f222f) {
            float b9 = this.f189d.b(kVar);
            this.f187b = (kVar.f221e * b9) + this.f187b;
            this.f189d.d(kVar, z8);
            if (z8) {
                kVar.b(this);
            }
        }
    }

    public void h(c cVar, boolean z8) {
        float e9 = this.f189d.e(cVar, z8);
        this.f187b = (cVar.f187b * e9) + this.f187b;
        if (z8) {
            cVar.f186a.b(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        boolean z8;
        String c3 = AbstractC1330t.c(this.f186a == null ? "0" : StringUtils.EMPTY + this.f186a, " = ");
        if (this.f187b != 0.0f) {
            StringBuilder b9 = j.b(c3);
            b9.append(this.f187b);
            c3 = b9.toString();
            z8 = true;
        } else {
            z8 = false;
        }
        int f9 = this.f189d.f();
        for (int i9 = 0; i9 < f9; i9++) {
            k i10 = this.f189d.i(i9);
            if (i10 != null) {
                float a2 = this.f189d.a(i9);
                if (a2 != 0.0f) {
                    String kVar = i10.toString();
                    if (!z8) {
                        if (a2 < 0.0f) {
                            c3 = AbstractC1330t.c(c3, "- ");
                            a2 *= -1.0f;
                        }
                        c3 = a2 == 1.0f ? AbstractC1330t.c(c3, kVar) : c3 + a2 + StringUtils.SPACE + kVar;
                        z8 = true;
                    } else if (a2 > 0.0f) {
                        c3 = AbstractC1330t.c(c3, " + ");
                        if (a2 == 1.0f) {
                        }
                        z8 = true;
                    } else {
                        c3 = AbstractC1330t.c(c3, " - ");
                        a2 *= -1.0f;
                        if (a2 == 1.0f) {
                        }
                        z8 = true;
                    }
                }
            }
        }
        return !z8 ? AbstractC1330t.c(c3, "0.0") : c3;
    }
}
