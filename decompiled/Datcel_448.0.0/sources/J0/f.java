package J0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Objects;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f3317a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f3318b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f3319c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3320d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3321e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3322f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3323g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f3324h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3325i;

    /* renamed from: j, reason: collision with root package name */
    public final long f3326j;

    /* renamed from: k, reason: collision with root package name */
    public final long f3327k;
    public final AbstractC1451L l;
    public final AbstractC1451L m;

    /* renamed from: n, reason: collision with root package name */
    public final i0 f3328n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3329o;

    /* renamed from: p, reason: collision with root package name */
    public final String f3330p;

    /* renamed from: q, reason: collision with root package name */
    public final String f3331q;

    public f(String str, Uri uri, Uri uri2, long j9, long j10, long j11, long j12, ArrayList arrayList, boolean z8, long j13, long j14, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z9, String str2, String str3) {
        AbstractC1506a.c((uri == null || uri2 == null) && !(uri == null && uri2 == null));
        this.f3317a = str;
        this.f3318b = uri;
        this.f3319c = uri2;
        this.f3320d = j9;
        this.f3321e = j10;
        this.f3322f = j11;
        this.f3323g = j12;
        this.f3324h = arrayList;
        this.f3325i = z8;
        this.f3326j = j13;
        this.f3327k = j14;
        this.l = AbstractC1451L.D(arrayList2);
        this.m = AbstractC1451L.D(arrayList3);
        this.f3328n = AbstractC1451L.J(new F0.a(3), arrayList4);
        this.f3329o = z9;
        this.f3330p = str2;
        this.f3331q = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3320d == fVar.f3320d && this.f3321e == fVar.f3321e && this.f3322f == fVar.f3322f && this.f3323g == fVar.f3323g && this.f3325i == fVar.f3325i && this.f3326j == fVar.f3326j && this.f3327k == fVar.f3327k && this.f3329o == fVar.f3329o && Objects.equals(this.f3317a, fVar.f3317a) && Objects.equals(this.f3318b, fVar.f3318b) && Objects.equals(this.f3319c, fVar.f3319c) && Objects.equals(this.f3324h, fVar.f3324h) && Objects.equals(this.l, fVar.l) && Objects.equals(this.m, fVar.m) && Objects.equals(this.f3328n, fVar.f3328n) && Objects.equals(this.f3330p, fVar.f3330p) && Objects.equals(this.f3331q, fVar.f3331q);
    }

    public final int hashCode() {
        Long valueOf = Long.valueOf(this.f3320d);
        Long valueOf2 = Long.valueOf(this.f3321e);
        Long valueOf3 = Long.valueOf(this.f3322f);
        Long valueOf4 = Long.valueOf(this.f3323g);
        Boolean valueOf5 = Boolean.valueOf(this.f3325i);
        Long valueOf6 = Long.valueOf(this.f3326j);
        Long valueOf7 = Long.valueOf(this.f3327k);
        Boolean valueOf8 = Boolean.valueOf(this.f3329o);
        return Objects.hash(this.f3317a, this.f3318b, this.f3319c, valueOf, valueOf2, valueOf3, valueOf4, this.f3324h, valueOf5, valueOf6, valueOf7, this.l, this.m, this.f3328n, valueOf8, this.f3330p, this.f3331q);
    }
}
