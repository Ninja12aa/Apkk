package n;

import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1426i0 extends AbstractC1416d0 implements InterfaceC1418e0 {

    /* renamed from: s0, reason: collision with root package name */
    public static final Method f11940s0;

    /* renamed from: r0, reason: collision with root package name */
    public io.flutter.plugin.editing.a f11941r0;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f11940s0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // n.InterfaceC1418e0
    public final void f(m.h hVar, m.i iVar) {
        io.flutter.plugin.editing.a aVar = this.f11941r0;
        if (aVar != null) {
            aVar.f(hVar, iVar);
        }
    }

    @Override // n.InterfaceC1418e0
    public final void n(m.h hVar, MenuItem menuItem) {
        io.flutter.plugin.editing.a aVar = this.f11941r0;
        if (aVar != null) {
            aVar.n(hVar, menuItem);
        }
    }
}
