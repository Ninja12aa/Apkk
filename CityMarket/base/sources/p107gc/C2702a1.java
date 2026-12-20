package p107gc;

import Dc.a;
import I8.AbstractC0635c;
import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: renamed from: gc.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2702a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D0 f28132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f28134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f28135i;

    public C2702a1(H h10) {
        this(h10, h10.c() * 8);
    }

    public C2702a1(H h10, int i10) {
        int i11;
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        if (i10 > h10.c() * 8) {
            throw new IllegalArgumentException("MAC size must be less or equal to " + (h10.c() * 8));
        }
        this.f28132f = new D0(h10);
        this.f28133g = i10 / 8;
        int iC = h10.c() * 8;
        switch (iC) {
            case 64:
            case 320:
                i11 = 27;
                break;
            case 128:
            case 192:
                i11 = 135;
                break;
            case 160:
                i11 = 45;
                break;
            case 224:
                i11 = 777;
                break;
            case 256:
                i11 = 1061;
                break;
            case 384:
                i11 = 4109;
                break;
            case 448:
                i11 = 2129;
                break;
            case 512:
                i11 = 293;
                break;
            case 768:
                i11 = 655377;
                break;
            case 1024:
                i11 = 524355;
                break;
            case 2048:
                i11 = 548865;
                break;
            default:
                throw new IllegalArgumentException(a.k(iC, "Unknown block size for CMAC: "));
        }
        byte[] bArr = new byte[4];
        AbstractC0635c.h(i11, 0, bArr);
        this.f28127a = bArr;
        this.f28129c = new byte[h10.c()];
        this.f28130d = new byte[h10.c()];
        this.f28128b = new byte[h10.c()];
        this.f28131e = 0;
    }

    public final int a(byte[] bArr) {
        byte[] bArr2;
        D0 d10 = this.f28132f;
        int iC = d10.f27657e.c();
        int i10 = this.f28131e;
        byte[] bArr3 = this.f28130d;
        if (i10 == iC) {
            bArr2 = this.f28134h;
        } else {
            new C2779n0().a(this.f28131e, bArr3);
            bArr2 = this.f28135i;
        }
        int i11 = 0;
        while (true) {
            byte[] bArr4 = this.f28129c;
            if (i11 >= bArr4.length) {
                d10.a(0, 0, bArr3, bArr4);
                int i12 = this.f28133g;
                System.arraycopy(bArr4, 0, bArr, 0, i12);
                d();
                return i12;
            }
            bArr3[i11] = (byte) (bArr3[i11] ^ bArr2[i11]);
            i11++;
        }
    }

    public final void b(int i10, int i11, byte[] bArr) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        D0 d10 = this.f28132f;
        int iC = d10.f27657e.c();
        int i12 = this.f28131e;
        int i13 = iC - i12;
        byte[] bArr2 = this.f28130d;
        if (i11 > i13) {
            System.arraycopy(bArr, i10, bArr2, i12, i13);
            byte[] bArr3 = this.f28129c;
            d10.a(0, 0, bArr2, bArr3);
            this.f28131e = 0;
            i11 -= i13;
            i10 += i13;
            while (i11 > iC) {
                d10.a(i10, 0, bArr, bArr3);
                i11 -= iC;
                i10 += iC;
            }
        }
        System.arraycopy(bArr, i10, bArr2, this.f28131e, i11);
        this.f28131e += i11;
    }

    public final byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            length--;
            if (length < 0) {
                int i11 = (-i10) & C2606t1.f25309c;
                int length2 = bArr.length - 3;
                byte b10 = bArr2[length2];
                byte[] bArr3 = this.f28127a;
                bArr2[length2] = (byte) (b10 ^ (bArr3[1] & i11));
                int length3 = bArr.length - 2;
                bArr2[length3] = (byte) ((bArr3[2] & i11) ^ bArr2[length3]);
                int length4 = bArr.length - 1;
                bArr2[length4] = (byte) ((i11 & bArr3[3]) ^ bArr2[length4]);
                return bArr2;
            }
            int i12 = bArr[length] & 255;
            bArr2[length] = (byte) (i10 | (i12 << 1));
            i10 = (i12 >>> 7) & 1;
        }
    }

    public final void d() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f28130d;
            if (i10 >= bArr.length) {
                this.f28131e = 0;
                this.f28132f.b();
                return;
            } else {
                bArr[i10] = 0;
                i10++;
            }
        }
    }
}
