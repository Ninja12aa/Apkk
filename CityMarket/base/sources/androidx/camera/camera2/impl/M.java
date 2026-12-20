package androidx.camera.camera2.impl;

import java.util.List;
import okhttp3.internal.http.StatusLine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {408, 895, 416, StatusLine.HTTP_MISDIRECTED_REQUEST, 436, 440}, m = "torchApplyCapture", v = 1)
public final class M extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CapturePipelineImpl f11837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f11838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CapturePipelineImpl.a f11839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AutoCloseable f11840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f11841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11843l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super M> bVar) {
        super(bVar);
        this.f11842k = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11841j = obj;
        this.f11843l |= Integer.MIN_VALUE;
        return this.f11842k.p(null, 0, 0L, null, false, this);
    }
}
