package v0;

import java.util.Objects;
import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* renamed from: v0.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1347J {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16768a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16769b;

    /* renamed from: c, reason: collision with root package name */
    public final C1381x f16770c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f16771d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16772e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16773f;

    /* renamed from: g, reason: collision with root package name */
    public final long f16774g;

    /* renamed from: h, reason: collision with root package name */
    public final int f16775h;

    /* renamed from: i, reason: collision with root package name */
    public final int f16776i;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1527v.F(5);
        AbstractC1527v.F(6);
    }

    public C1347J(Object obj, int i9, C1381x c1381x, Object obj2, int i10, long j9, long j10, int i11, int i12) {
        this.f16768a = obj;
        this.f16769b = i9;
        this.f16770c = c1381x;
        this.f16771d = obj2;
        this.f16772e = i10;
        this.f16773f = j9;
        this.f16774g = j10;
        this.f16775h = i11;
        this.f16776i = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1347J.class == obj.getClass()) {
            C1347J c1347j = (C1347J) obj;
            if (this.f16769b == c1347j.f16769b && this.f16772e == c1347j.f16772e && this.f16773f == c1347j.f16773f && this.f16774g == c1347j.f16774g && this.f16775h == c1347j.f16775h && this.f16776i == c1347j.f16776i && Objects.equals(this.f16770c, c1347j.f16770c) && Objects.equals(this.f16768a, c1347j.f16768a) && Objects.equals(this.f16771d, c1347j.f16771d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f16768a, Integer.valueOf(this.f16769b), this.f16770c, this.f16771d, Integer.valueOf(this.f16772e), Long.valueOf(this.f16773f), Long.valueOf(this.f16774g), Integer.valueOf(this.f16775h), Integer.valueOf(this.f16776i));
    }

    public final String toString() {
        String str = "mediaItem=" + this.f16769b + ", period=" + this.f16772e + ", pos=" + this.f16773f;
        int i9 = this.f16775h;
        if (i9 == -1) {
            return str;
        }
        StringBuilder c3 = B.j.c(str, ", contentPos=");
        c3.append(this.f16774g);
        c3.append(", adGroup=");
        c3.append(i9);
        c3.append(", ad=");
        c3.append(this.f16776i);
        return c3.toString();
    }
}
