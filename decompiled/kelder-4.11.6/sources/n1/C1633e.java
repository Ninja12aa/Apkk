package n1;

import Y2.AbstractC0536t0;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import j1.C1464a;

/* renamed from: n1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1633e {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f11292a;

    /* renamed from: b, reason: collision with root package name */
    public final j1.b f11293b;

    /* renamed from: c, reason: collision with root package name */
    public final j1.b f11294c;

    public C1633e(ClassLoader classLoader, j1.b bVar) {
        this.f11292a = classLoader;
        this.f11293b = bVar;
        this.f11294c = new j1.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        j1.b bVar = this.f11294c;
        bVar.getClass();
        boolean z2 = false;
        try {
            new C1464a(bVar, 0).invoke();
            if (AbstractC0536t0.b("WindowExtensionsProvider#getWindowExtensions is not valid", new C1464a(bVar, 1)) && AbstractC0536t0.b("WindowExtensions#getWindowLayoutComponent is not valid", new C1632d(this, 3)) && AbstractC0536t0.b("FoldingFeature class is not valid", new C1632d(this, 0))) {
                int a3 = k1.e.a();
                if (a3 == 1) {
                    z2 = b();
                } else if (2 <= a3 && a3 <= Integer.MAX_VALUE && b()) {
                    if (AbstractC0536t0.b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C1632d(this, 2))) {
                        z2 = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!z2) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return AbstractC0536t0.b("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C1632d(this, 1));
    }
}
