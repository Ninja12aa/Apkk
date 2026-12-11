package m2;

import j2.C1467c;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final C1467c f10905a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f10906b;

    public l(C1467c c1467c, byte[] bArr) {
        if (c1467c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f10905a = c1467c;
        this.f10906b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f10905a.equals(lVar.f10905a)) {
            return Arrays.equals(this.f10906b, lVar.f10906b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f10905a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f10906b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f10905a + ", bytes=[...]}";
    }
}
