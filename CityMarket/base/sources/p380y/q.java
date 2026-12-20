package p380y;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.PixelJpegRSupportedQuirk;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p396z.c;

/* JADX INFO: compiled from: StreamConfigurationMapCompatApi34Impl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ly/q;", "Ly/r;", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "map", "<init>", "(Landroid/hardware/camera2/params/StreamConfigurationMap;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q extends r {
    public q(@Nullable StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    public static boolean e() {
        c.f38130a.getClass();
        return c.a(PixelJpegRSupportedQuirk.class) != null;
    }

    @Override // p380y.r, y.p.a
    public final long a(@NotNull Size size, int i10) {
        Intrinsics.checkNotNullParameter(size, "size");
        if (i10 == 4101 && e()) {
            return 0L;
        }
        return super.a(size, i10);
    }

    @Override // p380y.r, y.p.a
    @Nullable
    public final Size[] b(int i10) {
        if (i10 == 4101 && e()) {
            return null;
        }
        return super.b(i10);
    }

    @Override // p380y.r, y.p.a
    @Nullable
    public final Size[] c(int i10) {
        if (i10 == 4101 && e()) {
            return null;
        }
        return super.c(i10);
    }

    @Override // p380y.r, y.p.a
    @Nullable
    public final Integer[] d() {
        Integer[] numArrD = super.d();
        if (!e()) {
            return numArrD;
        }
        if (numArrD == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : numArrD) {
            if (num.intValue() != 4101) {
                arrayList.add(num);
            }
        }
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }
}
