package com.dynatrace.android.agent.events.lifecycle;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.measurement.MeasurementPoint;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class AppStartSegment extends CustomSegment {
    private final String activityName;
    private final MeasurementPoint endPoint;
    private final boolean forwardToGrail;
    private final MeasurementPoint startPoint;

    private AppStartSegment(Builder builder) {
        super(builder.activityName, 15, builder.session, builder.serverId, builder.forwardToGrail);
        this.activityName = Utility.truncateString(builder.activityName, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.eventType = builder.eventType;
        this.lcSeqNum = builder.startPoint.getSequenceNumber();
        this.mEventStartTime = builder.startPoint.getTimestamp();
        this.mParentTagId = builder.parentActionId;
        this.startPoint = builder.startPoint;
        this.endPoint = builder.endPoint;
        this.mFinalized = true;
        this.forwardToGrail = builder.forwardToGrail;
    }

    public MeasurementPoint getStartPoint() {
        return this.startPoint;
    }

    public MeasurementPoint getEndPoint() {
        return this.endPoint;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public boolean getForwardToGrail() {
        return this.forwardToGrail;
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        return new AppStartEventWriter().toBeaconString(this);
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private String activityName;
        private MeasurementPoint endPoint;
        private EventType eventType;
        private boolean forwardToGrail;
        private long parentActionId;
        private int serverId;
        private Session session;
        private MeasurementPoint startPoint;

        public Builder withActivityName(String str) {
            this.activityName = str;
            return this;
        }

        public Builder withSession(Session session) {
            this.session = session;
            return this;
        }

        public Builder withServerId(int i) {
            this.serverId = i;
            return this;
        }

        public Builder withStartPoint(MeasurementPoint measurementPoint) {
            this.startPoint = measurementPoint;
            return this;
        }

        public Builder withEndPoint(MeasurementPoint measurementPoint) {
            this.endPoint = measurementPoint;
            return this;
        }

        public Builder withParentActionId(long j) {
            this.parentActionId = j;
            return this;
        }

        public Builder withEventType(EventType eventType) {
            this.eventType = eventType;
            return this;
        }

        public Builder withForwardToGrail(boolean z) {
            this.forwardToGrail = z;
            return this;
        }

        public AppStartSegment build() {
            return new AppStartSegment(this);
        }
    }
}
