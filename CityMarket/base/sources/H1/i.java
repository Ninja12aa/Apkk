package H1;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.layout.WindowLayoutComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeWindowLayoutComponentProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LH1/i;", "", "Ljava/lang/ClassLoader;", "loader", "LE1/d;", "consumerAdapter", "<init>", "(Ljava/lang/ClassLoader;LE1/d;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f2755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E1.d f2756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final D1.c f2757c;

    public i(@NotNull ClassLoader loader, @NotNull E1.d consumerAdapter) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.f2755a = loader;
        this.f2756b = consumerAdapter;
        this.f2757c = new D1.c(loader);
    }

    @Nullable
    public final WindowLayoutComponent a() {
        D1.c cVar = this.f2757c;
        cVar.getClass();
        M1.a aVar = M1.a.f4649a;
        D1.a classLoader = new D1.a(cVar);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        boolean zB = false;
        try {
            classLoader.invoke();
            if (M1.a.d("WindowExtensionsProvider#getWindowExtensions is not valid", new D1.b(cVar)) && M1.a.d("WindowExtensions#getWindowLayoutComponent is not valid", new h(this)) && M1.a.d("FoldingFeature class is not valid", new e(this))) {
                E1.f.f1631a.getClass();
                int iA = E1.f.a();
                if (iA == 1) {
                    zB = b();
                } else if (2 <= iA && iA <= Integer.MAX_VALUE && b()) {
                    if (M1.a.d("WindowLayoutComponent#addWindowLayoutInfoListener(" + Context.class.getName() + ", androidx.window.extensions.core.util.function.Consumer) is not valid", new g(this))) {
                        zB = true;
                    }
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zB) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }

    public final boolean b() {
        return M1.a.d("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new f(this));
    }
}
