package C0;

import java.util.Objects;
import y0.AbstractC1506a;

/* renamed from: C0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0009b0 {

    /* renamed from: a, reason: collision with root package name */
    public final S0.J f808a;

    /* renamed from: b, reason: collision with root package name */
    public final long f809b;

    /* renamed from: c, reason: collision with root package name */
    public final long f810c;

    /* renamed from: d, reason: collision with root package name */
    public final long f811d;

    /* renamed from: e, reason: collision with root package name */
    public final long f812e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f813f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f814g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f815h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f816i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f817j;

    public C0009b0(S0.J j9, long j10, long j11, long j12, long j13, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12) {
        boolean z13 = true;
        AbstractC1506a.c(!z12 || z10);
        AbstractC1506a.c(!z11 || z10);
        if (z9 && (z10 || z11 || z12)) {
            z13 = false;
        }
        AbstractC1506a.c(z13);
        this.f808a = j9;
        this.f809b = j10;
        this.f810c = j11;
        this.f811d = j12;
        this.f812e = j13;
        this.f813f = z8;
        this.f814g = z9;
        this.f815h = z10;
        this.f816i = z11;
        this.f817j = z12;
    }

    public final C0009b0 a(long j9) {
        if (j9 == this.f810c) {
            return this;
        }
        return new C0009b0(this.f808a, this.f809b, j9, this.f811d, this.f812e, this.f813f, this.f814g, this.f815h, this.f816i, this.f817j);
    }

    public final C0009b0 b(long j9) {
        if (j9 == this.f809b) {
            return this;
        }
        return new C0009b0(this.f808a, j9, this.f810c, this.f811d, this.f812e, this.f813f, this.f814g, this.f815h, this.f816i, this.f817j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0009b0.class == obj.getClass()) {
            C0009b0 c0009b0 = (C0009b0) obj;
            if (this.f809b == c0009b0.f809b && this.f810c == c0009b0.f810c && this.f811d == c0009b0.f811d && this.f812e == c0009b0.f812e && this.f813f == c0009b0.f813f && this.f814g == c0009b0.f814g && this.f815h == c0009b0.f815h && this.f816i == c0009b0.f816i && this.f817j == c0009b0.f817j && Objects.equals(this.f808a, c0009b0.f808a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f808a.hashCode() + 527) * 31) + ((int) this.f809b)) * 31) + ((int) this.f810c)) * 31) + ((int) this.f811d)) * 31) + ((int) this.f812e)) * 31) + (this.f813f ? 1 : 0)) * 31) + (this.f814g ? 1 : 0)) * 31) + (this.f815h ? 1 : 0)) * 31) + (this.f816i ? 1 : 0)) * 31) + (this.f817j ? 1 : 0);
    }
}
