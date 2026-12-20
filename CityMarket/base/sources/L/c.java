package L;

import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p183l7.h;

/* JADX INFO: compiled from: ImageFormatFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LL/c;", "LJ/a;", "", "imageCaptureOutputFormat", "<init>", "(I)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends J.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final FeatureTypeInternal f4514c = FeatureTypeInternal.IMAGE_FORMAT;

    /* JADX INFO: compiled from: ImageFormatFeature.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LL/c$a;", "", "<init>", "()V", "", "DEFAULT_IMAGE_CAPTURE_OUTPUT_FORMAT", "I", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public c(int i10) {
        this.f4513b = i10;
    }

    @Override // J.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeatureTypeInternal getF4514c() {
        return this.f4514c;
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ImageFormatFeature(imageCaptureOutputFormat=");
        int i10 = this.f4513b;
        if (i10 == 0) {
            str = "JPEG";
        } else if (i10 != 1) {
            str = "UNDEFINED(" + i10 + ')';
        } else {
            str = "JPEG_R";
        }
        return h.h(sb2, str, ')');
    }
}
