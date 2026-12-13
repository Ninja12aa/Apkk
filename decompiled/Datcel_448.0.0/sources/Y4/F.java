package Y4;

import com.google.android.gms.common.api.internal.InterfaceC0543b;

/* loaded from: classes.dex */
public final class F implements InterfaceC0543b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f7907a;

    public F(D d4) {
        this.f7907a = d4;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0543b
    public final void a(boolean z8) {
        if (z8) {
            this.f7907a.f7899c = true;
            C0334l c0334l = this.f7907a.f7898b;
            c0334l.f7996d.removeCallbacks(c0334l.f7997e);
        } else {
            this.f7907a.f7899c = false;
            D d4 = this.f7907a;
            if (d4.f7897a <= 0 || d4.f7899c) {
                return;
            }
            this.f7907a.f7898b.a();
        }
    }
}
