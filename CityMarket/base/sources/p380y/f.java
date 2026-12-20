package p380y;

import E.L;
import O.q0;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.O0;
import androidx.camera.camera2.impl.UseCaseCameraRequestControl;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.core.InterfaceC1427n;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p364x.t;

/* JADX INFO: compiled from: Camera2CameraControlCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly/f;", "Ly/e;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f37597a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f37598b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public C1302a.C0161a f37599c = new C1302a.C0161a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public C3304t f37600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public C3304t f37601e;

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(@NotNull L requestMetadata, long j10, @NotNull C1386n result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        synchronized (this.f37598b) {
            try {
                C3304t c3304t = this.f37600d;
                if (c3304t != null) {
                    Integer tagValue = Integer.valueOf(c3304t.hashCode());
                    Intrinsics.checkNotNullParameter(requestMetadata, "<this>");
                    Intrinsics.checkNotNullParameter("Camera2CameraControl.tag", "tagKey");
                    Intrinsics.checkNotNullParameter(tagValue, "tagValue");
                    if (Intrinsics.a(((q0) requestMetadata.d(O0.f11862a, q0.f5404b)).f5405a.get("Camera2CameraControl.tag"), tagValue)) {
                        c3304t.W(null);
                        this.f37600d = null;
                        C3304t c3304t2 = this.f37601e;
                        if (c3304t2 != null) {
                            c3304t2.W(null);
                            this.f37601e = null;
                        }
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p380y.e
    public final void E() {
        synchronized (this.f37597a) {
            this.f37599c = new C1302a.C0161a();
            Unit unit = Unit.f31176a;
        }
    }

    @Override // p380y.e
    public final void Q(@NotNull D.f bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        synchronized (this.f37597a) {
            try {
                for (Config.a<?> aVar : bundle.d()) {
                    Intrinsics.d(aVar, "null cannot be cast to non-null type androidx.camera.core.impl.Config.Option<kotlin.Any>");
                    this.f37599c.f12034a.Y(aVar, Config.OptionPriority.ALWAYS_OVERRIDE, bundle.a(aVar));
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p380y.e
    @NotNull
    public final C3304t b(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl, boolean z10) {
        C1302a c1302aA;
        C3304t c3304tB = C3279g.b();
        synchronized (this.f37597a) {
            c1302aA = this.f37599c.a();
        }
        synchronized (this.f37598b) {
            try {
                if (useCaseCameraRequestControl != null) {
                    if (z10) {
                        C3304t c3304t = this.f37600d;
                        if (c3304t != null) {
                            c3304t.S(new InterfaceC1427n.a("Camera2CameraControl was updated with new options."));
                        }
                    } else {
                        C3304t c3304t2 = this.f37600d;
                        if (c3304t2 != null) {
                            t.c(c3304tB, c3304t2);
                        }
                    }
                    this.f37600d = c3304tB;
                    useCaseCameraRequestControl.l(c1302aA, H.d(new Pair("Camera2CameraControl.tag", Integer.valueOf(c3304tB.hashCode()))));
                } else {
                    C3304t c3304t3 = this.f37601e;
                    if (c3304t3 != null) {
                        c3304t3.S(new InterfaceC1427n.a("Camera2CameraControl was updated with new options."));
                    }
                    this.f37601e = c3304tB;
                    Unit unit = Unit.f31176a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3304tB;
    }

    @Override // p380y.e
    @NotNull
    public final D.f b0() {
        D.f fVar;
        synchronized (this.f37597a) {
            D.f.a.C0014a c0014a = D.f.a.f1125b;
            C1302a c1302aA = this.f37599c.a();
            c0014a.getClass();
            r rVarV = r.V(D.f.a.C0014a.a(c1302aA).f1126a);
            Intrinsics.checkNotNullExpressionValue(rVarV, "from(...)");
            fVar = new D.f(rVarV);
        }
        return fVar;
    }

    @Override // p380y.e
    public final void n() {
        synchronized (this.f37598b) {
            try {
                C3304t c3304t = this.f37600d;
                if (c3304t != null) {
                    this.f37600d = null;
                    c3304t.S(new InterfaceC1427n.a("The camera control has became inactive."));
                }
                C3304t c3304t2 = this.f37601e;
                if (c3304t2 != null) {
                    this.f37601e = null;
                    c3304t2.S(new InterfaceC1427n.a("The camera control has became inactive."));
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
