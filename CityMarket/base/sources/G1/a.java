package G1;

import F1.b;
import H1.j;
import H1.m;
import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: WindowInfoTrackerCallbackAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, d2 = {"LG1/a;", "LH1/j;", "tracker", "LF1/b;", "callbackToFlowAdapter", "<init>", "(LH1/j;LF1/b;)V", "(LH1/j;)V", "window-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final j f2406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f2407c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull j tracker) {
        this(tracker, new b());
        Intrinsics.checkNotNullParameter(tracker, "tracker");
    }

    private a(j jVar, b bVar) {
        this.f2406b = jVar;
        this.f2407c = bVar;
    }

    @Override // H1.j
    @NotNull
    public final InterfaceC3325e<m> a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.f2406b.a(activity);
    }
}
