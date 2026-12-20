package androidx.lifecycle;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositeGeneratedAdaptersObserver.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/lifecycle/d;", "Landroidx/lifecycle/o;", "", "Landroidx/lifecycle/g;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/g;)V", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1481d implements InterfaceC1492o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1484g[] f15300a;

    public C1481d(@NotNull InterfaceC1484g[] generatedAdapters) {
        Intrinsics.checkNotNullParameter(generatedAdapters, "generatedAdapters");
        this.f15300a = generatedAdapters;
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(@NotNull InterfaceC1494q source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        new y();
        InterfaceC1484g[] interfaceC1484gArr = this.f15300a;
        for (InterfaceC1484g interfaceC1484g : interfaceC1484gArr) {
            interfaceC1484g.a();
        }
        for (InterfaceC1484g interfaceC1484g2 : interfaceC1484gArr) {
            interfaceC1484g2.a();
        }
    }
}
