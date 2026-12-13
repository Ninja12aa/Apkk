package p;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import q.K0;
import q.L;
import q.O;

/* renamed from: p.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1052d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14769a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14770b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1052d(Object obj, int i9) {
        this.f14769a = i9;
        this.f14770b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f14769a) {
            case 0:
                f fVar = (f) this.f14770b;
                if (fVar.b()) {
                    ArrayList arrayList = fVar.f14793u;
                    if (arrayList.size() > 0 && !((e) arrayList.get(0)).f14771a.f15138L) {
                        View view = fVar.f14775B;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((e) it.next()).f14771a.c();
                            }
                            break;
                        } else {
                            fVar.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                C c3 = (C) this.f14770b;
                if (c3.b()) {
                    K0 k02 = c3.f14743u;
                    if (!k02.f15138L) {
                        View view2 = c3.f14748z;
                        if (view2 != null && view2.isShown()) {
                            k02.c();
                            break;
                        } else {
                            c3.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 2:
                O o8 = (O) this.f14770b;
                if (!o8.getInternalPopup().b()) {
                    o8.f15187f.l(o8.getTextDirection(), o8.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = o8.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            default:
                L l = (L) this.f14770b;
                O o9 = l.f15171T;
                l.getClass();
                if (!o9.isAttachedToWindow() || !o9.getGlobalVisibleRect(l.f15169R)) {
                    l.dismiss();
                    break;
                } else {
                    l.s();
                    l.c();
                    break;
                }
                break;
        }
    }
}
