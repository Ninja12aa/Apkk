package HTTPClient;

import com.genexus.android.websockets.WebSocketClient;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
class c0 {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f68c = {UnsignedBytes.MAX_POWER_OF_TWO, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: a, reason: collision with root package name */
    private d0 f69a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f70b;

    public c0() {
        this.f69a = new d0();
    }

    private static final int a(int i10, int i11, int i12, int i13, int i14, int i15) {
        return g(i10 + (((~i11) & i13) | (i12 & i11)) + i14, i15);
    }

    private static final int b(int i10, int i11, int i12, int i13, int i14, int i15) {
        return g(i10 + ((i11 & i13) | (i11 & i12) | (i12 & i13)) + i14 + 1518500249, i15);
    }

    private static final int c(int i10, int i11, int i12, int i13, int i14, int i15) {
        return g(i10 + ((i11 ^ i12) ^ i13) + i14 + 1859775393, i15);
    }

    private static final int[] d(byte[] bArr, int i10, int i11) {
        int i12 = i11 >>> 2;
        int[] iArr = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10] & UnsignedBytes.MAX_VALUE);
            int i15 = i10 + 3;
            int i16 = i14 | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16);
            i10 += 4;
            iArr[i13] = i16 | ((bArr[i15] & UnsignedBytes.MAX_VALUE) << 24);
        }
        return iArr;
    }

    private static final byte[] e(int[] iArr, int i10, int i11) {
        int i12 = i11 << 2;
        byte[] bArr = new byte[i12];
        int i13 = 0;
        while (i13 < i12) {
            int i14 = iArr[i10];
            bArr[i13] = (byte) (i14 & j3.f23711c);
            bArr[i13 + 1] = (byte) ((i14 >> 8) & j3.f23711c);
            int i15 = i13 + 3;
            bArr[i13 + 2] = (byte) ((i14 >> 16) & j3.f23711c);
            i13 += 4;
            bArr[i15] = (byte) ((i14 >> 24) & j3.f23711c);
            i10++;
        }
        return bArr;
    }

    private static final int g(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private void h(byte[] bArr, int i10) {
        int[] iArr = this.f69a.f77a;
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int[] d10 = d(bArr, i10, 64);
        int a10 = a(i11, i12, i13, i14, d10[0], 3);
        int a11 = a(i14, a10, i12, i13, d10[1], 7);
        int a12 = a(i13, a11, a10, i12, d10[2], 11);
        int a13 = a(i12, a12, a11, a10, d10[3], 19);
        int a14 = a(a10, a13, a12, a11, d10[4], 3);
        int a15 = a(a11, a14, a13, a12, d10[5], 7);
        int a16 = a(a12, a15, a14, a13, d10[6], 11);
        int a17 = a(a13, a16, a15, a14, d10[7], 19);
        int a18 = a(a14, a17, a16, a15, d10[8], 3);
        int a19 = a(a15, a18, a17, a16, d10[9], 7);
        int a20 = a(a16, a19, a18, a17, d10[10], 11);
        int a21 = a(a17, a20, a19, a18, d10[11], 19);
        int a22 = a(a18, a21, a20, a19, d10[12], 3);
        int a23 = a(a19, a22, a21, a20, d10[13], 7);
        int a24 = a(a20, a23, a22, a21, d10[14], 11);
        int a25 = a(a21, a24, a23, a22, d10[15], 19);
        int b10 = b(a22, a25, a24, a23, d10[0], 3);
        int b11 = b(a23, b10, a25, a24, d10[4], 5);
        int b12 = b(a24, b11, b10, a25, d10[8], 9);
        int b13 = b(a25, b12, b11, b10, d10[12], 13);
        int b14 = b(b10, b13, b12, b11, d10[1], 3);
        int b15 = b(b11, b14, b13, b12, d10[5], 5);
        int b16 = b(b12, b15, b14, b13, d10[9], 9);
        int b17 = b(b13, b16, b15, b14, d10[13], 13);
        int b18 = b(b14, b17, b16, b15, d10[2], 3);
        int b19 = b(b15, b18, b17, b16, d10[6], 5);
        int b20 = b(b16, b19, b18, b17, d10[10], 9);
        int b21 = b(b17, b20, b19, b18, d10[14], 13);
        int b22 = b(b18, b21, b20, b19, d10[3], 3);
        int b23 = b(b19, b22, b21, b20, d10[7], 5);
        int b24 = b(b20, b23, b22, b21, d10[11], 9);
        int b25 = b(b21, b24, b23, b22, d10[15], 13);
        int c10 = c(b22, b25, b24, b23, d10[0], 3);
        int c11 = c(b23, c10, b25, b24, d10[8], 9);
        int c12 = c(b24, c11, c10, b25, d10[4], 11);
        int c13 = c(b25, c12, c11, c10, d10[12], 15);
        int c14 = c(c10, c13, c12, c11, d10[2], 3);
        int c15 = c(c11, c14, c13, c12, d10[10], 9);
        int c16 = c(c12, c15, c14, c13, d10[6], 11);
        int c17 = c(c13, c16, c15, c14, d10[14], 15);
        int c18 = c(c14, c17, c16, c15, d10[1], 3);
        int c19 = c(c15, c18, c17, c16, d10[9], 9);
        int c20 = c(c16, c19, c18, c17, d10[5], 11);
        int c21 = c(c17, c20, c19, c18, d10[13], 15);
        int c22 = c(c18, c21, c20, c19, d10[3], 3);
        int c23 = c(c19, c22, c21, c20, d10[11], 9);
        int c24 = c(c20, c23, c22, c21, d10[7], 11);
        int c25 = c(c21, c24, c23, c22, d10[15], 15);
        int[] iArr2 = this.f69a.f77a;
        iArr2[0] = iArr2[0] + c22;
        iArr2[1] = iArr2[1] + c25;
        iArr2[2] = iArr2[2] + c24;
        iArr2[3] = iArr2[3] + c23;
    }

    public byte[] f() {
        byte[] bArr = this.f70b;
        if (bArr != null) {
            return bArr;
        }
        long j10 = this.f69a.f78b;
        int[] iArr = {(int) j10, (int) (j10 >> 32)};
        int i10 = (int) ((j10 >>> 3) & 63);
        j(f68c, 0, i10 < 56 ? 56 - i10 : 120 - i10);
        j(e(iArr, 0, 2), 0, 8);
        byte[] e10 = e(this.f69a.f77a, 0, 4);
        this.f70b = e10;
        return e10;
    }

    public void i(byte[] bArr) {
        j(bArr, 0, bArr.length);
    }

    public void j(byte[] bArr, int i10, int i11) {
        if (this.f70b != null) {
            throw new IllegalStateException("Hash already terminated");
        }
        d0 d0Var = this.f69a;
        long j10 = d0Var.f78b;
        int i12 = (int) ((j10 >>> 3) & 63);
        int i13 = 64 - i12;
        d0Var.f78b = j10 + (i11 << 3);
        if (i11 >= i13) {
            System.arraycopy(bArr, i10, d0Var.f79c, i12, i13);
            i12 = 0;
            h(this.f69a.f79c, 0);
            int i14 = i11 + i10;
            i10 += i13;
            while (i10 < i14 - 63) {
                h(bArr, i10);
                i10 += 64;
            }
            i11 = i14 - i10;
        }
        System.arraycopy(bArr, i10, this.f69a.f79c, i12, i11);
    }

    public String toString() {
        byte[] f10 = f();
        StringBuffer stringBuffer = new StringBuffer(f10.length * 2);
        for (byte b10 : f10) {
            int i10 = b10 & UnsignedBytes.MAX_VALUE;
            if (i10 < 16) {
                stringBuffer.append(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
            }
            stringBuffer.append(Integer.toString(i10, 16));
        }
        return stringBuffer.toString();
    }

    public c0(byte[] bArr) {
        this();
        i(bArr);
    }
}
