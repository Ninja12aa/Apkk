package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2ErrorProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/v0;", "Landroidx/camera/camera2/pipe/internal/c;", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1402v0 implements androidx.camera.camera2.pipe.internal.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f13075a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f13076b = new LinkedHashMap();

    @Override // androidx.camera.camera2.pipe.internal.c
    public final void a(int i10, @NotNull String cameraId, boolean z10) {
        G1 g10;
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        synchronized (this.f13075a) {
            g10 = (G1) this.f13076b.get(C0575p.a(cameraId));
        }
        if (g10 == null) {
            return;
        }
        g10.f12553b.c(new E.B.a(i10, z10, null));
    }
}
