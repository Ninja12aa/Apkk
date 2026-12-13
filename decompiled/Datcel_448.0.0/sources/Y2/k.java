package Y2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final V2.c f7873a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7874b;

    public k(V2.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f7873a = cVar;
        this.f7874b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f7873a.equals(kVar.f7873a)) {
            return Arrays.equals(this.f7874b, kVar.f7874b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f7873a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f7874b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f7873a + ", bytes=[...]}";
    }
}
