package androidx.camera.camera2.pipe.compat;

import J5.w5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/camera/camera2/pipe/compat/N0;", "", "Landroidx/camera/camera2/pipe/compat/G0;", "cameraOpener", "Landroidx/camera/camera2/pipe/compat/y0;", "camera2MetadataProvider", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroidx/camera/camera2/pipe/compat/z0;", "camera2Quirks", "LG/z;", "timeSource", "Landroidx/camera/camera2/pipe/h$b;", "cameraInteropConfig", "LG/y;", "threads", "<init>", "(Landroidx/camera/camera2/pipe/compat/G0;Landroidx/camera/camera2/pipe/compat/y0;Landroidx/camera/camera2/pipe/internal/c;Landroidx/camera/camera2/pipe/compat/z0;LG/z;Landroidx/camera/camera2/pipe/h$b;LG/y;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G0 f12621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC1408y0 f12622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f12623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C1410z0 f12624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final G.z f12625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.h.b f12626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final G.y f12627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final C3304t f12628h;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/N0$a;", "", "<init>", "()V", "", "CAMERA_OPEN_TIMEOUT_MS", "J", "CAMERA_OPEN_CANCEL_TIMEOUT_MS", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public N0(@NotNull G0 cameraOpener, @NotNull InterfaceC1408y0 camera2MetadataProvider, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull C1410z0 camera2Quirks, @NotNull G.z timeSource, @Nullable androidx.camera.camera2.pipe.h.b bVar, @NotNull G.y threads) {
        Intrinsics.checkNotNullParameter(cameraOpener, "cameraOpener");
        Intrinsics.checkNotNullParameter(camera2MetadataProvider, "camera2MetadataProvider");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(camera2Quirks, "camera2Quirks");
        Intrinsics.checkNotNullParameter(timeSource, "timeSource");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f12621a = cameraOpener;
        this.f12622b = camera2MetadataProvider;
        this.f12623c = cameraErrorListener;
        this.f12624d = camera2Quirks;
        this.f12625e = timeSource;
        this.f12626f = bVar;
        this.f12627g = threads;
        this.f12628h = C3279g.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Nullable
    public final Object a(@NotNull String str, int i10, long j10, @NotNull InterfaceC1391p0 interfaceC1391p0, @NotNull F f10, @NotNull p077ed.c cVar) throws Throwable {
        O0 frame;
        InterfaceC1391p0 interfaceC1391p1;
        F f11;
        int i11;
        long j11;
        String str2;
        if (cVar instanceof O0) {
            frame = (O0) cVar;
            int i12 = frame.f12640h;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                frame.f12640h = i12 - Integer.MIN_VALUE;
            } else {
                frame = new O0(this, cVar);
            }
        } else {
            frame = new O0(this, cVar);
        }
        Object objF = frame.f12638f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = frame.f12640h;
        if (i13 != 0) {
            if (i13 == 1) {
                long j12 = frame.f12637e;
                int i14 = frame.f12636d;
                F f12 = frame.f12635c;
                InterfaceC1391p0 interfaceC1391p2 = frame.f12634b;
                str2 = frame.f12633a;
                kotlin.q.b(objF);
                i11 = i14;
                f11 = f12;
                j11 = j12;
                interfaceC1391p1 = interfaceC1391p2;
            } else {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(objF);
            }
        }
        kotlin.q.b(objF);
        frame.f12633a = str;
        frame.f12634b = interfaceC1391p0;
        frame.f12635c = f10;
        frame.f12636d = i10;
        frame.f12637e = j10;
        frame.f12640h = 1;
        Object objD = this.f12622b.d(str, frame);
        if (objD == coroutineSingletons) {
            return coroutineSingletons;
        }
        interfaceC1391p1 = interfaceC1391p0;
        f11 = f10;
        i11 = i10;
        j11 = j10;
        objF = objD;
        str2 = str;
        androidx.camera.camera2.pipe.g gVar = (androidx.camera.camera2.pipe.g) objF;
        androidx.camera.camera2.pipe.h.b bVar = this.f12626f;
        P0 p10 = new P0(this, str2, new C1371g(str2, gVar, i11, j11, this.f12625e, this.f12623c, interfaceC1391p1, this.f12624d, this.f12627g, f11, bVar != null ? bVar.f13138a : null, bVar != null ? bVar.f13139b : null, null), null);
        frame.f12633a = null;
        frame.f12634b = null;
        frame.f12635c = null;
        frame.f12640h = 2;
        p316te.M0 m1 = new p316te.M0(frame.getF37585b(), frame);
        objF = w5.f(m1, true, m1, p10);
        if (objF == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }
}
