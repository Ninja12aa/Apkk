package l0;

import android.view.View;

/* renamed from: l0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0961t extends D2.e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0965x f13947b;

    public C0961t(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        this.f13947b = abstractComponentCallbacksC0965x;
    }

    @Override // D2.e
    public final View u(int i9) {
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = this.f13947b;
        View view = abstractComponentCallbacksC0965x.f13984U;
        if (view != null) {
            return view.findViewById(i9);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0965x + " does not have a view");
    }

    @Override // D2.e
    public final boolean v() {
        return this.f13947b.f13984U != null;
    }
}
