package com.medallia.digital.medallia_digital;

import com.medallia.digital.mobilesdk.MDFormListener;
import com.medallia.digital.mobilesdk.MDFormListenerData;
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

/* JADX INFO: compiled from: MedalliaFormAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0011\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/medallia/digital/medallia_digital/MedalliaFormAdapter;", "Lcom/medallia/digital/mobilesdk/MDFormListener;", "formCallback", "Lcom/medallia/digital/medallia_digital/MedalliaFormCallback;", "createLoggedCallback", "Lkotlin/Function1;", "", "Lkotlin/Result;", "", "<init>", "(Lcom/medallia/digital/medallia_digital/MedalliaFormCallback;Lkotlin/jvm/functions/Function1;)V", "onCodeFormReady", "mdFormListenerData", "Lcom/medallia/digital/mobilesdk/MDFormListenerData;", "onFormSubmitted", "onFormDismissed", "onFormClosed", "onFormDisplayed", "onFormLinkSelected", "onFormThankYouPrompt", "createFormListenerMap", "", "", "data", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MedalliaFormAdapter extends MDFormListener {

    @NotNull
    private final Function1<String, Function1<Result<Unit>, Unit>> createLoggedCallback;

    @NotNull
    private final MedalliaFormCallback formCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public MedalliaFormAdapter(@NotNull MedalliaFormCallback formCallback, @NotNull Function1<? super String, ? extends Function1<? super Result<Unit>, Unit>> createLoggedCallback) {
        Intrinsics.checkNotNullParameter(formCallback, "formCallback");
        Intrinsics.checkNotNullParameter(createLoggedCallback, "createLoggedCallback");
        this.formCallback = formCallback;
        this.createLoggedCallback = createLoggedCallback;
    }

    private final Map<String, Object> createFormListenerMap(MDFormListenerData data) {
        return I.h(new Pair(Constants.TIMESTAMP, data != null ? Long.valueOf(data.getTimestamp()) : null), new Pair("engagementId", data != null ? data.getEngagementId() : null), new Pair("formTriggerType", String.valueOf(data != null ? data.getFormTriggerType() : null)), new Pair("url", data != null ? data.getUrl() : null), new Pair("isBlocked", data != null ? Boolean.valueOf(data.isBlocked()) : null), new Pair("formLocaleSet", data != null ? data.getFormLocaleSet() : null), new Pair("formLocaleDisplay", data != null ? data.getFormLocaleDisplay() : null), new Pair("formHeaderAppearanceSet", String.valueOf(data != null ? data.getFormHeaderAppearanceSet() : null)), new Pair("formHeaderAppearanceDisplay", String.valueOf(data != null ? data.getFormHeaderAppearanceDisplay() : null)));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onCodeFormReady(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.codeFormDidReady(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("codeFormDidReady"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormClosed(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidClose(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidClose"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormDismissed(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidDismiss(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidDismiss"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormDisplayed(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidDisplay(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidDisplay"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormLinkSelected(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidLinkSelect(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidLinkSelect"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormSubmitted(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidSubmit(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidSubmit"));
    }

    @Override // com.medallia.digital.mobilesdk.MDFormListener
    public void onFormThankYouPrompt(@Nullable MDFormListenerData mdFormListenerData) {
        this.formCallback.formDidThankYouPrompt(createFormListenerMap(mdFormListenerData), this.createLoggedCallback.invoke("formDidThankYouPrompt"));
    }
}
