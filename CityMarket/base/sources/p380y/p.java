package p380y;

import A.A;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.h0;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001b\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ly/p;", "", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "map", "LA/A;", "outputSizesCorrector", "<init>", "(Landroid/hardware/camera2/params/StreamConfigurationMap;LA/A;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final A f37625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f37626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f37627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final r f37628d;

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.kt */
    public interface a {
        long a(@NotNull Size size, int i10);

        @Nullable
        Size[] b(int i10);

        @Nullable
        Size[] c(int i10);

        @Nullable
        Integer[] d();
    }

    public p(@Nullable StreamConfigurationMap streamConfigurationMap, @NotNull A outputSizesCorrector) {
        Intrinsics.checkNotNullParameter(outputSizesCorrector, "outputSizesCorrector");
        this.f37625a = outputSizesCorrector;
        this.f37626b = new LinkedHashMap();
        this.f37627c = new LinkedHashMap();
        new LinkedHashMap();
        this.f37628d = Build.VERSION.SDK_INT >= 34 ? new q(streamConfigurationMap) : new r(streamConfigurationMap);
    }

    @Nullable
    public final Size[] a(int i10) {
        LinkedHashMap linkedHashMap = this.f37627c;
        if (linkedHashMap.containsKey(Integer.valueOf(i10))) {
            Size[] sizeArr = (Size[]) linkedHashMap.get(Integer.valueOf(i10));
            if (sizeArr != null) {
                return (Size[]) sizeArr.clone();
            }
            return null;
        }
        Size[] sizeArrB = this.f37628d.b(i10);
        if (sizeArrB != null && sizeArrB.length != 0) {
            sizeArrB = this.f37625a.a(sizeArrB, i10);
        }
        linkedHashMap.put(Integer.valueOf(i10), sizeArrB);
        if (sizeArrB != null) {
            return (Size[]) sizeArrB.clone();
        }
        return null;
    }

    @Nullable
    public final Size[] b(int i10) {
        LinkedHashMap linkedHashMap = this.f37626b;
        Size[] sizeArrC = null;
        if (linkedHashMap.containsKey(Integer.valueOf(i10))) {
            Size[] sizeArr = (Size[]) linkedHashMap.get(Integer.valueOf(i10));
            if (sizeArr != null) {
                return (Size[]) sizeArr.clone();
            }
            return null;
        }
        try {
            sizeArrC = this.f37628d.c(i10);
        } catch (Throwable th) {
            h0.g("StreamConfigurationMapCompat", "Failed to get output sizes for " + i10, th);
        }
        if (sizeArrC != null && sizeArrC.length != 0) {
            Size[] sizeArrA = this.f37625a.a(sizeArrC, i10);
            linkedHashMap.put(Integer.valueOf(i10), sizeArrA);
            return (Size[]) sizeArrA.clone();
        }
        h0.f("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrC;
    }
}
