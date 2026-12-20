package androidx.camera.camera2.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraProperties.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/impl/p;", "Landroidx/camera/camera2/impl/q;", "LB/d;", "cameraConfig", "Landroidx/camera/camera2/pipe/g;", "cameraMetadata", "<init>", "(LB/d;Landroidx/camera/camera2/pipe/g;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1332p implements InterfaceC1334q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B.d f12300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final androidx.camera.camera2.pipe.g f12301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.g f12302c;

    public C1332p(@NotNull B.d cameraConfig, @Nullable androidx.camera.camera2.pipe.g gVar) {
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        this.f12300a = cameraConfig;
        this.f12301b = gVar;
        Intrinsics.c(gVar);
        this.f12302c = gVar;
    }

    @Override // androidx.camera.camera2.impl.InterfaceC1334q
    @NotNull
    public final String b() {
        return this.f12300a.f213a;
    }

    @Override // androidx.camera.camera2.impl.InterfaceC1334q
    @NotNull
    /* JADX INFO: renamed from: getMetadata, reason: from getter */
    public final androidx.camera.camera2.pipe.g getF12302c() {
        return this.f12302c;
    }
}
