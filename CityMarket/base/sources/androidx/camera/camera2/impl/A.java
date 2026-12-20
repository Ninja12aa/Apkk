package androidx.camera.camera2.impl;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CapturePipeline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.impl.CapturePipelineImpl", f = "CapturePipeline.kt", l = {ModuleDescriptor.MODULE_VERSION, 217, 218, 220}, m = "invokeCaptureTasks", v = 1)
public final class A extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f11692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CapturePipelineImpl.a f11693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CapturePipelineImpl f11697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11698g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(CapturePipelineImpl capturePipelineImpl, p045cd.b<? super A> bVar) {
        super(bVar);
        this.f11697f = capturePipelineImpl;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f11696e = obj;
        this.f11698g |= Integer.MIN_VALUE;
        return this.f11697f.j(null, 0, 0, 0, null, this);
    }
}
