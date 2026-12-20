package androidx.window.layout.adapter.sidecar;

import A3.f;
import H1.k;
import H1.m;
import android.app.Activity;
import android.content.Context;
import androidx.profileinstaller.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SidecarWindowBackend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0013\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/window/layout/adapter/sidecar/b;", "LI1/a;", "Landroidx/window/layout/adapter/sidecar/a;", "windowExtension", "<init>", "(Landroidx/window/layout/adapter/sidecar/a;)V", "a", "b", "c", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements I1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile b f16007d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final androidx.window.layout.adapter.sidecar.a f16009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<c> f16010b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final a f16006c = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final ReentrantLock f16008e = new ReentrantLock();

    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/window/layout/adapter/sidecar/b$a;", "", "<init>", "()V", "", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "Landroidx/window/layout/adapter/sidecar/b;", "globalInstance", "Landroidx/window/layout/adapter/sidecar/b;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/layout/adapter/sidecar/b$b;", "Landroidx/window/layout/adapter/sidecar/a$a;", "<init>", "(Landroidx/window/layout/adapter/sidecar/b;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class C0201b implements androidx.window.layout.adapter.sidecar.a.InterfaceC0200a {
        public C0201b() {
        }

        @Override // androidx.window.layout.adapter.sidecar.a.InterfaceC0200a
        public final void a(@NotNull Activity activity, @NotNull m newLayoutInfo) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayout");
            for (c cVar : b.this.f16010b) {
                if (Intrinsics.a(cVar.f16012a, activity)) {
                    Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
                    cVar.f16015d = newLayoutInfo;
                    cVar.f16013b.execute(new f(5, cVar, newLayoutInfo));
                }
            }
        }
    }

    /* JADX INFO: compiled from: SidecarWindowBackend.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/layout/adapter/sidecar/b$c;", "", "Landroid/app/Activity;", "activity", "Ljava/util/concurrent/Executor;", "executor", "LD0/a;", "LH1/m;", "callback", "<init>", "(Landroid/app/Activity;Ljava/util/concurrent/Executor;LD0/a;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Activity f16012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Executor f16013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final D0.a<m> f16014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public m f16015d;

        public c(@NotNull Activity activity, @NotNull Executor executor, @NotNull D0.a<m> callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f16012a = activity;
            this.f16013b = executor;
            this.f16014c = callback;
        }
    }

    public b(@Nullable androidx.window.layout.adapter.sidecar.a aVar) {
        this.f16009a = aVar;
        if (aVar != null) {
            aVar.c(new C0201b());
        }
    }

    @Override // I1.a
    public final void a(@NotNull Context context, @NotNull e executor, @NotNull k callback) throws Exception {
        c next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ReentrantLock reentrantLock = f16008e;
            reentrantLock.lock();
            try {
                androidx.window.layout.adapter.sidecar.a aVar = this.f16009a;
                if (aVar == null) {
                    callback.accept(new m(EmptyList.f31207a));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f16010b;
                boolean z10 = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator<c> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.a(it.next().f16012a, activity)) {
                            z10 = true;
                            break;
                        }
                    }
                }
                c cVar = new c(activity, executor, callback);
                copyOnWriteArrayList.add(cVar);
                if (z10) {
                    Iterator<c> it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(next.f16012a));
                    c cVar2 = next;
                    m newLayoutInfo = cVar2 != null ? cVar2.f16015d : null;
                    if (newLayoutInfo != null) {
                        Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
                        cVar.f16015d = newLayoutInfo;
                        cVar.f16013b.execute(new f(5, cVar, newLayoutInfo));
                    }
                } else {
                    aVar.a(activity);
                }
                Unit unit2 = Unit.f31176a;
                reentrantLock.unlock();
                unit = Unit.f31176a;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (unit == null) {
            callback.accept(new m(EmptyList.f31207a));
        }
    }

    @Override // I1.a
    public final void b(@NotNull D0.a<m> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (f16008e) {
            try {
                if (this.f16009a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (c callbackWrapper : this.f16010b) {
                    if (callbackWrapper.f16014c == callback) {
                        Intrinsics.checkNotNullExpressionValue(callbackWrapper, "callbackWrapper");
                        arrayList.add(callbackWrapper);
                    }
                }
                this.f16010b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((c) it.next()).f16012a;
                    CopyOnWriteArrayList<c> copyOnWriteArrayList = this.f16010b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator<c> it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (Intrinsics.a(it2.next().f16012a, activity)) {
                                }
                            }
                        }
                    }
                    androidx.window.layout.adapter.sidecar.a aVar = this.f16009a;
                    if (aVar != null) {
                        aVar.b(activity);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
