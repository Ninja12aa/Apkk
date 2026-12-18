package com.towerelite.recargarapido;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.community.facebooklogin.FacebookLogin;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.branch.referral.Branch;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes3.dex */
public class MainActivity extends BridgeActivity {
    private static final Set<String> EEA_COUNTRIES = new HashSet(Arrays.asList("AT", "BE", "BG", "HR", "CY", "CZ", "DK", "EE", "FI", "FR", "DE", "GR", "HU", "IE", "IT", "LV", "LT", "LU", "MT", "NL", "PL", "PT", "RO", "SK", "SI", "ES", "SE", "IS", "LI", "NO", "GB"));
    private static final String FACEBOOK_APP_ID = "145703726152013";

    @Override // com.getcapacitor.BridgeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Branch.setFBAppID(FACEBOOK_APP_ID);
        registerPlugin(FacebookLogin.class);
        registerPlugin(PasswordCredentialPlugin.class);
        registerPlugin(AdsConsentPlugin.class);
        super.onCreate(bundle);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.towerelite.recargarapido.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.this.lambda$onCreate$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0() {
        FirebaseAnalytics.ConsentStatus consentStatus;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this);
        String string = getSharedPreferences(AdsConsentPlugin.PREFS_NAME, 0).getString(AdsConsentPlugin.PREF_KEY, null);
        if ("granted".equals(string)) {
            consentStatus = FirebaseAnalytics.ConsentStatus.GRANTED;
        } else if ("denied".equals(string)) {
            consentStatus = FirebaseAnalytics.ConsentStatus.DENIED;
        } else {
            String country = Locale.getDefault().getCountry();
            if (country != null && EEA_COUNTRIES.contains(country.toUpperCase(Locale.ROOT))) {
                consentStatus = FirebaseAnalytics.ConsentStatus.DENIED;
            } else {
                consentStatus = FirebaseAnalytics.ConsentStatus.GRANTED;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(FirebaseAnalytics.ConsentType.AD_STORAGE, consentStatus);
        hashMap.put(FirebaseAnalytics.ConsentType.AD_USER_DATA, consentStatus);
        hashMap.put(FirebaseAnalytics.ConsentType.AD_PERSONALIZATION, consentStatus);
        hashMap.put(FirebaseAnalytics.ConsentType.ANALYTICS_STORAGE, FirebaseAnalytics.ConsentStatus.GRANTED);
        firebaseAnalytics.setConsent(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.getcapacitor.BridgeActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        Branch.sessionBuilder(this).reInit();
    }
}
