package io.sentry;

/* loaded from: classes4.dex */
public final class NoOpAppStartExtender implements IAppStartExtender {
    private static final NoOpAppStartExtender instance = new NoOpAppStartExtender();

    @Override // io.sentry.IAppStartExtender
    public void extendAppStart() {
    }

    @Override // io.sentry.IAppStartExtender
    public void finishExtendedAppStart() {
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan getExtendedAppStartSpan() {
        return null;
    }

    private NoOpAppStartExtender() {
    }

    public static NoOpAppStartExtender getInstance() {
        return instance;
    }
}
