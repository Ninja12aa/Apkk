package w3;

import com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements StackTraceTrimmingStrategy {

    /* renamed from: a, reason: collision with root package name */
    private final int f15361a;

    /* renamed from: b, reason: collision with root package name */
    private final StackTraceTrimmingStrategy[] f15362b;

    /* renamed from: c, reason: collision with root package name */
    private final b f15363c;

    public a(int i6, StackTraceTrimmingStrategy... stackTraceTrimmingStrategyArr) {
        this.f15361a = i6;
        this.f15362b = stackTraceTrimmingStrategyArr;
        this.f15363c = new b(i6);
    }

    @Override // com.google.firebase.crashlytics.internal.stacktrace.StackTraceTrimmingStrategy
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f15361a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (StackTraceTrimmingStrategy stackTraceTrimmingStrategy : this.f15362b) {
            if (stackTraceElementArr2.length <= this.f15361a) {
                break;
            }
            stackTraceElementArr2 = stackTraceTrimmingStrategy.a(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > this.f15361a) {
            return this.f15363c.a(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }
}
