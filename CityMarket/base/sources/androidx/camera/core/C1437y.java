package androidx.camera.core;

import androidx.camera.core.impl.UseCaseConfigFactory;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.core.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraUseCaseAdapterProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000B'\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/core/y;", "LO/D;", "cameraRepository", "LI/a;", "cameraCoordinator", "Landroidx/camera/core/impl/UseCaseConfigFactory;", "useCaseConfigFactory", "LS/j;", "streamSpecsCalculator", "<init>", "(LO/D;LI/a;Landroidx/camera/core/impl/UseCaseConfigFactory;LS/j;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1437y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final O.D f13973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final I.a f13974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final UseCaseConfigFactory f13975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final S.j f13976d;

    public C1437y(@NotNull O.D cameraRepository, @NotNull I.a cameraCoordinator, @NotNull UseCaseConfigFactory useCaseConfigFactory, @NotNull S.j streamSpecsCalculator) {
        Intrinsics.checkNotNullParameter(cameraRepository, "cameraRepository");
        Intrinsics.checkNotNullParameter(cameraCoordinator, "cameraCoordinator");
        Intrinsics.checkNotNullParameter(useCaseConfigFactory, "useCaseConfigFactory");
        Intrinsics.checkNotNullParameter(streamSpecsCalculator, "streamSpecsCalculator");
        this.f13973a = cameraRepository;
        this.f13974b = cameraCoordinator;
        this.f13975c = useCaseConfigFactory;
        this.f13976d = streamSpecsCalculator;
    }
}
