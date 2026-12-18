package com.dynatrace.android.agent.events.ragetap;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.android.agent.CustomSegment;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class RageTapSegment extends CustomSegment {
    private final String activityName;
    private final long firstTapDown;
    private final boolean forwardToGrail;
    private final long lastTapUp;
    private final int numOfTaps;

    private RageTapSegment(Builder builder) {
        super(builder.activityName, 16, builder.session, builder.serverId, builder.forwardToGrail);
        this.mEventStartTime = builder.firstTapDown;
        this.eventType = EventType.RAGE_TAP;
        this.lcSeqNum = builder.sequenceNumber;
        this.activityName = Utility.truncateString(builder.activityName, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.firstTapDown = builder.firstTapDown;
        this.lastTapUp = builder.lastTapUp;
        this.numOfTaps = builder.numOfTaps;
        this.mFinalized = true;
        this.forwardToGrail = builder.forwardToGrail;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public long getFirstTapDown() {
        return this.firstTapDown;
    }

    public long getLastTapUp() {
        return this.lastTapUp;
    }

    public int getNumOfTaps() {
        return this.numOfTaps;
    }

    public boolean getForwardToGrail() {
        return this.forwardToGrail;
    }

    @Override // com.dynatrace.android.agent.CustomSegment, com.dynatrace.android.agent.Segment
    public StringBuilder createEventData() {
        return new RageTapEventWriter().toBeaconString(this);
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private String activityName;
        private long firstTapDown;
        private boolean forwardToGrail;
        private long lastTapUp;
        private int numOfTaps;
        private int sequenceNumber;
        private int serverId;
        private Session session;

        public Builder withActivityName(String str) {
            this.activityName = str;
            return this;
        }

        public Builder withFirstTapDown(long j) {
            this.firstTapDown = j;
            return this;
        }

        public Builder withLastTapUp(long j) {
            this.lastTapUp = j;
            return this;
        }

        public Builder withNumOfTaps(int i) {
            this.numOfTaps = i;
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

        public Builder withSequenceNumber(int i) {
            this.sequenceNumber = i;
            return this;
        }

        public Builder withForwardToGrail(boolean z) {
            this.forwardToGrail = z;
            return this;
        }

        public RageTapSegment build() {
            return new RageTapSegment(this);
        }
    }
}
