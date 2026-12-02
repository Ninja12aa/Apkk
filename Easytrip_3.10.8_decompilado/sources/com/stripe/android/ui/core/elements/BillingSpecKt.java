package com.stripe.android.ui.core.elements;

import com.facebook.internal.ServerProtocol;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* compiled from: BillingSpec.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\"\"\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"addressParams", "", "", "", "getAddressParams", "()Ljava/util/Map;", "billingParams", "getBillingParams", "payments-ui-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BillingSpecKt {
    private static final Map<String, Object> addressParams;
    private static final Map<String, Object> billingParams;

    public static final Map<String, Object> getAddressParams() {
        return addressParams;
    }

    static {
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("city", null), TuplesKt.to("country", null), TuplesKt.to("line1", null), TuplesKt.to("line2", null), TuplesKt.to("postal_code", null), TuplesKt.to(ServerProtocol.DIALOG_PARAM_STATE, null));
        addressParams = mutableMapOf;
        billingParams = MapsKt.mutableMapOf(TuplesKt.to("address", mutableMapOf), TuplesKt.to("name", null), TuplesKt.to("email", null), TuplesKt.to("phone", null));
    }

    public static final Map<String, Object> getBillingParams() {
        return billingParams;
    }
}
