package io.sentry.android.replay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReplayLifecycle.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayLifecycleState;", "", "(Ljava/lang/String;I)V", "INITIAL", "STARTED", "RESUMED", "PAUSED", "STOPPED", "CLOSED", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ReplayLifecycleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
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

    public static EnumEntries<ReplayLifecycleState> getEntries() {
        return $ENTRIES;
    }

    public static ReplayLifecycleState valueOf(String str) {
        return (ReplayLifecycleState) Enum.valueOf(ReplayLifecycleState.class, str);
    }

    public static ReplayLifecycleState[] values() {
        return (ReplayLifecycleState[]) $VALUES.clone();
    }

    private ReplayLifecycleState(String str, int i) {
    }

    static {
        ReplayLifecycleState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
