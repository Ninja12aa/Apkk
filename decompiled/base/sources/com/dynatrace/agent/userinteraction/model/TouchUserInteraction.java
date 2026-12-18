package com.dynatrace.agent.userinteraction.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TouchUserInteraction.kt */
/* loaded from: classes.dex */
public final class TouchUserInteraction {
    private final UiElement element;
    private final List positions;
    private final UiElement responder;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchUserInteraction)) {
            return false;
        }
        TouchUserInteraction touchUserInteraction = (TouchUserInteraction) obj;
        return Intrinsics.areEqual(this.positions, touchUserInteraction.positions) && Intrinsics.areEqual(this.element, touchUserInteraction.element) && Intrinsics.areEqual(this.responder, touchUserInteraction.responder);
    }

    public int hashCode() {
        int hashCode = ((this.positions.hashCode() * 31) + this.element.hashCode()) * 31;
        UiElement uiElement = this.responder;
        return hashCode + (uiElement == null ? 0 : uiElement.hashCode());
    }

    public String toString() {
        return "TouchUserInteraction(positions=" + this.positions + ", element=" + this.element + ", responder=" + this.responder + ')';
    }

    public TouchUserInteraction(List positions, UiElement element, UiElement uiElement) {
        Intrinsics.checkNotNullParameter(positions, "positions");
        Intrinsics.checkNotNullParameter(element, "element");
        this.positions = positions;
        this.element = element;
        this.responder = uiElement;
    }

    public final List getPositions() {
        return this.positions;
    }

    public final UiElement getElement() {
        return this.element;
    }

    public final UiElement getResponder() {
        return this.responder;
    }
}
