package J0;

import java.util.Objects;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f3298a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3299b;

    /* renamed from: c, reason: collision with root package name */
    public final double f3300c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3301d;

    public d(String str, double d4) {
        this.f3298a = str;
        this.f3299b = 2;
        this.f3300c = d4;
        this.f3301d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3299b == dVar.f3299b && Double.compare(this.f3300c, dVar.f3300c) == 0 && Objects.equals(this.f3298a, dVar.f3298a) && Objects.equals(this.f3301d, dVar.f3301d);
    }

    public final int hashCode() {
        return Objects.hash(this.f3298a, Integer.valueOf(this.f3299b), Double.valueOf(this.f3300c), this.f3301d);
    }

    public d(String str, int i9, String str2) {
        boolean z8 = true;
        if (i9 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
            z8 = false;
        }
        AbstractC1506a.i(z8);
        this.f3298a = str;
        this.f3299b = i9;
        this.f3301d = str2;
        this.f3300c = 0.0d;
    }
}
