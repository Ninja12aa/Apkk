package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.gifdecoder.GifDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements GifDecoder {

    /* renamed from: u, reason: collision with root package name */
    private static final String f5922u = "d";

    /* renamed from: a, reason: collision with root package name */
    private int[] f5923a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f5924b;

    /* renamed from: c, reason: collision with root package name */
    private final GifDecoder.BitmapProvider f5925c;

    /* renamed from: d, reason: collision with root package name */
    private ByteBuffer f5926d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f5927e;

    /* renamed from: f, reason: collision with root package name */
    private short[] f5928f;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f5929g;

    /* renamed from: h, reason: collision with root package name */
    private byte[] f5930h;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f5931i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f5932j;

    /* renamed from: k, reason: collision with root package name */
    private int f5933k;

    /* renamed from: l, reason: collision with root package name */
    private b f5934l;

    /* renamed from: m, reason: collision with root package name */
    private Bitmap f5935m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f5936n;

    /* renamed from: o, reason: collision with root package name */
    private int f5937o;

    /* renamed from: p, reason: collision with root package name */
    private int f5938p;

    /* renamed from: q, reason: collision with root package name */
    private int f5939q;

    /* renamed from: r, reason: collision with root package name */
    private int f5940r;

    /* renamed from: s, reason: collision with root package name */
    private Boolean f5941s;

    /* renamed from: t, reason: collision with root package name */
    private Bitmap.Config f5942t;

    public d(GifDecoder.BitmapProvider bitmapProvider, b bVar, ByteBuffer byteBuffer, int i6) {
        this(bitmapProvider);
        r(bVar, byteBuffer, i6);
    }

    private int j(int i6, int i7, int i8) {
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = i6; i14 < this.f5938p + i6; i14++) {
            byte[] bArr = this.f5931i;
            if (i14 >= bArr.length || i14 >= i7) {
                break;
            }
            int i15 = this.f5923a[bArr[i14] & 255];
            if (i15 != 0) {
                i9 += (i15 >> 24) & 255;
                i10 += (i15 >> 16) & 255;
                i11 += (i15 >> 8) & 255;
                i12 += i15 & 255;
                i13++;
            }
        }
        int i16 = i6 + i8;
        for (int i17 = i16; i17 < this.f5938p + i16; i17++) {
            byte[] bArr2 = this.f5931i;
            if (i17 >= bArr2.length || i17 >= i7) {
                break;
            }
            int i18 = this.f5923a[bArr2[i17] & 255];
            if (i18 != 0) {
                i9 += (i18 >> 24) & 255;
                i10 += (i18 >> 16) & 255;
                i11 += (i18 >> 8) & 255;
                i12 += i18 & 255;
                i13++;
            }
        }
        if (i13 == 0) {
            return 0;
        }
        return ((i9 / i13) << 24) | ((i10 / i13) << 16) | ((i11 / i13) << 8) | (i12 / i13);
    }

    private void k(a aVar) {
        boolean z6;
        boolean booleanValue;
        int i6;
        int i7;
        boolean z7;
        int i8;
        int i9;
        int[] iArr = this.f5932j;
        int i10 = aVar.f5897d;
        int i11 = this.f5938p;
        int i12 = i10 / i11;
        int i13 = aVar.f5895b / i11;
        int i14 = aVar.f5896c / i11;
        int i15 = aVar.f5894a / i11;
        if (this.f5933k == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i16 = this.f5940r;
        int i17 = this.f5939q;
        byte[] bArr = this.f5931i;
        int[] iArr2 = this.f5923a;
        Boolean bool = this.f5941s;
        int i18 = 8;
        int i19 = 0;
        int i20 = 0;
        int i21 = 1;
        while (i20 < i12) {
            int[] iArr3 = iArr;
            if (aVar.f5898e) {
                if (i19 >= i12) {
                    int i22 = i21 + 1;
                    i6 = i12;
                    if (i22 != 2) {
                        if (i22 != 3) {
                            if (i22 != 4) {
                                i21 = i22;
                            } else {
                                i21 = i22;
                                i19 = 1;
                                i18 = 2;
                            }
                        } else {
                            i21 = i22;
                            i18 = 4;
                            i19 = 2;
                        }
                    } else {
                        i21 = i22;
                        i19 = 4;
                    }
                } else {
                    i6 = i12;
                }
                i7 = i19 + i18;
            } else {
                i6 = i12;
                i7 = i19;
                i19 = i20;
            }
            int i23 = i19 + i13;
            if (i11 == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (i23 < i17) {
                int i24 = i23 * i16;
                int i25 = i24 + i15;
                int i26 = i25 + i14;
                int i27 = i24 + i16;
                if (i27 < i26) {
                    i26 = i27;
                }
                i8 = i7;
                int i28 = i20 * i11 * aVar.f5896c;
                if (z7) {
                    int i29 = i25;
                    while (i29 < i26) {
                        int i30 = i29;
                        int i31 = iArr2[bArr[i28] & 255];
                        if (i31 != 0) {
                            iArr3[i30] = i31;
                        } else if (z6 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i28 += i11;
                        i29 = i30 + 1;
                    }
                } else {
                    int i32 = ((i26 - i25) * i11) + i28;
                    i9 = i11;
                    int i33 = i25;
                    while (i33 < i26) {
                        int i34 = i26;
                        int j6 = j(i28, i32, aVar.f5896c);
                        if (j6 != 0) {
                            iArr3[i33] = j6;
                        } else if (z6 && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i28 += i9;
                        i33++;
                        i26 = i34;
                    }
                    i20++;
                    i11 = i9;
                    iArr = iArr3;
                    i12 = i6;
                    i19 = i8;
                }
            } else {
                i8 = i7;
            }
            i9 = i11;
            i20++;
            i11 = i9;
            iArr = iArr3;
            i12 = i6;
            i19 = i8;
        }
        if (this.f5941s == null) {
            if (bool == null) {
                booleanValue = false;
            } else {
                booleanValue = bool.booleanValue();
            }
            this.f5941s = Boolean.valueOf(booleanValue);
        }
    }

    private void l(a aVar) {
        boolean z6;
        boolean z7;
        a aVar2 = aVar;
        int[] iArr = this.f5932j;
        int i6 = aVar2.f5897d;
        int i7 = aVar2.f5895b;
        int i8 = aVar2.f5896c;
        int i9 = aVar2.f5894a;
        if (this.f5933k == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i10 = this.f5940r;
        byte[] bArr = this.f5931i;
        int[] iArr2 = this.f5923a;
        int i11 = 0;
        byte b7 = -1;
        while (i11 < i6) {
            int i12 = (i11 + i7) * i10;
            int i13 = i12 + i9;
            int i14 = i13 + i8;
            int i15 = i12 + i10;
            if (i15 < i14) {
                i14 = i15;
            }
            int i16 = aVar2.f5896c * i11;
            int i17 = i13;
            while (i17 < i14) {
                byte b8 = bArr[i16];
                int[] iArr3 = iArr;
                int i18 = b8 & 255;
                if (i18 != b7) {
                    int i19 = iArr2[i18];
                    if (i19 != 0) {
                        iArr3[i17] = i19;
                    } else {
                        b7 = b8;
                    }
                }
                i16++;
                i17++;
                iArr = iArr3;
            }
            i11++;
            aVar2 = aVar;
        }
        Boolean bool = this.f5941s;
        if ((bool != null && bool.booleanValue()) || (this.f5941s == null && z6 && b7 != -1)) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f5941s = Boolean.valueOf(z7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    private void m(a aVar) {
        int i6;
        int i7;
        byte[] bArr;
        short s6;
        d dVar = this;
        if (aVar != null) {
            dVar.f5926d.position(aVar.f5903j);
        }
        if (aVar == null) {
            b bVar = dVar.f5934l;
            i6 = bVar.f5910f;
            i7 = bVar.f5911g;
        } else {
            i6 = aVar.f5896c;
            i7 = aVar.f5897d;
        }
        int i8 = i6 * i7;
        byte[] bArr2 = dVar.f5931i;
        if (bArr2 == null || bArr2.length < i8) {
            dVar.f5931i = dVar.f5925c.e(i8);
        }
        byte[] bArr3 = dVar.f5931i;
        if (dVar.f5928f == null) {
            dVar.f5928f = new short[4096];
        }
        short[] sArr = dVar.f5928f;
        if (dVar.f5929g == null) {
            dVar.f5929g = new byte[4096];
        }
        byte[] bArr4 = dVar.f5929g;
        if (dVar.f5930h == null) {
            dVar.f5930h = new byte[4097];
        }
        byte[] bArr5 = dVar.f5930h;
        int q6 = dVar.q();
        int i9 = 1 << q6;
        int i10 = i9 + 1;
        int i11 = i9 + 2;
        int i12 = q6 + 1;
        int i13 = (1 << i12) - 1;
        byte b7 = 0;
        for (int i14 = 0; i14 < i9; i14++) {
            sArr[i14] = 0;
            bArr4[i14] = (byte) i14;
        }
        byte[] bArr6 = dVar.f5927e;
        int i15 = i12;
        int i16 = i11;
        int i17 = i13;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = -1;
        while (true) {
            if (i18 >= i8) {
                break;
            }
            if (i19 == 0) {
                i19 = dVar.p();
                if (i19 <= 0) {
                    dVar.f5937o = 3;
                    break;
                }
                i20 = b7;
            }
            i22 += (bArr6[i20] & 255) << i21;
            i20++;
            i19--;
            int i27 = i21 + 8;
            int i28 = i16;
            int i29 = i15;
            int i30 = i26;
            short[] sArr2 = sArr;
            int i31 = i24;
            while (true) {
                bArr = bArr4;
                if (i27 >= i29) {
                    int i32 = i22 & i17;
                    i22 >>= i29;
                    i27 -= i29;
                    if (i32 == i9) {
                        i29 = i12;
                        i28 = i11;
                        i17 = i13;
                        bArr4 = bArr;
                        i30 = -1;
                    } else {
                        if (i32 == i10) {
                            i24 = i31;
                            i16 = i28;
                            break;
                        }
                        byte[] bArr7 = bArr5;
                        if (i30 == -1) {
                            bArr3[i23] = bArr[i32];
                            i23++;
                            i18++;
                            i30 = i32;
                            i31 = i30;
                            bArr4 = bArr;
                            bArr5 = bArr7;
                        } else {
                            if (i32 >= i28) {
                                bArr7[i25] = (byte) i31;
                                i25++;
                                s6 = i30;
                            } else {
                                s6 = i32;
                            }
                            while (s6 >= i9) {
                                bArr7[i25] = bArr[s6];
                                i25++;
                                s6 = sArr2[s6];
                            }
                            int i33 = bArr[s6] & 255;
                            byte b8 = (byte) i33;
                            bArr3[i23] = b8;
                            while (true) {
                                i23++;
                                i18++;
                                if (i25 <= 0) {
                                    break;
                                }
                                i25--;
                                bArr3[i23] = bArr7[i25];
                            }
                            if (i28 < 4096) {
                                sArr2[i28] = (short) i30;
                                bArr[i28] = b8;
                                i28++;
                                if ((i28 & i17) == 0 && i28 < 4096) {
                                    i29++;
                                    i17 += i28;
                                }
                            }
                            i30 = i32;
                            bArr4 = bArr;
                            bArr5 = bArr7;
                            i31 = i33;
                        }
                    }
                } else {
                    i16 = i28;
                    i24 = i31;
                    break;
                }
            }
            i21 = i27;
            sArr = sArr2;
            bArr4 = bArr;
            b7 = 0;
            i26 = i30;
            i15 = i29;
            dVar = this;
        }
        Arrays.fill(bArr3, i23, i8, b7);
    }

    private Bitmap o() {
        Bitmap.Config config;
        Boolean bool = this.f5941s;
        if (bool != null && !bool.booleanValue()) {
            config = this.f5942t;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap a7 = this.f5925c.a(this.f5940r, this.f5939q, config);
        a7.setHasAlpha(true);
        return a7;
    }

    private int p() {
        int q6 = q();
        if (q6 <= 0) {
            return q6;
        }
        ByteBuffer byteBuffer = this.f5926d;
        byteBuffer.get(this.f5927e, 0, Math.min(q6, byteBuffer.remaining()));
        return q6;
    }

    private int q() {
        return this.f5926d.get() & 255;
    }

    private Bitmap s(a aVar, a aVar2) {
        int i6;
        int i7;
        Bitmap bitmap;
        int[] iArr = this.f5932j;
        int i8 = 0;
        if (aVar2 == null) {
            Bitmap bitmap2 = this.f5935m;
            if (bitmap2 != null) {
                this.f5925c.c(bitmap2);
            }
            this.f5935m = null;
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && aVar2.f5900g == 3 && this.f5935m == null) {
            Arrays.fill(iArr, 0);
        }
        if (aVar2 != null && (i7 = aVar2.f5900g) > 0) {
            if (i7 == 2) {
                if (!aVar.f5899f) {
                    b bVar = this.f5934l;
                    int i9 = bVar.f5916l;
                    if (aVar.f5904k == null || bVar.f5914j != aVar.f5901h) {
                        i8 = i9;
                    }
                }
                int i10 = aVar2.f5897d;
                int i11 = this.f5938p;
                int i12 = i10 / i11;
                int i13 = aVar2.f5895b / i11;
                int i14 = aVar2.f5896c / i11;
                int i15 = aVar2.f5894a / i11;
                int i16 = this.f5940r;
                int i17 = (i13 * i16) + i15;
                int i18 = (i12 * i16) + i17;
                while (i17 < i18) {
                    int i19 = i17 + i14;
                    for (int i20 = i17; i20 < i19; i20++) {
                        iArr[i20] = i8;
                    }
                    i17 += this.f5940r;
                }
            } else if (i7 == 3 && (bitmap = this.f5935m) != null) {
                int i21 = this.f5940r;
                bitmap.getPixels(iArr, 0, i21, 0, 0, i21, this.f5939q);
            }
        }
        m(aVar);
        if (!aVar.f5898e && this.f5938p == 1) {
            l(aVar);
        } else {
            k(aVar);
        }
        if (this.f5936n && ((i6 = aVar.f5900g) == 0 || i6 == 1)) {
            if (this.f5935m == null) {
                this.f5935m = o();
            }
            Bitmap bitmap3 = this.f5935m;
            int i22 = this.f5940r;
            bitmap3.setPixels(iArr, 0, i22, 0, 0, i22, this.f5939q);
        }
        Bitmap o6 = o();
        int i23 = this.f5940r;
        o6.setPixels(iArr, 0, i23, 0, 0, i23, this.f5939q);
        return o6;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x001f, B:13:0x0028, B:15:0x002f, B:16:0x0039, B:18:0x004a, B:19:0x0056, B:22:0x005f, B:24:0x0063, B:28:0x0067, B:30:0x006b, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:38:0x005b, B:42:0x0010, B:44:0x0019, B:45:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x001f, B:13:0x0028, B:15:0x002f, B:16:0x0039, B:18:0x004a, B:19:0x0056, B:22:0x005f, B:24:0x0063, B:28:0x0067, B:30:0x006b, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:38:0x005b, B:42:0x0010, B:44:0x0019, B:45:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0063 A[Catch: all -> 0x000d, TRY_LEAVE, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x001f, B:13:0x0028, B:15:0x002f, B:16:0x0039, B:18:0x004a, B:19:0x0056, B:22:0x005f, B:24:0x0063, B:28:0x0067, B:30:0x006b, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:38:0x005b, B:42:0x0010, B:44:0x0019, B:45:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067 A[Catch: all -> 0x000d, TRY_ENTER, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x001f, B:13:0x0028, B:15:0x002f, B:16:0x0039, B:18:0x004a, B:19:0x0056, B:22:0x005f, B:24:0x0063, B:28:0x0067, B:30:0x006b, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:38:0x005b, B:42:0x0010, B:44:0x0019, B:45:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x001f, B:13:0x0028, B:15:0x002f, B:16:0x0039, B:18:0x004a, B:19:0x0056, B:22:0x005f, B:24:0x0063, B:28:0x0067, B:30:0x006b, B:32:0x007d, B:34:0x0081, B:35:0x0085, B:38:0x005b, B:42:0x0010, B:44:0x0019, B:45:0x001d), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0055  */
    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Bitmap a() {
        int i6;
        int i7;
        a aVar;
        int[] iArr;
        try {
            if (this.f5934l.f5907c > 0) {
                if (this.f5933k < 0) {
                }
                i6 = this.f5937o;
                if (i6 != 1 && i6 != 2) {
                    this.f5937o = 0;
                    if (this.f5927e == null) {
                        this.f5927e = this.f5925c.e(255);
                    }
                    a aVar2 = (a) this.f5934l.f5909e.get(this.f5933k);
                    i7 = this.f5933k - 1;
                    if (i7 < 0) {
                        aVar = (a) this.f5934l.f5909e.get(i7);
                    } else {
                        aVar = null;
                    }
                    iArr = aVar2.f5904k;
                    if (iArr != null) {
                        iArr = this.f5934l.f5905a;
                    }
                    this.f5923a = iArr;
                    if (iArr != null) {
                        this.f5937o = 1;
                        return null;
                    }
                    if (aVar2.f5899f) {
                        System.arraycopy(iArr, 0, this.f5924b, 0, iArr.length);
                        int[] iArr2 = this.f5924b;
                        this.f5923a = iArr2;
                        iArr2[aVar2.f5901h] = 0;
                        if (aVar2.f5900g == 2 && this.f5933k == 0) {
                            this.f5941s = Boolean.TRUE;
                        }
                    }
                    return s(aVar2, aVar);
                }
                return null;
            }
            if (Log.isLoggable(f5922u, 3)) {
                int i8 = this.f5934l.f5907c;
            }
            this.f5937o = 1;
            i6 = this.f5937o;
            if (i6 != 1) {
                this.f5937o = 0;
                if (this.f5927e == null) {
                }
                a aVar22 = (a) this.f5934l.f5909e.get(this.f5933k);
                i7 = this.f5933k - 1;
                if (i7 < 0) {
                }
                iArr = aVar22.f5904k;
                if (iArr != null) {
                }
                this.f5923a = iArr;
                if (iArr != null) {
                }
            }
            return null;
        } finally {
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void b() {
        this.f5933k = (this.f5933k + 1) % this.f5934l.f5907c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int c() {
        return this.f5934l.f5907c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f5934l = null;
        byte[] bArr = this.f5931i;
        if (bArr != null) {
            this.f5925c.d(bArr);
        }
        int[] iArr = this.f5932j;
        if (iArr != null) {
            this.f5925c.f(iArr);
        }
        Bitmap bitmap = this.f5935m;
        if (bitmap != null) {
            this.f5925c.c(bitmap);
        }
        this.f5935m = null;
        this.f5926d = null;
        this.f5941s = null;
        byte[] bArr2 = this.f5927e;
        if (bArr2 != null) {
            this.f5925c.d(bArr2);
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int d() {
        int i6;
        if (this.f5934l.f5907c > 0 && (i6 = this.f5933k) >= 0) {
            return n(i6);
        }
        return 0;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void e(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config != config3 && config != (config2 = Bitmap.Config.RGB_565)) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
        }
        this.f5942t = config;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public ByteBuffer f() {
        return this.f5926d;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void g() {
        this.f5933k = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int h() {
        return this.f5933k;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int i() {
        return this.f5926d.limit() + this.f5931i.length + (this.f5932j.length * 4);
    }

    public int n(int i6) {
        if (i6 >= 0) {
            b bVar = this.f5934l;
            if (i6 < bVar.f5907c) {
                return ((a) bVar.f5909e.get(i6)).f5902i;
            }
            return -1;
        }
        return -1;
    }

    public synchronized void r(b bVar, ByteBuffer byteBuffer, int i6) {
        try {
            if (i6 > 0) {
                int highestOneBit = Integer.highestOneBit(i6);
                this.f5937o = 0;
                this.f5934l = bVar;
                this.f5933k = -1;
                ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f5926d = asReadOnlyBuffer;
                asReadOnlyBuffer.position(0);
                this.f5926d.order(ByteOrder.LITTLE_ENDIAN);
                this.f5936n = false;
                Iterator it = bVar.f5909e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((a) it.next()).f5900g == 3) {
                        this.f5936n = true;
                        break;
                    }
                }
                this.f5938p = highestOneBit;
                int i7 = bVar.f5910f;
                this.f5940r = i7 / highestOneBit;
                int i8 = bVar.f5911g;
                this.f5939q = i8 / highestOneBit;
                this.f5931i = this.f5925c.e(i7 * i8);
                this.f5932j = this.f5925c.b(this.f5940r * this.f5939q);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i6);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public d(GifDecoder.BitmapProvider bitmapProvider) {
        this.f5924b = new int[256];
        this.f5942t = Bitmap.Config.ARGB_8888;
        this.f5925c = bitmapProvider;
        this.f5934l = new b();
    }
}
