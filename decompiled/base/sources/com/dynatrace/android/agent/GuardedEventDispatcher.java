package com.dynatrace.android.agent;

import com.dynatrace.agent.RumEventDispatcher;
import com.dynatrace.agent.api.EventModifier;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class GuardedEventDispatcher {
    private static final String LOGTAG = Global.LOG_PREFIX + "GuardedEventDispatcher";
    private RumEventDispatcher eventDispatcher = null;

    /* loaded from: classes.dex */
    public interface GuardedOperation {
        void execute(RumEventDispatcher rumEventDispatcher);
    }

    public void initEventDispatcher(RumEventDispatcher rumEventDispatcher) {
        this.eventDispatcher = rumEventDispatcher;
    }

    public void resetEventDispatcher() {
        this.eventDispatcher = null;
    }

    public boolean addEventModifier(EventModifier eventModifier) {
        RumEventDispatcher rumEventDispatcher = this.eventDispatcher;
        if (rumEventDispatcher != null) {
            return rumEventDispatcher.addEventModifier(eventModifier);
        }
        return false;
    }

    public boolean removeEventModifier(EventModifier eventModifier) {
        RumEventDispatcher rumEventDispatcher = this.eventDispatcher;
        if (rumEventDispatcher != null) {
            return rumEventDispatcher.removeEventModifier(eventModifier);
        }
        return false;
    }

    public void executeWithVerification(Session session, GuardedOperation guardedOperation) {
        if (session == null) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Session object is null");
            }
        } else if (session.isGrailEventsShouldBeCaptured() && session.isActive()) {
            RumEventDispatcher rumEventDispatcher = this.eventDispatcher;
            if (rumEventDispatcher == null) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "event dispatcher is not available");
                    return;
                }
                return;
            }
            guardedOperation.execute(rumEventDispatcher);
        }
    }
}
