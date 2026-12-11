package g5;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class a extends CancellationException {

    /* renamed from: S, reason: collision with root package name */
    public final transient f5.f f9834S;

    public a(f5.f fVar) {
        super("Flow was aborted, no more elements needed");
        this.f9834S = fVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
