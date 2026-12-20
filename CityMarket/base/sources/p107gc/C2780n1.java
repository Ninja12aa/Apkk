package p107gc;

/* JADX INFO: renamed from: gc.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2780n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f28353a;

    public C2780n1(C2762k1 c2762k1, byte[][] bArr) {
        if (c2762k1 == null) {
            throw new NullPointerException("params == null");
        }
        if (bArr == null) {
            throw new NullPointerException("publicKey == null");
        }
        for (byte[] bArr2 : bArr) {
            if (bArr2 == null) {
                throw new NullPointerException("publicKey byte array == null");
            }
        }
        if (bArr.length != c2762k1.f28311d) {
            throw new IllegalArgumentException("wrong publicKey size");
        }
        for (byte[] bArr3 : bArr) {
            if (bArr3.length != c2762k1.f28309b) {
                throw new IllegalArgumentException("wrong publicKey format");
            }
        }
        this.f28353a = C2852z2.p(bArr);
    }
}
