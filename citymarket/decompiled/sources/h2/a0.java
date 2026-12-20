package h2;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class a0 extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f28408a;

    public a0(Throwable th) {
        this.f28408a = th;
    }

    public Throwable a() {
        return this.f28408a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f28408a.getMessage();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        this.f28408a.printStackTrace();
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        this.f28408a.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        this.f28408a.printStackTrace(printWriter);
    }
}
