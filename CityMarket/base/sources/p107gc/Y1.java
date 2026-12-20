package p107gc;

import java.security.PublicKey;

/* JADX INFO: loaded from: classes3.dex */
public class Y1 implements PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[][] f28098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short[][] f28099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short[] f28100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28101d;

    public Y1(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f28101d = i10;
        this.f28098a = sArr;
        this.f28099b = sArr2;
        this.f28100c = sArr3;
    }

    public Y1(C2811s3 c2811s3) {
        this(c2811s3.f28421d, c2811s3.f28418a, c2811s3.f28419b, c2811s3.f28420c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Y1)) {
            return false;
        }
        Y1 y10 = (Y1) obj;
        if (this.f28101d != y10.f28101d || !C2807s.d(this.f28098a, y10.f28098a)) {
            return false;
        }
        short[][] sArr = y10.f28099b;
        short[][] sArr2 = new short[sArr.length][];
        for (int i10 = 0; i10 != sArr.length; i10++) {
            sArr2[i10] = C2761k0.e(sArr[i10]);
        }
        if (C2807s.d(this.f28099b, sArr2)) {
            return C2807s.c(this.f28100c, C2761k0.e(y10.f28100c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new T(new U(m5.f28345a, E4.f27693a), new C2770l3(this.f28101d, this.f28098a, this.f28099b, this.f28100c)).b("DER");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return C2761k0.g(this.f28100c) + ((C2761k0.a(this.f28099b) + ((C2761k0.a(this.f28098a) + (this.f28101d * 37)) * 37)) * 37);
    }
}
