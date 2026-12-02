package com.onesignal.outcomes.domain;

import com.onesignal.outcomes.OSOutcomeConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSOutcomeEventParams {

    @NotNull
    private final String outcomeId;

    @Nullable
    private final OSOutcomeSource outcomeSource;
    private long timestamp;
    private float weight;

    public OSOutcomeEventParams(@NotNull String str, @Nullable OSOutcomeSource oSOutcomeSource, float f6, long j6) {
        h.f(str, "outcomeId");
        this.outcomeId = str;
        this.outcomeSource = oSOutcomeSource;
        this.weight = f6;
        this.timestamp = j6;
    }

    @NotNull
    public final String getOutcomeId() {
        return this.outcomeId;
    }

    @Nullable
    public final OSOutcomeSource getOutcomeSource() {
        return this.outcomeSource;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final float getWeight() {
        return this.weight;
    }

    public final boolean isUnattributed() {
        OSOutcomeSource oSOutcomeSource = this.outcomeSource;
        if (oSOutcomeSource != null) {
            if (oSOutcomeSource.getDirectBody() != null || this.outcomeSource.getIndirectBody() != null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void setTimestamp(long j6) {
        this.timestamp = j6;
    }

    public final void setWeight(float f6) {
        this.weight = f6;
    }

    @NotNull
    public final JSONObject toJSONObject() {
        JSONObject put = new JSONObject().put(OSOutcomeConstants.OUTCOME_ID, this.outcomeId);
        OSOutcomeSource oSOutcomeSource = this.outcomeSource;
        if (oSOutcomeSource != null) {
            put.put(OSOutcomeConstants.OUTCOME_SOURCES, oSOutcomeSource.toJSONObject());
        }
        float f6 = this.weight;
        if (f6 > 0) {
            put.put("weight", Float.valueOf(f6));
        }
        long j6 = this.timestamp;
        if (j6 > 0) {
            put.put("timestamp", j6);
        }
        h.e(put, "json");
        return put;
    }

    @NotNull
    public String toString() {
        return "OSOutcomeEventParams{outcomeId='" + this.outcomeId + "', outcomeSource=" + this.outcomeSource + ", weight=" + this.weight + ", timestamp=" + this.timestamp + '}';
    }

    public /* synthetic */ OSOutcomeEventParams(String str, OSOutcomeSource oSOutcomeSource, float f6, long j6, int i6, f fVar) {
        this(str, oSOutcomeSource, f6, (i6 & 8) != 0 ? 0L : j6);
    }
}
