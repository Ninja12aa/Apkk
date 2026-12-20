package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/fragment/app/q;", "", "Landroidx/fragment/app/t;", "fragmentManager", "<init>", "(Landroidx/fragment/app/t;)V", "a", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final t f15120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CopyOnWriteArrayList<a> f15121b;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/fragment/app/q$a;", "", "Landroidx/fragment/app/t$k;", "callback", "", "recursive", "<init>", "(Landroidx/fragment/app/t$k;Z)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final t.k f15122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f15123b;

        public a(@NotNull t.k callback, boolean z10) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f15122a = callback;
            this.f15123b = z10;
        }
    }

    public q(@NotNull t fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.f15120a = fragmentManager;
        this.f15121b = new CopyOnWriteArrayList<>();
    }

    public final void a(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.a(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void b(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        t tVar = this.f15120a;
        Context context = tVar.f15173x.f15114b;
        ComponentCallbacksC1470g componentCallbacksC1470g = tVar.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.b(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void c(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.c(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void d(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.d(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void e(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        t tVar = this.f15120a;
        ComponentCallbacksC1470g componentCallbacksC1470g = tVar.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.e(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.a(tVar, f10);
            }
        }
    }

    public final void f(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.f(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void g(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        t tVar = this.f15120a;
        Context context = tVar.f15173x.f15114b;
        ComponentCallbacksC1470g componentCallbacksC1470g = tVar.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.g(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void h(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.h(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void i(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.i(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void j(@NotNull ComponentCallbacksC1470g f10, @NotNull Bundle outState, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.j(f10, outState, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void k(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.k(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void l(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.l(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void m(@NotNull ComponentCallbacksC1470g f10, @NotNull View v10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(v10, "v");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.m(f10, v10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }

    public final void n(@NotNull ComponentCallbacksC1470g f10, boolean z10) {
        Intrinsics.checkNotNullParameter(f10, "f");
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f15120a.f15175z;
        if (componentCallbacksC1470g != null) {
            t parentFragmentManager = componentCallbacksC1470g.getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "parent.getParentFragmentManager()");
            parentFragmentManager.f15165p.n(f10, true);
        }
        for (a aVar : this.f15121b) {
            if (!z10 || aVar.f15123b) {
                aVar.f15122a.getClass();
            }
        }
    }
}
