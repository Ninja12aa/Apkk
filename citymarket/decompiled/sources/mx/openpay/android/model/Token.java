package mx.openpay.android.model;

import com.google.api.client.util.Key;

/* loaded from: classes3.dex */
public class Token {

    @Key
    private Card card;

    /* renamed from: id, reason: collision with root package name */
    @Key
    private String f31450id;

    public Token card(Card card) {
        this.card = card;
        return this;
    }

    public Card getCard() {
        return this.card;
    }

    public String getId() {
        return this.f31450id;
    }

    public Token id(String str) {
        this.f31450id = str;
        return this;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public void setId(String str) {
        this.f31450id = str;
    }

    public String toString() {
        return String.format("Token [id=%s, card=%s]", this.f31450id, this.card);
    }
}
