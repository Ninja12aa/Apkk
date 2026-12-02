package B0;

import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0060x extends G2.h {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C f632M;

    public C0060x(C c6) {
        this.f632M = c6;
    }

    @Override // G2.h
    public final View h(int i6) {
        C c6 = this.f632M;
        View view = c6.f392z0;
        if (view != null) {
            return view.findViewById(i6);
        }
        throw new IllegalStateException("Fragment " + c6 + " does not have a view");
    }

    @Override // G2.h
    public final boolean i() {
        if (this.f632M.f392z0 != null) {
            return true;
        }
        return false;
    }
}
