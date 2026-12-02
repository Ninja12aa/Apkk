package com.freshchat.consumer.sdk.beans;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* loaded from: classes3.dex */
public class FCLocale {
    private String country;
    private String direction;
    private String displayCode;
    private String displayName;
    private String extension;
    private String language;
    private long localeId;
    private String region;
    private String script;
    private String variant;

    public static FCLocale fromString(String str) {
        try {
            return (FCLocale) new Gson().fromJson(str, FCLocale.class);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public String getCountry() {
        return this.country;
    }

    public String getDirection() {
        return this.direction;
    }

    public String getDisplayCode() {
        return this.displayCode;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getLanguage() {
        return this.language;
    }

    public long getLocaleId() {
        return this.localeId;
    }

    public String getRegion() {
        return this.region;
    }

    public String getScript() {
        return this.script;
    }

    public String getVariant() {
        return this.variant;
    }

    public FCLocale setCountry(String str) {
        this.country = str;
        return this;
    }

    public FCLocale setDirection(String str) {
        this.direction = str;
        return this;
    }

    public FCLocale setDisplayCode(String str) {
        this.displayCode = str;
        return this;
    }

    public FCLocale setDisplayName(String str) {
        this.displayName = str;
        return this;
    }

    public FCLocale setExtension(String str) {
        this.extension = str;
        return this;
    }

    public FCLocale setLanguage(String str) {
        this.language = str;
        return this;
    }

    public FCLocale setLocaleId(long j) {
        this.localeId = j;
        return this;
    }

    public FCLocale setRegion(String str) {
        this.region = str;
        return this;
    }

    public FCLocale setScript(String str) {
        this.script = str;
        return this;
    }

    public FCLocale setVariant(String str) {
        this.variant = str;
        return this;
    }

    public String toString() {
        return "FCLocale{localeId='" + this.localeId + "', language='" + this.language + "', script='" + this.script + "', region='" + this.region + "', country='" + this.country + "', variant='" + this.variant + "', extension='" + this.extension + "', displayCode='" + this.displayCode + "', displayName='" + this.displayName + "', direction='" + this.direction + "'}";
    }
}
