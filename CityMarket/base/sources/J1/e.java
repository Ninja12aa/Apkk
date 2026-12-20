package J1;

import H1.k;
import H1.m;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtensionWindowBackendApi2.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LJ1/e;", "LI1/a;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e implements I1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WindowLayoutComponent f3382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ReentrantLock f3383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3385d;

    public e(@NotNull WindowLayoutComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.f3382a = component;
        this.f3383b = new ReentrantLock();
        this.f3384c = new LinkedHashMap();
        this.f3385d = new LinkedHashMap();
    }

    @Override // I1.a
    public final void a(@NotNull Context context, @NotNull androidx.profileinstaller.e executor, @NotNull k callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f3383b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3384c;
        try {
            g gVar = (g) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3385d;
            if (gVar != null) {
                gVar.b(callback);
                linkedHashMap2.put(callback, context);
                unit = Unit.f31176a;
            } else {
                unit = null;
            }
            if (unit == null) {
                g gVar2 = new g(context);
                linkedHashMap.put(context, gVar2);
                linkedHashMap2.put(callback, context);
                gVar2.b(callback);
                this.f3382a.addWindowLayoutInfoListener(context, gVar2);
            }
            Unit unit2 = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // I1.a
    public final void b(@NotNull D0.a<m> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f3383b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3385d;
        try {
            Context context = (Context) linkedHashMap.get(callback);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3384c;
            g gVar = (g) linkedHashMap2.get(context);
            if (gVar == null) {
                return;
            }
            gVar.d(callback);
            linkedHashMap.remove(callback);
            if (gVar.c()) {
                linkedHashMap2.remove(context);
                this.f3382a.removeWindowLayoutInfoListener(gVar);
            }
            Unit unit = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
