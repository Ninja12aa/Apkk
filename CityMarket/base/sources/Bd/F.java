package Bd;

import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModuleDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<I> f638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Set<I> f639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<I> f640c;

    public F(@NotNull List<I> allDependencies, @NotNull Set<I> modulesWhoseInternalsAreVisible, @NotNull List<I> directExpectedByDependencies, @NotNull Set<I> allExpectedByDependencies) {
        Intrinsics.checkNotNullParameter(allDependencies, "allDependencies");
        Intrinsics.checkNotNullParameter(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.checkNotNullParameter(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.checkNotNullParameter(allExpectedByDependencies, "allExpectedByDependencies");
        this.f638a = allDependencies;
        this.f639b = modulesWhoseInternalsAreVisible;
        this.f640c = directExpectedByDependencies;
    }
}
