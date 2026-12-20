package I2;

import com.emarsys.common.feature.InnerFeature;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\r\u001a\u00020\fH\u0007J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/feature/FeatureRegistry;", "", "<init>", "()V", "enabledFeatures", "", "", "isFeatureEnabled", "", "feature", "Lcom/emarsys/core/api/experimental/FlipperFeature;", "enableFeature", "", "reset", "disableFeature", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final HashSet f2912a;

    static {
        new a();
        f2912a = new HashSet();
    }

    private a() {
    }

    public static final void a(@NotNull InnerFeature feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        f2912a.remove(feature.getFeatureName());
    }

    public static final void b(@NotNull p272r2.a feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        f2912a.add(feature.getFeatureName());
    }

    public static final boolean c(@NotNull InnerFeature feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return f2912a.contains(feature.getFeatureName());
    }
}
