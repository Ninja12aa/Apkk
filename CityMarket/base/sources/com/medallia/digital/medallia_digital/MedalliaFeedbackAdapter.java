package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.MDFeedbackListener;
import com.medallia.digital.mobilesdk.MDFeedbackListenerData;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedalliaFeedbackAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaFeedbackAdapter;", "Lcom/medallia/digital/mobilesdk/MDFeedbackListener;", "feedbackCallback", "Lcom/medallia/digital/medallia_digital/MedalliaFeedbackCallback;", "createLoggedCallback", "Lkotlin/Function1;", "", "Lkotlin/Result;", "", "<init>", "(Lcom/medallia/digital/medallia_digital/MedalliaFeedbackCallback;Lkotlin/jvm/functions/Function1;)V", "onFeedbackSubmitted", "mdFeedbackListenerData", "Lcom/medallia/digital/mobilesdk/MDFeedbackListenerData;", "createFeedbackListenerMap", "", "", "data", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaFeedbackAdapter extends MDFeedbackListener {

    @NotNull
    private final Function1<String, Function1<Result<Unit>, Unit>> createLoggedCallback;

    @NotNull
    private final MedalliaFeedbackCallback feedbackCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalliaFeedbackAdapter(@NotNull MedalliaFeedbackCallback feedbackCallback, @NotNull Function1<? super String, ? extends Function1<? super Result<Unit>, Unit>> createLoggedCallback) {
        Intrinsics.checkNotNullParameter(feedbackCallback, "feedbackCallback");
        Intrinsics.checkNotNullParameter(createLoggedCallback, "createLoggedCallback");
        this.feedbackCallback = feedbackCallback;
        this.createLoggedCallback = createLoggedCallback;
    }

    private final Map<String, Object> createFeedbackListenerMap(MDFeedbackListenerData data) {
        return I.h(new Pair(Constants.TIMESTAMP, data != null ? Long.valueOf(data.getTimestamp()) : null), new Pair("engagementId", data != null ? data.getEngagementId() : null), new Pair("feedbackClientCorrelationId", data != null ? data.getFeedbackClientCorrelationId() : null), new Pair("payload", data != null ? data.getFeedbackPayload() : null));
    }

    @Override // com.medallia.digital.mobilesdk.MDFeedbackListener
    public void onFeedbackSubmitted(@Nullable MDFeedbackListenerData mdFeedbackListenerData) {
        this.feedbackCallback.feedbackDidSubmit(createFeedbackListenerMap(mdFeedbackListenerData), this.createLoggedCallback.invoke("feedbackDidSubmit"));
    }
}
