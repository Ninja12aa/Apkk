package a1;

import java.nio.ByteOrder;
import java.util.Collections;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final int f8388a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8389b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8390c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8391d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8392e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8393f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8394g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8395h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8396i;

    /* renamed from: j, reason: collision with root package name */
    public final long f8397j;

    /* renamed from: k, reason: collision with root package name */
    public final R2.C f8398k;
    public final C1340C l;

    public w(byte[] bArr, int i9) {
        K k2 = new K(bArr, bArr.length);
        k2.q(i9 * 8);
        this.f8388a = k2.i(16);
        this.f8389b = k2.i(16);
        this.f8390c = k2.i(24);
        this.f8391d = k2.i(24);
        int i10 = k2.i(20);
        this.f8392e = i10;
        this.f8393f = d(i10);
        this.f8394g = k2.i(3) + 1;
        int i11 = k2.i(5) + 1;
        this.f8395h = i11;
        this.f8396i = a(i11);
        this.f8397j = k2.k(36);
        this.f8398k = null;
        this.l = null;
    }

    public static int a(int i9) {
        if (i9 == 8) {
            return 1;
        }
        if (i9 == 12) {
            return 2;
        }
        if (i9 == 16) {
            return 4;
        }
        if (i9 == 20) {
            return 5;
        }
        if (i9 != 24) {
            return i9 != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i9) {
        switch (i9) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j9 = this.f8397j;
        if (j9 == 0) {
            return -9223372036854775807L;
        }
        return (j9 * 1000000) / this.f8392e;
    }

    public final C1372o c(byte[] bArr, C1340C c1340c) {
        bArr[4] = Byte.MIN_VALUE;
        int i9 = this.f8391d;
        if (i9 <= 0) {
            i9 = -1;
        }
        C1340C c1340c2 = this.l;
        if (c1340c2 != null) {
            c1340c = c1340c2.b(c1340c);
        }
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("audio/flac");
        c1371n.f16931n = i9;
        c1371n.f16910E = this.f8394g;
        c1371n.f16911F = this.f8392e;
        String str = AbstractC1527v.f17731a;
        c1371n.f16912G = AbstractC1527v.A(this.f8395h, ByteOrder.LITTLE_ENDIAN);
        c1371n.f16933p = Collections.singletonList(bArr);
        c1371n.f16930k = c1340c;
        return new C1372o(c1371n);
    }

    public w(int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j9, R2.C c3, C1340C c1340c) {
        this.f8388a = i9;
        this.f8389b = i10;
        this.f8390c = i11;
        this.f8391d = i12;
        this.f8392e = i13;
        this.f8393f = d(i13);
        this.f8394g = i14;
        this.f8395h = i15;
        this.f8396i = a(i15);
        this.f8397j = j9;
        this.f8398k = c3;
        this.l = c1340c;
    }
}
