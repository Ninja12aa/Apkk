package androidx.camera.camera2.pipe.media;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Finalizer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/media/f;", "Landroidx/camera/camera2/pipe/media/h;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements h<AutoCloseable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f13337a = new f();

    private f() {
    }

    @Override // androidx.camera.camera2.pipe.media.h
    public final void a(AutoCloseable autoCloseable) throws Exception {
        AutoCloseable autoCloseable2 = autoCloseable;
        if (autoCloseable2 != null) {
            autoCloseable2.close();
        }
    }
}
