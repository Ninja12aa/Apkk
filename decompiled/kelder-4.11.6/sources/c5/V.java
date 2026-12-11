package c5;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class V extends CancellationException {

    /* renamed from: S, reason: collision with root package name */
    public final transient c0 f6584S;

    public V(String str, Throwable th, c0 c0Var) {
        super(str);
        this.f6584S = c0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v3 = (V) obj;
        if (!kotlin.jvm.internal.l.a(v3.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = v3.f6584S;
        if (obj2 == null) {
            obj2 = e0.f6605T;
        }
        Object obj3 = this.f6584S;
        if (obj3 == null) {
            obj3 = e0.f6605T;
        }
        return kotlin.jvm.internal.l.a(obj2, obj3) && kotlin.jvm.internal.l.a(v3.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kotlin.jvm.internal.l.c(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.f6584S;
        if (obj == null) {
            obj = e0.f6605T;
        }
        int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f6584S;
        if (obj == null) {
            obj = e0.f6605T;
        }
        sb.append(obj);
        return sb.toString();
    }
}
