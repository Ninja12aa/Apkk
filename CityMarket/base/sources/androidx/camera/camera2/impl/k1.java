package androidx.camera.camera2.impl;

import A.InterfaceC0529n;
import E.C0577s;
import android.util.Log;
import android.view.Surface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3304t;

/* JADX INFO: compiled from: UseCaseSurfaceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/impl/k1;", "LE/s$b;", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/pipe/h;", "cameraPipe", "LA/n;", "inactiveSurfaceCloser", "Lx/C;", "sessionConfigAdapter", "<init>", "(Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/pipe/h;LA/n;Lx/C;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class k1 implements C0577s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final m1 f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h f12241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC0529n f12242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p364x.C f12243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f12244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public p316te.N f12245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public LinkedHashMap f12247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public C3304t f12248i;

    public k1(@NotNull m1 threads, @NotNull androidx.camera.camera2.pipe.h cameraPipe, @NotNull InterfaceC0529n inactiveSurfaceCloser, @NotNull p364x.C sessionConfigAdapter) {
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
        Intrinsics.checkNotNullParameter(inactiveSurfaceCloser, "inactiveSurfaceCloser");
        Intrinsics.checkNotNullParameter(sessionConfigAdapter, "sessionConfigAdapter");
        this.f12240a = threads;
        this.f12241b = cameraPipe;
        this.f12242c = inactiveSurfaceCloser;
        this.f12243d = sessionConfigAdapter;
        this.f12244e = new Object();
        this.f12246g = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object c(k1 k1Var, List list, long j10, p077ed.c cVar) {
        g1 g1Var;
        k1Var.getClass();
        if (cVar instanceof g1) {
            g1Var = (g1) cVar;
            int i10 = g1Var.f12192c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                g1Var.f12192c = i10 - Integer.MIN_VALUE;
            } else {
                g1Var = new g1(k1Var, cVar);
            }
        } else {
            g1Var = new g1(k1Var, cVar);
        }
        Object objC = g1Var.f12190a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = g1Var.f12192c;
        if (i11 == 0) {
            kotlin.q.b(objC);
            h1 h1Var = new h1(list, null);
            g1Var.f12192c = 1;
            objC = p316te.V0.c(j10, h1Var, g1Var);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(objC);
        }
        Object obj = (List) objC;
        if (obj == null) {
            obj = EmptyList.f31207a;
        }
        return obj;
    }

    public static final void d(k1 listener) {
        Set setKeySet;
        C0577s c0577sD = listener.f12241b.d();
        c0577sD.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (c0577sD.f1445a) {
            try {
                c0577sD.f1447c.add(listener);
                LinkedHashMap linkedHashMap = c0577sD.f1446b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Number) entry.getValue()).intValue() > 0) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                setKeySet = linkedHashMap2.keySet();
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            listener.a((Surface) it.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object e(k1 k1Var, p077ed.c cVar) throws Throwable {
        f1 f1Var;
        if (cVar instanceof f1) {
            f1Var = (f1) cVar;
            int i10 = f1Var.f12174c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f1Var.f12174c = i10 - Integer.MIN_VALUE;
            } else {
                f1Var = new f1(k1Var, cVar);
            }
        } else {
            f1Var = new f1(k1Var, cVar);
        }
        Object objY = f1Var.f12172a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = f1Var.f12174c;
        try {
            if (i11 == 0) {
                kotlin.q.b(objY);
                synchronized (k1Var.f12244e) {
                    p316te.N n10 = k1Var.f12245f;
                    if (n10 == null || k1Var.f12248i != null) {
                        return Boolean.FALSE;
                    }
                    f1Var.f12174c = 1;
                    objY = n10.y(f1Var);
                    if (objY == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(objY);
            }
            return objY;
        } catch (CancellationException unused) {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(5, "CXCP")) {
                Log.w(C1306c.f12063a, "Surface setup was cancelled");
            }
            return Boolean.FALSE;
        }
    }

    @Override // E.C0577s.b
    public final void a(@NotNull Surface surface) {
        O.K k10;
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.f12244e) {
            try {
                LinkedHashMap linkedHashMap = this.f12247h;
                if (linkedHashMap != null && (k10 = (O.K) linkedHashMap.get(surface)) != null) {
                    if (!this.f12246g.containsKey(surface)) {
                        String str = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(3, "CXCP")) {
                            Log.d(C1306c.f12063a, "SurfaceActive " + k10 + " in " + this);
                        }
                        this.f12246g.put(surface, k10);
                        try {
                            k10.d();
                        } catch (O.K.a e10) {
                            String str2 = C1306c.f12063a;
                            if (androidx.camera.core.h0.e(5, "CXCP")) {
                                Log.w(C1306c.f12063a, "Error when " + surface + " going to increase the use count.", e10);
                            }
                            p364x.C c10 = this.f12243d;
                            O.K k11 = e10.f5304a;
                            Intrinsics.checkNotNullExpressionValue(k11, "getDeferrableSurface(...)");
                            c10.a(k11);
                        }
                    }
                    Unit unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // E.C0577s.b
    public final void b(@NotNull Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        synchronized (this.f12244e) {
            try {
                O.K k10 = (O.K) this.f12246g.remove(surface);
                if (k10 != null) {
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "SurfaceInactive " + k10 + " in " + this);
                    }
                    this.f12242c.c(k10);
                    try {
                        k10.b();
                    } catch (IllegalStateException e10) {
                        String str2 = C1306c.f12063a;
                        if (androidx.camera.core.h0.e(5, "CXCP")) {
                            Log.w(C1306c.f12063a, "Error when " + surface + " going to decrease the use count.", e10);
                        }
                    }
                    f();
                    Unit unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f12244e) {
            try {
                if (this.f12246g.isEmpty() && this.f12247h == null) {
                    String str = C1306c.f12063a;
                    if (androidx.camera.core.h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, this + " remove surface listener");
                    }
                    C0577s c0577sD = this.f12241b.d();
                    c0577sD.getClass();
                    Intrinsics.checkNotNullParameter(this, "listener");
                    synchronized (c0577sD.f1445a) {
                        c0577sD.f1447c.remove(this);
                    }
                    C3304t c3304t = this.f12248i;
                    if (c3304t != null) {
                        c3304t.W(Unit.f31176a);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
