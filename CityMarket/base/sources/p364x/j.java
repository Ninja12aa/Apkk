package p364x;

import B.d;
import E.C0575p;
import O.C0966q;
import O.InterfaceC0969u;
import O.l0;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.Q0;
import androidx.camera.camera2.impl.e1;
import androidx.camera.camera2.impl.m1;
import androidx.camera.core.C1419f;
import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.g;
import androidx.camera.core.impl.h;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.H;
import p316te.L0;

/* JADX INFO: compiled from: CameraInternalAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lx/j;", "Landroidx/camera/core/impl/CameraInternal;", "LB/d;", "config", "Landroidx/camera/camera2/impl/e1;", "useCaseManager", "LO/u;", "cameraInfo", "Landroidx/camera/core/impl/h;", "cameraController", "Landroidx/camera/camera2/impl/m1;", "threads", "Lx/l;", "cameraStateAdapter", "<init>", "(LB/d;Landroidx/camera/camera2/impl/e1;LO/u;Landroidx/camera/core/impl/h;Landroidx/camera/camera2/impl/m1;Lx/l;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements CameraInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e1 f37225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0969u f37226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h f37227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final m1 f37228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f37229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f37230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public g f37231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public l0 f37233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p300se.a f37234j;

    /* JADX INFO: compiled from: CameraInternalAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "androidx.camera.camera2.adapter.CameraInternalAdapter$onRemoved$2", f = "CameraInternalAdapter.kt", l = {161}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37235a;

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return j.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37235a;
            if (i10 == 0) {
                q.b(obj);
                l lVar = j.this.f37229e;
                lVar.getClass();
                C1419f c1419f = new C1419f(8, null);
                Intrinsics.checkNotNullExpressionValue(c1419f, "create(...)");
                synchronized (lVar.f37241a) {
                    try {
                        if (!lVar.f37247g) {
                            String str = C1306c.f12063a;
                            if (h0.e(3, "CXCP")) {
                                Log.d(C1306c.f12063a, "Camera is removed, forcing state to CLOSED.");
                            }
                            lVar.f37247g = true;
                            CameraInternal.State state = CameraInternal.State.CLOSED;
                            lVar.f37245e = state;
                            lVar.f37246f = c1419f;
                            lVar.c(state, c1419f);
                            lVar.f37244d = null;
                            Unit unit = Unit.f31176a;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                e1 e1Var = j.this.f37225a;
                this.f37235a = 1;
                if (e1Var.e(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: CameraInternalAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "androidx.camera.camera2.adapter.CameraInternalAdapter$release$1", f = "CameraInternalAdapter.kt", l = {96}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37237a;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return j.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37237a;
            j jVar = j.this;
            if (i10 == 0) {
                q.b(obj);
                e1 e1Var = jVar.f37225a;
                this.f37237a = 1;
                if (e1Var.e(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            H.b(jVar.f37228d.f12270a);
            return Unit.f31176a;
        }
    }

    public j(@NotNull d config, @NotNull e1 useCaseManager, @NotNull InterfaceC0969u cameraInfo, @NotNull h cameraController, @NotNull m1 threads, @NotNull l cameraStateAdapter) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(useCaseManager, "useCaseManager");
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(cameraStateAdapter, "cameraStateAdapter");
        this.f37225a = useCaseManager;
        this.f37226b = cameraInfo;
        this.f37227c = cameraController;
        this.f37228d = threads;
        this.f37229e = cameraStateAdapter;
        String str = config.f213a;
        this.f37230f = str;
        C0966q.a aVar = C0966q.f5402a;
        Intrinsics.checkNotNullExpressionValue(aVar, "defaultConfig(...)");
        this.f37231g = aVar;
        this.f37232h = k.f37239a.b();
        this.f37234j = p300se.b.a(false);
        String str2 = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "Created " + this + " for " + ((Object) C0575p.c(str)));
        }
    }

    @Override // androidx.camera.core.UseCase.b
    public final void b(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f37225a.a(useCase);
    }

    @Override // androidx.camera.core.UseCase.b
    public final void d(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        e1 e1Var = this.f37225a;
        e1Var.getClass();
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        synchronized (e1Var.f12152m) {
            try {
                if (e1Var.f12154o.contains(useCase)) {
                    e1Var.l(e1Var.f12154o);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void e(@Nullable g gVar) {
        g gVar2;
        if (gVar == null) {
            gVar2 = C0966q.f5402a;
            Intrinsics.checkNotNullExpressionValue(gVar2, "defaultConfig(...)");
        } else {
            gVar2 = gVar;
        }
        this.f37231g = gVar2;
        l0 l0VarF = gVar != null ? gVar.F() : null;
        this.f37233i = l0VarF;
        e1 e1Var = this.f37225a;
        synchronized (e1Var.f12152m) {
            e1Var.f12153n = l0VarF;
            Unit unit = Unit.f31176a;
        }
    }

    @Override // androidx.camera.core.UseCase.b
    public final void f(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        e1 e1Var = this.f37225a;
        e1Var.getClass();
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        synchronized (e1Var.f12152m) {
            try {
                if (e1Var.f12154o.contains(useCase)) {
                    e1Var.m();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final h getF37227c() {
        return this.f37227c;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final g getF37231g() {
        return this.f37231g;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void i(boolean z10) {
        e1 e1Var = this.f37225a;
        synchronized (e1Var.f12152m) {
            e1Var.f12156q = z10;
            Q0 q0I = e1Var.i();
            if (q0I != null) {
                q0I.d(z10);
                Unit unit = Unit.f31176a;
            }
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final boolean j() {
        return this.f37234j.b();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void k(@NotNull Collection<UseCase> useCasesToAdd) {
        Intrinsics.checkNotNullParameter(useCasesToAdd, "useCasesToAdd");
        this.f37225a.d(CollectionsKt.i0(useCasesToAdd));
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void l(@NotNull Collection<UseCase> useCasesToRemove) {
        Intrinsics.checkNotNullParameter(useCasesToRemove, "useCasesToRemove");
        this.f37225a.h(CollectionsKt.i0(useCasesToRemove));
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void m() {
        String str = C1306c.f12063a;
        if (h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, this + " received removed signal. Cleaning up.");
        }
        if (this.f37234j.a()) {
            C3279g.e(this.f37228d.f12270a, null, null, new a(null), 3);
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public final void o(boolean z10) {
        e1 e1Var = this.f37225a;
        synchronized (e1Var.f12152m) {
            e1Var.f12158s = z10;
            Unit unit = Unit.f31176a;
        }
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final InterfaceC0969u getF37226b() {
        return this.f37226b;
    }

    @Override // androidx.camera.core.UseCase.b
    public final void q(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        this.f37225a.g(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    @NotNull
    public final ListenableFuture<Void> release() {
        L0 l0E = C3279g.e(this.f37228d.f12270a, null, null, new b(null), 3);
        Intrinsics.checkNotNullParameter(l0E, "<this>");
        h0.b.d dVarA = p111h0.b.a(new W7.e(9, l0E, "Job.asListenableFuture"));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        return dVarA;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CameraInternalAdapter<");
        sb2.append((Object) C0575p.c(this.f37230f));
        sb2.append('(');
        return p183l7.h.g(sb2, this.f37232h, ")>");
    }
}
