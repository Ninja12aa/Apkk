package p107gc;

/* JADX INFO: renamed from: gc.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2720d1 implements InterfaceC2815t1 {
    public C2720d1(byte[] bArr, int i10) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("RC5 key length can be no greater than 255");
        }
        System.arraycopy(bArr, 0, new byte[bArr.length], 0, bArr.length);
    }
}
