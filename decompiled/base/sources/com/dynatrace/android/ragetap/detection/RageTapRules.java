package com.dynatrace.android.ragetap.detection;

import com.dynatrace.android.agent.conf.RageTapConfiguration;

/* loaded from: classes.dex */
public class RageTapRules {
    private final RageTapConfiguration configuration;

    public RageTapRules(RageTapConfiguration rageTapConfiguration) {
        this.configuration = rageTapConfiguration;
    }

    public boolean exceedsTapDuration(TapData tapData) {
        return tapData.getTapUp().getTimestamp() - tapData.getTapDown().getTimestamp() > ((long) this.configuration.getTapDuration());
    }

    public boolean exceedsTimespanDifference(TapData tapData, TapData tapData2) {
        return exceedsTimespanDifference(tapData, tapData2.getTapDown().getTimestamp());
    }

    public boolean exceedsTimespanDifference(TapData tapData, long j) {
        return j - tapData.getTapUp().getTimestamp() > ((long) this.configuration.getTimespanDifference());
    }

    public boolean exceedsDispersionRadius(TapData tapData, TapData tapData2) {
        float x = tapData2.getTapDown().getX() - tapData.getTapDown().getX();
        float y = tapData2.getTapDown().getY() - tapData.getTapDown().getY();
        return (x * x) + (y * y) > ((float) (this.configuration.getDispersionRadius() * this.configuration.getDispersionRadius()));
    }

    public boolean hasMinimumNumberOfTaps(int i) {
        return i >= this.configuration.getMinimumNumberOfTaps();
    }
}
