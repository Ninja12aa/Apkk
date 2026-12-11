package w0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* renamed from: w0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnApplyWindowInsetsListenerC1812A implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public g0 f12284a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f12285b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1831p f12286c;

    public ViewOnApplyWindowInsetsListenerC1812A(View view, InterfaceC1831p interfaceC1831p) {
        this.f12285b = view;
        this.f12286c = interfaceC1831p;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        g0 c6 = g0.c(windowInsets, view);
        int i5 = Build.VERSION.SDK_INT;
        InterfaceC1831p interfaceC1831p = this.f12286c;
        if (i5 < 30) {
            AbstractC1813B.a(windowInsets, this.f12285b);
            if (c6.equals(this.f12284a)) {
                return interfaceC1831p.a(view, c6).b();
            }
        }
        this.f12284a = c6;
        g0 a3 = interfaceC1831p.a(view, c6);
        if (i5 >= 30) {
            return a3.b();
        }
        Field field = I.f12291a;
        view.requestApplyInsets();
        return a3.b();
    }
}
