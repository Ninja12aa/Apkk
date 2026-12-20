package H1;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.Lambda;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: WindowInfoTracker.kt */
/* JADX INFO: loaded from: classes.dex */
public interface j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f2758a = a.f2759a;

    /* JADX INFO: compiled from: WindowInfoTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LH1/j$a;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f2759a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final SynchronizedLazyImpl f2760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final b f2761c;

        /* JADX INFO: renamed from: H1.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowInfoTracker.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LI1/a;", "invoke", "()LI1/a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public static final class C0037a extends Lambda implements Function0<I1.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0037a f2762a = new C0037a();

            public C0037a() {
                super(0);
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final I1.a invoke() {
                WindowLayoutComponent component;
                I1.a dVar;
                try {
                    ClassLoader loader = j.class.getClassLoader();
                    i iVar = loader != null ? new i(loader, new E1.d(loader)) : null;
                    if (iVar == null || (component = iVar.a()) == null) {
                        return null;
                    }
                    J1.a.C0045a c0045a = J1.a.f3374b;
                    Intrinsics.checkNotNullExpressionValue(loader, "loader");
                    E1.d adapter = new E1.d(loader);
                    c0045a.getClass();
                    Intrinsics.checkNotNullParameter(component, "component");
                    Intrinsics.checkNotNullParameter(adapter, "adapter");
                    E1.f.f1631a.getClass();
                    int iA = E1.f.a();
                    if (iA >= 2) {
                        dVar = new J1.e(component);
                    } else {
                        dVar = iA == 1 ? new J1.d(component, adapter) : new J1.b();
                    }
                    return dVar;
                } catch (Throwable unused) {
                    a aVar = a.f2759a;
                    return null;
                }
            }
        }

        static {
            J.f31221a.b(j.class).q();
            f2760b = kotlin.m.b(C0037a.f2762a);
            f2761c = b.f2736a;
        }

        private a() {
        }

        @NotNull
        public static l a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            I1.a aVar = (I1.a) f2760b.getValue();
            if (aVar == null) {
                androidx.window.layout.adapter.sidecar.b.f16006c.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                if (androidx.window.layout.adapter.sidecar.b.f16007d == null) {
                    ReentrantLock reentrantLock = androidx.window.layout.adapter.sidecar.b.f16008e;
                    reentrantLock.lock();
                    try {
                        if (androidx.window.layout.adapter.sidecar.b.f16007d == null) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            SidecarCompat sidecarCompat = null;
                            try {
                                SidecarCompat.f15994f.getClass();
                                E1.k kVarC = SidecarCompat.a.c();
                                if (kVarC != null) {
                                    E1.k.f1645f.getClass();
                                    E1.k other = E1.k.f1646g;
                                    Intrinsics.checkNotNullParameter(other, "other");
                                    Object value = kVarC.f1651e.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value, "<get-bigInteger>(...)");
                                    Object value2 = other.f1651e.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value2, "<get-bigInteger>(...)");
                                    if (((BigInteger) value).compareTo((BigInteger) value2) >= 0) {
                                        SidecarCompat sidecarCompat2 = new SidecarCompat(context);
                                        if (sidecarCompat2.j()) {
                                            sidecarCompat = sidecarCompat2;
                                        }
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            androidx.window.layout.adapter.sidecar.b.f16007d = new androidx.window.layout.adapter.sidecar.b(sidecarCompat);
                        }
                        Unit unit = Unit.f31176a;
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                aVar = androidx.window.layout.adapter.sidecar.b.f16007d;
                Intrinsics.c(aVar);
            }
            l tracker = new l(p.f2780b, aVar);
            f2761c.getClass();
            Intrinsics.checkNotNullParameter(tracker, "tracker");
            return tracker;
        }
    }

    @NotNull
    InterfaceC3325e<m> a(@NotNull Activity activity);
}
