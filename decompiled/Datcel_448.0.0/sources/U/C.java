package U;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class C implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public q0 f6617a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6618b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0289n f6619c;

    public C(View view, InterfaceC0289n interfaceC0289n) {
        this.f6618b = view;
        this.f6619c = interfaceC0289n;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        q0 g2 = q0.g(view, windowInsets);
        int i9 = Build.VERSION.SDK_INT;
        InterfaceC0289n interfaceC0289n = this.f6619c;
        if (i9 < 30) {
            D.a(windowInsets, this.f6618b);
            if (g2.equals(this.f6617a)) {
                return interfaceC0289n.i(view, g2).f();
            }
        }
        this.f6617a = g2;
        q0 i10 = interfaceC0289n.i(view, g2);
        if (i9 >= 30) {
            return i10.f();
        }
        WeakHashMap weakHashMap = L.f6624a;
        B.c(view);
        return i10.f();
    }
}
