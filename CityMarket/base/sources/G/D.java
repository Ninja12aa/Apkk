package G;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.G;
import p316te.InterfaceC3301r0;
import p316te.L0;

/* JADX INFO: compiled from: WakeLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LG/D;", "", "Lte/G;", "scope", "", "timeout", "", "startTimeoutOnCreation", "Lkotlin/Function0;", "", "callback", "<init>", "(Lte/G;JZLkotlin/jvm/functions/Function0;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final G f2311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f2313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f2314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public L0 f2316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2317g;

    /* JADX INFO: compiled from: WakeLock.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/D$a;", "LG/C;", "<init>", "(LG/D;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p300se.a f2318a = p300se.b.a(false);

        public a() {
        }

        @Override // G.C
        public final boolean a() {
            return this.f2318a.b();
        }

        @Override // G.C
        public final boolean release() {
            if (!this.f2318a.a()) {
                return false;
            }
            D d10 = D.this;
            synchronized (d10.f2314d) {
                try {
                    int i10 = d10.f2315e - 1;
                    d10.f2315e = i10;
                    if (i10 == 0 && !d10.f2317g) {
                        d10.f2316f = C3279g.e(d10.f2311a, null, null, new F(d10, null), 3);
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    public D(@NotNull G scope, long j10, boolean z10, @NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f2311a = scope;
        this.f2312b = j10;
        this.f2313c = callback;
        Object obj = new Object();
        this.f2314d = obj;
        if (z10) {
            synchronized (obj) {
                this.f2316f = C3279g.e(scope, null, null, new F(this, null), 3);
                Unit unit = Unit.f31176a;
            }
        }
    }

    public /* synthetic */ D(G g10, long j10, boolean z10, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g10, (i10 & 2) != 0 ? 0L : j10, (i10 & 4) != 0 ? false : z10, function0);
    }

    public final void a() {
        synchronized (this.f2314d) {
            if (this.f2317g) {
                return;
            }
            this.f2317g = true;
            L0 l9 = this.f2316f;
            if (l9 != null) {
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                l9.b(null);
            }
            this.f2316f = null;
            Unit unit = Unit.f31176a;
            C3279g.e(this.f2311a, null, null, new E(this, null), 3);
        }
    }
}
