package a1;

import org.apache.tika.fork.ForkServer;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8278a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f8279b;

    /* renamed from: c, reason: collision with root package name */
    public int f8280c;

    /* renamed from: d, reason: collision with root package name */
    public int f8281d;

    /* renamed from: e, reason: collision with root package name */
    public int f8282e;

    public K() {
        this.f8278a = 1;
        this.f8279b = AbstractC1527v.f17732b;
    }

    public void a() {
        int i9;
        int i10;
        switch (this.f8278a) {
            case 1:
                int i11 = this.f8280c;
                AbstractC1506a.i(i11 >= 0 && (i11 < (i9 = this.f8282e) || (i11 == i9 && this.f8281d == 0)));
                break;
            default:
                int i12 = this.f8281d;
                AbstractC1506a.i(i12 >= 0 && (i12 < (i10 = this.f8280c) || (i12 == i10 && this.f8282e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f8282e - this.f8280c) * 8) - this.f8281d;
    }

    public void c() {
        if (this.f8281d == 0) {
            return;
        }
        this.f8281d = 0;
        this.f8280c++;
        a();
    }

    public boolean d(int i9) {
        int i10 = this.f8281d;
        int i11 = i9 / 8;
        int i12 = i10 + i11;
        int i13 = (this.f8282e + i9) - (i11 * 8);
        if (i13 > 7) {
            i12++;
            i13 -= 8;
        }
        while (true) {
            i10++;
            if (i10 > i12 || i12 >= this.f8280c) {
                break;
            }
            if (r(i10)) {
                i12++;
                i10 += 2;
            }
        }
        int i14 = this.f8280c;
        if (i12 >= i14) {
            return i12 == i14 && i13 == 0;
        }
        return true;
    }

    public boolean e() {
        int i9 = this.f8281d;
        int i10 = this.f8282e;
        int i11 = 0;
        while (this.f8281d < this.f8280c && !h()) {
            i11++;
        }
        boolean z8 = this.f8281d == this.f8280c;
        this.f8281d = i9;
        this.f8282e = i10;
        return !z8 && d((i11 * 2) + 1);
    }

    public int f() {
        AbstractC1506a.i(this.f8281d == 0);
        return this.f8280c;
    }

    public int g() {
        return (this.f8280c * 8) + this.f8281d;
    }

    public boolean h() {
        switch (this.f8278a) {
            case 0:
                boolean z8 = (((this.f8279b[this.f8281d] & ForkServer.ERROR) >> this.f8282e) & 1) == 1;
                t(1);
                return z8;
            case 1:
                boolean z9 = (this.f8279b[this.f8280c] & (128 >> this.f8281d)) != 0;
                s();
                return z9;
            default:
                boolean z10 = (this.f8279b[this.f8281d] & (128 >> this.f8282e)) != 0;
                s();
                return z10;
        }
    }

    public int i(int i9) {
        switch (this.f8278a) {
            case 0:
                int i10 = this.f8281d;
                int min = Math.min(i9, 8 - this.f8282e);
                int i11 = i10 + 1;
                byte[] bArr = this.f8279b;
                int i12 = ((bArr[i10] & ForkServer.ERROR) >> this.f8282e) & (255 >> (8 - min));
                while (min < i9) {
                    i12 |= (bArr[i11] & ForkServer.ERROR) << min;
                    min += 8;
                    i11++;
                }
                int i13 = i12 & ((-1) >>> (32 - i9));
                t(i9);
                return i13;
            case 1:
                if (i9 == 0) {
                    return 0;
                }
                this.f8281d += i9;
                int i14 = 0;
                while (true) {
                    int i15 = this.f8281d;
                    if (i15 <= 8) {
                        byte[] bArr2 = this.f8279b;
                        int i16 = this.f8280c;
                        int i17 = ((-1) >>> (32 - i9)) & (i14 | ((bArr2[i16] & ForkServer.ERROR) >> (8 - i15)));
                        if (i15 == 8) {
                            this.f8281d = 0;
                            this.f8280c = i16 + 1;
                        }
                        a();
                        return i17;
                    }
                    int i18 = i15 - 8;
                    this.f8281d = i18;
                    byte[] bArr3 = this.f8279b;
                    int i19 = this.f8280c;
                    this.f8280c = i19 + 1;
                    i14 |= (bArr3[i19] & ForkServer.ERROR) << i18;
                }
            default:
                this.f8282e += i9;
                int i20 = 0;
                while (true) {
                    int i21 = this.f8282e;
                    if (i21 <= 8) {
                        byte[] bArr4 = this.f8279b;
                        int i22 = this.f8281d;
                        int i23 = ((-1) >>> (32 - i9)) & (i20 | ((bArr4[i22] & ForkServer.ERROR) >> (8 - i21)));
                        if (i21 == 8) {
                            this.f8282e = 0;
                            this.f8281d = i22 + (r(i22 + 1) ? 2 : 1);
                        }
                        a();
                        return i23;
                    }
                    int i24 = i21 - 8;
                    this.f8282e = i24;
                    byte[] bArr5 = this.f8279b;
                    int i25 = this.f8281d;
                    i20 |= (bArr5[i25] & ForkServer.ERROR) << i24;
                    if (!r(i25 + 1)) {
                        r3 = 1;
                    }
                    this.f8281d = i25 + r3;
                }
        }
    }

    public void j(byte[] bArr, int i9) {
        int i10 = i9 >> 3;
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr2 = this.f8279b;
            int i12 = this.f8280c;
            int i13 = i12 + 1;
            this.f8280c = i13;
            byte b9 = bArr2[i12];
            int i14 = this.f8281d;
            byte b10 = (byte) (b9 << i14);
            bArr[i11] = b10;
            bArr[i11] = (byte) (((255 & bArr2[i13]) >> (8 - i14)) | b10);
        }
        int i15 = i9 & 7;
        if (i15 == 0) {
            return;
        }
        byte b11 = (byte) (bArr[i10] & (255 >> i15));
        bArr[i10] = b11;
        int i16 = this.f8281d;
        if (i16 + i15 > 8) {
            byte[] bArr3 = this.f8279b;
            int i17 = this.f8280c;
            this.f8280c = i17 + 1;
            bArr[i10] = (byte) (b11 | ((bArr3[i17] & ForkServer.ERROR) << i16));
            this.f8281d = i16 - 8;
        }
        int i18 = this.f8281d + i15;
        this.f8281d = i18;
        byte[] bArr4 = this.f8279b;
        int i19 = this.f8280c;
        bArr[i10] = (byte) (((byte) (((255 & bArr4[i19]) >> (8 - i18)) << (8 - i15))) | bArr[i10]);
        if (i18 == 8) {
            this.f8281d = 0;
            this.f8280c = i19 + 1;
        }
        a();
    }

    public long k(int i9) {
        if (i9 <= 32) {
            int i10 = i(i9);
            String str = AbstractC1527v.f17731a;
            return 4294967295L & i10;
        }
        int i11 = i(i9 - 32);
        int i12 = i(32);
        String str2 = AbstractC1527v.f17731a;
        return (4294967295L & i12) | ((i11 & 4294967295L) << 32);
    }

    public void l(byte[] bArr, int i9) {
        AbstractC1506a.i(this.f8281d == 0);
        System.arraycopy(this.f8279b, this.f8280c, bArr, 0, i9);
        this.f8280c += i9;
        a();
    }

    public int m() {
        int i9 = 0;
        while (!h()) {
            i9++;
        }
        return ((1 << i9) - 1) + (i9 > 0 ? i(i9) : 0);
    }

    public int n() {
        int m = m();
        return ((m + 1) / 2) * (m % 2 == 0 ? -1 : 1);
    }

    public void o(C1521p c1521p) {
        p(c1521p.f17717a, c1521p.f17719c);
        q(c1521p.f17718b * 8);
    }

    public void p(byte[] bArr, int i9) {
        this.f8279b = bArr;
        this.f8280c = 0;
        this.f8281d = 0;
        this.f8282e = i9;
    }

    public void q(int i9) {
        int i10 = i9 / 8;
        this.f8280c = i10;
        this.f8281d = i9 - (i10 * 8);
        a();
    }

    public boolean r(int i9) {
        if (2 > i9 || i9 >= this.f8280c) {
            return false;
        }
        byte[] bArr = this.f8279b;
        return bArr[i9] == 3 && bArr[i9 + (-2)] == 0 && bArr[i9 - 1] == 0;
    }

    public void s() {
        switch (this.f8278a) {
            case 1:
                int i9 = this.f8281d + 1;
                this.f8281d = i9;
                if (i9 == 8) {
                    this.f8281d = 0;
                    this.f8280c++;
                }
                a();
                break;
            default:
                int i10 = this.f8282e + 1;
                this.f8282e = i10;
                if (i10 == 8) {
                    this.f8282e = 0;
                    int i11 = this.f8281d;
                    this.f8281d = i11 + (r(i11 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void t(int i9) {
        int i10;
        switch (this.f8278a) {
            case 0:
                int i11 = i9 / 8;
                int i12 = this.f8281d + i11;
                this.f8281d = i12;
                int i13 = (i9 - (i11 * 8)) + this.f8282e;
                this.f8282e = i13;
                boolean z8 = true;
                if (i13 > 7) {
                    this.f8281d = i12 + 1;
                    this.f8282e = i13 - 8;
                }
                int i14 = this.f8281d;
                if (i14 < 0 || (i14 >= (i10 = this.f8280c) && (i14 != i10 || this.f8282e != 0))) {
                    z8 = false;
                }
                AbstractC1506a.i(z8);
                break;
            case 1:
                int i15 = i9 / 8;
                int i16 = this.f8280c + i15;
                this.f8280c = i16;
                int i17 = (i9 - (i15 * 8)) + this.f8281d;
                this.f8281d = i17;
                if (i17 > 7) {
                    this.f8280c = i16 + 1;
                    this.f8281d = i17 - 8;
                }
                a();
                break;
            default:
                int i18 = this.f8281d;
                int i19 = i9 / 8;
                int i20 = i18 + i19;
                this.f8281d = i20;
                int i21 = (i9 - (i19 * 8)) + this.f8282e;
                this.f8282e = i21;
                if (i21 > 7) {
                    this.f8281d = i20 + 1;
                    this.f8282e = i21 - 8;
                }
                while (true) {
                    i18++;
                    if (i18 > this.f8281d) {
                        a();
                        break;
                    } else if (r(i18)) {
                        this.f8281d++;
                        i18 += 2;
                    }
                }
        }
    }

    public void u(int i9) {
        AbstractC1506a.i(this.f8281d == 0);
        this.f8280c += i9;
        a();
    }

    public K(byte[] bArr) {
        this.f8278a = 0;
        this.f8279b = bArr;
        this.f8280c = bArr.length;
    }

    public K(byte[] bArr, int i9, int i10) {
        this.f8278a = 3;
        this.f8279b = bArr;
        this.f8281d = i9;
        this.f8280c = i10;
        this.f8282e = 0;
        a();
    }

    public K(byte[] bArr, int i9) {
        this.f8278a = 1;
        this.f8279b = bArr;
        this.f8282e = i9;
    }

    public K(int i9, int i10) {
        this.f8278a = 2;
        this.f8280c = i9;
        this.f8281d = i10;
        this.f8279b = new byte[(i10 * 2) - 1];
        this.f8282e = 0;
    }
}
