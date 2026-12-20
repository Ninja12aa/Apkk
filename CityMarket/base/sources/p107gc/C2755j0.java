package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: renamed from: gc.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2755j0 implements InterfaceC2747h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f28276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[][][] f28277b;

    public final void a(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i10 = 15; i10 >= 0; i10--) {
            int[][][] iArr2 = this.f28277b;
            int i11 = i10 + i10;
            int[][] iArr3 = iArr2[i11];
            byte b10 = bArr[i10];
            int[] iArr4 = iArr3[b10 & 15];
            int i12 = iArr[0] ^ iArr4[0];
            iArr[0] = i12;
            int i13 = iArr[1] ^ iArr4[1];
            iArr[1] = i13;
            int i14 = iArr[2] ^ iArr4[2];
            iArr[2] = i14;
            int i15 = iArr[3] ^ iArr4[3];
            iArr[3] = i15;
            int[] iArr5 = iArr2[i11 + 1][(b10 & 240) >>> 4];
            iArr[0] = iArr5[0] ^ i12;
            iArr[1] = iArr5[1] ^ i13;
            iArr[2] = iArr5[2] ^ i14;
            iArr[3] = iArr5[3] ^ i15;
        }
        AbstractC0635c.k(iArr, bArr);
    }
}
