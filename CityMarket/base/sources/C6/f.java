package C6;

import N.I;
import N.r;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f988c;

    public /* synthetic */ f(Object obj, int i10, int i11) {
        this.f986a = i11;
        this.f988c = obj;
        this.f987b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f986a) {
            case 0:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f988c;
                View view = (View) sideSheetBehavior.f20237p.get();
                if (view != null) {
                    sideSheetBehavior.z(view, this.f987b, false);
                }
                break;
            case 1:
                I i10 = ((r) this.f988c).f4812a.f4813a;
                if (i10 != null) {
                    i10.a(this.f987b);
                }
                break;
            default:
                ((t0.g.e) this.f988c).b(this.f987b);
                break;
        }
    }
}
