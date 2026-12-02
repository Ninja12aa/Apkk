package m;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import n.C1426i0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11588H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ j f11589L;

    public /* synthetic */ c(j jVar, int i6) {
        this.f11588H = i6;
        this.f11589L = jVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f11588H) {
            case 0:
                e eVar = (e) this.f11589L;
                ArrayList arrayList = eVar.f11599a0;
                if (eVar.i() && arrayList.size() > 0 && !((d) arrayList.get(0)).f11590a.f11930n0) {
                    View view = eVar.h0;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).f11590a.a();
                        }
                        return;
                    }
                    eVar.dismiss();
                    return;
                }
                return;
            default:
                q qVar = (q) this.f11589L;
                C1426i0 c1426i0 = qVar.f11688a0;
                if (qVar.i() && !c1426i0.f11930n0) {
                    View view2 = qVar.f11693f0;
                    if (view2 != null && view2.isShown()) {
                        c1426i0.a();
                        return;
                    } else {
                        qVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
