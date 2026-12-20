package p364x;

import android.annotation.SuppressLint;
import androidx.camera.camera2.impl.C1317h0;
import androidx.camera.camera2.impl.C1344v0;
import androidx.camera.camera2.impl.P0;
import androidx.camera.camera2.impl.o1;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraControlStateAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lx/c;", "", "Landroidx/camera/camera2/impl/o1;", "zoomControl", "Landroidx/camera/camera2/impl/h0;", "evCompControl", "Landroidx/camera/camera2/impl/P0;", "torchControl", "Landroidx/camera/camera2/impl/v0;", "lowLightBoostControl", "<init>", "(Landroidx/camera/camera2/impl/o1;Landroidx/camera/camera2/impl/h0;Landroidx/camera/camera2/impl/P0;Landroidx/camera/camera2/impl/v0;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
public final class C3348c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final o1 f37182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final P0 f37183b;

    public C3348c(@NotNull o1 zoomControl, @NotNull C1317h0 evCompControl, @NotNull P0 torchControl, @NotNull C1344v0 lowLightBoostControl) {
        Intrinsics.checkNotNullParameter(zoomControl, "zoomControl");
        Intrinsics.checkNotNullParameter(evCompControl, "evCompControl");
        Intrinsics.checkNotNullParameter(torchControl, "torchControl");
        Intrinsics.checkNotNullParameter(lowLightBoostControl, "lowLightBoostControl");
        this.f37182a = zoomControl;
        this.f37183b = torchControl;
    }
}
