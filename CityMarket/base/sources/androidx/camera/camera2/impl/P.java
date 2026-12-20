package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {871, 648, 649}, m = "unlockAf", v = 1)
public final class P extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f11864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AutoCloseable f11865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11868e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super P> bVar) {
        super(bVar);
        this.f11867d = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11866c = obj;
        this.f11868e |= Integer.MIN_VALUE;
        return CapturePipelineImpl.e(this.f11867d, 0L, this);
    }
}
