package k9;

/* loaded from: classes3.dex */
public class a extends Error {

    /* renamed from: a, reason: collision with root package name */
    private Exception f30190a;

    public a(Exception exc, String str) {
        super(str);
        this.f30190a = exc;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        Exception exc;
        String message = super.getMessage();
        if (message != null || (exc = this.f30190a) == null) {
            return message;
        }
        String message2 = exc.getMessage();
        return message2 == null ? this.f30190a.getClass().toString() : message2;
    }
}
