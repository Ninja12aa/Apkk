package J1;

import H1.k;
import H1.m;
import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: ExtensionWindowBackendApi1.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LJ1/d;", "LI1/a;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "LE1/d;", "consumerAdapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;LE1/d;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d implements I1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WindowLayoutComponent f3376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E1.d f3377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ReentrantLock f3378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3381f;

    public d(@NotNull WindowLayoutComponent component, @NotNull E1.d consumerAdapter) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(consumerAdapter, "consumerAdapter");
        this.f3376a = component;
        this.f3377b = consumerAdapter;
        this.f3378c = new ReentrantLock();
        this.f3379d = new LinkedHashMap();
        this.f3380e = new LinkedHashMap();
        this.f3381f = new LinkedHashMap();
    }

    @Override // I1.a
    public final void a(@NotNull Context context, @NotNull androidx.profileinstaller.e executor, @NotNull k callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f3378c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3379d;
        try {
            g gVar = (g) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f3380e;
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
                if (!(context instanceof Activity)) {
                    gVar2.accept(new WindowLayoutInfo(p.d()));
                    return;
                } else {
                    this.f3381f.put(gVar2, this.f3377b.a(this.f3376a, J.a(WindowLayoutInfo.class), (Activity) context, new c(gVar2)));
                }
            }
            Unit unit2 = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // I1.a
    public final void b(@NotNull D0.a<m> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ReentrantLock reentrantLock = this.f3378c;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = this.f3380e;
        try {
            Context context = (Context) linkedHashMap.get(callback);
            if (context == null) {
                return;
            }
            LinkedHashMap linkedHashMap2 = this.f3379d;
            g gVar = (g) linkedHashMap2.get(context);
            if (gVar == null) {
                return;
            }
            gVar.d(callback);
            linkedHashMap.remove(callback);
            if (gVar.f3390d.isEmpty()) {
                linkedHashMap2.remove(context);
                E1.d.b bVar = (E1.d.b) this.f3381f.remove(gVar);
                if (bVar != null) {
                    bVar.dispose();
                }
            }
            Unit unit = Unit.f31176a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
