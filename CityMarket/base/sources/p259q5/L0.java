package p259q5;

import W5.C1246k;
import androidx.annotation.NonNull;
import p227o5.C3127d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends H0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3201k.a f34951c;

    public L0(C3201k.a aVar, C1246k c1246k) {
        super(4, c1246k);
        this.f34951c = aVar;
    }

    @Override // p259q5.H0, p259q5.M0
    public final /* bridge */ /* synthetic */ void c(@NonNull C3224w c3224w, boolean z10) {
    }

    @Override // p259q5.AbstractC3215r0
    public final C3127d[] f(C3190e0 c3190e0) {
        C3223v0 c3223v0 = (C3223v0) c3190e0.f35088j.get(this.f34951c);
        if (c3223v0 == null) {
            return null;
        }
        return c3223v0.f35185a.f35147b;
    }

    @Override // p259q5.AbstractC3215r0
    public final boolean g(C3190e0 c3190e0) {
        C3223v0 c3223v0 = (C3223v0) c3190e0.f35088j.get(this.f34951c);
        return c3223v0 != null && c3223v0.f35185a.f35148c;
    }

    @Override // p259q5.AbstractC3215r0
    public final int h(C3190e0 c3190e0) {
        C3223v0 c3223v0 = (C3223v0) c3190e0.f35088j.get(this.f34951c);
        if (c3223v0 != null) {
            return c3223v0.f35185a.f35149d;
        }
        return -1;
    }

    @Override // p259q5.H0
    public final void i(C3190e0 c3190e0) {
        C3223v0 c3223v0 = (C3223v0) c3190e0.f35088j.remove(this.f34951c);
        if (c3223v0 == null) {
            this.f34939b.d(Boolean.FALSE);
            return;
        }
        c3223v0.f35186b.a(c3190e0.f35084f, this.f34939b);
        c3223v0.f35185a.f35146a.f35130b = null;
    }
}
