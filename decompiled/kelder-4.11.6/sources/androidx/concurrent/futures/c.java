package androidx.concurrent.futures;

/* loaded from: classes.dex */
public final class c extends Throwable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5574S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, int i5) {
        super(str);
        this.f5574S = i5;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        int i5 = this.f5574S;
        synchronized (this) {
            switch (i5) {
            }
            return this;
        }
    }
}
