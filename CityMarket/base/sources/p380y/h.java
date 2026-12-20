package p380y;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.F;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.i;

/* JADX INFO: compiled from: DynamicRangeProfilesCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Ly/h;", "", "Ly/h$b;", "impl", "<init>", "(Ly/h$b;)V", "b", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f37605b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f37606a;

    /* JADX INFO: compiled from: DynamicRangeProfilesCompat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ly/h$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static h a(@NotNull g cameraMetadata) {
            Intrinsics.checkNotNullParameter(cameraMetadata, "cameraMetadata");
            int i10 = Build.VERSION.SDK_INT;
            h hVar = null;
            if (i10 >= 33) {
                CameraCharacteristics.Key REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
                Intrinsics.checkNotNullExpressionValue(REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES, "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES");
                DynamicRangeProfiles dynamicRangeProfilesG = F0.g.g(cameraMetadata.l0(REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
                if (dynamicRangeProfilesG != null) {
                    if (i10 < 33) {
                        throw new IllegalStateException(i.h("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher. is not supported on API ", i10, " (requires API 33)").toString());
                    }
                    hVar = new h(new i(dynamicRangeProfilesG));
                }
            }
            if (hVar != null) {
                return hVar;
            }
            j.f37608a.getClass();
            return j.f37609b;
        }
    }

    /* JADX INFO: compiled from: DynamicRangeProfilesCompat.kt */
    public interface b {
        @NotNull
        Set<F> a();

        @Nullable
        /* JADX INFO: renamed from: b */
        DynamicRangeProfiles getF37607a();

        @NotNull
        Set<F> c(@NotNull F f10);
    }

    public h(@NotNull b impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.f37606a = impl;
    }
}
