package com.bumptech.glide.gifdecoder;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private ByteBuffer f5919b;

    /* renamed from: c, reason: collision with root package name */
    private b f5920c;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f5918a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    private int f5921d = 0;

    private boolean b() {
        if (this.f5920c.f5906b != 0) {
            return true;
        }
        return false;
    }

    private int d() {
        try {
            return this.f5919b.get() & 255;
        } catch (Exception unused) {
            this.f5920c.f5906b = 1;
            return 0;
        }
    }

    private void e() {
        boolean z6;
        this.f5920c.f5908d.f5894a = n();
        this.f5920c.f5908d.f5895b = n();
        this.f5920c.f5908d.f5896c = n();
        this.f5920c.f5908d.f5897d = n();
        int d6 = d();
        boolean z7 = false;
        if ((d6 & 128) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        int pow = (int) Math.pow(2.0d, (d6 & 7) + 1);
        a aVar = this.f5920c.f5908d;
        if ((d6 & 64) != 0) {
            z7 = true;
        }
        aVar.f5898e = z7;
        if (z6) {
            aVar.f5904k = g(pow);
        } else {
            aVar.f5904k = null;
        }
        this.f5920c.f5908d.f5903j = this.f5919b.position();
        r();
        if (b()) {
            return;
        }
        b bVar = this.f5920c;
        bVar.f5907c++;
        bVar.f5909e.add(bVar.f5908d);
    }

    private void f() {
        int d6 = d();
        this.f5921d = d6;
        if (d6 > 0) {
            int i6 = 0;
            while (true) {
                try {
                    int i7 = this.f5921d;
                    if (i6 < i7) {
                        int i8 = i7 - i6;
                        this.f5919b.get(this.f5918a, i6, i8);
                        i6 += i8;
                    } else {
                        return;
                    }
                } catch (Exception unused) {
                    this.f5920c.f5906b = 1;
                    return;
                }
            }
        }
    }

    private int[] g(int i6) {
        byte[] bArr = new byte[i6 * 3];
        int[] iArr = null;
        try {
            this.f5919b.get(bArr);
            iArr = new int[256];
            int i7 = 0;
            int i8 = 0;
            while (i7 < i6) {
                int i9 = bArr[i8] & 255;
                int i10 = i8 + 2;
                int i11 = bArr[i8 + 1] & 255;
                i8 += 3;
                int i12 = i7 + 1;
                iArr[i7] = (i11 << 8) | (i9 << 16) | (-16777216) | (bArr[i10] & 255);
                i7 = i12;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            this.f5920c.f5906b = 1;
            return iArr;
        }
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i6) {
        boolean z6 = false;
        while (!z6 && !b() && this.f5920c.f5907c <= i6) {
            int d6 = d();
            if (d6 != 33) {
                if (d6 != 44) {
                    if (d6 != 59) {
                        this.f5920c.f5906b = 1;
                    } else {
                        z6 = true;
                    }
                } else {
                    b bVar = this.f5920c;
                    if (bVar.f5908d == null) {
                        bVar.f5908d = new a();
                    }
                    e();
                }
            } else {
                int d7 = d();
                if (d7 != 1) {
                    if (d7 != 249) {
                        if (d7 != 254) {
                            if (d7 != 255) {
                                q();
                            } else {
                                f();
                                StringBuilder sb = new StringBuilder();
                                for (int i7 = 0; i7 < 11; i7++) {
                                    sb.append((char) this.f5918a[i7]);
                                }
                                if (sb.toString().equals("NETSCAPE2.0")) {
                                    m();
                                } else {
                                    q();
                                }
                            }
                        } else {
                            q();
                        }
                    } else {
                        this.f5920c.f5908d = new a();
                        j();
                    }
                } else {
                    q();
                }
            }
        }
    }

    private void j() {
        d();
        int d6 = d();
        a aVar = this.f5920c.f5908d;
        int i6 = (d6 & 28) >> 2;
        aVar.f5900g = i6;
        boolean z6 = true;
        if (i6 == 0) {
            aVar.f5900g = 1;
        }
        if ((d6 & 1) == 0) {
            z6 = false;
        }
        aVar.f5899f = z6;
        int n6 = n();
        if (n6 < 2) {
            n6 = 10;
        }
        a aVar2 = this.f5920c.f5908d;
        aVar2.f5902i = n6 * 10;
        aVar2.f5901h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < 6; i6++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f5920c.f5906b = 1;
            return;
        }
        l();
        if (this.f5920c.f5912h && !b()) {
            b bVar = this.f5920c;
            bVar.f5905a = g(bVar.f5913i);
            b bVar2 = this.f5920c;
            bVar2.f5916l = bVar2.f5905a[bVar2.f5914j];
        }
    }

    private void l() {
        boolean z6;
        this.f5920c.f5910f = n();
        this.f5920c.f5911g = n();
        int d6 = d();
        b bVar = this.f5920c;
        if ((d6 & 128) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        bVar.f5912h = z6;
        bVar.f5913i = (int) Math.pow(2.0d, (d6 & 7) + 1);
        this.f5920c.f5914j = d();
        this.f5920c.f5915k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f5918a;
            if (bArr[0] == 1) {
                this.f5920c.f5917m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f5921d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f5919b.getShort();
    }

    private void o() {
        this.f5919b = null;
        Arrays.fill(this.f5918a, (byte) 0);
        this.f5920c = new b();
        this.f5921d = 0;
    }

    private void q() {
        int d6;
        do {
            d6 = d();
            this.f5919b.position(Math.min(this.f5919b.position() + d6, this.f5919b.limit()));
        } while (d6 > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f5919b = null;
        this.f5920c = null;
    }

    public b c() {
        if (this.f5919b != null) {
            if (b()) {
                return this.f5920c;
            }
            k();
            if (!b()) {
                h();
                b bVar = this.f5920c;
                if (bVar.f5907c < 0) {
                    bVar.f5906b = 1;
                }
            }
            return this.f5920c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public c p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f5919b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.f5919b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
