package io.sentry;

/* loaded from: classes4.dex */
public interface IAppStartExtender {
    void extendAppStart();

    void finishExtendedAppStart();

    ISpan getExtendedAppStartSpan();
}
