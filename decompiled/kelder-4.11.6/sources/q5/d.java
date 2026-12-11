package q5;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final long[] f11552e = new long[0];

    /* renamed from: a, reason: collision with root package name */
    public final o5.d f11553a;

    /* renamed from: b, reason: collision with root package name */
    public final s5.e f11554b;

    /* renamed from: c, reason: collision with root package name */
    public long f11555c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f11556d;

    public d(o5.d descriptor, s5.e eVar) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        this.f11553a = descriptor;
        this.f11554b = eVar;
        int d4 = descriptor.d();
        if (d4 <= 64) {
            this.f11555c = d4 != 64 ? (-1) << d4 : 0L;
            this.f11556d = f11552e;
            return;
        }
        this.f11555c = 0L;
        int i5 = (d4 - 1) >>> 6;
        long[] jArr = new long[i5];
        if ((d4 & 63) != 0) {
            jArr[i5 - 1] = (-1) << d4;
        }
        this.f11556d = jArr;
    }
}
