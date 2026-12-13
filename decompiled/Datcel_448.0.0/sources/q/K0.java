package q;

import a7.C0363a;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class K0 extends F0 implements G0 {

    /* renamed from: Q, reason: collision with root package name */
    public static final Method f15167Q;
    public C0363a P;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f15167Q = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // q.G0
    public final void d(p.l lVar, p.n nVar) {
        C0363a c0363a = this.P;
        if (c0363a != null) {
            c0363a.d(lVar, nVar);
        }
    }

    @Override // q.G0
    public final void o(p.l lVar, p.n nVar) {
        C0363a c0363a = this.P;
        if (c0363a != null) {
            c0363a.o(lVar, nVar);
        }
    }

    @Override // q.F0
    public final C1136s0 q(Context context, boolean z8) {
        J0 j02 = new J0(context, z8);
        j02.setHoverListener(this);
        return j02;
    }
}
