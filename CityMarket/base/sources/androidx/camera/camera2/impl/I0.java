package androidx.camera.camera2.impl;

import android.util.Log;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/impl/I0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/impl/q0;", "flashControl", "Landroidx/camera/camera2/impl/m1;", "threads", "<init>", "(Landroidx/camera/camera2/impl/q0;Landroidx/camera/camera2/impl/m1;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1335q0 f11786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f11787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Ce.d f11788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f11789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final LinkedList<a> f11790e;

    /* JADX INFO: compiled from: StillCaptureRequestControl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/camera/camera2/impl/I0$a;", "", "", "Landroidx/camera/core/impl/i;", "captureConfigs", "", "captureMode", "flashType", "Lte/s;", "Ljava/lang/Void;", "result", "<init>", "(Ljava/util/List;IILte/s;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<androidx.camera.core.impl.i> f11791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final InterfaceC3302s<List<Void>> f11794d;

        public a(@NotNull List<androidx.camera.core.impl.i> captureConfigs, int i10, int i11, @NotNull InterfaceC3302s<List<Void>> result) {
            Intrinsics.checkNotNullParameter(captureConfigs, "captureConfigs");
            Intrinsics.checkNotNullParameter(result, "result");
            this.f11791a = captureConfigs;
            this.f11792b = i10;
            this.f11793c = i11;
            this.f11794d = result;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f11791a, aVar.f11791a) && this.f11792b == aVar.f11792b && this.f11793c == aVar.f11793c && Intrinsics.a(this.f11794d, aVar.f11794d);
        }

        public final int hashCode() {
            return this.f11794d.hashCode() + p183l7.h.e(this.f11793c, p183l7.h.e(this.f11792b, this.f11791a.hashCode() * 31, 31), 31);
        }

        @NotNull
        public final String toString() {
            return "CaptureRequest(captureConfigs=" + this.f11791a + ", captureMode=" + this.f11792b + ", flashType=" + this.f11793c + ", result=" + this.f11794d + ')';
        }
    }

    /* JADX INFO: compiled from: StillCaptureRequestControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl$reset$1", f = "StillCaptureRequestControl.kt", l = {222}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.d f11795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public I0 f11796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11797c;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return I0.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            Ce.d dVar;
            I0 i10;
            InterfaceC3302s<List<Void>> interfaceC3302s;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f11797c;
            if (i11 == 0) {
                kotlin.q.b(obj);
                I0 i12 = I0.this;
                dVar = i12.f11788c;
                this.f11795a = dVar;
                this.f11796b = i12;
                this.f11797c = 1;
                if (dVar.a(this, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i10 = i12;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f11796b;
                dVar = this.f11795a;
                kotlin.q.b(obj);
            }
            while (!i10.f11790e.isEmpty()) {
                try {
                    a aVarPoll = i10.f11790e.poll();
                    if (aVarPoll != null && (interfaceC3302s = aVarPoll.f11794d) != null) {
                        interfaceC3302s.S(new androidx.camera.core.V(3, "Capture request is cancelled due to a reset", null));
                    }
                } catch (Throwable th) {
                    dVar.b(null);
                    throw th;
                }
            }
            Unit unit = Unit.f31176a;
            dVar.b(null);
            return Unit.f31176a;
        }
    }

    public I0(@NotNull C1335q0 flashControl, @NotNull m1 threads) {
        Intrinsics.checkNotNullParameter(flashControl, "flashControl");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f11786a = flashControl;
        this.f11787b = threads;
        this.f11788c = Ce.e.a();
        this.f11790e = new LinkedList<>();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(I0 i10, a aVar, UseCaseCameraRequestControl useCaseCameraRequestControl, p077ed.c cVar) {
        L0 l9;
        i10.getClass();
        if (cVar instanceof L0) {
            l9 = (L0) cVar;
            int i11 = l9.f11831e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                l9.f11831e = i11 - Integer.MIN_VALUE;
            } else {
                l9 = new L0(i10, cVar);
            }
        } else {
            l9 = new L0(i10, cVar);
        }
        Object objD = l9.f11829c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = l9.f11831e;
        if (i12 == 0) {
            kotlin.q.b(objD);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "StillCaptureRequestControl: submitting " + aVar + " at " + useCaseCameraRequestControl);
            }
            l9.f11827a = aVar;
            l9.f11828b = useCaseCameraRequestControl;
            l9.f11831e = 1;
            objD = i10.f11786a.d(l9);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            useCaseCameraRequestControl = l9.f11828b;
            aVar = l9.f11827a;
            kotlin.q.b(objD);
        }
        int iIntValue = ((Number) objD).intValue();
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "StillCaptureRequestControl: Issuing single capture");
        }
        return C3279g.d(i10.f11787b.f12275f, null, null, new M0(useCaseCameraRequestControl.h(aVar.f11791a, aVar.f11792b, aVar.f11793c, iIntValue), aVar, null), 3);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f11789d = useCaseCameraRequestControl;
        C3279g.e(this.f11787b.f12275f, null, null, new N0(this, null), 3);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        C3279g.e(this.f11787b.f12275f, null, null, new b(null), 3);
    }
}
