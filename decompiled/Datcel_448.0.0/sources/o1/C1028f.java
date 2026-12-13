package o1;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: o1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028f extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14516b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14517c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14518d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f14519e;

    public C1028f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f14516b = str;
        this.f14517c = str2;
        this.f14518d = str3;
        this.f14519e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1028f.class == obj.getClass()) {
            C1028f c1028f = (C1028f) obj;
            if (Objects.equals(this.f14516b, c1028f.f14516b) && Objects.equals(this.f14517c, c1028f.f14517c) && Objects.equals(this.f14518d, c1028f.f14518d) && Arrays.equals(this.f14519e, c1028f.f14519e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f14516b;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f14517c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f14518d;
        return Arrays.hashCode(this.f14519e) + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // o1.j
    public final String toString() {
        return this.f14525a + ": mimeType=" + this.f14516b + ", filename=" + this.f14517c + ", description=" + this.f14518d;
    }
}
