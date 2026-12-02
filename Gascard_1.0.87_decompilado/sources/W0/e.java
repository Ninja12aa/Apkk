package W0;

import O2.AbstractC0281m6;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f4799a;

    /* renamed from: b, reason: collision with root package name */
    public final S0.b f4800b;

    /* renamed from: c, reason: collision with root package name */
    public final S0.b f4801c;

    public e(ClassLoader classLoader, S0.b bVar) {
        this.f4799a = classLoader;
        this.f4800b = bVar;
        this.f4801c = new S0.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        S0.b bVar = this.f4801c;
        bVar.getClass();
        boolean z3 = false;
        try {
            new S0.a(bVar, 0).invoke();
            if (AbstractC0281m6.b("WindowExtensionsProvider#getWindowExtensions is not valid", new S0.a(bVar, 1)) && AbstractC0281m6.b("WindowExtensions#getWindowLayoutComponent is not valid", new d(this, 3)) && AbstractC0281m6.b("FoldingFeature class is not valid", new d(this, 0))) {
                int a6 = T0.e.a();
                if (a6 == 1) {
                    z3 = b();
                } else if (2 <= a6 && a6 <= Integer.MAX_VALUE && b()) {
                    if (AbstractC0281m6.b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new d(this, 2))) {
                        z3 = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!z3) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return AbstractC0281m6.b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new d(this, 1));
    }
}
