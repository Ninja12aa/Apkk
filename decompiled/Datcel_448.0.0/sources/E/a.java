package E;

/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: t, reason: collision with root package name */
    public int f1599t;

    /* renamed from: u, reason: collision with root package name */
    public int f1600u;

    /* renamed from: v, reason: collision with root package name */
    public C.a f1601v;

    @Override // E.c
    public final void f(C.d dVar, boolean z8) {
        int i9 = this.f1599t;
        this.f1600u = i9;
        if (z8) {
            if (i9 == 5) {
                this.f1600u = 1;
            } else if (i9 == 6) {
                this.f1600u = 0;
            }
        } else if (i9 == 5) {
            this.f1600u = 0;
        } else if (i9 == 6) {
            this.f1600u = 1;
        }
        if (dVar instanceof C.a) {
            ((C.a) dVar).f461f0 = this.f1600u;
        }
    }

    public int getMargin() {
        return this.f1601v.f463h0;
    }

    public int getType() {
        return this.f1599t;
    }

    public void setAllowsGoneWidget(boolean z8) {
        this.f1601v.f462g0 = z8;
    }

    public void setDpMargin(int i9) {
        this.f1601v.f463h0 = (int) ((i9 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i9) {
        this.f1601v.f463h0 = i9;
    }

    public void setType(int i9) {
        this.f1599t = i9;
    }
}
