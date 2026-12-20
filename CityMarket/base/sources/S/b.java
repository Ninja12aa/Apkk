package S;

import E.z;
import androidx.camera.core.UseCase;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalculatedUseCaseInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LS/b;", "", "", "Landroidx/camera/core/UseCase;", "appUseCases", "cameraUseCases", "", "cameraUseCasesToAttach", "cameraUseCasesToKeep", "cameraUseCasesToDetach", "La0/d;", "streamSharing", "placeholderForExtensions", "", "LS/d$b;", "useCaseConfigs", "LS/i;", "primaryStreamSpecResult", "secondaryStreamSpecResult", "<init>", "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/List;Ljava/util/List;Ljava/util/List;La0/d;Landroidx/camera/core/UseCase;Ljava/util/Map;LS/i;LS/i;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Collection<UseCase> f6660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Collection<UseCase> f6661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<UseCase> f6662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<UseCase> f6663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<UseCase> f6664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final p000a0.d f6665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final UseCase f6666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Map<UseCase, d.b> f6667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final i f6668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final i f6669j;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Collection<? extends UseCase> appUseCases, @NotNull Collection<? extends UseCase> cameraUseCases, @NotNull List<? extends UseCase> cameraUseCasesToAttach, @NotNull List<? extends UseCase> cameraUseCasesToKeep, @NotNull List<? extends UseCase> cameraUseCasesToDetach, @Nullable p000a0.d dVar, @Nullable UseCase useCase, @NotNull Map<UseCase, ? extends d.b> useCaseConfigs, @NotNull i primaryStreamSpecResult, @Nullable i iVar) {
        Intrinsics.checkNotNullParameter(appUseCases, "appUseCases");
        Intrinsics.checkNotNullParameter(cameraUseCases, "cameraUseCases");
        Intrinsics.checkNotNullParameter(cameraUseCasesToAttach, "cameraUseCasesToAttach");
        Intrinsics.checkNotNullParameter(cameraUseCasesToKeep, "cameraUseCasesToKeep");
        Intrinsics.checkNotNullParameter(cameraUseCasesToDetach, "cameraUseCasesToDetach");
        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
        Intrinsics.checkNotNullParameter(primaryStreamSpecResult, "primaryStreamSpecResult");
        this.f6660a = appUseCases;
        this.f6661b = cameraUseCases;
        this.f6662c = cameraUseCasesToAttach;
        this.f6663d = cameraUseCasesToKeep;
        this.f6664e = cameraUseCasesToDetach;
        this.f6665f = dVar;
        this.f6666g = useCase;
        this.f6667h = useCaseConfigs;
        this.f6668i = primaryStreamSpecResult;
        this.f6669j = iVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f6660a, bVar.f6660a) && Intrinsics.a(this.f6661b, bVar.f6661b) && Intrinsics.a(this.f6662c, bVar.f6662c) && Intrinsics.a(this.f6663d, bVar.f6663d) && Intrinsics.a(this.f6664e, bVar.f6664e) && Intrinsics.a(this.f6665f, bVar.f6665f) && Intrinsics.a(this.f6666g, bVar.f6666g) && Intrinsics.a(this.f6667h, bVar.f6667h) && Intrinsics.a(this.f6668i, bVar.f6668i) && Intrinsics.a(this.f6669j, bVar.f6669j);
    }

    public final int hashCode() {
        int iH = Dc.a.h(Dc.a.h(Dc.a.h((this.f6661b.hashCode() + (this.f6660a.hashCode() * 31)) * 31, 31, this.f6662c), 31, this.f6663d), 31, this.f6664e);
        p000a0.d dVar = this.f6665f;
        int iHashCode = (iH + (dVar == null ? 0 : dVar.hashCode())) * 31;
        UseCase useCase = this.f6666g;
        int iHashCode2 = (this.f6668i.hashCode() + z.c(this.f6667h, (iHashCode + (useCase == null ? 0 : useCase.hashCode())) * 31, 31)) * 31;
        i iVar = this.f6669j;
        return iHashCode2 + (iVar != null ? iVar.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.f6660a + ", cameraUseCases=" + this.f6661b + ", cameraUseCasesToAttach=" + this.f6662c + ", cameraUseCasesToKeep=" + this.f6663d + ", cameraUseCasesToDetach=" + this.f6664e + ", streamSharing=" + this.f6665f + ", placeholderForExtensions=" + this.f6666g + ", useCaseConfigs=" + this.f6667h + ", primaryStreamSpecResult=" + this.f6668i + ", secondaryStreamSpecResult=" + this.f6669j + ')';
    }
}
