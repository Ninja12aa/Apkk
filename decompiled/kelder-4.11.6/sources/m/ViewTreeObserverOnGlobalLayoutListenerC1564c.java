package m;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import n.i0;

/* renamed from: m.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1564c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10748S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ AbstractC1572k f10749T;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1564c(AbstractC1572k abstractC1572k, int i5) {
        this.f10748S = i5;
        this.f10749T = abstractC1572k;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f10748S) {
            case 0:
                ViewOnKeyListenerC1567f viewOnKeyListenerC1567f = (ViewOnKeyListenerC1567f) this.f10749T;
                if (viewOnKeyListenerC1567f.h()) {
                    ArrayList arrayList = viewOnKeyListenerC1567f.f10761Z;
                    if (arrayList.size() > 0 && !((C1566e) arrayList.get(0)).f10752a.m0) {
                        View view = viewOnKeyListenerC1567f.f10768g0;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((C1566e) it.next()).f10752a.show();
                            }
                            break;
                        } else {
                            viewOnKeyListenerC1567f.dismiss();
                            break;
                        }
                    }
                }
                break;
            default:
                r rVar = (r) this.f10749T;
                if (rVar.h()) {
                    i0 i0Var = rVar.f10848Z;
                    if (!i0Var.m0) {
                        View view2 = rVar.f10853e0;
                        if (view2 != null && view2.isShown()) {
                            i0Var.show();
                            break;
                        } else {
                            rVar.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
