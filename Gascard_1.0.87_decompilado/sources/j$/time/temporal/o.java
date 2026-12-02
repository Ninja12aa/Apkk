package j$.time.temporal;

/* loaded from: classes2.dex */
public final /* synthetic */ class o implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10707a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10708b;

    public /* synthetic */ o(int i6, int i7) {
        this.f10707a = i7;
        this.f10708b = i6;
    }

    @Override // j$.time.temporal.n
    public final m e(m mVar) {
        switch (this.f10707a) {
            case 0:
                int g6 = mVar.g(a.DAY_OF_WEEK);
                int i6 = this.f10708b;
                if (g6 == i6) {
                    return mVar;
                }
                return mVar.d(g6 - i6 >= 0 ? 7 - r0 : -r0, b.DAYS);
            default:
                int g7 = mVar.g(a.DAY_OF_WEEK);
                int i7 = this.f10708b;
                if (g7 == i7) {
                    return mVar;
                }
                return mVar.a(i7 - g7 >= 0 ? 7 - r1 : -r1, b.DAYS);
        }
    }
}
