package n;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12027H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f12028L;

    public x0(D0 d02) {
        this.f12028L = d02;
        d02.f11809a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m.i iVar;
        switch (this.f12027H) {
            case 0:
                z0 z0Var = ((Toolbar) this.f12028L).f5705G0;
                if (z0Var == null) {
                    iVar = null;
                } else {
                    iVar = z0Var.f12032L;
                }
                if (iVar != null) {
                    iVar.collapseActionView();
                    return;
                }
                return;
            default:
                D0 d02 = (D0) this.f12028L;
                if (d02.f11818k != null) {
                    d02.getClass();
                    return;
                }
                return;
        }
    }

    public x0(Toolbar toolbar) {
        this.f12028L = toolbar;
    }
}
