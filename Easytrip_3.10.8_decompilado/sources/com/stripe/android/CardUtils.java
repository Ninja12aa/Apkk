package com.stripe.android;

import com.stripe.android.cards.CardNumber;
import com.stripe.android.model.CardBrand;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;

/* compiled from: CardUtils.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0017\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/stripe/android/CardUtils;", "", "()V", "getPossibleCardBrand", "Lcom/stripe/android/model/CardBrand;", "cardNumber", "", "isValidLuhnNumber", "", "isValidLuhnNumber$payments_core_release", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CardUtils {
    public static final int $stable = 0;
    public static final CardUtils INSTANCE = new CardUtils();

    private CardUtils() {
    }

    @Deprecated(message = "CardInputWidget and CardMultilineWidget handle card brand lookup. This method should not be relied on for determining CardBrand.")
    @JvmStatic
    public static final CardBrand getPossibleCardBrand(String cardNumber) {
        String str = cardNumber;
        if (str == null || StringsKt.isBlank(str)) {
            return CardBrand.Unknown;
        }
        return CardBrand.INSTANCE.fromCardNumber$payments_core_release(new CardNumber.Unvalidated(cardNumber).getNormalized());
    }

    public final boolean isValidLuhnNumber$payments_core_release(String cardNumber) {
        if (cardNumber == null) {
            return false;
        }
        int length = cardNumber.length() - 1;
        int i = 0;
        if (length >= 0) {
            boolean z = true;
            while (true) {
                int i2 = length - 1;
                char charAt = cardNumber.charAt(length);
                if (!Character.isDigit(charAt)) {
                    return false;
                }
                int numericValue = Character.getNumericValue(charAt);
                boolean z2 = !z;
                if (!z) {
                    numericValue *= 2;
                }
                if (numericValue > 9) {
                    numericValue -= 9;
                }
                i += numericValue;
                if (i2 < 0) {
                    break;
                }
                length = i2;
                z = z2;
            }
        }
        return i % 10 == 0;
    }
}
