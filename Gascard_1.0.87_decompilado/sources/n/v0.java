package n;

import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12011H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Toolbar f12012L;

    public /* synthetic */ v0(Toolbar toolbar, int i6) {
        this.f12011H = i6;
        this.f12012L = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m.i iVar;
        switch (this.f12011H) {
            case 0:
                z0 z0Var = this.f12012L.f5705G0;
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
                this.f12012L.l();
                return;
        }
    }
}
