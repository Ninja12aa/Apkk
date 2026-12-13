package f;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.EnumC0402m;
import androidx.lifecycle.InterfaceC0408t;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements androidx.lifecycle.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11849b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f11848a = i9;
        this.f11849b = obj;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        Window window;
        View peekDecorView;
        switch (this.f11848a) {
            case 0:
                if (enumC0402m == EnumC0402m.ON_STOP && (window = ((AbstractActivityC0918A) this.f11849b).getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                    peekDecorView.cancelPendingInputEvents();
                    break;
                }
                break;
            case 1:
                AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f11849b;
                if (enumC0402m == EnumC0402m.ON_DESTROY) {
                    abstractActivityC0918A.f11872b.f12043b = null;
                    if (!abstractActivityC0918A.isChangingConfigurations()) {
                        abstractActivityC0918A.j().a();
                    }
                    j jVar = abstractActivityC0918A.f11876f;
                    AbstractActivityC0918A abstractActivityC0918A2 = jVar.f11858d;
                    abstractActivityC0918A2.getWindow().getDecorView().removeCallbacks(jVar);
                    abstractActivityC0918A2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(jVar);
                    break;
                }
                break;
            default:
                O1.e this$0 = (O1.e) this.f11849b;
                kotlin.jvm.internal.k.f(this$0, "this$0");
                if (enumC0402m != EnumC0402m.ON_START) {
                    if (enumC0402m == EnumC0402m.ON_STOP) {
                        this$0.f4979c = false;
                        break;
                    }
                } else {
                    this$0.f4979c = true;
                    break;
                }
                break;
        }
    }
}
