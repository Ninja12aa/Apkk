package O2;

import io.sentry.android.replay.ReplayLifecycleState;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class X6 {
    public static final boolean a(ReplayLifecycleState replayLifecycleState, ReplayLifecycleState replayLifecycleState2) {
        G5.i.f("<this>", replayLifecycleState);
        G5.i.f("newState", replayLifecycleState2);
        switch (io.sentry.android.replay.p.f9628a[replayLifecycleState.ordinal()]) {
            case 1:
                if (replayLifecycleState2 == ReplayLifecycleState.STARTED || replayLifecycleState2 == ReplayLifecycleState.CLOSED) {
                    return true;
                }
                return false;
            case 2:
                if (replayLifecycleState2 == ReplayLifecycleState.PAUSED || replayLifecycleState2 == ReplayLifecycleState.STOPPED || replayLifecycleState2 == ReplayLifecycleState.CLOSED) {
                    return true;
                }
                return false;
            case 3:
                if (replayLifecycleState2 == ReplayLifecycleState.PAUSED || replayLifecycleState2 == ReplayLifecycleState.STOPPED || replayLifecycleState2 == ReplayLifecycleState.CLOSED) {
                    return true;
                }
                return false;
            case 4:
                if (replayLifecycleState2 == ReplayLifecycleState.RESUMED || replayLifecycleState2 == ReplayLifecycleState.STOPPED || replayLifecycleState2 == ReplayLifecycleState.CLOSED) {
                    return true;
                }
                return false;
            case 5:
                if (replayLifecycleState2 == ReplayLifecycleState.STARTED || replayLifecycleState2 == ReplayLifecycleState.CLOSED) {
                    return true;
                }
                return false;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return false;
            default:
                throw new C1677e();
        }
    }
}
