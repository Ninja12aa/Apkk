package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl", f = "StillCaptureRequestControl.kt", l = {144}, m = "submitRequest", v = 1)
public final class L0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I0.a f11827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public UseCaseCameraRequestControl f11828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I0 f11830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L0(I0 i10, p045cd.b<? super L0> bVar) {
        super(bVar);
        this.f11830d = i10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11829c = obj;
        this.f11831e |= Integer.MIN_VALUE;
        return I0.b(this.f11830d, null, null, this);
    }
}
