package androidx.camera.camera2.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {528}, m = "screenFlashCapture", v = 1)
public final class H extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CapturePipelineImpl f11771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f11772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CapturePipelineImpl.a f11773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super H> bVar) {
        super(bVar);
        this.f11775f = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11774e = obj;
        this.f11776g |= Integer.MIN_VALUE;
        return this.f11775f.n(null, 0, null, this);
    }
}
