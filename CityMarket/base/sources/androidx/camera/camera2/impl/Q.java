package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {793}, m = "waitForResult", v = 1)
public final class Q extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public D0 f11883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f11884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11886d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super Q> bVar) {
        super(bVar);
        this.f11885c = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11884b = obj;
        this.f11886d |= Integer.MIN_VALUE;
        return this.f11885c.r(0L, null, this);
    }
}
