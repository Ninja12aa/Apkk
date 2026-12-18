package com.rrapp.spamshield;

import android.content.Context;
import android.net.Uri;
import android.telecom.Call;
import android.telecom.CallScreeningService;
import android.telecom.GatewayInfo;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.getcapacitor.Bridge$$ExternalSyntheticApiModelOutline0;
import com.rrapp.spamshield.SpamShieldStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SpamCallScreeningService.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0002¨\u0006\u0014"}, d2 = {"Lcom/rrapp/spamshield/SpamCallScreeningService;", "Landroid/telecom/CallScreeningService;", "<init>", "()V", "onScreenCall", "", "callDetails", "Landroid/telecom/Call$Details;", "blockAndEnqueue", "storage", "Lcom/rrapp/spamshield/SpamShieldStorage;", "e164", "", "meta", "Lcom/rrapp/spamshield/SpamShieldStorage$ReputationMeta;", "defaultResponse", "Landroid/telecom/CallScreeningService$CallResponse;", "extractNumber", "details", "Companion", "rrapp-capacitor-spam-shield_release"}, k = 1, mv = {2, 0, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public final class SpamCallScreeningService extends CallScreeningService {
    private static final String TAG = "SpamShield-svc";

    public void onScreenCall(Call.Details callDetails) {
        Context applicationContext;
        String str;
        Intrinsics.checkNotNullParameter(callDetails, "callDetails");
        String extractNumber = extractNumber(callDetails);
        if (extractNumber == null) {
            respondToCall(callDetails, defaultResponse());
            return;
        }
        String normalizeE164 = SpamShieldStorage.INSTANCE.normalizeE164(extractNumber);
        if (normalizeE164 == null) {
            respondToCall(callDetails, defaultResponse());
            return;
        }
        SpamShieldStorage.Companion companion = SpamShieldStorage.INSTANCE;
        applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        SpamShieldStorage spamShieldStorage = companion.get(applicationContext);
        SpamShieldStorage.ReputationMeta isBlocked = spamShieldStorage.isBlocked(normalizeE164);
        if (isBlocked != null) {
            Log.i(TAG, "onScreenCall e164=" + normalizeE164 + " → cache hit, blocking");
            blockAndEnqueue(callDetails, spamShieldStorage, normalizeE164, isBlocked);
            return;
        }
        SpamShieldStorage.AuthCreds auth = spamShieldStorage.getAuth();
        if (auth != null) {
            SpamShieldStorage.ReputationMeta lookup = SpamLookupClient.INSTANCE.lookup(normalizeE164, auth);
            if (lookup == null || !Intrinsics.areEqual(lookup.getVerdict(), "block")) {
                if (lookup == null || (str = lookup.getVerdict()) == null) {
                    str = "null";
                }
                Log.i(TAG, "onScreenCall e164=" + normalizeE164 + " → server verdict=" + str + ", passthrough");
            } else {
                Log.i(TAG, "onScreenCall e164=" + normalizeE164 + " → server verdict=block, blocking + caching");
                spamShieldStorage.appendBlocked(normalizeE164, lookup);
                blockAndEnqueue(callDetails, spamShieldStorage, normalizeE164, lookup);
                return;
            }
        } else {
            Log.i(TAG, "onScreenCall e164=" + normalizeE164 + " → no auth creds, passthrough");
        }
        respondToCall(callDetails, defaultResponse());
    }

    private final void blockAndEnqueue(Call.Details callDetails, SpamShieldStorage storage, String e164, SpamShieldStorage.ReputationMeta meta) {
        CallScreeningService.CallResponse.Builder disallowCall;
        CallScreeningService.CallResponse.Builder rejectCall;
        CallScreeningService.CallResponse.Builder skipCallLog;
        CallScreeningService.CallResponse.Builder skipNotification;
        CallScreeningService.CallResponse build;
        storage.enqueueBlockedEvent(e164, meta.getVerdict(), meta.getLabel(), meta.getRiskScore(), System.currentTimeMillis());
        disallowCall = Bridge$$ExternalSyntheticApiModelOutline0.m474m().setDisallowCall(true);
        rejectCall = disallowCall.setRejectCall(true);
        skipCallLog = rejectCall.setSkipCallLog(false);
        skipNotification = skipCallLog.setSkipNotification(true);
        build = skipNotification.build();
        respondToCall(callDetails, build);
    }

    private final CallScreeningService.CallResponse defaultResponse() {
        CallScreeningService.CallResponse build;
        build = Bridge$$ExternalSyntheticApiModelOutline0.m474m().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    private final String extractNumber(Call.Details details) {
        String schemeSpecificPart;
        Uri originalAddress;
        Uri handle = details.getHandle();
        if (handle == null || (schemeSpecificPart = handle.getSchemeSpecificPart()) == null) {
            GatewayInfo gatewayInfo = details.getGatewayInfo();
            schemeSpecificPart = (gatewayInfo == null || (originalAddress = gatewayInfo.getOriginalAddress()) == null) ? null : originalAddress.getSchemeSpecificPart();
        }
        if (schemeSpecificPart == null || StringsKt.isBlank(schemeSpecificPart)) {
            return null;
        }
        return schemeSpecificPart;
    }
}
