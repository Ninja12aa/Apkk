package w0;

import java.util.Objects;
import y0.AbstractC1527v;

/* renamed from: w0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1406e {

    /* renamed from: e, reason: collision with root package name */
    public static final C1406e f17237e = new C1406e(-1, -1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f17238a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17239b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17240c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17241d;

    public C1406e(int i9, int i10, int i11) {
        this.f17238a = i9;
        this.f17239b = i10;
        this.f17240c = i11;
        this.f17241d = AbstractC1527v.G(i11) ? AbstractC1527v.r(i11) * i10 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1406e)) {
            return false;
        }
        C1406e c1406e = (C1406e) obj;
        return this.f17238a == c1406e.f17238a && this.f17239b == c1406e.f17239b && this.f17240c == c1406e.f17240c;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f17238a), Integer.valueOf(this.f17239b), Integer.valueOf(this.f17240c));
    }

    public final String toString() {
        return "AudioFormat[sampleRate=" + this.f17238a + ", channelCount=" + this.f17239b + ", encoding=" + this.f17240c + ']';
    }
}
