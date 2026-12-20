package ia;

import java.util.concurrent.CancellationException;

/* loaded from: classes3.dex */
public final class l1 extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient k1 f29406a;

    public l1(String str, Throwable th, k1 k1Var) {
        super(str);
        this.f29406a = k1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof l1) {
                l1 l1Var = (l1) obj;
                if (!aa.k.a(l1Var.getMessage(), getMessage()) || !aa.k.a(l1Var.f29406a, this.f29406a) || !aa.k.a(l1Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        aa.k.c(message);
        int hashCode = ((message.hashCode() * 31) + this.f29406a.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f29406a;
    }
}
