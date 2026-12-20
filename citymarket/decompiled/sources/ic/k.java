package ic;

/* loaded from: classes3.dex */
public class k extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private Exception f29475a;

    public k(Exception exc) {
        super(exc.getMessage());
        this.f29475a = exc;
    }

    public Exception a() {
        Exception exc = this.f29475a;
        if (exc != this) {
            return exc;
        }
        return null;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return a();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable initCause(Throwable th) {
        if (this.f29475a != this) {
            throw new IllegalStateException();
        }
        if (th == this) {
            throw new IllegalArgumentException();
        }
        this.f29475a = (Exception) th;
        return this;
    }

    public k(String str) {
        super(str);
        this.f29475a = this;
    }

    public k(String str, Exception exc) {
        super(str);
        this.f29475a = exc;
    }
}
