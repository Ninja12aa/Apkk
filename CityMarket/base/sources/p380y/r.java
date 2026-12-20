package p380y;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.camera.core.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamConfigurationMapCompatBaseImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ly/r;", "Ly/p$a;", "Landroid/hardware/camera2/params/StreamConfigurationMap;", "streamConfigurationMap", "<init>", "(Landroid/hardware/camera2/params/StreamConfigurationMap;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class r implements p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final StreamConfigurationMap f37629a;

    public r(@Nullable StreamConfigurationMap streamConfigurationMap) {
        this.f37629a = streamConfigurationMap;
    }

    @Override // y.p.a
    public long a(@NotNull Size size, int i10) {
        Intrinsics.checkNotNullParameter(size, "size");
        StreamConfigurationMap streamConfigurationMap = this.f37629a;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputMinFrameDuration(i10, size);
        }
        return 0L;
    }

    @Override // y.p.a
    @Nullable
    public Size[] b(int i10) {
        StreamConfigurationMap streamConfigurationMap = this.f37629a;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
        return null;
    }

    @Override // y.p.a
    @Nullable
    public Size[] c(int i10) {
        StreamConfigurationMap streamConfigurationMap = this.f37629a;
        if (streamConfigurationMap != null) {
            return streamConfigurationMap.getOutputSizes(i10);
        }
        return null;
    }

    @Override // y.p.a
    @Nullable
    public Integer[] d() {
        int[] outputFormats;
        Integer[] numArr = null;
        try {
            StreamConfigurationMap streamConfigurationMap = this.f37629a;
            outputFormats = streamConfigurationMap != null ? streamConfigurationMap.getOutputFormats() : null;
        } catch (IllegalArgumentException e10) {
            h0.g("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
        } catch (NullPointerException e11) {
            h0.g("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e11);
        }
        if (outputFormats != null) {
            Intrinsics.checkNotNullParameter(outputFormats, "<this>");
            numArr = new Integer[outputFormats.length];
            int length = outputFormats.length;
            for (int i10 = 0; i10 < length; i10++) {
                numArr[i10] = Integer.valueOf(outputFormats[i10]);
            }
        }
        return numArr;
    }
}
