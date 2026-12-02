package com.stripe.android.model.parsers;

import com.stripe.android.model.Card;
import com.stripe.android.model.CustomerBankAccount;
import com.stripe.android.model.CustomerCard;
import com.stripe.android.model.CustomerPaymentSource;
import com.stripe.android.model.CustomerSource;
import com.stripe.android.model.Source;
import com.stripe.android.model.StripeJsonUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: CustomerPaymentSourceJsonParser.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/stripe/android/model/parsers/CustomerPaymentSourceJsonParser;", "Lcom/stripe/android/model/parsers/ModelJsonParser;", "Lcom/stripe/android/model/CustomerPaymentSource;", "()V", "parse", "json", "Lorg/json/JSONObject;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomerPaymentSourceJsonParser implements ModelJsonParser<CustomerPaymentSource> {
    @Override // com.stripe.android.model.parsers.ModelJsonParser
    public CustomerPaymentSource parse(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String optString = StripeJsonUtils.optString(json, "object");
        if (optString == null) {
            return null;
        }
        int hashCode = optString.hashCode();
        if (hashCode == -1825227990) {
            if (optString.equals("bank_account")) {
                return new CustomerBankAccount(new BankAccountJsonParser().parse(json));
            }
            return null;
        }
        if (hashCode == -896505829) {
            if (!optString.equals("source")) {
                return null;
            }
            Source parse = new SourceJsonParser().parse(json);
            return parse != null ? new CustomerSource(parse) : null;
        }
        if (hashCode != 3046160 || !optString.equals("card")) {
            return null;
        }
        Card parse2 = new CardJsonParser().parse(json);
        return parse2 != null ? new CustomerCard(parse2) : null;
    }
}
