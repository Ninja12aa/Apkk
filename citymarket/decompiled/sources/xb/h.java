package xb;

import hc.i;
import lc.u;
import vb.a;

/* loaded from: classes3.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private final a.c[] f36200a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f36201b;

    /* renamed from: c, reason: collision with root package name */
    protected Object f36202c;

    /* renamed from: d, reason: collision with root package name */
    private final i[] f36203d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f36204e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f36205f;

    /* renamed from: g, reason: collision with root package name */
    final ic.c f36206g = new ic.c();

    public h(vb.a aVar) {
        a.c[] c10 = aVar.c();
        this.f36200a = c10;
        this.f36203d = new i[c10.length];
        int i10 = 0;
        while (true) {
            i[] iVarArr = this.f36203d;
            if (i10 >= iVarArr.length) {
                a.c[] cVarArr = this.f36200a;
                this.f36204e = new int[cVarArr.length];
                this.f36205f = new int[cVarArr.length];
                this.f36201b = new int[cVarArr.length];
                return;
            }
            iVarArr[i10] = new i();
            i10++;
        }
    }

    private static boolean e(a.d dVar, ic.c cVar) {
        short s10 = dVar.f35208a;
        return s10 == 1 ? dVar.f35209b.equals(cVar) : s10 != 4 || dVar.f35209b.f29471d == cVar.f29471d;
    }

    public void a(ic.c cVar, u uVar, boolean z10, Object obj, short s10, lc.d dVar) {
        int[] iArr;
        int i10;
        for (int i11 = 0; i11 < this.f36200a.length; i11++) {
            this.f36204e[i11] = this.f36203d[i11].c();
            int[] iArr2 = this.f36205f;
            int i12 = iArr2[i11];
            if (i12 > 0) {
                iArr2[i11] = i12 - 1;
            } else {
                int i13 = 0;
                while (i13 < i11 && (this.f36201b[i13] & 1) != 1) {
                    i13++;
                }
                if (i13 >= i11 && (i10 = (iArr = this.f36201b)[i13]) != 0) {
                    if ((i10 & 3) == 3) {
                        iArr[i11] = 0;
                    } else {
                        b(uVar, z10, obj, s10, dVar);
                        this.f36201b[i11] = 0;
                    }
                }
            }
        }
    }

    protected void b(u uVar, boolean z10, Object obj, short s10, lc.d dVar) {
    }

    public boolean c() {
        for (int i10 = 0; i10 < this.f36200a.length; i10++) {
            int i11 = this.f36201b[i10];
            if ((i11 & 1) == 1 && (i11 & 13) != 13 && (this.f36205f[i10] == 0 || (i11 & 5) == 5)) {
                return true;
            }
        }
        return false;
    }

    protected void d(Object obj, short s10, lc.d dVar, boolean z10) {
    }

    public void f() {
        this.f36202c = null;
        for (int i10 = 0; i10 < this.f36200a.length; i10++) {
            this.f36203d[i10].a();
            this.f36204e[i10] = 0;
            this.f36205f[i10] = 0;
            this.f36201b[i10] = 0;
        }
    }

    public void g(ic.c cVar, ic.d dVar) {
        int i10;
        int i11;
        for (int i12 = 0; i12 < this.f36200a.length; i12++) {
            int i13 = this.f36204e[i12];
            this.f36203d[i12].d(i13);
            int[] iArr = this.f36201b;
            int i14 = iArr[i12];
            if ((i14 & 5) == 1 || this.f36205f[i12] > 0) {
                int[] iArr2 = this.f36205f;
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if ((i14 & 5) == 5) {
                    iArr[i12] = 13;
                }
                a.f[] fVarArr = this.f36200a[i12].f35207a;
                while (true) {
                    int[] iArr3 = this.f36204e;
                    i10 = iArr3[i12];
                    if (i10 >= fVarArr.length || fVarArr[i10].f35233a.f35206a != 3) {
                        break;
                    } else {
                        iArr3[i12] = i10 + 1;
                    }
                }
                if (i10 == fVarArr.length) {
                    this.f36201b[i12] = 1;
                } else {
                    while (true) {
                        int[] iArr4 = this.f36204e;
                        i11 = iArr4[i12];
                        if (i11 >= fVarArr.length || fVarArr[i11].f35233a.f35206a != 4) {
                            break;
                        } else {
                            iArr4[i12] = i11 + 1;
                        }
                    }
                    boolean z10 = i11 > i10;
                    if (i11 == fVarArr.length) {
                        int[] iArr5 = this.f36205f;
                        iArr5[i12] = iArr5[i12] + 1;
                    } else {
                        if (i11 == i13 || i11 > i10) {
                            a.f fVar = fVarArr[i11];
                            if (fVar.f35233a.f35206a == 1) {
                                if (e(fVar.f35234b, cVar)) {
                                    int[] iArr6 = this.f36204e;
                                    iArr6[i12] = iArr6[i12] + 1;
                                } else {
                                    int[] iArr7 = this.f36204e;
                                    if (iArr7[i12] > i10) {
                                        iArr7[i12] = i10;
                                    } else {
                                        int[] iArr8 = this.f36205f;
                                        iArr8[i12] = iArr8[i12] + 1;
                                    }
                                }
                            }
                        }
                        int[] iArr9 = this.f36204e;
                        int i15 = iArr9[i12];
                        if (i15 == fVarArr.length) {
                            if (z10) {
                                iArr9[i12] = i10;
                                this.f36201b[i12] = 5;
                            } else {
                                this.f36201b[i12] = 1;
                            }
                        } else if (i15 < fVarArr.length && fVarArr[i15].f35233a.f35206a == 2) {
                            int length = dVar.getLength();
                            if (length > 0) {
                                a.d dVar2 = fVarArr[this.f36204e[i12]].f35234b;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length) {
                                        break;
                                    }
                                    dVar.s(i16, this.f36206g);
                                    if (e(dVar2, this.f36206g)) {
                                        int[] iArr10 = this.f36204e;
                                        int i17 = iArr10[i12] + 1;
                                        iArr10[i12] = i17;
                                        if (i17 == fVarArr.length) {
                                            this.f36201b[i12] = 3;
                                            int i18 = 0;
                                            while (i18 < i12 && (this.f36201b[i18] & 1) != 1) {
                                                i18++;
                                            }
                                            if (i18 == i12) {
                                                lc.a aVar = (lc.a) dVar.j(i16).h("ATTRIBUTE_PSVI");
                                                Object o10 = aVar.o();
                                                this.f36202c = o10;
                                                d(o10, aVar.Z(), aVar.u0(), false);
                                            }
                                        }
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                            if ((this.f36201b[i12] & 1) != 1) {
                                int[] iArr11 = this.f36204e;
                                if (iArr11[i12] > i10) {
                                    iArr11[i12] = i10;
                                } else {
                                    int[] iArr12 = this.f36205f;
                                    iArr12[i12] = iArr12[i12] + 1;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String obj = super.toString();
        int lastIndexOf = obj.lastIndexOf(46);
        if (lastIndexOf != -1) {
            obj = obj.substring(lastIndexOf + 1);
        }
        stringBuffer.append(obj);
        for (int i10 = 0; i10 < this.f36200a.length; i10++) {
            stringBuffer.append('[');
            a.f[] fVarArr = this.f36200a[i10].f35207a;
            for (int i11 = 0; i11 < fVarArr.length; i11++) {
                if (i11 == this.f36204e[i10]) {
                    stringBuffer.append('^');
                }
                stringBuffer.append(fVarArr[i11].toString());
                if (i11 < fVarArr.length - 1) {
                    stringBuffer.append('/');
                }
            }
            if (this.f36204e[i10] == fVarArr.length) {
                stringBuffer.append('^');
            }
            stringBuffer.append(']');
            stringBuffer.append(',');
        }
        return stringBuffer.toString();
    }
}
