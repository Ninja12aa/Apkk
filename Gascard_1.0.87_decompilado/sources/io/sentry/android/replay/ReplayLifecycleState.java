package io.sentry.android.replay;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayLifecycleState {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ ReplayLifecycleState[] $VALUES;
    public static final ReplayLifecycleState INITIAL = new ReplayLifecycleState("INITIAL", 0);
    public static final ReplayLifecycleState STARTED = new ReplayLifecycleState("STARTED", 1);
    public static final ReplayLifecycleState RESUMED = new ReplayLifecycleState("RESUMED", 2);
    public static final ReplayLifecycleState PAUSED = new ReplayLifecycleState("PAUSED", 3);
    public static final ReplayLifecycleState STOPPED = new ReplayLifecycleState("STOPPED", 4);
    public static final ReplayLifecycleState CLOSED = new ReplayLifecycleState("CLOSED", 5);

    private static final /* synthetic */ ReplayLifecycleState[] $values() {
        return new ReplayLifecycleState[]{INITIAL, STARTED, RESUMED, PAUSED, STOPPED, CLOSED};
    }

    static {
        ReplayLifecycleState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC0522q.a($values);
    }

    private ReplayLifecycleState(String str, int i6) {
    }

    public static InterfaceC1928a getEntries() {
        return $ENTRIES;
    }

    public static ReplayLifecycleState valueOf(String str) {
        return (ReplayLifecycleState) Enum.valueOf(ReplayLifecycleState.class, str);
    }

    public static ReplayLifecycleState[] values() {
        return (ReplayLifecycleState[]) $VALUES.clone();
    }
}
