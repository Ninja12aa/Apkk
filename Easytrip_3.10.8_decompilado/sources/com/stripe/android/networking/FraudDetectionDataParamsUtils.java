package com.stripe.android.networking;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.stripe.android.model.ConfirmPaymentIntentParams;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FraudDetectionDataParamsUtils.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0002\b\tJ6\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0010\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\f"}, d2 = {"Lcom/stripe/android/networking/FraudDetectionDataParamsUtils;", "", "()V", "addFraudDetectionData", "", "", "params", "fraudDetectionData", "Lcom/stripe/android/networking/FraudDetectionData;", "addFraudDetectionData$payments_core_release", "stripeIntentParams", SDKConstants.PARAM_KEY, "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FraudDetectionDataParamsUtils {
    public final Map<String, ?> addFraudDetectionData$payments_core_release(Map<String, ?> params, FraudDetectionData fraudDetectionData) {
        Object obj;
        Map<String, ?> addFraudDetectionData;
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator it = SetsKt.setOf((Object[]) new String[]{ConfirmPaymentIntentParams.PARAM_SOURCE_DATA, "payment_method_data"}).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (params.containsKey((String) obj)) {
                break;
            }
        }
        String str = (String) obj;
        return (str == null || (addFraudDetectionData = addFraudDetectionData(params, str, fraudDetectionData)) == null) ? params : addFraudDetectionData;
    }

    private final Map<String, ?> addFraudDetectionData(Map<String, ?> stripeIntentParams, String key, FraudDetectionData fraudDetectionData) {
        Object obj = stripeIntentParams.get(key);
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return stripeIntentParams;
        }
        Map<String, String> params = fraudDetectionData != null ? fraudDetectionData.getParams() : null;
        if (params == null) {
            params = MapsKt.emptyMap();
        }
        Map<String, ?> plus = MapsKt.plus(stripeIntentParams, MapsKt.mapOf(TuplesKt.to(key, MapsKt.plus(map, params))));
        return plus == null ? stripeIntentParams : plus;
    }
}
