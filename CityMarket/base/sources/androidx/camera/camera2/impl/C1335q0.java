package androidx.camera.camera2.impl;

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3273d;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlashControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/impl/q0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "Landroidx/camera/camera2/impl/E0;", "state3AControl", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/P0;", "torchControl", "LA/J;", "useFlashModeTorchFor3aUpdate", "<init>", "(Landroidx/camera/camera2/impl/q;Landroidx/camera/camera2/impl/E0;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/P0;LA/J;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1335q0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f12304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E0 f12305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final m1 f12306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final P0 f12307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final A.J f12308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f12310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public volatile androidx.camera.core.U.j f12311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final androidx.camera.core.U.j f12312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public C3304t f12313j;

    public C1335q0(@NotNull InterfaceC1334q cameraProperties, @NotNull E0 state3AControl, @NotNull m1 threads, @NotNull P0 torchControl, @NotNull A.J useFlashModeTorchFor3aUpdate) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(state3AControl, "state3AControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(torchControl, "torchControl");
        Intrinsics.checkNotNullParameter(useFlashModeTorchFor3aUpdate, "useFlashModeTorchFor3aUpdate");
        this.f12304a = cameraProperties;
        this.f12305b = state3AControl;
        this.f12306c = threads;
        this.f12307d = torchControl;
        this.f12308e = useFlashModeTorchFor3aUpdate;
        this.f12310g = 2;
        this.f12312i = this.f12311h;
        C3279g.a(Unit.f31176a);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12309f = useCaseCameraRequestControl;
        e(this.f12310g, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j10, p077ed.c cVar) {
        C1321j0 c1321j0;
        C3304t c3304t;
        if (cVar instanceof C1321j0) {
            c1321j0 = (C1321j0) cVar;
            int i10 = c1321j0.f12224e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1321j0.f12224e = i10 - Integer.MIN_VALUE;
            } else {
                c1321j0 = new C1321j0(this, cVar);
            }
        } else {
            c1321j0 = new C1321j0(this, cVar);
        }
        Object obj = c1321j0.f12222c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1321j0.f12224e;
        if (i11 == 0) {
            kotlin.q.b(obj);
            C3304t c3304tB = C3279g.b();
            B.r rVar = new B.r(c3304tB, 10);
            Ae.b bVar = p316te.X.f36277a;
            p316te.C0 c10 = p395ye.s.f38119a;
            C1323k0 c1323k0 = new C1323k0(j10, this, rVar, null);
            c1321j0.f12221b = c3304tB;
            c1321j0.f12220a = j10;
            c1321j0.f12224e = 1;
            if (C3279g.h(c10, c1323k0, c1321j0) == coroutineSingletons) {
                return coroutineSingletons;
            }
            c3304t = c3304tB;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c1321j0.f12220a;
            c3304t = c1321j0.f12221b;
            kotlin.q.b(obj);
        }
        return C3279g.d(this.f12306c.f12270a, null, null, new C1325l0(c3304t, j10, null), 3);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        this.f12310g = 2;
        this.f12311h = null;
        C3304t c3304t = this.f12313j;
        if (c3304t != null) {
            p183l7.i.k("There is a new flash mode being set or camera was closed", c3304t);
        }
        this.f12313j = null;
        e(2, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object d(@NotNull p077ed.c cVar) {
        C1327m0 c1327m0;
        int i10;
        if (cVar instanceof C1327m0) {
            c1327m0 = (C1327m0) cVar;
            int i11 = c1327m0.f12269d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1327m0.f12269d = i11 - Integer.MIN_VALUE;
            } else {
                c1327m0 = new C1327m0(this, cVar);
            }
        } else {
            c1327m0 = new C1327m0(this, cVar);
        }
        Object obj = c1327m0.f12267b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c1327m0.f12269d;
        if (i12 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "FlashControl: Waiting for any ongoing update to be completed");
            }
            int i13 = this.f12310g;
            C3304t c3304tA = this.f12313j;
            if (c3304tA == null) {
                c3304tA = C3279g.a(Unit.f31176a);
            }
            c1327m0.f12266a = i13;
            c1327m0.f12269d = 1;
            if (c3304tA.n(c1327m0) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i13;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c1327m0.f12266a;
            kotlin.q.b(obj);
        }
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "awaitFlashModeUpdate: initialFlashMode = " + i10);
        }
        return new Integer(i10);
    }

    @NotNull
    public final C3304t e(int i10, boolean z10) {
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            String str2 = C1306c.f12063a;
            StringBuilder sbK = E.z.k(i10, "setFlashAsync: flashMode = ", ", requestControl = ");
            sbK.append(this.f12309f);
            Log.d(str2, sbK.toString());
        }
        C3304t c3304tB = C3279g.b();
        if (this.f12309f != null) {
            this.f12310g = i10;
            if (z10) {
                C3304t c3304t = this.f12313j;
                if (c3304t != null) {
                    p183l7.i.k("There is a new flash mode being set or camera was closed", c3304t);
                }
                this.f12313j = null;
            } else {
                C3304t c3304t2 = this.f12313j;
                if (c3304t2 != null) {
                    p364x.t.c(c3304tB, c3304t2);
                }
            }
            this.f12313j = c3304tB;
            E0 e10 = this.f12305b;
            synchronized (e10.f11742d) {
                e10.f11746h = i10;
                Unit unit = Unit.f31176a;
            }
            p364x.t.c(e10.g(), c3304tB);
        } else {
            p183l7.i.k("Camera is not active.", c3304tB);
        }
        return c3304tB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Nullable
    public final Object f(@NotNull p077ed.c cVar) {
        C1329n0 c1329n0;
        ArrayList arrayList;
        ArrayList arrayList2;
        C3304t c3304tG;
        C3304t c3304tE;
        if (cVar instanceof C1329n0) {
            c1329n0 = (C1329n0) cVar;
            int i10 = c1329n0.f12286e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1329n0.f12286e = i10 - Integer.MIN_VALUE;
            } else {
                c1329n0 = new C1329n0(this, cVar);
            }
        } else {
            c1329n0 = new C1329n0(this, cVar);
        }
        Object objB = c1329n0.f12284c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1329n0.f12286e;
        if (i11 != 0) {
            if (i11 == 1) {
                arrayList = c1329n0.f12283b;
                arrayList2 = c1329n0.f12282a;
                kotlin.q.b(objB);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(objB);
            }
            return Unit.f31176a;
        }
        kotlin.q.b(objB);
        arrayList = new ArrayList();
        long millis = TimeUnit.SECONDS.toMillis(3L);
        c1329n0.f12282a = arrayList;
        c1329n0.f12283b = arrayList;
        c1329n0.f12286e = 1;
        objB = b(millis, c1329n0);
        if (objB == obj) {
            return obj;
        }
        arrayList2 = arrayList;
        arrayList.add(objB);
        boolean zE = C1330o.e(this.f12304a.getF12302c());
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "setExternalFlashAeModeAsync: isExternalFlashAeModeSupported = " + zE);
        }
        if (zE) {
            E0 e10 = this.f12305b;
            synchronized (e10.f11742d) {
                e10.f11748j = true;
                Unit unit = Unit.f31176a;
            }
            c3304tG = e10.g();
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "setExternalFlashAeModeAsync: need to wait for state3AControl.updateSignal");
            }
            c3304tG.L(new Je.z(2));
        } else {
            c3304tG = null;
        }
        if (c3304tG != null) {
            arrayList2.add(c3304tG);
        }
        boolean zA = this.f12308e.a();
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "setTorchIfRequired: shouldUseFlashModeTorch = " + zA);
        }
        if (zA) {
            P0.a.f11879b.getClass();
            c3304tE = P0.e(this.f12307d, P0.a.f11881d, true, 2);
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "setTorchIfRequired: need to wait for torch control to be completed");
            }
            c3304tE.L(new A3.a(6));
        } else {
            c3304tE = null;
        }
        if (c3304tE != null) {
            arrayList2.add(c3304tE);
        }
        c1329n0.f12282a = null;
        c1329n0.f12283b = null;
        c1329n0.f12286e = 2;
        if (C3273d.a(arrayList2, c1329n0) == obj) {
            return obj;
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object g(@NotNull p077ed.c cVar) {
        C1331o0 c1331o0;
        if (cVar instanceof C1331o0) {
            c1331o0 = (C1331o0) cVar;
            int i10 = c1331o0.f12291c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1331o0.f12291c = i10 - Integer.MIN_VALUE;
            } else {
                c1331o0 = new C1331o0(this, cVar);
            }
        } else {
            c1331o0 = new C1331o0(this, cVar);
        }
        Object obj = c1331o0.f12289a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c1331o0.f12291c;
        if (i11 == 0) {
            kotlin.q.b(obj);
            Ae.b bVar = p316te.X.f36277a;
            p316te.C0 c10 = p395ye.s.f38119a;
            C1333p0 c1333p0 = new C1333p0(this, null);
            c1331o0.f12291c = 1;
            if (C3279g.h(c10, c1333p0, c1331o0) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        if (C1330o.e(this.f12304a.getF12302c())) {
            E0 e10 = this.f12305b;
            synchronized (e10.f11742d) {
                e10.f11748j = false;
                Unit unit = Unit.f31176a;
            }
            e10.g();
        }
        if (this.f12308e.a()) {
            P0.a.f11879b.getClass();
            P0.e(this.f12307d, 0, true, 2);
        }
        return Unit.f31176a;
    }
}
