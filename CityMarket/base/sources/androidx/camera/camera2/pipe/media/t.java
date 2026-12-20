package androidx.camera.camera2.pipe.media;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedReference.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/media/t;", "T", "", "value", "Landroidx/camera/camera2/pipe/media/h;", "defaultFinalizer", "<init>", "(Ljava/lang/Object;Landroidx/camera/camera2/pipe/media/h;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f13348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.c f13349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.e<h<T>> f13350c;

    public t(T t10, @NotNull h<? super T> defaultFinalizer) {
        Intrinsics.checkNotNullParameter(defaultFinalizer, "defaultFinalizer");
        this.f13348a = t10;
        this.f13349b = p300se.b.b(1);
        this.f13350c = p300se.b.d(defaultFinalizer);
    }
}
