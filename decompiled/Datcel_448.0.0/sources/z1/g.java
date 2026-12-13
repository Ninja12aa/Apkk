package z1;

import a1.K;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import x0.C1435b;
import x1.C1436a;
import x1.k;
import x1.l;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class g implements l {

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f18001u = {0, 7, 8, 15};

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f18002v = {0, 119, -120, -1};

    /* renamed from: w, reason: collision with root package name */
    public static final byte[] f18003w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f18004a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f18005b;

    /* renamed from: c, reason: collision with root package name */
    public final Canvas f18006c;

    /* renamed from: d, reason: collision with root package name */
    public final B1.a f18007d;

    /* renamed from: e, reason: collision with root package name */
    public final C1551a f18008e;

    /* renamed from: f, reason: collision with root package name */
    public final f f18009f;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f18010t;

    public g(List list) {
        C1521p c1521p = new C1521p((byte[]) list.get(0));
        int D8 = c1521p.D();
        int D9 = c1521p.D();
        Paint paint = new Paint();
        this.f18004a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f18005b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f18006c = new Canvas();
        this.f18007d = new B1.a(719, 575, 0, 719, 0, 575);
        this.f18008e = new C1551a(0, new int[]{0, -1, -16777216, -8421505}, c(), d());
        this.f18009f = new f(D8, D9);
    }

    public static byte[] b(int i9, int i10, K k2) {
        byte[] bArr = new byte[i9];
        for (int i11 = 0; i11 < i9; i11++) {
            bArr[i11] = (byte) k2.i(i10);
        }
        return bArr;
    }

    public static int[] c() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i9 = 1; i9 < 16; i9++) {
            if (i9 < 8) {
                iArr[i9] = e(255, (i9 & 1) != 0 ? 255 : 0, (i9 & 2) != 0 ? 255 : 0, (i9 & 4) != 0 ? 255 : 0);
            } else {
                iArr[i9] = e(255, (i9 & 1) != 0 ? 127 : 0, (i9 & 2) != 0 ? 127 : 0, (i9 & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    public static int[] d() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i9 = 0; i9 < 256; i9++) {
            if (i9 < 8) {
                iArr[i9] = e(63, (i9 & 1) != 0 ? 255 : 0, (i9 & 2) != 0 ? 255 : 0, (i9 & 4) == 0 ? 0 : 255);
            } else {
                int i10 = i9 & 136;
                if (i10 == 0) {
                    iArr[i9] = e(255, ((i9 & 1) != 0 ? 85 : 0) + ((i9 & 16) != 0 ? 170 : 0), ((i9 & 2) != 0 ? 85 : 0) + ((i9 & 32) != 0 ? 170 : 0), ((i9 & 4) == 0 ? 0 : 85) + ((i9 & 64) == 0 ? 0 : 170));
                } else if (i10 == 8) {
                    iArr[i9] = e(127, ((i9 & 1) != 0 ? 85 : 0) + ((i9 & 16) != 0 ? 170 : 0), ((i9 & 2) != 0 ? 85 : 0) + ((i9 & 32) != 0 ? 170 : 0), ((i9 & 4) == 0 ? 0 : 85) + ((i9 & 64) == 0 ? 0 : 170));
                } else if (i10 == 128) {
                    iArr[i9] = e(255, ((i9 & 1) != 0 ? 43 : 0) + 127 + ((i9 & 16) != 0 ? 85 : 0), ((i9 & 2) != 0 ? 43 : 0) + 127 + ((i9 & 32) != 0 ? 85 : 0), ((i9 & 4) == 0 ? 0 : 43) + 127 + ((i9 & 64) == 0 ? 0 : 85));
                } else if (i10 == 136) {
                    iArr[i9] = e(255, ((i9 & 1) != 0 ? 43 : 0) + ((i9 & 16) != 0 ? 85 : 0), ((i9 & 2) != 0 ? 43 : 0) + ((i9 & 32) != 0 ? 85 : 0), ((i9 & 4) == 0 ? 0 : 43) + ((i9 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int e(int i9, int i10, int i11, int i12) {
        return (i9 << 24) | (i10 << 16) | (i11 << 8) | i12;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fe A[LOOP:3: B:87:0x0166->B:98:0x01fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fa A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(byte[] bArr, int[] iArr, int i9, int i10, int i11, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z8;
        int i12;
        char c3;
        boolean z9;
        int i13;
        int i14;
        int i15;
        int i16;
        byte[] bArr4;
        boolean z10;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z11;
        int i22;
        Paint paint2 = paint;
        K k2 = new K(bArr, bArr.length);
        int i23 = i10;
        int i24 = i11;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (k2.b() != 0) {
            int i25 = k2.i(8);
            if (i25 != 240) {
                int i26 = 3;
                int i27 = 4;
                switch (i25) {
                    case 16:
                        if (i9 == 3) {
                            bArr3 = bArr5 == null ? f18002v : bArr5;
                        } else if (i9 == 2) {
                            bArr3 = bArr7 == null ? f18001u : bArr7;
                        } else {
                            bArr2 = null;
                            z8 = false;
                            while (true) {
                                i12 = k2.i(2);
                                if (i12 == 0) {
                                    z9 = z8;
                                    i13 = i12;
                                    i14 = 1;
                                } else {
                                    if (k2.h()) {
                                        i15 = k2.i(3) + 3;
                                        i13 = k2.i(2);
                                    } else if (k2.h()) {
                                        z9 = z8;
                                        i14 = 1;
                                        i13 = 0;
                                    } else {
                                        int i28 = k2.i(2);
                                        if (i28 == 0) {
                                            c3 = 4;
                                            z9 = true;
                                            i13 = 0;
                                            i14 = 0;
                                        } else if (i28 == 1) {
                                            c3 = 4;
                                            z9 = z8;
                                            i14 = 2;
                                            i13 = 0;
                                        } else if (i28 == 2) {
                                            c3 = 4;
                                            z9 = z8;
                                            i14 = k2.i(4) + 12;
                                            i13 = k2.i(2);
                                        } else if (i28 != 3) {
                                            z9 = z8;
                                            i13 = 0;
                                            i14 = 0;
                                        } else {
                                            i15 = k2.i(8) + 29;
                                            i13 = k2.i(2);
                                        }
                                        if (i14 != 0 || paint2 == null) {
                                            i16 = i23;
                                        } else {
                                            if (bArr2 != 0) {
                                                i13 = bArr2[i13];
                                            }
                                            paint2.setColor(iArr[i13]);
                                            i16 = i23;
                                            canvas.drawRect(i23, i24, i23 + i14, i24 + 1, paint2);
                                        }
                                        i23 = i16 + i14;
                                        if (z9) {
                                            k2.c();
                                            break;
                                        } else {
                                            paint2 = paint;
                                            z8 = z9;
                                        }
                                    }
                                    z9 = z8;
                                    i14 = i15;
                                }
                                c3 = 4;
                                if (i14 != 0) {
                                }
                                i16 = i23;
                                i23 = i16 + i14;
                                if (z9) {
                                }
                            }
                        }
                        bArr2 = bArr3;
                        z8 = false;
                        while (true) {
                            i12 = k2.i(2);
                            if (i12 == 0) {
                            }
                            c3 = 4;
                            if (i14 != 0) {
                            }
                            i16 = i23;
                            i23 = i16 + i14;
                            if (z9) {
                            }
                            paint2 = paint;
                            z8 = z9;
                        }
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        if (i9 == 3) {
                            bArr4 = bArr6 == null ? f18003w : bArr6;
                        } else {
                            bArr4 = null;
                        }
                        boolean z12 = false;
                        while (true) {
                            int i29 = k2.i(i27);
                            if (i29 != 0) {
                                z10 = z12;
                                i17 = 1;
                            } else if (k2.h()) {
                                if (k2.h()) {
                                    int i30 = k2.i(2);
                                    if (i30 == 0) {
                                        z10 = z12;
                                        i17 = 1;
                                    } else if (i30 == 1) {
                                        z10 = z12;
                                        i17 = 2;
                                    } else if (i30 == 2) {
                                        i18 = k2.i(i27) + 9;
                                        i19 = k2.i(i27);
                                    } else if (i30 != i26) {
                                        z10 = z12;
                                        i29 = 0;
                                        i17 = 0;
                                    } else {
                                        i18 = k2.i(8) + 25;
                                        i19 = k2.i(i27);
                                    }
                                    i29 = 0;
                                } else {
                                    i18 = k2.i(2) + i27;
                                    i19 = k2.i(i27);
                                }
                                i17 = i18;
                                i29 = i19;
                                z10 = z12;
                            } else {
                                int i31 = k2.i(i26);
                                if (i31 != 0) {
                                    z10 = z12;
                                    i17 = i31 + 2;
                                    i29 = 0;
                                } else {
                                    z10 = true;
                                    i29 = 0;
                                    i17 = 0;
                                }
                            }
                            if (i17 == 0 || paint2 == null) {
                                i20 = i23;
                                i21 = i26;
                            } else {
                                if (bArr4 != 0) {
                                    i29 = bArr4[i29];
                                }
                                paint2.setColor(iArr[i29]);
                                i21 = i26;
                                i20 = i23;
                                canvas.drawRect(i23, i24, i23 + i17, i24 + 1, paint2);
                            }
                            i23 = i20 + i17;
                            if (z10) {
                                k2.c();
                                break;
                            } else {
                                i26 = i21;
                                z12 = z10;
                                i27 = 4;
                            }
                        }
                    case 18:
                        int i32 = i23;
                        boolean z13 = false;
                        while (true) {
                            int i33 = k2.i(8);
                            if (i33 != 0) {
                                z11 = z13;
                                i22 = 1;
                            } else if (k2.h()) {
                                z11 = z13;
                                i22 = k2.i(7);
                                i33 = k2.i(8);
                            } else {
                                int i34 = k2.i(7);
                                if (i34 != 0) {
                                    z11 = z13;
                                    i22 = i34;
                                    i33 = 0;
                                } else {
                                    z11 = true;
                                    i33 = 0;
                                    i22 = 0;
                                }
                            }
                            if (i22 != 0 && paint2 != null) {
                                paint2.setColor(iArr[i33]);
                                canvas.drawRect(i32, i24, i32 + i22, i24 + 1, paint2);
                            }
                            i32 += i22;
                            if (z11) {
                                i23 = i32;
                                break;
                            } else {
                                z13 = z11;
                            }
                        }
                    default:
                        switch (i25) {
                            case 32:
                                bArr7 = b(4, 4, k2);
                                break;
                            case 33:
                                bArr5 = b(4, 8, k2);
                                break;
                            case 34:
                                bArr6 = b(16, 8, k2);
                                break;
                        }
                }
            } else {
                i24 += 2;
                i23 = i10;
            }
            paint2 = paint;
        }
    }

    public static C1551a g(K k2, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = 8;
        int i16 = k2.i(8);
        k2.t(8);
        int i17 = 2;
        int i18 = i9 - 2;
        int i19 = 0;
        int[] iArr = {0, -1, -16777216, -8421505};
        int[] c3 = c();
        int[] d4 = d();
        while (i18 > 0) {
            int i20 = k2.i(i15);
            int i21 = k2.i(i15);
            int[] iArr2 = (i21 & 128) != 0 ? iArr : (i21 & 64) != 0 ? c3 : d4;
            if ((i21 & 1) != 0) {
                i13 = k2.i(i15);
                i14 = k2.i(i15);
                i10 = k2.i(i15);
                i12 = k2.i(i15);
                i11 = i18 - 6;
            } else {
                int i22 = k2.i(6) << i17;
                int i23 = k2.i(4) << 4;
                i10 = k2.i(4) << 4;
                i11 = i18 - 4;
                i12 = k2.i(i17) << 6;
                i13 = i22;
                i14 = i23;
            }
            if (i13 == 0) {
                i14 = i19;
                i10 = i14;
                i12 = 255;
            }
            double d7 = i13;
            double d9 = i14 - 128;
            double d10 = i10 - 128;
            iArr2[i20] = e((byte) (255 - (i12 & 255)), AbstractC1527v.i((int) ((1.402d * d9) + d7), 0, 255), AbstractC1527v.i((int) ((d7 - (0.34414d * d10)) - (d9 * 0.71414d)), 0, 255), AbstractC1527v.i((int) ((d10 * 1.772d) + d7), 0, 255));
            i18 = i11;
            i19 = 0;
            i16 = i16;
            d4 = d4;
            i15 = 8;
            i17 = 2;
        }
        return new C1551a(i16, iArr, c3, d4);
    }

    public static b h(K k2) {
        byte[] bArr;
        int i9 = k2.i(16);
        k2.t(4);
        int i10 = k2.i(2);
        boolean h9 = k2.h();
        k2.t(1);
        byte[] bArr2 = AbstractC1527v.f17732b;
        if (i10 == 1) {
            k2.t(k2.i(8) * 16);
        } else if (i10 == 0) {
            int i11 = k2.i(16);
            int i12 = k2.i(16);
            if (i11 > 0) {
                bArr2 = new byte[i11];
                k2.l(bArr2, i11);
            }
            if (i12 > 0) {
                bArr = new byte[i12];
                k2.l(bArr, i12);
                return new b(i9, h9, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new b(i9, h9, bArr2, bArr);
    }

    @Override // x1.l
    public final void C(byte[] bArr, int i9, int i10, k kVar, InterfaceC1511f interfaceC1511f) {
        f fVar;
        C1436a c1436a;
        int i11;
        char c3;
        char c9;
        char c10;
        int i12;
        int i13;
        f fVar2;
        Canvas canvas;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        d dVar;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23 = 8;
        boolean z8 = true;
        K k2 = new K(bArr, i9 + i10);
        k2.q(i9);
        while (true) {
            int b9 = k2.b();
            fVar = this.f18009f;
            if (b9 >= 48 && k2.i(i23) == 15) {
                int i24 = k2.i(i23);
                int i25 = k2.i(16);
                int i26 = k2.i(16);
                int f9 = k2.f() + i26;
                if (i26 * 8 > k2.b()) {
                    AbstractC1506a.A("DvbParser", "Data field length exceeds limit");
                    k2.t(k2.b());
                } else {
                    switch (i24) {
                        case 16:
                            if (i25 == fVar.f17992a) {
                                E.g gVar = fVar.f18000i;
                                k2.i(i23);
                                int i27 = k2.i(4);
                                int i28 = k2.i(2);
                                k2.t(2);
                                int i29 = i26 - 2;
                                SparseArray sparseArray = new SparseArray();
                                while (i29 > 0) {
                                    int i30 = k2.i(i23);
                                    k2.t(i23);
                                    i29 -= 6;
                                    sparseArray.put(i30, new c(k2.i(16), k2.i(16)));
                                    i23 = 8;
                                }
                                E.g gVar2 = new E.g(i27, i28, sparseArray);
                                if (i28 == 0) {
                                    if (gVar != null && gVar.f1682b != i27) {
                                        fVar.f18000i = gVar2;
                                        break;
                                    }
                                } else {
                                    fVar.f18000i = gVar2;
                                    fVar.f17994c.clear();
                                    fVar.f17995d.clear();
                                    fVar.f17996e.clear();
                                    break;
                                }
                            }
                            break;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            E.g gVar3 = fVar.f18000i;
                            if (i25 == fVar.f17992a && gVar3 != null) {
                                int i31 = k2.i(i23);
                                k2.t(4);
                                boolean h9 = k2.h();
                                k2.t(3);
                                int i32 = k2.i(16);
                                int i33 = k2.i(16);
                                k2.i(3);
                                int i34 = k2.i(3);
                                k2.t(2);
                                int i35 = k2.i(i23);
                                int i36 = k2.i(i23);
                                int i37 = k2.i(4);
                                int i38 = k2.i(2);
                                k2.t(2);
                                int i39 = i26 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i39 > 0) {
                                    int i40 = k2.i(16);
                                    int i41 = k2.i(2);
                                    k2.i(2);
                                    int i42 = k2.i(12);
                                    k2.t(4);
                                    int i43 = k2.i(12);
                                    int i44 = i39 - 6;
                                    if (i41 == 1 || i41 == 2) {
                                        k2.i(i23);
                                        k2.i(i23);
                                        i39 -= 8;
                                    } else {
                                        i39 = i44;
                                    }
                                    sparseArray2.put(i40, new e(i42, i43));
                                }
                                d dVar2 = new d(i31, h9, i32, i33, i34, i35, i36, i37, i38, sparseArray2);
                                SparseArray sparseArray3 = fVar.f17994c;
                                if (gVar3.f1683c == 0 && (dVar = (d) sparseArray3.get(i31)) != null) {
                                    int i45 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = dVar.f17989j;
                                        if (i45 < sparseArray4.size()) {
                                            dVar2.f17989j.put(sparseArray4.keyAt(i45), (e) sparseArray4.valueAt(i45));
                                            i45++;
                                        }
                                    }
                                }
                                sparseArray3.put(dVar2.f17980a, dVar2);
                                break;
                            }
                            break;
                        case 18:
                            if (i25 != fVar.f17992a) {
                                if (i25 == fVar.f17993b) {
                                    C1551a g2 = g(k2, i26);
                                    fVar.f17997f.put(g2.f17970a, g2);
                                    break;
                                }
                            } else {
                                C1551a g9 = g(k2, i26);
                                fVar.f17995d.put(g9.f17970a, g9);
                                break;
                            }
                            break;
                        case 19:
                            if (i25 != fVar.f17992a) {
                                if (i25 == fVar.f17993b) {
                                    b h10 = h(k2);
                                    fVar.f17998g.put(h10.f17974a, h10);
                                    break;
                                }
                            } else {
                                b h11 = h(k2);
                                fVar.f17996e.put(h11.f17974a, h11);
                                break;
                            }
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            if (i25 == fVar.f17992a) {
                                k2.t(4);
                                boolean h12 = k2.h();
                                k2.t(3);
                                int i46 = k2.i(16);
                                int i47 = k2.i(16);
                                if (h12) {
                                    int i48 = k2.i(16);
                                    int i49 = k2.i(16);
                                    int i50 = k2.i(16);
                                    i19 = i49;
                                    i20 = k2.i(16);
                                    i22 = i50;
                                    i21 = i48;
                                } else {
                                    i19 = i46;
                                    i20 = i47;
                                    i21 = 0;
                                    i22 = 0;
                                }
                                fVar.f17999h = new B1.a(i46, i47, i21, i19, i22, i20);
                                break;
                            }
                            break;
                    }
                    k2.u(f9 - k2.f());
                }
                i23 = 8;
            }
        }
        E.g gVar4 = fVar.f18000i;
        if (gVar4 == null) {
            C1448I c1448i = AbstractC1451L.f17499b;
            c1436a = new C1436a(-9223372036854775807L, -9223372036854775807L, i0.f17552e);
        } else {
            B1.a aVar = fVar.f17999h;
            if (aVar == null) {
                aVar = this.f18007d;
            }
            Bitmap bitmap = this.f18010t;
            Canvas canvas2 = this.f18006c;
            if (bitmap == null || aVar.f272a + 1 != bitmap.getWidth() || aVar.f273b + 1 != this.f18010t.getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(aVar.f272a + 1, aVar.f273b + 1, Bitmap.Config.ARGB_8888);
                this.f18010t = createBitmap;
                canvas2.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i51 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) gVar4.f1684d;
                if (i51 < sparseArray5.size()) {
                    canvas2.save();
                    c cVar = (c) sparseArray5.valueAt(i51);
                    d dVar3 = (d) fVar.f17994c.get(sparseArray5.keyAt(i51));
                    int i52 = cVar.f17978a + aVar.f274c;
                    int i53 = cVar.f17979b + aVar.f276e;
                    int min = Math.min(dVar3.f17982c + i52, aVar.f275d);
                    int i54 = dVar3.f17983d;
                    int i55 = i53 + i54;
                    boolean z9 = z8;
                    canvas2.clipRect(i52, i53, min, Math.min(i55, aVar.f277f));
                    SparseArray sparseArray6 = fVar.f17995d;
                    int i56 = dVar3.f17985f;
                    C1551a c1551a = (C1551a) sparseArray6.get(i56);
                    if (c1551a == null && (c1551a = (C1551a) fVar.f17997f.get(i56)) == null) {
                        c1551a = this.f18008e;
                    }
                    int i57 = 0;
                    while (true) {
                        SparseArray sparseArray7 = dVar3.f17989j;
                        if (i57 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i57);
                            e eVar = (e) sparseArray7.valueAt(i57);
                            E.g gVar5 = gVar4;
                            b bVar = (b) fVar.f17996e.get(keyAt);
                            if (bVar == null) {
                                bVar = (b) fVar.f17998g.get(keyAt);
                            }
                            if (bVar != null) {
                                Paint paint = bVar.f17975b ? null : this.f18004a;
                                i13 = i51;
                                int i58 = eVar.f17990a + i52;
                                int i59 = eVar.f17991b + i53;
                                int i60 = i52;
                                int i61 = dVar3.f17984e;
                                canvas = canvas2;
                                i16 = i57;
                                i14 = i53;
                                int[] iArr = i61 == 3 ? c1551a.f17973d : i61 == 2 ? c1551a.f17972c : c1551a.f17971b;
                                i15 = i60;
                                fVar2 = fVar;
                                i18 = i55;
                                Paint paint2 = paint;
                                i17 = i54;
                                f(bVar.f17976c, iArr, i61, i58, i59, paint2, canvas);
                                f(bVar.f17977d, iArr, i61, i58, i59 + 1, paint2, canvas);
                            } else {
                                i13 = i51;
                                fVar2 = fVar;
                                canvas = canvas2;
                                i14 = i53;
                                i15 = i52;
                                i16 = i57;
                                i17 = i54;
                                i18 = i55;
                            }
                            i57 = i16 + 1;
                            i52 = i15;
                            i53 = i14;
                            i54 = i17;
                            i55 = i18;
                            canvas2 = canvas;
                            gVar4 = gVar5;
                            i51 = i13;
                            fVar = fVar2;
                        } else {
                            E.g gVar6 = gVar4;
                            int i62 = i51;
                            f fVar3 = fVar;
                            Canvas canvas3 = canvas2;
                            int i63 = i53;
                            int i64 = i52;
                            int i65 = i54;
                            int i66 = i55;
                            boolean z10 = dVar3.f17981b;
                            int i67 = dVar3.f17982c;
                            if (z10) {
                                int i68 = dVar3.f17984e;
                                if (i68 == 3) {
                                    i12 = c1551a.f17973d[dVar3.f17986g];
                                    c10 = 2;
                                } else {
                                    c10 = 2;
                                    i12 = i68 == 2 ? c1551a.f17972c[dVar3.f17987h] : c1551a.f17971b[dVar3.f17988i];
                                }
                                Paint paint3 = this.f18005b;
                                paint3.setColor(i12);
                                c3 = 3;
                                c9 = c10;
                                i11 = i67;
                                canvas2 = canvas3;
                                canvas2.drawRect(i64, i63, i64 + i67, i66, paint3);
                            } else {
                                i11 = i67;
                                canvas2 = canvas3;
                                c3 = 3;
                                c9 = 2;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap(this.f18010t, i64, i63, i11, i65);
                            float f10 = aVar.f272a;
                            float f11 = i64 / f10;
                            float f12 = i63;
                            float f13 = aVar.f273b;
                            arrayList.add(new C1435b(null, null, null, createBitmap2, f12 / f13, 0, 0, f11, 0, Integer.MIN_VALUE, -3.4028235E38f, i11 / f10, i65 / f13, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i51 = i62 + 1;
                            z8 = z9;
                            gVar4 = gVar6;
                            fVar = fVar3;
                        }
                    }
                } else {
                    c1436a = new C1436a(-9223372036854775807L, -9223372036854775807L, arrayList);
                }
            }
        }
        interfaceC1511f.accept(c1436a);
    }

    @Override // x1.l
    public final void a() {
        f fVar = this.f18009f;
        fVar.f17994c.clear();
        fVar.f17995d.clear();
        fVar.f17996e.clear();
        fVar.f17997f.clear();
        fVar.f17998g.clear();
        fVar.f17999h = null;
        fVar.f18000i = null;
    }

    @Override // x1.l
    public final int y() {
        return 2;
    }
}
