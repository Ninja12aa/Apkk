package p107gc;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes3.dex */
public class I4 extends Q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f27761p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f27762q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f27763r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f27764s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f27765t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f27766u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f27767v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f27768w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f27769x;

    public I4(int i10) {
        if (i10 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i10 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        int i11 = i10 / 8;
        this.f27761p = i11;
        int i12 = i11 * 8;
        this.f27929e = -3482333909917012819L;
        this.f27930f = 2216346199247487646L;
        this.f27931g = -7364697282686394994L;
        this.f27932h = 65953792586715988L;
        this.f27933i = -816286391624063116L;
        this.f27934j = 4512832404995164602L;
        this.f27935k = -5033199132376557362L;
        this.f27936l = -124578254951840548L;
        c((byte) 83);
        c((byte) 72);
        c((byte) 65);
        c((byte) 45);
        c((byte) 53);
        c((byte) 49);
        c((byte) 50);
        c((byte) 47);
        if (i12 <= 100) {
            if (i12 > 10) {
            }
            c((byte) (i12 + 48));
            l();
            this.f27762q = this.f27929e;
            this.f27763r = this.f27930f;
            this.f27764s = this.f27931g;
            this.f27765t = this.f27932h;
            this.f27766u = this.f27933i;
            this.f27767v = this.f27934j;
            this.f27768w = this.f27935k;
            this.f27769x = this.f27936l;
            b();
        }
        c((byte) ((i12 / 100) + 48));
        i12 %= 100;
        c((byte) ((i12 / 10) + 48));
        i12 %= 10;
        c((byte) (i12 + 48));
        l();
        this.f27762q = this.f27929e;
        this.f27763r = this.f27930f;
        this.f27764s = this.f27931g;
        this.f27765t = this.f27932h;
        this.f27766u = this.f27933i;
        this.f27767v = this.f27934j;
        this.f27768w = this.f27935k;
        this.f27769x = this.f27936l;
        b();
    }

    public I4(I4 i10) {
        super(i10);
        this.f27761p = i10.f27761p;
        e(i10);
    }

    public static void n(int i10, int i11, long j10, byte[] bArr) {
        if (i11 <= 0) {
            return;
        }
        int i12 = (int) (j10 >>> 32);
        int iMin = Math.min(4, i11);
        while (true) {
            iMin--;
            if (iMin < 0) {
                break;
            } else {
                bArr[i10 + iMin] = (byte) (i12 >>> ((3 - iMin) * 8));
            }
        }
        if (i11 <= 4) {
            return;
        }
        int i13 = (int) (j10 & KeyboardMap.kValueMask);
        int i14 = i10 + 4;
        int iMin2 = Math.min(4, i11 - 4);
        while (true) {
            iMin2--;
            if (iMin2 < 0) {
                return;
            } else {
                bArr[i14 + iMin2] = (byte) (i13 >>> ((3 - iMin2) * 8));
            }
        }
    }

    @Override // p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        l();
        long j10 = this.f27929e;
        int i11 = this.f27761p;
        n(i10, i11, j10, bArr);
        n(i10 + 8, i11 - 8, this.f27930f, bArr);
        n(i10 + 16, i11 - 16, this.f27931g, bArr);
        n(i10 + 24, i11 - 24, this.f27932h, bArr);
        n(i10 + 32, i11 - 32, this.f27933i, bArr);
        n(i10 + 40, i11 - 40, this.f27934j, bArr);
        n(i10 + 48, i11 - 48, this.f27935k, bArr);
        n(i10 + 56, i11 - 56, this.f27936l, bArr);
        b();
        return i11;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA-512/" + Integer.toString(this.f27761p * 8);
    }

    @Override // p107gc.Q, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f27929e = this.f27762q;
        this.f27930f = this.f27763r;
        this.f27931g = this.f27764s;
        this.f27932h = this.f27765t;
        this.f27933i = this.f27766u;
        this.f27934j = this.f27767v;
        this.f27935k = this.f27768w;
        this.f27936l = this.f27769x;
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new I4(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return this.f27761p;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        I4 i10 = (I4) o10;
        if (this.f27761p != i10.f27761p) {
            throw new V1("digestLength inappropriate in other");
        }
        g(i10);
        this.f27762q = i10.f27762q;
        this.f27763r = i10.f27763r;
        this.f27764s = i10.f27764s;
        this.f27765t = i10.f27765t;
        this.f27766u = i10.f27766u;
        this.f27767v = i10.f27767v;
        this.f27768w = i10.f27768w;
        this.f27769x = i10.f27769x;
    }
}
