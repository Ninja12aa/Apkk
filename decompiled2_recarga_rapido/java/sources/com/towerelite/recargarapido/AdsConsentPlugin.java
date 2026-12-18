package com.towerelite.recargarapido;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@CapacitorPlugin(name = "AdsConsent")
/* loaded from: classes3.dex */
public class AdsConsentPlugin extends Plugin {
    private static final Set<String> EEA_COUNTRIES = new HashSet(Arrays.asList("AT", "BE", "BG", "HR", "CY", "CZ", "DK", "EE", "FI", "FR", "DE", "GR", "HU", "IE", "IT", "LV", "LT", "LU", "MT", "NL", "PL", "PT", "RO", "SK", "SI", "ES", "SE", "IS", "LI", "NO", "GB"));
    public static final String PREFS_NAME = "rr_consent_prefs";
    public static final String PREF_KEY = "gdpr_ads_consent";

    @PluginMethod
    public void setAdsConsent(PluginCall pluginCall) {
        FirebaseAnalytics.ConsentStatus consentStatus;
        Boolean bool = pluginCall.getBoolean("granted");
        if (bool == null) {
            pluginCall.reject("Missing 'granted' boolean");
            return;
        }
        if (bool.booleanValue()) {
            consentStatus = FirebaseAnalytics.ConsentStatus.GRANTED;
        } else {
            consentStatus = FirebaseAnalytics.ConsentStatus.DENIED;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(FirebaseAnalytics.ConsentType.AD_STORAGE, consentStatus);
        hashMap.put(FirebaseAnalytics.ConsentType.AD_USER_DATA, consentStatus);
        hashMap.put(FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, consentStatus);
        FirebaseAnalytics.getInstance(getContext()).setConsent(hashMap);
        getContext().getSharedPreferences(PREFS_NAME, 0).edit().putString(PREF_KEY, bool.booleanValue() ? "granted" : "denied").apply();
        JSObject jSObject = new JSObject();
        jSObject.put("granted", (Object) bool);
        pluginCall.resolve(jSObject);
    }

    @PluginMethod
    public void getAdsConsent(PluginCall pluginCall) {
        boolean z = false;
        String string = getContext().getSharedPreferences(PREFS_NAME, 0).getString(PREF_KEY, null);
        JSObject jSObject = new JSObject();
        if (string == null) {
            jSObject.put("state", "unset");
        } else {
            jSObject.put("state", string);
        }
        String country = Locale.getDefault().getCountry();
        if (country != null && EEA_COUNTRIES.contains(country.toUpperCase())) {
            z = true;
        }
        jSObject.put("isEEA", z);
        jSObject.put("regionCode", country == null ? "" : country.toUpperCase());
        pluginCall.resolve(jSObject);
    }
}
