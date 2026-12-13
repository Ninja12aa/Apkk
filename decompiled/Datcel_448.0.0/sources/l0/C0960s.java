package l0;

import android.os.Bundle;

/* renamed from: l0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0960s extends AbstractC0964w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0965x f13946a;

    public C0960s(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        this.f13946a = abstractComponentCallbacksC0965x;
    }

    @Override // l0.AbstractC0964w
    public final void a() {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13946a;
        abstractComponentCallbacksC0965x.f14000f0.b();
        androidx.lifecycle.P.d(abstractComponentCallbacksC0965x);
        Bundle bundle = abstractComponentCallbacksC0965x.f13992b;
        abstractComponentCallbacksC0965x.f14000f0.c(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
