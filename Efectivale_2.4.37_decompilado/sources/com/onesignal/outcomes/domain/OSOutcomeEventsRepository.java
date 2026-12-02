package com.onesignal.outcomes.domain;

import com.onesignal.OneSignalApiResponseHandler;
import com.onesignal.influence.domain.OSInfluence;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
