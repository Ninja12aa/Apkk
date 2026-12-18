package com.onesignal.outcomes.domain;

import com.onesignal.influence.domain.OSInfluenceChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public class OSCachedUniqueOutcome {
    private final OSInfluenceChannel channel;
    private final String influenceId;

    public OSCachedUniqueOutcome(@NotNull String str, @NotNull OSInfluenceChannel oSInfluenceChannel) {
        h.f(str, "influenceId");
        h.f(oSInfluenceChannel, "channel");
        this.influenceId = str;
        this.channel = oSInfluenceChannel;
    }

    @NotNull
    public OSInfluenceChannel getChannel() {
        return this.channel;
    }

    @NotNull
    public String getInfluenceId() {
        return this.influenceId;
    }
}
