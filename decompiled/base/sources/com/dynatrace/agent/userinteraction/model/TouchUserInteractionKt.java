package com.dynatrace.agent.userinteraction.model;

import com.dynatrace.agent.userinteraction.model.UiElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TouchUserInteraction.kt */
/* loaded from: classes.dex */
public final class TouchUserInteractionKt {

    /* compiled from: TouchUserInteraction.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UiElement.Name.Origin.values().length];
            try {
                iArr[UiElement.Name.Origin.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UiElement.Name.Origin.MASKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UiElement.Name.Origin.COMPONENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final JSONObject toJSONObject(TouchUserInteraction touchUserInteraction) {
        Intrinsics.checkNotNullParameter(touchUserInteraction, "<this>");
        List<TouchEvent> positions = touchUserInteraction.getPositions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(positions, 10));
        for (TouchEvent touchEvent : positions) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", (int) touchEvent.getX());
            jSONObject.put("y", (int) touchEvent.getY());
            arrayList.add(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("characteristics.has_user_interaction", true);
        jSONObject2.put("interaction.name", "touch");
        UiElement responder = touchUserInteraction.getResponder();
        if (responder != null) {
            jSONObject2.put("ui_element.responder.detected_name", responder.getName().getValue());
            jSONObject2.put("ui_element.responder.name_origin", toJsonValue(responder.getName().getOrigin()));
            jSONObject2.put("ui_element.responder.components", new JSONArray((Collection) responder.getComponents()));
            jSONObject2.put("ui_element.responder.id", responder.getId());
        }
        jSONObject2.put("ui_element.detected_name", touchUserInteraction.getElement().getName().getValue());
        jSONObject2.put("ui_element.name_origin", toJsonValue(touchUserInteraction.getElement().getName().getOrigin()));
        jSONObject2.put("ui_element.components", new JSONArray((Collection) touchUserInteraction.getElement().getComponents()));
        jSONObject2.put("ui_element.id", touchUserInteraction.getElement().getId());
        jSONObject2.put("positions", new JSONArray((Collection) arrayList));
        return jSONObject2;
    }

    public static final String toJsonValue(UiElement.Name.Origin origin) {
        Intrinsics.checkNotNullParameter(origin, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[origin.ordinal()];
        if (i == 1) {
            return "text";
        }
        if (i == 2) {
            return "masked";
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "component";
    }
}
