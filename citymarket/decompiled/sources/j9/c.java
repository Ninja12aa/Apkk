package j9;

/* loaded from: classes3.dex */
public class c extends Error {

    /* renamed from: a, reason: collision with root package name */
    private Exception f29757a;

    public c(Exception exc, String str) {
        super(str);
        this.f29757a = exc;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Exception exc;
        String message = super.getMessage();
        return (message != null || (exc = this.f29757a) == null) ? message : exc.getMessage();
    }
}
