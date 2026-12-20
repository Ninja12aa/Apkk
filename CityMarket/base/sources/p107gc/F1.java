package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes3.dex */
public class F1 implements Key, PublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2793p2 f27702a;

    public F1(T t10) {
        D3 d10 = t10.f27980b;
        byte[] bArr = d10.f28249a;
        byte[] bArrD = C2761k0.d(bArr);
        int i10 = d10.f28250b;
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrD[length] = (byte) ((C2606t1.f25309c << i10) & bArrD[length]);
        }
        this.f27702a = new C2793p2(bArrD);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof F1)) {
            return false;
        }
        return C2761k0.c(C2761k0.d(this.f27702a.f28374a), C2761k0.d(((F1) obj).f27702a.f28374a));
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new T(new U(m5.f28349e), C2761k0.d(this.f27702a.f28374a)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return C2761k0.f(C2761k0.d(this.f27702a.f28374a));
    }
}
