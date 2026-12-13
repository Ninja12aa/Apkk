package f;

import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0918A f11843b;

    public /* synthetic */ c(AbstractActivityC0918A abstractActivityC0918A, int i9) {
        this.f11842a = i9;
        this.f11843b = abstractActivityC0918A;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11842a) {
            case 0:
                this.f11843b.invalidateOptionsMenu();
                break;
            default:
                l.l(this.f11843b);
                break;
        }
    }
}
