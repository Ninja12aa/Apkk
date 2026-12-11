package io.sentry.android.replay;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReplayLifecycle.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¨\u0006\u0004"}, d2 = {"isAllowed", "", "Lio/sentry/android/replay/ReplayLifecycleState;", "newState", "sentry-android-replay_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ReplayLifecycleKt {

    /* compiled from: ReplayLifecycle.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReplayLifecycleState.values().length];
            try {
                iArr[ReplayLifecycleState.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReplayLifecycleState.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReplayLifecycleState.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReplayLifecycleState.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReplayLifecycleState.STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReplayLifecycleState.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean isAllowed(ReplayLifecycleState replayLifecycleState, ReplayLifecycleState newState) {
        Intrinsics.checkNotNullParameter(replayLifecycleState, "<this>");
        Intrinsics.checkNotNullParameter(newState, "newState");
        switch (WhenMappings.$EnumSwitchMapping$0[replayLifecycleState.ordinal()]) {
            case 1:
                return newState == ReplayLifecycleState.STARTED || newState == ReplayLifecycleState.CLOSED;
            case 2:
                return newState == ReplayLifecycleState.PAUSED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 3:
                return newState == ReplayLifecycleState.PAUSED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 4:
                return newState == ReplayLifecycleState.RESUMED || newState == ReplayLifecycleState.STOPPED || newState == ReplayLifecycleState.CLOSED;
            case 5:
                return newState == ReplayLifecycleState.STARTED || newState == ReplayLifecycleState.CLOSED;
            case 6:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
