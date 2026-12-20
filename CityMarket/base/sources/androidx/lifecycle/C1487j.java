package androidx.lifecycle;

import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacySavedStateHandleController.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/j", "Landroidx/lifecycle/o;", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C1487j implements InterfaceC1492o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f15305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p255q1.c f15306b;

    public C1487j(Lifecycle lifecycle, p255q1.c cVar) {
        this.f15305a = lifecycle;
        this.f15306b = cVar;
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(InterfaceC1494q source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_START) {
            this.f15305a.c(this);
            this.f15306b.d();
        }
    }
}
