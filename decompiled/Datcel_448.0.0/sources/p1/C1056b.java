package p1;

import java.util.Locale;
import java.util.Objects;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: p1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1056b {

    /* renamed from: a, reason: collision with root package name */
    public final long f14902a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14903b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14904c;

    public C1056b(int i9, long j9, long j10) {
        AbstractC1506a.c(j9 < j10);
        this.f14902a = j9;
        this.f14903b = j10;
        this.f14904c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1056b.class == obj.getClass()) {
            C1056b c1056b = (C1056b) obj;
            if (this.f14902a == c1056b.f14902a && this.f14903b == c1056b.f14903b && this.f14904c == c1056b.f14904c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f14902a), Long.valueOf(this.f14903b), Integer.valueOf(this.f14904c));
    }

    public final String toString() {
        String str = AbstractC1527v.f17731a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + this.f14902a + ", endTimeMs=" + this.f14903b + ", speedDivisor=" + this.f14904c;
    }
}
