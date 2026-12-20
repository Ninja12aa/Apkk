package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import android.util.Log;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;
import p363we.C3327g;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/G1;", "Landroidx/camera/camera2/pipe/compat/D1;", "LE/p;", "cameraId", "LH/l;", "graphListener", "Lte/G;", "scope", "<init>", "(Ljava/lang/String;LH/l;Lte/G;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G1 implements D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f12552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final H.l f12553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p316te.G f12554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f12556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public C1 f12558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p363we.K f12559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final InterfaceC3325e<J0> f12560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public J0 f12561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public p316te.L0 f12562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public G.C f12563l;

    private G1(String cameraId, H.l graphListener, p316te.G scope) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f12552a = cameraId;
        this.f12553b = graphListener;
        this.f12554c = scope;
        this.f12555d = E1.f12544a.b();
        this.f12556e = new Object();
        p395ye.C c10 = p363we.M.f36969a;
        p363we.K kA = p363we.M.a(1, 3, BufferOverflow.SUSPEND);
        this.f12559h = kA;
        this.f12560i = C3327g.c(kA);
        Q0 q10 = Q0.f12721a;
        this.f12561j = q10;
        if (!kA.f(q10)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public /* synthetic */ G1(String str, H.l lVar, p316te.G g10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lVar, g10);
    }

    @Override // androidx.camera.camera2.pipe.compat.D1
    public final void a(@Nullable C0573n c0573n) {
        J0 j10;
        synchronized (this.f12556e) {
            try {
                if (this.f12557f) {
                    return;
                }
                this.f12557f = true;
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", "Disconnecting " + this);
                }
                C1 c10 = this.f12558g;
                if (c10 != null) {
                    synchronized (c10.f12499b) {
                        c10.f12500c = true;
                        Unit unit = Unit.f31176a;
                    }
                }
                p316te.L0 l9 = this.f12562k;
                if (l9 != null) {
                    InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                    l9.b(null);
                }
                G.C c11 = this.f12563l;
                if (c11 != null) {
                    c11.release();
                }
                synchronized (this.f12556e) {
                    j10 = this.f12561j;
                }
                if (!(j10 instanceof K0)) {
                    if (!(j10 instanceof L0)) {
                        b(new L0(null, 1, null));
                    }
                    b(new K0(this.f12552a, ClosedReason.APP_DISCONNECTED, null, null, null, null, null, null, c0573n, 252, null));
                }
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(J0 j10) {
        this.f12561j = j10;
        if (this.f12559h.f(j10)) {
            return;
        }
        throw new IllegalStateException(("Failed to emit " + j10 + " in " + this).toString());
    }

    @Override // androidx.camera.camera2.pipe.compat.D1
    @NotNull
    public final InterfaceC3325e<J0> getState() {
        return this.f12560i;
    }

    @NotNull
    public final String toString() {
        return "VirtualCamera-" + this.f12555d;
    }
}
