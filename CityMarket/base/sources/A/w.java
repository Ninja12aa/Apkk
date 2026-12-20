package A;

import android.graphics.PointF;
import androidx.camera.core.j0;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteringRegionCorrection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA/w;", "LA/r;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w f63a = new w();

    private w() {
    }

    @Override // A.r
    @NotNull
    public final PointF a(@NotNull j0 meteringPoint, int i10) {
        Intrinsics.checkNotNullParameter(meteringPoint, "meteringPoint");
        return new PointF(meteringPoint.f13865a, meteringPoint.f13866b);
    }
}
