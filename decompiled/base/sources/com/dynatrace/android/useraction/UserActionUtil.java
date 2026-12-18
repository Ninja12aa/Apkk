package com.dynatrace.android.useraction;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public final class UserActionUtil {
    private static final String LOGTAG = Global.LOG_PREFIX + "UserActionSupplier";

    private UserActionUtil() {
    }

    public static DTXAutoAction determineAutoUserAction(String str, MeasurementPoint measurementPoint) {
        DTXAutoAction autoAction = DTXAutoAction.getAutoAction();
        DTXAutoAction dTXAutoAction = null;
        if (autoAction != null && autoAction.getNumberOfParentActions() >= 9) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "Maximum depth of actions reached (10). Do not attach lifecycle action to user action '" + autoAction.getName() + "'");
            }
            autoAction = null;
        }
        if (autoAction == null || !autoAction.isLimitNumberOfAllowedUserEventsExceed()) {
            dTXAutoAction = autoAction;
        } else if (Global.DEBUG) {
            Utility.zlogD(LOGTAG, "Limit of auto user actions is reached: " + CustomSegment.NUMBER_OF_ALLOWED_USER_ACTIONS);
        }
        if (dTXAutoAction == null) {
            dTXAutoAction = DTXAutoAction.createAutoAction(str, Session.determineActiveSession(false, measurementPoint.getTimestamp()), AdkSettings.getInstance().serverId);
            dTXAutoAction.setStartTime(measurementPoint.getTimestamp() - dTXAutoAction.getSession().getSessionStartTime());
            dTXAutoAction.setLcSeqNum(measurementPoint.getSequenceNumber());
        }
        dTXAutoAction.cancelTimer();
        dTXAutoAction.getSession().updateLastInteractionTime(TimeLineProvider.getSystemTime());
        return dTXAutoAction;
    }

    public static DTXAutoAction createNewAutoUserAction(String str, MeasurementPoint measurementPoint) {
        DTXAutoAction createAutoAction = DTXAutoAction.createAutoAction(str, Session.determineActiveSession(false, measurementPoint.getTimestamp()), AdkSettings.getInstance().serverId);
        createAutoAction.setStartTime(measurementPoint.getTimestamp() - createAutoAction.getSession().getSessionStartTime());
        createAutoAction.setLcSeqNum(measurementPoint.getSequenceNumber());
        return createAutoAction;
    }
}
