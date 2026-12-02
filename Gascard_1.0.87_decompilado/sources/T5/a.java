package T5;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends CancellationException {

    /* renamed from: H, reason: collision with root package name */
    public final transient Object f4261H;

    public a(S5.e eVar) {
        super("Flow was aborted, no more elements needed");
        this.f4261H = eVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
