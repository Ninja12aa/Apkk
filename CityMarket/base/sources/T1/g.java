package T1;

import android.content.Context;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LT1/g;", "T", "", "Landroid/content/Context;", "context", "LX1/a;", "taskExecutor", "<init>", "(Landroid/content/Context;LX1/a;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final X1.a f7928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Context f7929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f7930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet<R1.a<T>> f7931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public T f7932e;

    public g(@NotNull Context context, @NotNull X1.a taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        this.f7928a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f7929b = applicationContext;
        this.f7930c = new Object();
        this.f7931d = new LinkedHashSet<>();
    }

    public abstract T a();

    public final void b(@NotNull S1.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.f7930c) {
            try {
                if (this.f7931d.remove(listener) && this.f7931d.isEmpty()) {
                    e();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(T t10) {
        synchronized (this.f7930c) {
            T t11 = this.f7932e;
            if (t11 == null || !t11.equals(t10)) {
                this.f7932e = t10;
                ((X1.b) this.f7928a).f9329c.execute(new A3.c(11, CollectionsKt.i0(this.f7931d), this));
                Unit unit = Unit.f31176a;
            }
        }
    }

    public abstract void d();

    public abstract void e();
}
