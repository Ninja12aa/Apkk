package L;

import O.InterfaceC0969u;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import androidx.camera.core.g0;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VideoStabilizationFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LL/d;", "LJ/a;", "Landroidx/camera/core/impl/stabilization/VideoStabilization;", "videoStabilization", "<init>", "(Landroidx/camera/core/impl/stabilization/VideoStabilization;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d extends J.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final VideoStabilization f4515d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final VideoStabilization f4516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final FeatureTypeInternal f4517c;

    /* JADX INFO: compiled from: VideoStabilizationFeature.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LL/d$a;", "", "<init>", "()V", "Landroidx/camera/core/impl/stabilization/VideoStabilization;", "DEFAULT_STABILIZATION", "Landroidx/camera/core/impl/stabilization/VideoStabilization;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: VideoStabilizationFeature.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4518a;

        static {
            int[] iArr = new int[VideoStabilization.values().length];
            try {
                iArr[VideoStabilization.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoStabilization.PREVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoStabilization.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VideoStabilization.UNSPECIFIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4518a = iArr;
        }
    }

    static {
        new a(null);
        f4515d = VideoStabilization.OFF;
    }

    public d(@NotNull VideoStabilization videoStabilization) {
        Intrinsics.checkNotNullParameter(videoStabilization, "videoStabilization");
        this.f4516b = videoStabilization;
        this.f4517c = FeatureTypeInternal.VIDEO_STABILIZATION;
    }

    @Override // J.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeatureTypeInternal getF4514c() {
        return this.f4517c;
    }

    @Override // J.a
    public final boolean b(@NotNull InterfaceC0969u cameraInfoInternal, @NotNull g0 sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        int i10 = b.f4518a[this.f4516b.ordinal()];
        if (i10 == 1) {
            return cameraInfoInternal.e();
        }
        if (i10 == 2) {
            return cameraInfoInternal.N();
        }
        if (i10 == 3 || i10 == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String toString() {
        return "VideoStabilizationFeature(mode=" + this.f4516b.name() + ')';
    }
}
