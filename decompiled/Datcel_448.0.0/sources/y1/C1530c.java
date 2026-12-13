package y1;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.C1360c;
import x0.C1435b;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1530c extends AbstractC1535h {

    /* renamed from: i, reason: collision with root package name */
    public final int f17762i;

    /* renamed from: j, reason: collision with root package name */
    public final int f17763j;

    /* renamed from: k, reason: collision with root package name */
    public final int f17764k;

    /* renamed from: o, reason: collision with root package name */
    public List f17766o;

    /* renamed from: p, reason: collision with root package name */
    public List f17767p;

    /* renamed from: q, reason: collision with root package name */
    public int f17768q;

    /* renamed from: r, reason: collision with root package name */
    public int f17769r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17770s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17771t;

    /* renamed from: u, reason: collision with root package name */
    public byte f17772u;

    /* renamed from: v, reason: collision with root package name */
    public byte f17773v;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17775x;

    /* renamed from: y, reason: collision with root package name */
    public long f17776y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f17760z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f17753A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f17754B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f17755C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f17756D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f17757E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: F, reason: collision with root package name */
    public static final int[] f17758F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G, reason: collision with root package name */
    public static final boolean[] f17759G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h, reason: collision with root package name */
    public final C1521p f17761h = new C1521p();
    public final ArrayList m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public C1529b f17765n = new C1529b(0, 4);

    /* renamed from: w, reason: collision with root package name */
    public int f17774w = 0;
    public final long l = 16000000;

    public C1530c(String str, int i9) {
        this.f17762i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i9 == 1) {
            this.f17764k = 0;
            this.f17763j = 0;
        } else if (i9 == 2) {
            this.f17764k = 1;
            this.f17763j = 0;
        } else if (i9 == 3) {
            this.f17764k = 0;
            this.f17763j = 1;
        } else if (i9 != 4) {
            AbstractC1506a.A("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f17764k = 0;
            this.f17763j = 0;
        } else {
            this.f17764k = 1;
            this.f17763j = 1;
        }
        l(0);
        k();
        this.f17775x = true;
        this.f17776y = -9223372036854775807L;
    }

    @Override // y1.AbstractC1535h
    public final C1360c f() {
        List list = this.f17766o;
        this.f17767p = list;
        list.getClass();
        return new C1360c(list);
    }

    @Override // y1.AbstractC1535h, B0.d
    public final void flush() {
        super.flush();
        this.f17766o = null;
        this.f17767p = null;
        l(0);
        this.f17769r = 4;
        this.f17765n.f17752h = 4;
        k();
        this.f17770s = false;
        this.f17771t = false;
        this.f17772u = (byte) 0;
        this.f17773v = (byte) 0;
        this.f17774w = 0;
        this.f17775x = true;
        this.f17776y = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[SYNTHETIC] */
    @Override // y1.AbstractC1535h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(C1534g c1534g) {
        boolean z8;
        ByteBuffer byteBuffer = c1534g.f253e;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C1521p c1521p = this.f17761h;
        c1521p.H(array, limit);
        boolean z9 = false;
        while (true) {
            int a2 = c1521p.a();
            int i9 = this.f17762i;
            if (a2 < i9) {
                if (z9) {
                    int i10 = this.f17768q;
                    if (i10 == 1 || i10 == 3) {
                        this.f17766o = j();
                        this.f17776y = this.f17822e;
                        return;
                    }
                    return;
                }
                return;
            }
            int x8 = i9 == 2 ? -4 : c1521p.x();
            int x9 = c1521p.x();
            int x10 = c1521p.x();
            if ((x8 & 2) == 0 && (x8 & 1) == this.f17763j) {
                byte b9 = (byte) (x9 & 127);
                byte b10 = (byte) (x10 & 127);
                if (b9 != 0 || b10 != 0) {
                    boolean z10 = this.f17770s;
                    if ((x8 & 4) == 4) {
                        boolean[] zArr = f17759G;
                        if (zArr[x9] && zArr[x10]) {
                            z8 = true;
                            this.f17770s = z8;
                            if (z8 || (b9 & 240) != 16) {
                                this.f17771t = false;
                            } else if (this.f17771t && this.f17772u == b9 && this.f17773v == b10) {
                                this.f17771t = false;
                            } else {
                                this.f17771t = true;
                                this.f17772u = b9;
                                this.f17773v = b10;
                            }
                            if (!z8) {
                                if (1 <= b9 && b9 <= 15) {
                                    this.f17775x = false;
                                } else if ((b9 & 246) == 20) {
                                    if (b10 != 32 && b10 != 47) {
                                        switch (b10) {
                                            default:
                                                switch (b10) {
                                                    case 42:
                                                    case 43:
                                                        this.f17775x = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                                this.f17775x = true;
                                                break;
                                        }
                                    }
                                    this.f17775x = true;
                                }
                                if (this.f17775x) {
                                    int i11 = b9 & 224;
                                    if (i11 == 0) {
                                        this.f17774w = (b9 >> 3) & 1;
                                    }
                                    if (this.f17774w == this.f17764k) {
                                        if (i11 == 0) {
                                            int i12 = b9 & 247;
                                            if (i12 == 17 && (b10 & 240) == 48) {
                                                this.f17765n.a((char) f17756D[b10 & 15]);
                                            } else {
                                                int i13 = b9 & 246;
                                                if (i13 == 18 && (b10 & 224) == 32) {
                                                    this.f17765n.b();
                                                    this.f17765n.a((char) ((b9 & 1) == 0 ? f17757E[b10 & 31] : f17758F[b10 & 31]));
                                                } else if (i12 == 17 && (b10 & 240) == 32) {
                                                    this.f17765n.a(' ');
                                                    boolean z11 = (b10 & 1) == 1;
                                                    C1529b c1529b = this.f17765n;
                                                    c1529b.f17745a.add(new C1528a((b10 >> 1) & 7, c1529b.f17747c.length(), z11));
                                                } else if ((b9 & 240) == 16 && (b10 & 192) == 64) {
                                                    int i14 = f17760z[b9 & 7];
                                                    if ((b10 & 32) != 0) {
                                                        i14++;
                                                    }
                                                    C1529b c1529b2 = this.f17765n;
                                                    if (i14 != c1529b2.f17748d) {
                                                        if (this.f17768q != 1 && !c1529b2.e()) {
                                                            C1529b c1529b3 = new C1529b(this.f17768q, this.f17769r);
                                                            this.f17765n = c1529b3;
                                                            this.m.add(c1529b3);
                                                        }
                                                        this.f17765n.f17748d = i14;
                                                    }
                                                    boolean z12 = (b10 & 16) == 16;
                                                    boolean z13 = (b10 & 1) == 1;
                                                    int i15 = (b10 >> 1) & 7;
                                                    C1529b c1529b4 = this.f17765n;
                                                    c1529b4.f17745a.add(new C1528a(z12 ? 8 : i15, c1529b4.f17747c.length(), z13));
                                                    if (z12) {
                                                        this.f17765n.f17749e = f17753A[i15];
                                                    }
                                                } else if (i12 == 23 && b10 >= 33 && b10 <= 35) {
                                                    this.f17765n.f17750f = b10 - 32;
                                                } else if (i13 == 20 && (b10 & 240) == 32) {
                                                    if (b10 == 32) {
                                                        l(2);
                                                    } else if (b10 != 41) {
                                                        switch (b10) {
                                                            case 37:
                                                                l(1);
                                                                this.f17769r = 2;
                                                                this.f17765n.f17752h = 2;
                                                                break;
                                                            case 38:
                                                                l(1);
                                                                this.f17769r = 3;
                                                                this.f17765n.f17752h = 3;
                                                                break;
                                                            case 39:
                                                                l(1);
                                                                this.f17769r = 4;
                                                                this.f17765n.f17752h = 4;
                                                                break;
                                                            default:
                                                                int i16 = this.f17768q;
                                                                if (i16 != 0) {
                                                                    if (b10 == 33) {
                                                                        this.f17765n.b();
                                                                        break;
                                                                    } else {
                                                                        switch (b10) {
                                                                            case 44:
                                                                                this.f17766o = Collections.EMPTY_LIST;
                                                                                if (i16 == 1 || i16 == 3) {
                                                                                    k();
                                                                                    break;
                                                                                }
                                                                            case 45:
                                                                                if (i16 == 1 && !this.f17765n.e()) {
                                                                                    C1529b c1529b5 = this.f17765n;
                                                                                    ArrayList arrayList = c1529b5.f17746b;
                                                                                    arrayList.add(c1529b5.d());
                                                                                    c1529b5.f17747c.setLength(0);
                                                                                    c1529b5.f17745a.clear();
                                                                                    int min = Math.min(c1529b5.f17752h, c1529b5.f17748d);
                                                                                    while (arrayList.size() >= min) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                k();
                                                                                break;
                                                                            case 47:
                                                                                this.f17766o = j();
                                                                                k();
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        l(3);
                                                    }
                                                }
                                            }
                                        } else {
                                            C1529b c1529b6 = this.f17765n;
                                            int[] iArr = f17755C;
                                            c1529b6.a((char) iArr[(b9 & Byte.MAX_VALUE) - 32]);
                                            if ((b10 & 224) != 0) {
                                                this.f17765n.a((char) iArr[(b10 & Byte.MAX_VALUE) - 32]);
                                            }
                                        }
                                        z9 = true;
                                    }
                                }
                            } else if (z10) {
                                k();
                                z9 = true;
                            }
                        }
                    }
                    z8 = false;
                    this.f17770s = z8;
                    if (z8) {
                    }
                    this.f17771t = false;
                    if (!z8) {
                    }
                }
            }
        }
    }

    @Override // y1.AbstractC1535h, B0.d
    /* renamed from: h */
    public final x1.c d() {
        x1.c cVar;
        x1.c d4 = super.d();
        if (d4 != null) {
            return d4;
        }
        long j9 = this.l;
        if (j9 == -9223372036854775807L) {
            return null;
        }
        long j10 = this.f17776y;
        if (j10 == -9223372036854775807L || this.f17822e - j10 < j9 || (cVar = (x1.c) this.f17819b.pollFirst()) == null) {
            return null;
        }
        this.f17766o = Collections.EMPTY_LIST;
        this.f17776y = -9223372036854775807L;
        C1360c f9 = f();
        long j11 = this.f17822e;
        cVar.f258c = j11;
        cVar.f17445e = f9;
        cVar.f17446f = j11;
        return cVar;
    }

    @Override // y1.AbstractC1535h
    public final boolean i() {
        return this.f17766o != this.f17767p;
    }

    public final ArrayList j() {
        ArrayList arrayList = this.m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i9 = 2;
        for (int i10 = 0; i10 < size; i10++) {
            C1435b c3 = ((C1529b) arrayList.get(i10)).c(Integer.MIN_VALUE);
            arrayList2.add(c3);
            if (c3 != null) {
                i9 = Math.min(i9, c3.f17411i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            C1435b c1435b = (C1435b) arrayList2.get(i11);
            if (c1435b != null) {
                if (c1435b.f17411i != i9) {
                    c1435b = ((C1529b) arrayList.get(i11)).c(i9);
                    c1435b.getClass();
                }
                arrayList3.add(c1435b);
            }
        }
        return arrayList3;
    }

    public final void k() {
        C1529b c1529b = this.f17765n;
        c1529b.f17751g = this.f17768q;
        c1529b.f17745a.clear();
        c1529b.f17746b.clear();
        c1529b.f17747c.setLength(0);
        c1529b.f17748d = 15;
        c1529b.f17749e = 0;
        c1529b.f17750f = 0;
        ArrayList arrayList = this.m;
        arrayList.clear();
        arrayList.add(this.f17765n);
    }

    public final void l(int i9) {
        int i10 = this.f17768q;
        if (i10 == i9) {
            return;
        }
        this.f17768q = i9;
        if (i9 != 3) {
            k();
            if (i10 == 3 || i9 == 1 || i9 == 0) {
                this.f17766o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((C1529b) arrayList.get(i11)).f17751g = i9;
            i11++;
        }
    }

    @Override // y1.AbstractC1535h, B0.d
    public final void release() {
    }
}
