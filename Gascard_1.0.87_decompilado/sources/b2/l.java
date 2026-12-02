package b2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Y1.c f6215a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f6216b;

    public l(Y1.c cVar, byte[] bArr) {
        if (cVar != null) {
            if (bArr != null) {
                this.f6215a = cVar;
                this.f6216b = bArr;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!this.f6215a.equals(lVar.f6215a)) {
            return false;
        }
        return Arrays.equals(this.f6216b, lVar.f6216b);
    }

    public final int hashCode() {
        return ((this.f6215a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6216b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f6215a + ", bytes=[...]}";
    }
}
