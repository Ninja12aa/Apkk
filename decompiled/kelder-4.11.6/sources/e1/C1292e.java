package e1;

import X2.AbstractC0251g4;
import android.view.ViewGroup;

/* renamed from: e1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1292e extends t {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8548a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f8549b;

    public C1292e(ViewGroup viewGroup) {
        this.f8549b = viewGroup;
    }

    @Override // e1.t, e1.r
    public final void a() {
        AbstractC0251g4.a(this.f8549b, false);
    }

    @Override // e1.t, e1.r
    public final void b() {
        AbstractC0251g4.a(this.f8549b, true);
    }

    @Override // e1.t, e1.r
    public final void c() {
        AbstractC0251g4.a(this.f8549b, false);
        this.f8548a = true;
    }

    @Override // e1.r
    public final void e(s sVar) {
        if (!this.f8548a) {
            AbstractC0251g4.a(this.f8549b, false);
        }
        sVar.z(this);
    }
}
