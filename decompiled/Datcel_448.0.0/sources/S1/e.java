package S1;

import android.view.ViewGroup;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class e extends n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6208a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6209b;

    public e(ViewGroup viewGroup) {
        this.f6209b = viewGroup;
    }

    @Override // S1.n, S1.l
    public final void b() {
        AbstractC1198l.A(this.f6209b, false);
    }

    @Override // S1.l
    public final void c(m mVar) {
        if (!this.f6208a) {
            AbstractC1198l.A(this.f6209b, false);
        }
        mVar.v(this);
    }

    @Override // S1.n, S1.l
    public final void d() {
        AbstractC1198l.A(this.f6209b, true);
    }

    @Override // S1.n, S1.l
    public final void e() {
        AbstractC1198l.A(this.f6209b, false);
        this.f6208a = true;
    }
}
