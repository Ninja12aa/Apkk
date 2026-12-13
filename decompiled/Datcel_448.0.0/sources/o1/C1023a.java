package o1;

import java.util.Arrays;
import java.util.Objects;
import v0.C1383z;

/* renamed from: o1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1023a extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14497b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14498c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14499d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f14500e;

    public C1023a(int i9, String str, String str2, byte[] bArr) {
        super("APIC");
        this.f14497b = str;
        this.f14498c = str2;
        this.f14499d = i9;
        this.f14500e = bArr;
    }

    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        c1383z.a(this.f14500e, this.f14499d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1023a.class == obj.getClass()) {
            C1023a c1023a = (C1023a) obj;
            if (this.f14499d == c1023a.f14499d && Objects.equals(this.f14497b, c1023a.f14497b) && Objects.equals(this.f14498c, c1023a.f14498c) && Arrays.equals(this.f14500e, c1023a.f14500e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = (527 + this.f14499d) * 31;
        String str = this.f14497b;
        int hashCode = (i9 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14498c;
        return Arrays.hashCode(this.f14500e) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": mimeType=" + this.f14497b + ", description=" + this.f14498c;
    }
}
