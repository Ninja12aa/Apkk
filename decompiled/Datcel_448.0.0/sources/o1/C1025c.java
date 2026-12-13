package o1;

import java.util.Arrays;
import java.util.Objects;

/* renamed from: o1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1025c extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f14502b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14503c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14504d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14505e;

    /* renamed from: f, reason: collision with root package name */
    public final long f14506f;

    /* renamed from: g, reason: collision with root package name */
    public final j[] f14507g;

    public C1025c(String str, int i9, int i10, long j9, long j10, j[] jVarArr) {
        super("CHAP");
        this.f14502b = str;
        this.f14503c = i9;
        this.f14504d = i10;
        this.f14505e = j9;
        this.f14506f = j10;
        this.f14507g = jVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1025c.class == obj.getClass()) {
            C1025c c1025c = (C1025c) obj;
            if (this.f14503c == c1025c.f14503c && this.f14504d == c1025c.f14504d && this.f14505e == c1025c.f14505e && this.f14506f == c1025c.f14506f && Objects.equals(this.f14502b, c1025c.f14502b) && Arrays.equals(this.f14507g, c1025c.f14507g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i9 = (((((((527 + this.f14503c) * 31) + this.f14504d) * 31) + ((int) this.f14505e)) * 31) + ((int) this.f14506f)) * 31;
        String str = this.f14502b;
        return i9 + (str != null ? str.hashCode() : 0);
    }
}
