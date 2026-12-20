package A;

import androidx.camera.camera2.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.impl.C1302a;
import androidx.camera.camera2.impl.C1349y;
import androidx.camera.camera2.impl.CapturePipelineImpl;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.P0;
import androidx.camera.camera2.impl.m1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: renamed from: A.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipelineTorchCorrection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LA/g;", "Landroidx/camera/camera2/impl/r;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LYc/a;", "Landroidx/camera/camera2/impl/CapturePipelineImpl;", "capturePipelineImplProvider", "Landroidx/camera/camera2/impl/m1;", "threads", "Landroidx/camera/camera2/impl/P0;", "torchControl", "<init>", "(Landroidx/camera/camera2/impl/q;LYc/a;Landroidx/camera/camera2/impl/m1;Landroidx/camera/camera2/impl/P0;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0522g implements androidx.camera.camera2.impl.r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f33f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f34g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<CapturePipelineImpl> f35a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f36b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final P0 f37c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f39e;

    /* JADX INFO: renamed from: A.g$a */
    /* JADX INFO: compiled from: CapturePipelineTorchCorrection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA/g$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        p396z.c.f38130a.getClass();
        f34g = p396z.c.a(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public C0522g(@NotNull InterfaceC1334q cameraProperties, @NotNull Yc.a<CapturePipelineImpl> capturePipelineImplProvider, @NotNull m1 threads, @NotNull P0 torchControl) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(capturePipelineImplProvider, "capturePipelineImplProvider");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Intrinsics.checkNotNullParameter(torchControl, "torchControl");
        this.f35a = capturePipelineImplProvider;
        this.f36b = threads;
        this.f37c = torchControl;
        this.f38d = kotlin.m.b(new C0520e(cameraProperties, 0));
        this.f39e = kotlin.m.b(new C0521f(this, 0));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    @Override // androidx.camera.camera2.impl.r
    @Nullable
    public final Object a(@NotNull List list, int i10, @NotNull C1302a c1302a, int i11, int i12, int i13, @NotNull p077ed.c cVar) {
        C0523h c0523h;
        boolean z10;
        boolean z11;
        if (cVar instanceof C0523h) {
            c0523h = (C0523h) cVar;
            int i14 = c0523h.f43d;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c0523h.f43d = i14 - Integer.MIN_VALUE;
            } else {
                c0523h = new C0523h(this, cVar);
            }
        } else {
            c0523h = new C0523h(this, cVar);
        }
        C0523h c0523h2 = c0523h;
        Object obj = c0523h2.f41b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = c0523h2.f43d;
        if (i15 == 0) {
            kotlin.q.b(obj);
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        androidx.camera.core.impl.i iVar = (androidx.camera.core.impl.i) it.next();
                        x.o.a aVar = p364x.o.f37266f;
                        boolean zBooleanValue = ((Boolean) this.f38d.getValue()).booleanValue();
                        aVar.getClass();
                        if (x.o.a.a(iVar, i10, zBooleanValue) == 2) {
                            Integer numD = this.f37c.f11873e.d();
                            z10 = numD != null && numD.intValue() == 1;
                        }
                    }
                }
            }
            CapturePipelineImpl capturePipelineImpl = (CapturePipelineImpl) this.f39e.getValue();
            c0523h2.f40a = z10;
            c0523h2.f43d = 1;
            Object objA = capturePipelineImpl.a(list, i10, c1302a, i11, i12, i13, c0523h2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            z11 = z10;
            obj = objA;
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = c0523h2.f40a;
            kotlin.q.b(obj);
        }
        List list3 = (List) obj;
        if (z11) {
            C3279g.e(this.f36b.f12275f, null, null, new C0524i(list3, this, null), 3);
        }
        return list3;
    }

    @Override // androidx.camera.camera2.impl.r
    @Nullable
    public final C1349y b(int i10, int i11, int i12) {
        CapturePipelineImpl capturePipelineImpl = (CapturePipelineImpl) this.f39e.getValue();
        capturePipelineImpl.getClass();
        return new C1349y(capturePipelineImpl, i10, i11, i12);
    }

    @Override // androidx.camera.camera2.impl.r
    public final void c(int i10) {
        ((CapturePipelineImpl) this.f39e.getValue()).f11721l = i10;
    }
}
