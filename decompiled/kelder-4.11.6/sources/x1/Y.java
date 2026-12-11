package x1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12490a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12491b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f12492c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f12493d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f12494e;

    public Y(byte[] bArr, long j, Long l6, Long l7, Long l8) {
        this.f12490a = bArr;
        this.f12491b = j;
        this.f12492c = l6;
        this.f12493d = l7;
        this.f12494e = l8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y)) {
            return false;
        }
        Y y6 = (Y) obj;
        return kotlin.jvm.internal.l.a(this.f12490a, y6.f12490a) && this.f12491b == y6.f12491b && kotlin.jvm.internal.l.a(this.f12492c, y6.f12492c) && kotlin.jvm.internal.l.a(this.f12493d, y6.f12493d) && kotlin.jvm.internal.l.a(this.f12494e, y6.f12494e);
    }

    public final int hashCode() {
        int hashCode = (Long.hashCode(this.f12491b) + (Arrays.hashCode(this.f12490a) * 31)) * 31;
        Long l6 = this.f12492c;
        int hashCode2 = (hashCode + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.f12493d;
        int hashCode3 = (hashCode2 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Long l8 = this.f12494e;
        return hashCode3 + (l8 != null ? l8.hashCode() : 0);
    }

    public final String toString() {
        return "PlaneWrapper(bytes=" + Arrays.toString(this.f12490a) + ", bytesPerRow=" + this.f12491b + ", bytesPerPixel=" + this.f12492c + ", width=" + this.f12493d + ", height=" + this.f12494e + ')';
    }
}
