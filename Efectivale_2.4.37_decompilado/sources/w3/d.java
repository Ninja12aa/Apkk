package w3;

import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f15380a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15381b;

    /* renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f15382c;

    /* renamed from: d, reason: collision with root package name */
    public final d f15383d;

    public d(Throwable th, StackTraceTrimmingStrategy stackTraceTrimmingStrategy) {
        d dVar;
        this.f15380a = th.getLocalizedMessage();
        this.f15381b = th.getClass().getName();
        this.f15382c = stackTraceTrimmingStrategy.a(th.getStackTrace());
        Throwable cause = th.getCause();
        if (cause != null) {
            dVar = new d(cause, stackTraceTrimmingStrategy);
        } else {
            dVar = null;
        }
        this.f15383d = dVar;
    }
}
