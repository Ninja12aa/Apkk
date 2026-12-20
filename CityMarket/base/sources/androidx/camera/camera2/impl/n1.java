package androidx.camera.camera2.impl;

import android.util.Log;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoUsageControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/n1;", "Landroidx/camera/camera2/impl/R0;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n1 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.c f12288b = p300se.b.b(0);

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12287a = useCaseCameraRequestControl;
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        p300se.c cVar = this.f12288b;
        cVar.value = 0;
        p300se.f fVar = cVar.f35966a;
        if (fVar != se.f.a.f35974a) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter("set(0)", "event");
        }
        String str = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "reset: videoUsage = 0");
        }
    }
}
