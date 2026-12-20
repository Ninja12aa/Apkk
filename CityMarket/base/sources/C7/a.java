package C7;

/* JADX INFO: compiled from: MiddleOutFallbackStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d[] f996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f997c;

    public a(int i10, d... dVarArr) {
        this.f995a = i10;
        this.f996b = dVarArr;
        this.f997c = new b(i10);
    }

    @Override // C7.d
    public final StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        int length = stackTraceElementArr.length;
        int i10 = this.f995a;
        if (length <= i10) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f996b) {
            if (stackTraceElementArrA.length <= i10) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > i10 ? this.f997c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
