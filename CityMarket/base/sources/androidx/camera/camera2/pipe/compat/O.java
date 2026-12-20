package androidx.camera.camera2.pipe.compat;

import p174kotlin.Metadata;
import p316te.C3304t;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraAvailabilityMonitor$startMonitoring$2", f = "RetryingCameraStateOpener.kt", l = {184}, m = "awaitAvailableCamera", v = 1)
public final class O extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3304t f12629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f12631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(N n10, p045cd.b<? super O> bVar) {
        super(bVar);
        this.f12631c = n10;
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        this.f12630b = obj;
        this.f12632d |= Integer.MIN_VALUE;
        return this.f12631c.b1(0L, this);
    }
}
