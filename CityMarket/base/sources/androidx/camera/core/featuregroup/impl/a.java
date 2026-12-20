package androidx.camera.core.featuregroup.impl;

import androidx.camera.core.impl.SessionConfig;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureCombinationQuery.kt */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f13610a = b.f13612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0180a f13611b = new C0180a();

    /* JADX INFO: renamed from: androidx.camera.core.featuregroup.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureCombinationQuery.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/camera/core/featuregroup/impl/a$a", "Landroidx/camera/core/featuregroup/impl/a;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0180a implements a {
        @Override // androidx.camera.core.featuregroup.impl.a
        public final boolean a(SessionConfig sessionConfig) {
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            return false;
        }
    }

    /* JADX INFO: compiled from: FeatureCombinationQuery.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Landroidx/camera/core/featuregroup/impl/a$b;", "", "<init>", "()V", "Landroidx/camera/core/featuregroup/impl/a;", "NO_OP_FEATURE_COMBINATION_QUERY", "Landroidx/camera/core/featuregroup/impl/a;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f13612a = new b();

        private b() {
        }
    }

    boolean a(@NotNull SessionConfig sessionConfig);
}
