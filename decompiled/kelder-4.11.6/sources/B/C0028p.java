package B;

import u.AbstractC1781v;

/* renamed from: B.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0028p extends Exception {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f255S;

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.f255S) {
            case 5:
                synchronized (this) {
                    setStackTrace(new StackTraceElement[0]);
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0028p(String str, int i5) {
        super(str);
        this.f255S = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0028p(String str, Throwable th) {
        super(str, th);
        this.f255S = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0028p(String str) {
        super(AbstractC1781v.e("Permission not declared: ", str, "\nAdd it to your AndroidManifest.xml:\n<uses-permission android:name=\"", str, "\" />"));
        this.f255S = 7;
    }
}
