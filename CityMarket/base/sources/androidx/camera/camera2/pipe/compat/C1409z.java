package androidx.camera.camera2.pipe.compat;

import E0.C0582c;
import E0.C0584e;
import E0.C0585f;
import android.hardware.camera2.CameraExtensionSession$StateCallback;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.hardware.camera2.params.InputConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ApiCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/z;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1409z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13117a = 0;

    static {
        new C1409z();
    }

    private C1409z() {
    }

    @NotNull
    public static final ExtensionSessionConfiguration a(int i10, @NotNull ArrayList outputs, @NotNull Executor executor, @NotNull CameraExtensionSession$StateCallback stateCallback) {
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        return C0585f.h(i10, outputs, executor, stateCallback);
    }

    @NotNull
    public static final InputConfiguration b(@NotNull String cameraId, @NotNull List inputConfigData) {
        Intrinsics.checkNotNullParameter(inputConfigData, "inputConfigData");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (inputConfigData.isEmpty()) {
            throw new IllegalStateException("Call to create InputConfiguration but list of InputConfigData is empty.");
        }
        if (inputConfigData.size() == 1) {
            C1361c1 c1361c1 = (C1361c1) CollectionsKt.I(inputConfigData);
            return new InputConfiguration(c1361c1.f12834a, c1361c1.f12835b, c1361c1.f12836c);
        }
        List<C1361c1> list = inputConfigData;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
        for (C1361c1 c1361c2 : list) {
            C0585f.p();
            arrayList.add(C0582c.e(c1361c2.f12834a, c1361c2.f12835b, cameraId));
        }
        return C0584e.b(((C1361c1) CollectionsKt.I(inputConfigData)).f12836c, arrayList);
    }
}
