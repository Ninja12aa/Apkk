package com.dynatrace.agent.userinteraction.util;

import com.dynatrace.agent.userinteraction.model.TouchAction;
import com.dynatrace.agent.userinteraction.model.TouchEvent;
import com.dynatrace.agent.userinteraction.model.TouchUserInteraction;
import com.dynatrace.agent.userinteraction.model.UiElement;
import com.dynatrace.android.agent.util.Utility;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserInteractionLogger.kt */
/* loaded from: classes.dex */
public final class UserInteractionLogger {
    public final void logTouchEvent$com_dynatrace_agent_release(TouchEvent touchEvent) {
        Intrinsics.checkNotNullParameter(touchEvent, "touchEvent");
        if (touchEvent.getAction() != TouchAction.MOVE) {
            Utility.devLog("dtxUserInteraction", "Received Touch event " + touchEvent.getAction().name() + " with coordinates [" + ((int) touchEvent.getX()) + ':' + ((int) touchEvent.getY()) + ']');
        }
    }

    public final void logTouchUserInteraction$com_dynatrace_agent_release(TouchUserInteraction touchUserInteraction) {
        Intrinsics.checkNotNullParameter(touchUserInteraction, "touchUserInteraction");
        Utility.devLog("dtxUserInteraction", toLogString(touchUserInteraction));
    }

    private final String toLogString(TouchUserInteraction touchUserInteraction) {
        String str;
        String logString;
        StringBuilder sb = new StringBuilder();
        sb.append("Responder view ");
        UiElement responder = touchUserInteraction.getResponder();
        String str2 = "NULL";
        if (responder == null || (str = toLogString(responder)) == null) {
            str = "NULL";
        }
        sb.append(str);
        sb.append("\n\tElement view ");
        UiElement element = touchUserInteraction.getElement();
        if (element != null && (logString = toLogString(element)) != null) {
            str2 = logString;
        }
        sb.append(str2);
        return sb.toString();
    }

    private final String toLogString(UiElement uiElement) {
        return "class: " + uiElement.getComponents() + " name: " + uiElement.getName() + " id: " + uiElement.getId();
    }
}
