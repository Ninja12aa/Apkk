package B;

import java.util.Arrays;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class i extends c {

    /* renamed from: f, reason: collision with root package name */
    public k[] f212f;

    /* renamed from: g, reason: collision with root package name */
    public k[] f213g;

    /* renamed from: h, reason: collision with root package name */
    public int f214h;

    /* renamed from: i, reason: collision with root package name */
    public h f215i;

    @Override // B.c
    public final k d(boolean[] zArr) {
        int i9 = -1;
        for (int i10 = 0; i10 < this.f214h; i10++) {
            k[] kVarArr = this.f212f;
            k kVar = kVarArr[i10];
            if (!zArr[kVar.f218b]) {
                h hVar = this.f215i;
                hVar.f210a = kVar;
                int i11 = 8;
                if (i9 == -1) {
                    while (i11 >= 0) {
                        float f9 = hVar.f210a.f224h[i11];
                        if (f9 <= 0.0f) {
                            if (f9 < 0.0f) {
                                i9 = i10;
                                break;
                            }
                            i11--;
                        }
                    }
                } else {
                    k kVar2 = kVarArr[i9];
                    while (true) {
                        if (i11 >= 0) {
                            float f10 = kVar2.f224h[i11];
                            float f11 = hVar.f210a.f224h[i11];
                            if (f11 == f10) {
                                i11--;
                            } else if (f11 >= f10) {
                            }
                        }
                    }
                }
            }
        }
        if (i9 == -1) {
            return null;
        }
        return this.f212f[i9];
    }

    @Override // B.c
    public final void h(c cVar, boolean z8) {
        k kVar = cVar.f186a;
        if (kVar == null) {
            return;
        }
        b bVar = cVar.f189d;
        int f9 = bVar.f();
        for (int i9 = 0; i9 < f9; i9++) {
            k i10 = bVar.i(i9);
            float a2 = bVar.a(i9);
            h hVar = this.f215i;
            hVar.f210a = i10;
            boolean z9 = i10.f217a;
            float[] fArr = kVar.f224h;
            if (z9) {
                boolean z10 = true;
                for (int i11 = 0; i11 < 9; i11++) {
                    float[] fArr2 = hVar.f210a.f224h;
                    float f10 = (fArr[i11] * a2) + fArr2[i11];
                    fArr2[i11] = f10;
                    if (Math.abs(f10) < 1.0E-4f) {
                        hVar.f210a.f224h[i11] = 0.0f;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    hVar.f211b.j(hVar.f210a);
                }
            } else {
                for (int i12 = 0; i12 < 9; i12++) {
                    float f11 = fArr[i12];
                    if (f11 != 0.0f) {
                        float f12 = f11 * a2;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        hVar.f210a.f224h[i12] = f12;
                    } else {
                        hVar.f210a.f224h[i12] = 0.0f;
                    }
                }
                i(i10);
            }
            this.f187b = (cVar.f187b * a2) + this.f187b;
        }
        j(kVar);
    }

    public final void i(k kVar) {
        int i9;
        int i10 = this.f214h + 1;
        k[] kVarArr = this.f212f;
        if (i10 > kVarArr.length) {
            k[] kVarArr2 = (k[]) Arrays.copyOf(kVarArr, kVarArr.length * 2);
            this.f212f = kVarArr2;
            this.f213g = (k[]) Arrays.copyOf(kVarArr2, kVarArr2.length * 2);
        }
        k[] kVarArr3 = this.f212f;
        int i11 = this.f214h;
        kVarArr3[i11] = kVar;
        int i12 = i11 + 1;
        this.f214h = i12;
        if (i12 > 1 && kVarArr3[i11].f218b > kVar.f218b) {
            int i13 = 0;
            while (true) {
                i9 = this.f214h;
                if (i13 >= i9) {
                    break;
                }
                this.f213g[i13] = this.f212f[i13];
                i13++;
            }
            Arrays.sort(this.f213g, 0, i9, new g(0));
            for (int i14 = 0; i14 < this.f214h; i14++) {
                this.f212f[i14] = this.f213g[i14];
            }
        }
        kVar.f217a = true;
        kVar.a(this);
    }

    public final void j(k kVar) {
        int i9 = 0;
        while (i9 < this.f214h) {
            if (this.f212f[i9] == kVar) {
                while (true) {
                    int i10 = this.f214h;
                    if (i9 >= i10 - 1) {
                        this.f214h = i10 - 1;
                        kVar.f217a = false;
                        return;
                    } else {
                        k[] kVarArr = this.f212f;
                        int i11 = i9 + 1;
                        kVarArr[i9] = kVarArr[i11];
                        i9 = i11;
                    }
                }
            } else {
                i9++;
            }
        }
    }

    @Override // B.c
    public final String toString() {
        String str = " goal -> (" + this.f187b + ") : ";
        for (int i9 = 0; i9 < this.f214h; i9++) {
            k kVar = this.f212f[i9];
            h hVar = this.f215i;
            hVar.f210a = kVar;
            str = str + hVar + StringUtils.SPACE;
        }
        return str;
    }
}
