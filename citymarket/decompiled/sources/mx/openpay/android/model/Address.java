package mx.openpay.android.model;

import com.google.api.client.util.Key;

/* loaded from: classes3.dex */
public class Address {

    @Key
    private String city;

    @Key("country_code")
    private String countryCode;

    @Key
    private String line1;

    @Key
    private String line2;

    @Key
    private String line3;

    @Key("postal_code")
    private String postalCode;

    @Key
    private String state;

    public Address city(String str) {
        this.city = str;
        return this;
    }

    public Address countryCode(String str) {
        this.countryCode = str;
        return this;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public String getLine1() {
        return this.line1;
    }

    public String getLine2() {
        return this.line2;
    }

    public String getLine3() {
        return this.line3;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public String getState() {
        return this.state;
    }

    public Address line1(String str) {
        this.line1 = str;
        return this;
    }

    public Address line2(String str) {
        this.line2 = str;
        return this;
    }

    public Address line3(String str) {
        this.line3 = str;
        return this;
    }

    public Address postalCode(String str) {
        this.postalCode = str;
        return this;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public void setLine1(String str) {
        this.line1 = str;
    }

    public void setLine2(String str) {
        this.line2 = str;
    }

    public void setLine3(String str) {
        this.line3 = str;
    }

    public void setPostalCode(String str) {
        this.postalCode = str;
    }

    public void setState(String str) {
        this.state = str;
    }

    public Address state(String str) {
        this.state = str;
        return this;
    }

    public String toString() {
        return String.format("Address [postalCode=%s, line1=%s, line2=%s, line3=%s, city=%s, state=%s, countryCode=%s]", this.postalCode, this.line1, this.line2, this.line3, this.city, this.state, this.countryCode);
    }
}
