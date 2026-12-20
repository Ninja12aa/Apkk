package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CaptureSessionState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.CaptureSessionState", f = "CaptureSessionState.kt", l = {567}, m = "tryCreateCaptureSession", v = 1)
public final class U0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f12747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureSessionState f12748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12749e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0(CaptureSessionState captureSessionState, p045cd.b<? super U0> bVar) {
        super(bVar);
        this.f12748d = captureSessionState;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12747c = obj;
        this.f12749e |= Integer.MIN_VALUE;
        return CaptureSessionState.l(this.f12748d, this);
    }
}
