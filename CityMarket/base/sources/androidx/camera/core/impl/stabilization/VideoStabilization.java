package androidx.camera.core.impl.stabilization;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VideoStabilization.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/camera/core/impl/stabilization/VideoStabilization;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "UNSPECIFIED", "OFF", "ON", "PREVIEW", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum VideoStabilization {
    UNSPECIFIED,
    OFF,
    ON,
    PREVIEW;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.camera.core.impl.stabilization.VideoStabilization$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VideoStabilization.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/core/impl/stabilization/VideoStabilization$a;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public static final VideoStabilization from$camera_core(int i10, int i11) {
        INSTANCE.getClass();
        if (i10 == 1 || i11 == 1) {
            return OFF;
        }
        if (i10 == 2) {
            return PREVIEW;
        }
        return i11 == 2 ? ON : UNSPECIFIED;
    }

    @NotNull
    public static a<VideoStabilization> getEntries() {
        return $ENTRIES;
    }
}
