package Q7;

import java.util.concurrent.CancellationException;

/* renamed from: Q7.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0228h0 extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0226g0 f5573a;

    public C0228h0(String str, Throwable th, InterfaceC0226g0 interfaceC0226g0) {
        super(str);
        this.f5573a = interfaceC0226g0;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0228h0)) {
            return false;
        }
        C0228h0 c0228h0 = (C0228h0) obj;
        return kotlin.jvm.internal.k.a(c0228h0.getMessage(), getMessage()) && kotlin.jvm.internal.k.a(c0228h0.f5573a, this.f5573a) && kotlin.jvm.internal.k.a(c0228h0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.k.c(message);
        int hashCode = (this.f5573a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f5573a;
    }
}
