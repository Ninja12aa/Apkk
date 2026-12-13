package p;

import android.view.ActionProvider;
import androidx.lifecycle.G;

/* loaded from: classes.dex */
public final class o implements ActionProvider.VisibilityListener {

    /* renamed from: a, reason: collision with root package name */
    public G f14869a;

    /* renamed from: b, reason: collision with root package name */
    public final ActionProvider f14870b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f14871c;

    public o(s sVar, ActionProvider actionProvider) {
        this.f14871c = sVar;
        this.f14870b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z8) {
        G g2 = this.f14869a;
        if (g2 != null) {
            l lVar = ((n) g2.f9048b).f14841A;
            lVar.f14832u = true;
            lVar.p(true);
        }
    }
}
