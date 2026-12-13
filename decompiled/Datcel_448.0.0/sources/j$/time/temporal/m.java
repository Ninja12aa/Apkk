package j$.time.temporal;

/* loaded from: classes2.dex */
public final /* synthetic */ class m implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f13215b;

    public /* synthetic */ m(int i9, int i10) {
        this.f13214a = i10;
        this.f13215b = i9;
    }

    @Override // j$.time.temporal.l
    public final Temporal c(Temporal temporal) {
        switch (this.f13214a) {
            case 0:
                int i9 = temporal.i(a.DAY_OF_WEEK);
                int i10 = this.f13215b;
                if (i9 == i10) {
                    return temporal;
                }
                return temporal.d(i9 - i10 >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int i11 = temporal.i(a.DAY_OF_WEEK);
                int i12 = this.f13215b;
                if (i11 == i12) {
                    return temporal;
                }
                return temporal.e(i12 - i11 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}
