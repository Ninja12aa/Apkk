package com.facebook.appevents.iap;

import java.util.Currency;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class InAppPurchase {
    private final double amount;
    private final Currency currency;
    private final String eventName;

    public InAppPurchase(String eventName, double d4, Currency currency) {
        l.f(eventName, "eventName");
        l.f(currency, "currency");
        this.eventName = eventName;
        this.amount = d4;
        this.currency = currency;
    }

    public static /* synthetic */ InAppPurchase copy$default(InAppPurchase inAppPurchase, String str, double d4, Currency currency, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = inAppPurchase.eventName;
        }
        if ((i5 & 2) != 0) {
            d4 = inAppPurchase.amount;
        }
        if ((i5 & 4) != 0) {
            currency = inAppPurchase.currency;
        }
        return inAppPurchase.copy(str, d4, currency);
    }

    public final String component1() {
        return this.eventName;
    }

    public final double component2() {
        return this.amount;
    }

    public final Currency component3() {
        return this.currency;
    }

    public final InAppPurchase copy(String eventName, double d4, Currency currency) {
        l.f(eventName, "eventName");
        l.f(currency, "currency");
        return new InAppPurchase(eventName, d4, currency);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InAppPurchase)) {
            return false;
        }
        InAppPurchase inAppPurchase = (InAppPurchase) obj;
        return l.a(this.eventName, inAppPurchase.eventName) && Double.compare(this.amount, inAppPurchase.amount) == 0 && l.a(this.currency, inAppPurchase.currency);
    }

    public final double getAmount() {
        return this.amount;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        return this.currency.hashCode() + ((Double.hashCode(this.amount) + (this.eventName.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "InAppPurchase(eventName=" + this.eventName + ", amount=" + this.amount + ", currency=" + this.currency + ')';
    }
}
