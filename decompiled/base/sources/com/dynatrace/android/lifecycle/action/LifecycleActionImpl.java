package com.dynatrace.android.lifecycle.action;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.lifecycle.event.LifecycleEvent;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import com.dynatrace.android.useraction.UserAction;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class LifecycleActionImpl<T extends Enum<T>> implements LifecycleAction<T> {
    private MeasurementPoint endPoint;
    private final String name;
    private final UserAction parentAction;
    private final LifecyclePlaceholderSegment placeholderSegment;
    private final MeasurementPoint startPoint;
    private final Map lifecycleEvents = new HashMap();
    private final AtomicBoolean isFinalized = new AtomicBoolean(false);

    public LifecycleActionImpl(ImmutableData immutableData) {
        this.name = immutableData.getName();
        this.startPoint = immutableData.getStartPoint();
        this.parentAction = immutableData.getParentAction();
        this.placeholderSegment = immutableData.getPlaceholderSegment();
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public void addEvent(LifecycleEvent<T> lifecycleEvent) {
        this.lifecycleEvents.put(lifecycleEvent.getEventType(), new MeasurementPoint(lifecycleEvent.getTimestamp(), lifecycleEvent.getSequenceNumber()));
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public Map<T, MeasurementPoint> getLifecycleEvents() {
        return this.lifecycleEvents;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public AtomicBoolean isFinalized() {
        return this.isFinalized;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public LifecyclePlaceholderSegment getPlaceholderSegment() {
        return this.placeholderSegment;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public String getName() {
        return this.name;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public MeasurementPoint getStartPoint() {
        return this.startPoint;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public MeasurementPoint getEndPoint() {
        return this.endPoint;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public void setEndPoint(MeasurementPoint measurementPoint) {
        this.endPoint = measurementPoint;
    }

    @Override // com.dynatrace.android.lifecycle.action.LifecycleAction
    public UserAction getParentAction() {
        return this.parentAction;
    }

    public String toString() {
        return "LifecycleActionImpl{name='" + this.name + "', startPoint=" + this.startPoint + ", endPoint=" + this.endPoint + ", parentAction=" + this.parentAction + ", lifecycleEvents=" + this.lifecycleEvents + '}';
    }

    /* loaded from: classes.dex */
    public static class ImmutableData {
        private String name;
        private UserAction parentAction;
        private LifecyclePlaceholderSegment placeholderSegment;
        private MeasurementPoint startPoint;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public MeasurementPoint getStartPoint() {
            return this.startPoint;
        }

        public void setStartPoint(MeasurementPoint measurementPoint) {
            this.startPoint = measurementPoint;
        }

        public UserAction getParentAction() {
            return this.parentAction;
        }

        public void setParentAction(UserAction userAction) {
            this.parentAction = userAction;
        }

        public LifecyclePlaceholderSegment getPlaceholderSegment() {
            return this.placeholderSegment;
        }

        @Deprecated
        public void setPlaceholderSegment(LifecyclePlaceholderSegment lifecyclePlaceholderSegment) {
            this.placeholderSegment = lifecyclePlaceholderSegment;
        }
    }
}
