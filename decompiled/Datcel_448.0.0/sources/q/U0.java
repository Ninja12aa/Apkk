package q;

import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final /* synthetic */ class U0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f15211b;

    public /* synthetic */ U0(Toolbar toolbar, int i9) {
        this.f15210a = i9;
        this.f15211b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15210a) {
            case 0:
                W0 w02 = this.f15211b.f8738b0;
                p.n nVar = w02 == null ? null : w02.f15224b;
                if (nVar != null) {
                    nVar.collapseActionView();
                    break;
                }
                break;
            default:
                this.f15211b.n();
                break;
        }
    }
}
