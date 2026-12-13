package n1;

import java.util.Arrays;
import v0.C1383z;
import v0.InterfaceC1339B;

/* renamed from: n1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1005c implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f14342a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14343b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14344c;

    public C1005c(byte[] bArr, String str, String str2) {
        this.f14342a = bArr;
        this.f14343b = str;
        this.f14344c = str2;
    }

    @Override // v0.InterfaceC1339B
    public final void c(C1383z c1383z) {
        String str = this.f14343b;
        if (str != null) {
            c1383z.f17017a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1005c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f14342a, ((C1005c) obj).f14342a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14342a);
    }

    public final String toString() {
        return "ICY: title=\"" + this.f14343b + "\", url=\"" + this.f14344c + "\", rawMetadata.length=\"" + this.f14342a.length + "\"";
    }
}
