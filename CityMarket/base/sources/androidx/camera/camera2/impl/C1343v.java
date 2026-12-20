package androidx.camera.camera2.impl;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {352, 357, 359, 362}, m = "defaultCapture", v = 1)
public final class C1343v extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CapturePipelineImpl.a f12360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f12361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f12364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1343v(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super C1343v> bVar) {
        super(bVar);
        this.f12364e = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f12363d = obj;
        this.f12365f |= Integer.MIN_VALUE;
        return this.f12364e.g(null, 0, 0, null, this);
    }
}
