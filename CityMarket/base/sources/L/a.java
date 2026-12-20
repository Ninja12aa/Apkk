package L;

import O.InterfaceC0969u;
import androidx.camera.core.F;
import androidx.camera.core.UseCase;
import androidx.camera.core.featuregroup.impl.feature.FeatureTypeInternal;
import androidx.camera.core.g0;
import androidx.camera.core.h0;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRangeFeature.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"LL/a;", "LJ/a;", "Landroidx/camera/core/F;", "dynamicRange", "<init>", "(Landroidx/camera/core/F;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends J.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final F f4506d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F f4507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final FeatureTypeInternal f4508c;

    /* JADX INFO: renamed from: L.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DynamicRangeFeature.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LL/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "Landroidx/camera/core/F;", "DEFAULT_DYNAMIC_RANGE", "Landroidx/camera/core/F;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0055a {
        private C0055a() {
        }

        public /* synthetic */ C0055a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0055a(null);
        F SDR = F.f13462d;
        Intrinsics.checkNotNullExpressionValue(SDR, "SDR");
        f4506d = SDR;
    }

    public a(@NotNull F dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        this.f4507b = dynamicRange;
        this.f4508c = FeatureTypeInternal.DYNAMIC_RANGE;
    }

    @Override // J.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final FeatureTypeInternal getF4514c() {
        return this.f4508c;
    }

    @Override // J.a
    public final boolean b(@NotNull InterfaceC0969u cameraInfoInternal, @NotNull g0 sessionConfig) {
        Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        Set<F> setA = cameraInfoInternal.a();
        Intrinsics.checkNotNullExpressionValue(setA, "getSupportedDynamicRanges(...)");
        h0.a("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + setA + ", this = " + this);
        F f10 = this.f4507b;
        if (!setA.contains(f10)) {
            return false;
        }
        for (UseCase useCase : sessionConfig.f13953f) {
            Set<F> setK = useCase.k(cameraInfoInternal);
            h0.a("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + setK + ", this = " + this + ", useCases = " + useCase);
            if (setK != null && !setK.contains(f10)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.f4507b + ')';
    }
}
