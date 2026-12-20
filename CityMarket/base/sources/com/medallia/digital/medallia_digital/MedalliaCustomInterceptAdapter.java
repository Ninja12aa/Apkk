package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.MDCustomInterceptListener;
import com.medallia.digital.mobilesdk.MDCustomInterceptListenerData;
import com.medallia.digital.mobilesdk.MDCustomInterceptPayload;
import com.medallia.digital.mobilesdk.MDEngagementType;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedalliaCustomInterceptAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaCustomInterceptAdapter;", "Lcom/medallia/digital/mobilesdk/MDCustomInterceptListener;", "customInterceptCallback", "Lcom/medallia/digital/medallia_digital/MedalliaCustomInterceptCallback;", "createLoggedCallback", "Lkotlin/Function1;", "", "Lkotlin/Result;", "", "<init>", "(Lcom/medallia/digital/medallia_digital/MedalliaCustomInterceptCallback;Lkotlin/jvm/functions/Function1;)V", "onTargetEvaluationSuccess", "mdCustomInterceptListenerData", "Lcom/medallia/digital/mobilesdk/MDCustomInterceptListenerData;", "createCustomInterceptListenerMap", "", "", "data", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaCustomInterceptAdapter extends MDCustomInterceptListener {

    @NotNull
    private final Function1<String, Function1<Result<Unit>, Unit>> createLoggedCallback;

    @NotNull
    private final MedalliaCustomInterceptCallback customInterceptCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalliaCustomInterceptAdapter(@NotNull MedalliaCustomInterceptCallback customInterceptCallback, @NotNull Function1<? super String, ? extends Function1<? super Result<Unit>, Unit>> createLoggedCallback) {
        Intrinsics.checkNotNullParameter(customInterceptCallback, "customInterceptCallback");
        Intrinsics.checkNotNullParameter(createLoggedCallback, "createLoggedCallback");
        this.customInterceptCallback = customInterceptCallback;
        this.createLoggedCallback = createLoggedCallback;
    }

    private final Map<String, Object> createCustomInterceptListenerMap(MDCustomInterceptListenerData data) {
        MDCustomInterceptPayload customInterceptPayload;
        MDCustomInterceptPayload customInterceptPayload2;
        MDCustomInterceptPayload customInterceptPayload3;
        MDCustomInterceptPayload customInterceptPayload4;
        MDCustomInterceptPayload customInterceptPayload5;
        MDEngagementType engagementType;
        return I.h(new Pair("engagementId", data != null ? data.getEngagementId() : null), new Pair("formPreloadTimestamp", data != null ? Long.valueOf(data.getFormPreloadTimestamp()) : null), new Pair("engagementType", (data == null || (engagementType = data.getEngagementType()) == null) ? null : engagementType.toString()), new Pair("payload", I.h(new Pair("titleText", (data == null || (customInterceptPayload5 = data.getCustomInterceptPayload()) == null) ? null : customInterceptPayload5.getTitleText()), new Pair("subtitleText", (data == null || (customInterceptPayload4 = data.getCustomInterceptPayload()) == null) ? null : customInterceptPayload4.getSubtitleText()), new Pair("provideFeedbackText", (data == null || (customInterceptPayload3 = data.getCustomInterceptPayload()) == null) ? null : customInterceptPayload3.getProvideFeedbackText()), new Pair("declineText", (data == null || (customInterceptPayload2 = data.getCustomInterceptPayload()) == null) ? null : customInterceptPayload2.getDeclineText()), new Pair("deferText", (data == null || (customInterceptPayload = data.getCustomInterceptPayload()) == null) ? null : customInterceptPayload.getDeferText()))), new Pair("targetingEvaluationTimestamp", data != null ? Long.valueOf(data.getTargetingEvaluationTimestamp()) : null));
    }

    @Override // com.medallia.digital.mobilesdk.MDCustomInterceptListener
    public void onTargetEvaluationSuccess(@NotNull MDCustomInterceptListenerData mdCustomInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdCustomInterceptListenerData, "mdCustomInterceptListenerData");
        this.customInterceptCallback.targetEvaluationDidSuccess(createCustomInterceptListenerMap(mdCustomInterceptListenerData), this.createLoggedCallback.invoke("targetEvaluationDidSuccess"));
    }
}
