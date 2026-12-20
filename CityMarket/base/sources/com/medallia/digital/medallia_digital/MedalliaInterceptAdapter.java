package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.MDAppearanceMode;
import com.medallia.digital.mobilesdk.MDEngagementType;
import com.medallia.digital.mobilesdk.MDInterceptListener;
import com.medallia.digital.mobilesdk.MDInterceptListenerData;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Map;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MedalliaInterceptAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaInterceptAdapter;", "Lcom/medallia/digital/mobilesdk/MDInterceptListener;", "interceptCallback", "Lcom/medallia/digital/medallia_digital/MedalliaInterceptCallback;", "createLoggedCallback", "Lkotlin/Function1;", "", "Lkotlin/Result;", "", "<init>", "(Lcom/medallia/digital/medallia_digital/MedalliaInterceptCallback;Lkotlin/jvm/functions/Function1;)V", "onInterceptDisplayed", "mdInterceptListenerData", "Lcom/medallia/digital/mobilesdk/MDInterceptListenerData;", "onInterceptAccepted", "onInterceptDeclined", "onInterceptDeferred", "onInterceptClosed", "onInterceptTriggerInAppReview", "createInterceptListenerMap", "", "", "data", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaInterceptAdapter extends MDInterceptListener {

    @NotNull
    private final Function1<String, Function1<Result<Unit>, Unit>> createLoggedCallback;

    @NotNull
    private final MedalliaInterceptCallback interceptCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalliaInterceptAdapter(@NotNull MedalliaInterceptCallback interceptCallback, @NotNull Function1<? super String, ? extends Function1<? super Result<Unit>, Unit>> createLoggedCallback) {
        Intrinsics.checkNotNullParameter(interceptCallback, "interceptCallback");
        Intrinsics.checkNotNullParameter(createLoggedCallback, "createLoggedCallback");
        this.interceptCallback = interceptCallback;
        this.createLoggedCallback = createLoggedCallback;
    }

    private final Map<String, Object> createInterceptListenerMap(MDInterceptListenerData data) {
        MDAppearanceMode interceptAppearanceDisplay;
        MDAppearanceMode interceptAppearanceSet;
        MDEngagementType engagementType;
        String string = null;
        Pair pair = new Pair(Constants.TIMESTAMP, data != null ? Long.valueOf(data.getTimestamp()) : null);
        Pair pair2 = new Pair("engagementId", data != null ? data.getEngagementId() : null);
        Pair pair3 = new Pair("engagementType", (data == null || (engagementType = data.getEngagementType()) == null) ? null : engagementType.toString());
        Pair pair4 = new Pair(Constants.REASON, data != null ? data.getReason() : null);
        Pair pair5 = new Pair("interceptAppearanceSet", (data == null || (interceptAppearanceSet = data.getInterceptAppearanceSet()) == null) ? null : interceptAppearanceSet.toString());
        if (data != null && (interceptAppearanceDisplay = data.getInterceptAppearanceDisplay()) != null) {
            string = interceptAppearanceDisplay.toString();
        }
        return I.h(pair, pair2, pair3, pair4, pair5, new Pair("interceptAppearanceDisplay", string));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptAccepted(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidAccept(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidAccept"));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptClosed(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidClose(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidClose"));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptDeclined(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidDecline(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidDecline"));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptDeferred(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidDefer(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidDefer"));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptDisplayed(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidDisplay(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidDisplay"));
    }

    @Override // com.medallia.digital.mobilesdk.MDInterceptListener
    public void onInterceptTriggerInAppReview(@NotNull MDInterceptListenerData mdInterceptListenerData) {
        Intrinsics.checkNotNullParameter(mdInterceptListenerData, "mdInterceptListenerData");
        this.interceptCallback.interceptDidTriggerSKStoreReviewController(createInterceptListenerMap(mdInterceptListenerData), this.createLoggedCallback.invoke("interceptDidTriggerSKStoreReviewController"));
    }
}
