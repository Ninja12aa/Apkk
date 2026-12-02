package io.sentry.flutter;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ReplayRecorderCallbacks {
    void replayConfigChanged(int i6, int i7, int i8);

    void replayPaused();

    void replayReset();

    void replayResumed();

    void replayStarted(String str, boolean z3);

    void replayStopped();
}
