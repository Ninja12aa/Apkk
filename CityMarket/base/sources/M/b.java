package M;

import androidx.camera.core.UseCase;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureGroupResolutionResult.kt */
/* JADX INFO: loaded from: classes.dex */
public interface b {

    /* JADX INFO: compiled from: FeatureGroupResolutionResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LM/b$a;", "LM/b;", "LK/a;", "resolvedFeatureGroup", "<init>", "(LK/a;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final K.a f4642a;

        public a(@NotNull K.a resolvedFeatureGroup) {
            Intrinsics.checkNotNullParameter(resolvedFeatureGroup, "resolvedFeatureGroup");
            this.f4642a = resolvedFeatureGroup;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.a(this.f4642a, ((a) obj).f4642a);
        }

        public final int hashCode() {
            return this.f4642a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Supported(resolvedFeatureGroup=" + this.f4642a + ')';
        }
    }

    /* JADX INFO: renamed from: M.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureGroupResolutionResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LM/b$b;", "LM/b;", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0061b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0061b f4643a = new C0061b();

        private C0061b() {
        }
    }

    /* JADX INFO: compiled from: FeatureGroupResolutionResult.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LM/b$c;", "LM/b;", "Landroidx/camera/core/UseCase;", "unsupportedUseCase", "<init>", "(Landroidx/camera/core/UseCase;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final UseCase f4644a;

        public c(@NotNull UseCase unsupportedUseCase) {
            Intrinsics.checkNotNullParameter(unsupportedUseCase, "unsupportedUseCase");
            this.f4644a = unsupportedUseCase;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.a(this.f4644a, ((c) obj).f4644a);
        }

        public final int hashCode() {
            return this.f4644a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "UnsupportedUseCase(unsupportedUseCase=" + this.f4644a + ')';
        }
    }

    /* JADX INFO: compiled from: FeatureGroupResolutionResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LM/b$d;", "LM/b;", "", "requiredUseCases", "LJ/a;", "featureRequiring", "<init>", "(Ljava/lang/String;LJ/a;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f4645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final J.a f4646b;

        public d(@NotNull String requiredUseCases, @NotNull J.a featureRequiring) {
            Intrinsics.checkNotNullParameter(requiredUseCases, "requiredUseCases");
            Intrinsics.checkNotNullParameter(featureRequiring, "featureRequiring");
            this.f4645a = requiredUseCases;
            this.f4646b = featureRequiring;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.a(this.f4645a, dVar.f4645a) && Intrinsics.a(this.f4646b, dVar.f4646b);
        }

        public final int hashCode() {
            return this.f4646b.hashCode() + (this.f4645a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "UseCaseMissing(requiredUseCases=" + this.f4645a + ", featureRequiring=" + this.f4646b + ')';
        }
    }
}
