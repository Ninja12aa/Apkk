package com.stripe.android.model.parsers;

import com.stripe.android.model.BankStatuses;
import com.stripe.android.model.StripeJsonUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: FpxBankStatusesJsonParser.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/stripe/android/model/parsers/FpxBankStatusesJsonParser;", "Lcom/stripe/android/model/parsers/ModelJsonParser;", "Lcom/stripe/android/model/BankStatuses;", "()V", "parse", "json", "Lorg/json/JSONObject;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FpxBankStatusesJsonParser implements ModelJsonParser<BankStatuses> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String FIELD_PARSED_BANK_STATUS = "parsed_bank_status";

    @Override // com.stripe.android.model.parsers.ModelJsonParser
    public BankStatuses parse(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Map optMap$payments_core_release = StripeJsonUtils.INSTANCE.optMap$payments_core_release(json, FIELD_PARSED_BANK_STATUS);
        if (optMap$payments_core_release == null || optMap$payments_core_release.isEmpty()) {
            optMap$payments_core_release = null;
        }
        BankStatuses bankStatuses = optMap$payments_core_release == null ? null : new BankStatuses(optMap$payments_core_release);
        return bankStatuses == null ? new BankStatuses(null, 1, null) : bankStatuses;
    }

    /* compiled from: FpxBankStatusesJsonParser.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/model/parsers/FpxBankStatusesJsonParser$Companion;", "", "()V", "FIELD_PARSED_BANK_STATUS", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
