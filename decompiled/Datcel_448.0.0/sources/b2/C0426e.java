package b2;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import r2.AbstractC1195i;

/* renamed from: b2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0426e {

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f9374a;

    /* renamed from: b, reason: collision with root package name */
    public final X1.b f9375b;

    /* renamed from: c, reason: collision with root package name */
    public final X1.b f9376c;

    public C0426e(ClassLoader classLoader, X1.b bVar) {
        this.f9374a = classLoader;
        this.f9375b = bVar;
        this.f9376c = new X1.b(classLoader);
    }

    public final WindowLayoutComponent a() {
        X1.b bVar = this.f9376c;
        bVar.getClass();
        boolean z8 = false;
        try {
            new X1.a(bVar, 0).invoke();
            if (AbstractC1195i.u("WindowExtensionsProvider#getWindowExtensions is not valid", new X1.a(bVar, 1)) && AbstractC1195i.u("WindowExtensions#getWindowLayoutComponent is not valid", new C0425d(this, 3)) && AbstractC1195i.u("FoldingFeature class is not valid", new C0425d(this, 0))) {
                int a2 = Y1.d.a();
                if (a2 == 1) {
                    z8 = b();
                } else if (2 <= a2 && a2 <= Integer.MAX_VALUE && b()) {
                    if (AbstractC1195i.u("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new C0425d(this, 2))) {
                        z8 = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!z8) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return AbstractC1195i.u("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C0425d(this, 1));
    }
}
