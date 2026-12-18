package com.onesignal.outcomes.domain;

import com.onesignal.OneSignalApiResponseHandler;
import com.onesignal.influence.domain.OSInfluence;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface OSOutcomeEventsRepository {
    void cleanCachedUniqueOutcomeEventNotifications(@NotNull String str, @NotNull String str2);

    @NotNull
    List<OSInfluence> getNotCachedUniqueOutcome(@NotNull String str, @NotNull List<OSInfluence> list);

    @NotNull
    List<OSOutcomeEventParams> getSavedOutcomeEvents();

    @Nullable
    Set<String> getUnattributedUniqueOutcomeEventsSent();

    void removeEvent(@NotNull OSOutcomeEventParams oSOutcomeEventParams);

    void requestMeasureOutcomeEvent(@NotNull String str, int i6, @NotNull OSOutcomeEventParams oSOutcomeEventParams, @NotNull OneSignalApiResponseHandler oneSignalApiResponseHandler);

    void saveOutcomeEvent(@NotNull OSOutcomeEventParams oSOutcomeEventParams);

    void saveUnattributedUniqueOutcomeEventsSent(@NotNull Set<String> set);

    void saveUniqueOutcomeNotifications(@NotNull OSOutcomeEventParams oSOutcomeEventParams);
}
