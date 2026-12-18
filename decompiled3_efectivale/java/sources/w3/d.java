package w3;

import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f15366a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15367b;

    /* renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f15368c;

    /* renamed from: d, reason: collision with root package name */
    public final d f15369d;

    public d(Throwable th, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        d dVar;
        this.f15366a = th.getLocalizedMessage();
        this.f15367b = th.getClass().getName();
        this.f15368c = stackTraceTrimmingStrategy.a(th.getStackTrace());
        Throwable cause = th.getCause();
        if (cause != null) {
            dVar = new d(cause, stackTraceTrimmingStrategy);
        } else {
            dVar = null;
        }
        this.f15369d = dVar;
    }
}
