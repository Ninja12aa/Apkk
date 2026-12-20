package androidx.camera.camera2.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {887, 494, 499}, m = "aePreCaptureApplyCapture", v = 1)
public final class C1341u extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CapturePipelineImpl f12350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f12351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CapturePipelineImpl.a f12352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AutoCloseable f12353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f12354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12356i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1341u(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super C1341u> bVar) {
        super(bVar);
        this.f12355h = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12354g = obj;
        this.f12356i |= Integer.MIN_VALUE;
        return this.f12355h.f(null, 0L, 0, null, this);
    }
}
