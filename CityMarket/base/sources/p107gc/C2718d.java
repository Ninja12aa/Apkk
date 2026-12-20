package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2718d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2821u1 f28169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2821u1 f28170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2826v0 f28171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SecureRandom f28172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28174f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28175g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28176h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f28177i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f28178j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f28179k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final byte f28180l;

    public C2718d(InterfaceC2826v0 interfaceC2826v0, InterfaceC2821u1 interfaceC2821u1, InterfaceC2821u1 interfaceC2821u2, int i10, byte b10) {
        this.f28171c = interfaceC2826v0;
        this.f28169a = interfaceC2821u1;
        this.f28170b = interfaceC2821u2;
        int iD = interfaceC2821u1.d();
        this.f28173e = iD;
        this.f28174f = interfaceC2821u2.d();
        this.f28175g = i10;
        this.f28177i = new byte[i10];
        this.f28178j = new byte[i10 + 8 + iD];
        this.f28180l = b10;
    }

    public static void a(int i10, byte[] bArr) {
        bArr[0] = (byte) (i10 >>> 24);
        bArr[1] = (byte) (i10 >>> 16);
        bArr[2] = (byte) (i10 >>> 8);
        bArr[3] = (byte) i10;
    }

    public static void c(byte[] bArr) {
        for (int i10 = 0; i10 != bArr.length; i10++) {
            bArr[i10] = 0;
        }
    }

    public final void b(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        InterfaceC2815t1 interfaceC2815t2;
        W1 w10;
        if (interfaceC2815t1 instanceof C2843y) {
            C2843y c2843y = (C2843y) interfaceC2815t1;
            interfaceC2815t2 = c2843y.f28515b;
            this.f28172d = c2843y.f28514a;
        } else {
            if (z10) {
                this.f28172d = new SecureRandom();
            }
            interfaceC2815t2 = interfaceC2815t1;
        }
        boolean z11 = interfaceC2815t2 instanceof C2839x1;
        InterfaceC2826v0 interfaceC2826v0 = this.f28171c;
        if (z11) {
            ((C2839x1) interfaceC2815t2).getClass();
            ((C2803r1) interfaceC2826v0).a(z10, interfaceC2815t1);
            w10 = null;
        } else {
            ((C2803r1) interfaceC2826v0).a(z10, interfaceC2815t2);
            w10 = (W1) interfaceC2815t2;
        }
        int iBitLength = w10.f28062a.bitLength();
        int i10 = iBitLength - 1;
        this.f28176h = i10;
        if (i10 < (this.f28175g * 8) + (this.f28173e * 8) + 9) {
            throw new IllegalArgumentException("key too small for specified hash and salt lengths");
        }
        this.f28179k = new byte[(iBitLength + 6) / 8];
        this.f28169a.b();
    }

    public final byte[] d() {
        byte[] bArr = this.f28178j;
        int length = bArr.length;
        int i10 = this.f28173e;
        int i11 = this.f28175g;
        InterfaceC2821u1 interfaceC2821u1 = this.f28169a;
        interfaceC2821u1.a((length - i10) - i11, bArr);
        byte[] bArr2 = this.f28177i;
        if (i11 != 0) {
            this.f28172d.nextBytes(bArr2);
            System.arraycopy(bArr2, 0, bArr, bArr.length - i11, i11);
        }
        byte[] bArr3 = new byte[i10];
        interfaceC2821u1.b(0, bArr.length, bArr);
        interfaceC2821u1.a(0, bArr3);
        byte[] bArr4 = this.f28179k;
        bArr4[(((bArr4.length - i11) - 1) - i10) - 1] = 1;
        System.arraycopy(bArr2, 0, bArr4, ((bArr4.length - i11) - i10) - 1, i11);
        byte[] bArrE = e(0, bArr3, i10, (this.f28179k.length - i10) - 1);
        for (int i12 = 0; i12 != bArrE.length; i12++) {
            byte[] bArr5 = this.f28179k;
            bArr5[i12] = (byte) (bArr5[i12] ^ bArrE[i12]);
        }
        byte[] bArr6 = this.f28179k;
        bArr6[0] = (byte) (bArr6[0] & (C2606t1.f25309c >> ((bArr6.length * 8) - this.f28176h)));
        System.arraycopy(bArr3, 0, bArr6, (bArr6.length - i10) - 1, i10);
        byte[] bArr7 = this.f28179k;
        bArr7[bArr7.length - 1] = this.f28180l;
        byte[] bArrB = ((C2803r1) this.f28171c).b(bArr7.length, bArr7);
        c(this.f28179k);
        return bArrB;
    }

    public final byte[] e(int i10, byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        int i13 = this.f28174f;
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = new byte[4];
        InterfaceC2821u1 interfaceC2821u1 = this.f28170b;
        interfaceC2821u1.b();
        int i14 = 0;
        while (i14 < i12 / i13) {
            a(i14, bArr4);
            interfaceC2821u1.b(i10, i11, bArr);
            interfaceC2821u1.b(0, 4, bArr4);
            interfaceC2821u1.a(0, bArr3);
            System.arraycopy(bArr3, 0, bArr2, i14 * i13, i13);
            i14++;
        }
        int i15 = i13 * i14;
        if (i15 < i12) {
            a(i14, bArr4);
            interfaceC2821u1.b(i10, i11, bArr);
            interfaceC2821u1.b(0, 4, bArr4);
            interfaceC2821u1.a(0, bArr3);
            System.arraycopy(bArr3, 0, bArr2, i15, i12 - i15);
        }
        return bArr2;
    }
}
