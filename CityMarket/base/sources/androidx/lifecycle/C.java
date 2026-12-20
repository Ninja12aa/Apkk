package androidx.lifecycle;

import android.app.Activity;
import android.os.Handler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/lifecycle/C;", "Landroidx/lifecycle/q;", "<init>", "()V", "b", "a", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C implements InterfaceC1494q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final b f15228i = new b(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final C f15229j = new C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15231b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Handler f15234e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15232c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15233d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C1495s f15235f = new C1495s(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C6.h f15236g = new C6.h(this, 16);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final c f15237h = new c();

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/C$a;", "", "<init>", "()V", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        static {
            new a();
        }

        private a() {
        }

        public static final void a(@NotNull Activity activity, @NotNull D.a callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/lifecycle/C$b;", "", "<init>", "()V", "Landroidx/lifecycle/C;", "newInstance", "Landroidx/lifecycle/C;", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ProcessLifecycleOwner.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/lifecycle/C$c", "", "lifecycle-process"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {
        public c() {
        }
    }

    private C() {
    }

    public final void a() {
        int i10 = this.f15231b + 1;
        this.f15231b = i10;
        if (i10 == 1) {
            if (this.f15232c) {
                this.f15235f.f(Lifecycle.Event.ON_RESUME);
                this.f15232c = false;
            } else {
                Handler handler = this.f15234e;
                Intrinsics.c(handler);
                handler.removeCallbacks(this.f15236g);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC1494q
    @NotNull
    public final Lifecycle getLifecycle() {
        return this.f15235f;
    }
}
