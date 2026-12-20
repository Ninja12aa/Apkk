package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;

/* JADX INFO: renamed from: gc.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2781n2 implements PublicKey, Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4 f28354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n5 f28355b;

    public C2781n2(T t10) {
        this.f28354a = a5.e(t10.f27979a.f27998b).f28140b.f27997a;
        D3 d10 = t10.f27980b;
        byte[] bArr = d10.f28249a;
        byte[] bArrD = C2761k0.d(bArr);
        int i10 = d10.f28250b;
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrD[length] = (byte) ((C2606t1.f25309c << i10) & bArrD[length]);
        }
        this.f28355b = new n5(bArrD);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2781n2)) {
            return false;
        }
        C2781n2 c2781n2 = (C2781n2) obj;
        return this.f28354a.equals(c2781n2.f28354a) && C2761k0.c(C2761k0.d(this.f28355b.f28356a), C2761k0.d(c2781n2.f28355b.f28356a));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new T(new U(m5.f28348d, new a5(new U(this.f28354a))), C2761k0.d(this.f28355b.f28356a)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return (C2761k0.f(C2761k0.d(this.f28355b.f28356a)) * 37) + this.f28354a.f27645a.hashCode();
    }
}
