package P5;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T extends CancellationException {

    /* renamed from: H, reason: collision with root package name */
    public final transient a0 f3766H;

    public T(String str, Throwable th, a0 a0Var) {
        super(str);
        this.f3766H = a0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof T) {
                T t6 = (T) obj;
                if (G5.i.a(t6.getMessage(), getMessage())) {
                    Object obj2 = t6.f3766H;
                    if (obj2 == null) {
                        obj2 = d0.f3787L;
                    }
                    Object obj3 = this.f3766H;
                    if (obj3 == null) {
                        obj3 = d0.f3787L;
                    }
                    if (!G5.i.a(obj2, obj3) || !G5.i.a(t6.getCause(), getCause())) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i6;
        String message = getMessage();
        G5.i.c(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.f3766H;
        if (obj == null) {
            obj = d0.f3787L;
        }
        int i7 = 0;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        int i8 = (hashCode + i6) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i7 = cause.hashCode();
        }
        return i8 + i7;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f3766H;
        if (obj == null) {
            obj = d0.f3787L;
        }
        sb.append(obj);
        return sb.toString();
    }
}
