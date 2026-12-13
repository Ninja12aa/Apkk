package D0;

import S0.J;
import java.util.Objects;
import v0.AbstractC1352O;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f1238a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1352O f1239b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1240c;

    /* renamed from: d, reason: collision with root package name */
    public final J f1241d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1242e;

    /* renamed from: f, reason: collision with root package name */
    public final AbstractC1352O f1243f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1244g;

    /* renamed from: h, reason: collision with root package name */
    public final J f1245h;

    /* renamed from: i, reason: collision with root package name */
    public final long f1246i;

    /* renamed from: j, reason: collision with root package name */
    public final long f1247j;

    public a(long j9, AbstractC1352O abstractC1352O, int i9, J j10, long j11, AbstractC1352O abstractC1352O2, int i10, J j12, long j13, long j14) {
        this.f1238a = j9;
        this.f1239b = abstractC1352O;
        this.f1240c = i9;
        this.f1241d = j10;
        this.f1242e = j11;
        this.f1243f = abstractC1352O2;
        this.f1244g = i10;
        this.f1245h = j12;
        this.f1246i = j13;
        this.f1247j = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f1238a == aVar.f1238a && this.f1240c == aVar.f1240c && this.f1242e == aVar.f1242e && this.f1244g == aVar.f1244g && this.f1246i == aVar.f1246i && this.f1247j == aVar.f1247j && Objects.equals(this.f1239b, aVar.f1239b) && Objects.equals(this.f1241d, aVar.f1241d) && Objects.equals(this.f1243f, aVar.f1243f) && Objects.equals(this.f1245h, aVar.f1245h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f1238a), this.f1239b, Integer.valueOf(this.f1240c), this.f1241d, Long.valueOf(this.f1242e), this.f1243f, Integer.valueOf(this.f1244g), this.f1245h, Long.valueOf(this.f1246i), Long.valueOf(this.f1247j));
    }
}
