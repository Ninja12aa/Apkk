package o1;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class n extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14535b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f14536c;

    public n(String str, byte[] bArr) {
        super("PRIV");
        this.f14535b = str;
        this.f14536c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (Objects.equals(this.f14535b, nVar.f14535b) && Arrays.equals(this.f14536c, nVar.f14536c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14535b;
        return Arrays.hashCode(this.f14536c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": owner=" + this.f14535b;
    }
}
