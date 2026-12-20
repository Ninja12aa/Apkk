package Q;

import androidx.camera.core.UseCase;
import androidx.camera.core.h0;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import androidx.camera.core.impl.v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UseCaseUtil.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LQ/s;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final s f6101a = new s();

    private s() {
    }

    public static final boolean a(@NotNull Collection<? extends UseCase> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        for (UseCase useCase : collection) {
            if (useCase != null && c(useCase)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final VideoStabilization b(@NotNull List list, @NotNull Function1 configProvider) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        VideoStabilization.Companion companion = VideoStabilization.INSTANCE;
        f6101a.getClass();
        List list2 = list;
        Iterator it = list2.iterator();
        int i10 = 0;
        int i11 = 0;
        while (it.hasNext()) {
            int iN = ((v) configProvider.invoke((UseCase) it.next())).N();
            if (iN != 0) {
                if (i11 != iN && i11 != 0) {
                    h0.f("UseCaseUtil", "Unexpected configurations: Overwriting current previewStabilizationMode(" + i11 + ") with useCasePreviewStabilization(" + iN + ")!");
                }
                i11 = iN;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            int iE = ((v) configProvider.invoke((UseCase) it2.next())).E();
            if (iE != 0) {
                if (i10 != iE && i10 != 0) {
                    h0.f("UseCaseUtil", "Unexpected configurations: Overwriting current videoStabilizationMode(" + i10 + ") with useCaseVideoStabilization(" + iE + ")!");
                }
                i10 = iE;
            }
        }
        companion.getClass();
        if (i11 == 1 || i10 == 1) {
            return VideoStabilization.OFF;
        }
        if (i11 == 2) {
            return VideoStabilization.PREVIEW;
        }
        return i10 == 2 ? VideoStabilization.ON : VideoStabilization.UNSPECIFIED;
    }

    public static final boolean c(@NotNull UseCase useCase) {
        Intrinsics.checkNotNullParameter(useCase, "<this>");
        if (useCase.f13575h.b(v.f13845J)) {
            return useCase.f13575h.D() == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE;
        }
        h0.b("UseCaseUtil", useCase + " UseCase does not have capture type.");
        return false;
    }
}
