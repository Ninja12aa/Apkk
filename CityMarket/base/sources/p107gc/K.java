package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class K implements InterfaceC2815t1 {
    public K(InterfaceC2815t1 interfaceC2815t1, byte[] bArr) {
        this(interfaceC2815t1, bArr, 0, bArr.length);
    }

    public K(InterfaceC2815t1 interfaceC2815t1, byte[] bArr, int i10, int i11) {
        System.arraycopy(bArr, i10, new byte[i11], 0, i11);
    }
}
