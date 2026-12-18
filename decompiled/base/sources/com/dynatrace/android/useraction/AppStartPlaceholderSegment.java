package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.DTXActionImpl;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.lifecycle.appstart.AppStartController;

/* loaded from: classes.dex */
public class AppStartPlaceholderSegment extends DTXActionImpl {
    private final AppStartController appStartController;
    private final UserAction parentUserAction;

    public AppStartPlaceholderSegment(String str, DTXAutoActionWrapper dTXAutoActionWrapper, AppStartController appStartController) {
        super(str, EventType.ACTION_MANUAL, dTXAutoActionWrapper.getTagId(), dTXAutoActionWrapper.getSession(), dTXAutoActionWrapper.getServerId(), false, dTXAutoActionWrapper.getDelegate());
        this.appStartController = appStartController;
        this.parentUserAction = dTXAutoActionWrapper;
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        return new StringBuilder();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    public void discardAction() {
        if (isFinalized()) {
            return;
        }
        super.leaveAction(false);
        this.appStartController.cancelAppStart();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    protected void leaveAction(boolean z) {
        if (isFinalized()) {
            return;
        }
        super.leaveAction(false);
        this.appStartController.appStartStopped();
    }

    public UserAction getParentUserAction() {
        return this.parentUserAction;
    }
}
