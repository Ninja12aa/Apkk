package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener", f = "RetryingCameraStateOpener.kt", l = {236, 275}, m = "tryOpenCamera-7pD7j80$camera_camera2_pipe", v = 1)
public final class O0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1391p0 f12634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f12635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f12638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N0 f12639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12640h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(N0 n10, p045cd.b<? super O0> bVar) {
        super(bVar);
        this.f12639g = n10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12638f = obj;
        this.f12640h |= Integer.MIN_VALUE;
        return this.f12639g.a(null, 0, 0L, null, null, this);
    }
}
