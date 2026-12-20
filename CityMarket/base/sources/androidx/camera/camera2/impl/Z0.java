package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: UseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraRequestControlImpl", f = "UseCaseCameraRequestControl.kt", l = {638}, m = "updateCameraStateAsync", v = 1)
public final class Z0 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f12024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W0 f12025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12026c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z0(W0 w10, p045cd.b<? super Z0> bVar) {
        super(bVar);
        this.f12025b = w10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12024a = obj;
        this.f12026c |= Integer.MIN_VALUE;
        W0.a aVar = W0.f11927l;
        return this.f12025b.r(null, null, this);
    }
}
