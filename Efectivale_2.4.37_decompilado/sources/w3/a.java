package w3;

import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements StackTraceTrimmingStrategy {

    /* renamed from: a, reason: collision with root package name */
    private final int f15375a;

    /* renamed from: b, reason: collision with root package name */
    private final StackTraceTrimmingStrategy[] f15376b;

    /* renamed from: c, reason: collision with root package name */
    private final b f15377c;

    public a(int i6, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f15375a = i6;
        this.f15376b = stackTraceTrimmingStrategyArr;
        this.f15377c = new b(i6);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f15375a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f15376b) {
            if (stackTraceElementArr2.length <= this.f15375a) {
                break;
            }
            stackTraceElementArr2 = stackTraceTrimmingStrategy.a(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > this.f15375a) {
            return this.f15377c.a(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }
}
