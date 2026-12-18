package com.dynatrace.agent.userinteraction.model;

import com.dynatrace.agent.compose.userinteraction.model.ComposeElementInfo;
import com.dynatrace.agent.compose.userinteraction.model.ComposeTouchEvent;
import com.dynatrace.agent.userinteraction.model.UiElement;
import com.dynatrace.agent.userinteraction.util.RectHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TouchUserInteractionComposeGenerator.kt */
/* loaded from: classes.dex */
public final class TouchUserInteractionComposeGenerator {
    private final RectHelper rectHelper;

    public TouchUserInteractionComposeGenerator(RectHelper rectHelper) {
        Intrinsics.checkNotNullParameter(rectHelper, "rectHelper");
        this.rectHelper = rectHelper;
    }

    public final TouchUserInteraction generate$com_dynatrace_agent_release(TouchEvent touchEvent, ComposeTouchEvent composeHitEvent) {
        Intrinsics.checkNotNullParameter(touchEvent, "touchEvent");
        Intrinsics.checkNotNullParameter(composeHitEvent, "composeHitEvent");
        ComposeElementInfo topElementAtPoint = getTopElementAtPoint(composeHitEvent.getOverlappedElementsInfo(), touchEvent);
        if (topElementAtPoint == null) {
            return null;
        }
        List listOf = CollectionsKt.listOf(topElementAtPoint.getType());
        String text = topElementAtPoint.getText();
        if (text == null) {
            text = "pending";
        }
        UiElement.Name.Origin origin = UiElement.Name.Origin.TEXT;
        UiElement uiElement = new UiElement(new UiElement.Name(text, origin), listOf, topElementAtPoint.getPath());
        ComposeElementInfo hitElementInfo = composeHitEvent.getHitElementInfo();
        if (this.rectHelper.contains(hitElementInfo.getArea(), Float.valueOf(touchEvent.getX()), Float.valueOf(touchEvent.getY())) && hitElementInfo.isClickable()) {
            List listOf2 = CollectionsKt.listOf(hitElementInfo.getType());
            String text2 = hitElementInfo.getText();
            return new TouchUserInteraction(CollectionsKt.listOf(touchEvent), uiElement, new UiElement(new UiElement.Name(text2 != null ? text2 : "pending", origin), listOf2, hitElementInfo.getPath()));
        }
        return new TouchUserInteraction(CollectionsKt.listOf(touchEvent), uiElement, null);
    }

    private final ComposeElementInfo getTopElementAtPoint(List list, TouchEvent touchEvent) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (this.rectHelper.contains(((ComposeElementInfo) obj2).getArea(), Float.valueOf(touchEvent.getX()), Float.valueOf(touchEvent.getY()))) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int area = this.rectHelper.area(((ComposeElementInfo) next).getArea());
                do {
                    Object next2 = it.next();
                    int area2 = this.rectHelper.area(((ComposeElementInfo) next2).getArea());
                    if (area > area2) {
                        next = next2;
                        area = area2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (ComposeElementInfo) obj;
    }
}
