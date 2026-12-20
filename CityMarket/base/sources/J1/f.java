package J1;

import E0.a0;
import H1.m;
import H1.n;
import H1.p;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionsWindowLayoutInfoAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LJ1/f;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f3386a = new f();

    private f() {
    }

    @Nullable
    public static H1.d a(@NotNull n windowMetrics, @NotNull FoldingFeature oemFeature) {
        H1.d.b bVarA;
        H1.c.b bVar;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            H1.d.b.f2747b.getClass();
            bVarA = H1.d.b.a.a();
        } else {
            if (type != 2) {
                return null;
            }
            H1.d.b.f2747b.getClass();
            bVarA = H1.d.b.a.b();
        }
        int state = oemFeature.getState();
        if (state == 1) {
            bVar = H1.c.b.f2740b;
        } else {
            if (state != 2) {
                return null;
            }
            bVar = H1.c.b.f2741c;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "oemFeature.bounds");
        E1.b bVar2 = new E1.b(bounds);
        Rect rectC = windowMetrics.f2774a.c();
        if (bVar2.a() == 0 && bVar2.b() == 0) {
            return null;
        }
        if (bVar2.b() != rectC.width() && bVar2.a() != rectC.height()) {
            return null;
        }
        if (bVar2.b() < rectC.width() && bVar2.a() < rectC.height()) {
            return null;
        }
        if (bVar2.b() == rectC.width() && bVar2.a() == rectC.height()) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "oemFeature.bounds");
        return new H1.d(new E1.b(bounds2), bVarA, bVar);
    }

    @NotNull
    public static m b(@NotNull n windowMetrics, @NotNull WindowLayoutInfo info) {
        H1.d dVarA;
        Intrinsics.checkNotNullParameter(windowMetrics, "windowMetrics");
        Intrinsics.checkNotNullParameter(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.checkNotNullExpressionValue(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                Intrinsics.checkNotNullExpressionValue(feature, "feature");
                f3386a.getClass();
                dVarA = a(windowMetrics, feature);
            } else {
                dVarA = null;
            }
            if (dVarA != null) {
                arrayList.add(dVarA);
            }
        }
        return new m(arrayList);
    }

    @NotNull
    public static m c(@NotNull Context context, @NotNull WindowLayoutInfo info) throws Exception {
        boolean z10;
        n nVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            if (i10 < 29 || !(context instanceof Activity)) {
                throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            }
            p.f2780b.getClass();
            return b(p.a((Activity) context), info);
        }
        p.f2780b.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 >= 30) {
            L1.c.f4535a.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
            a0 a0VarG = a0.g(null, windowManager.getCurrentWindowMetrics().getWindowInsets());
            Intrinsics.checkNotNullExpressionValue(a0VarG, "toWindowInsetsCompat(wm.…ndowMetrics.windowInsets)");
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "wm.currentWindowMetrics.bounds");
            nVar = new n(bounds, a0VarG);
        } else {
            L1.b.f4534a.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    throw new IllegalArgumentException("Context " + context + " is not a UiContext");
                }
                z10 = baseContext instanceof Activity;
                if (z10 || (baseContext instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper = (ContextWrapper) baseContext;
                if (contextWrapper.getBaseContext() == null) {
                    break;
                }
                baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "iterator.baseContext");
            }
            if (z10) {
                nVar = p.a((Activity) context);
            } else {
                if (!(baseContext instanceof InputMethodService)) {
                    throw new IllegalArgumentException(context + " is not a UiContext");
                }
                Object systemService = context.getSystemService("window");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display display = ((WindowManager) systemService).getDefaultDisplay();
                Intrinsics.checkNotNullExpressionValue(display, "wm.defaultDisplay");
                Intrinsics.checkNotNullParameter(display, "display");
                Point point = new Point();
                L1.d.f4536a.getClass();
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(point, "point");
                display.getRealSize(point);
                nVar = new n(new Rect(0, 0, point.x, point.y), null, 2, null);
            }
        }
        return b(nVar, info);
    }
}
