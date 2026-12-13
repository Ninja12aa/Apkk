package k;

import U.L;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class p extends E2.e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13583c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13584d;

    public /* synthetic */ p(Object obj, int i9) {
        this.f13583c = i9;
        this.f13584d = obj;
    }

    @Override // U.Q
    public final void a() {
        Object obj = this.f13584d;
        switch (this.f13583c) {
            case 0:
                x xVar = ((n) obj).f13581b;
                xVar.f13619I.setAlpha(1.0f);
                xVar.f13622L.d(null);
                xVar.f13622L = null;
                break;
            case 1:
                x xVar2 = (x) obj;
                xVar2.f13619I.setAlpha(1.0f);
                xVar2.f13622L.d(null);
                xVar2.f13622L = null;
                break;
            default:
                b5.m mVar = (b5.m) obj;
                ((x) mVar.f9452c).f13619I.setVisibility(8);
                x xVar3 = (x) mVar.f9452c;
                PopupWindow popupWindow = xVar3.f13620J;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (xVar3.f13619I.getParent() instanceof View) {
                    View view = (View) xVar3.f13619I.getParent();
                    WeakHashMap weakHashMap = L.f6624a;
                    U.B.c(view);
                }
                xVar3.f13619I.e();
                xVar3.f13622L.d(null);
                xVar3.f13622L = null;
                ViewGroup viewGroup = xVar3.f13624N;
                WeakHashMap weakHashMap2 = L.f6624a;
                U.B.c(viewGroup);
                break;
        }
    }

    @Override // E2.e, U.Q
    public void c() {
        Object obj = this.f13584d;
        switch (this.f13583c) {
            case 0:
                ((n) obj).f13581b.f13619I.setVisibility(0);
                break;
            case 1:
                x xVar = (x) obj;
                xVar.f13619I.setVisibility(0);
                if (xVar.f13619I.getParent() instanceof View) {
                    View view = (View) xVar.f13619I.getParent();
                    WeakHashMap weakHashMap = L.f6624a;
                    U.B.c(view);
                    break;
                }
                break;
        }
    }
}
