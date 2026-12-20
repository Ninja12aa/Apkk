package p207n1;

import F6.m;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p163k4.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.g;
import p287s1.h;

/* JADX INFO: compiled from: AutoCloser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Ln1/a;", "", "", "autoCloseTimeoutAmount", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Ljava/util/concurrent/Executor;", "autoCloseExecutor", "<init>", "(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/Executor;)V", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f33427m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f33428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f33429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public C6.h f33430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f33431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Executor f33433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f33435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public g f33436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f33437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final b f33438k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final m f33439l;

    /* JADX INFO: renamed from: n1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoCloser.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ln1/a$a;", "", "<init>", "()V", "", "autoCloseBug", "Ljava/lang/String;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class C0418a {
        private C0418a() {
        }

        public /* synthetic */ C0418a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0418a(null);
    }

    public a(long j10, @NotNull TimeUnit autoCloseTimeUnit, @NotNull Executor autoCloseExecutor) {
        Intrinsics.checkNotNullParameter(autoCloseTimeUnit, "autoCloseTimeUnit");
        Intrinsics.checkNotNullParameter(autoCloseExecutor, "autoCloseExecutor");
        this.f33429b = new Handler(Looper.getMainLooper());
        this.f33431d = new Object();
        this.f33432e = autoCloseTimeUnit.toMillis(j10);
        this.f33433f = autoCloseExecutor;
        this.f33435h = SystemClock.uptimeMillis();
        this.f33438k = new b(this, 4);
        this.f33439l = new m(this, 29);
    }

    public final void a() {
        synchronized (this.f33431d) {
            try {
                int i10 = this.f33434g;
                if (i10 <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i11 = i10 - 1;
                this.f33434g = i11;
                if (i11 == 0) {
                    if (this.f33436i == null) {
                        return;
                    } else {
                        this.f33429b.postDelayed(this.f33438k, this.f33432e);
                    }
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <V> V b(@NotNull Function1<? super g, ? extends V> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(c());
        } finally {
            a();
        }
    }

    @NotNull
    public final g c() {
        synchronized (this.f33431d) {
            this.f33429b.removeCallbacks(this.f33438k);
            this.f33434g++;
            if (this.f33437j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            g gVar = this.f33436i;
            if (gVar != null && gVar.isOpen()) {
                return gVar;
            }
            h hVar = this.f33428a;
            if (hVar == null) {
                Intrinsics.l("delegateOpenHelper");
                throw null;
            }
            g gVarC0 = hVar.c0();
            this.f33436i = gVarC0;
            return gVarC0;
        }
    }
}
