package je;

/* loaded from: classes3.dex */
public class j extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private Exception f29882a;

    public j(Exception exc) {
        this.f29882a = exc;
    }

    public Exception a() {
        return this.f29882a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Exception exc;
        String message = super.getMessage();
        return (message != null || (exc = this.f29882a) == null) ? message : exc.getMessage();
    }

    @Override // java.lang.Throwable
    public String toString() {
        Exception exc = this.f29882a;
        return exc != null ? exc.toString() : super.toString();
    }

    public j(String str) {
        super(str);
        this.f29882a = null;
    }

    public j(String str, Exception exc) {
        super(str);
        this.f29882a = exc;
    }
}
