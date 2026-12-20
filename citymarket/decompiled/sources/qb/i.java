package qb;

/* loaded from: classes3.dex */
public class i implements g {

    /* renamed from: a, reason: collision with root package name */
    private final int f33113a;

    /* renamed from: b, reason: collision with root package name */
    private final ic.c[] f33114b;

    /* renamed from: c, reason: collision with root package name */
    private final int[] f33115c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f33116d;

    public i(ic.c[] cVarArr, int[] iArr, int i10, int i11, boolean z10) {
        this.f33113a = i11;
        this.f33114b = new ic.c[i11];
        this.f33115c = new int[i11];
        for (int i12 = 0; i12 < this.f33113a; i12++) {
            int i13 = i10 + i12;
            this.f33114b[i12] = new ic.c(cVarArr[i13]);
            this.f33115c[i12] = iArr[i13];
        }
        this.f33116d = z10;
    }

    @Override // qb.g
    public int a(ic.c[] cVarArr, int i10, int i11) {
        int i12;
        if (this.f33116d) {
            int i13 = 0;
            for (int i14 = 0; i14 < i11; i14++) {
                ic.c cVar = cVarArr[i10 + i14];
                if (cVar.f29469b != null) {
                    int i15 = this.f33115c[i13];
                    if (i15 == 0) {
                        if (this.f33114b[i13].f29470c != cVar.f29470c) {
                            return i14;
                        }
                    } else if (i15 == 6) {
                        String str = this.f33114b[i13].f29471d;
                        if (str != null && str != cVarArr[i14].f29471d) {
                            return i14;
                        }
                    } else if (i15 == 8) {
                        if (cVarArr[i14].f29471d != null) {
                            return i14;
                        }
                    } else if (i15 == 7 && this.f33114b[i13].f29471d == cVarArr[i14].f29471d) {
                        return i14;
                    }
                    i13++;
                }
            }
            return -1;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            ic.c cVar2 = cVarArr[i10 + i16];
            if (cVar2.f29469b != null) {
                int i17 = 0;
                while (true) {
                    i12 = this.f33113a;
                    if (i17 >= i12) {
                        break;
                    }
                    int i18 = this.f33115c[i17];
                    if (i18 == 0) {
                        if (cVar2.f29470c == this.f33114b[i17].f29470c) {
                            break;
                        }
                        i17++;
                    } else if (i18 == 6) {
                        String str2 = this.f33114b[i17].f29471d;
                        if (str2 == null || str2 == cVarArr[i16].f29471d) {
                            break;
                        }
                        i17++;
                    } else if (i18 != 8) {
                        if (i18 == 7 && this.f33114b[i17].f29471d != cVarArr[i16].f29471d) {
                            break;
                        }
                        i17++;
                    } else {
                        if (cVarArr[i16].f29471d == null) {
                            break;
                        }
                        i17++;
                    }
                }
                if (i17 == i12) {
                    return i16;
                }
            }
        }
        return -1;
    }
}
