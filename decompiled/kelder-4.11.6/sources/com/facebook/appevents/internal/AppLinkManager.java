package com.facebook.appevents.internal;

import F4.d;
import H1.w;
import X2.AbstractC0317s;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AppLinkManager {
    public static final String APPLINK_DATA_KEY = "al_applink_data";
    public static final String APPLINK_INFO = "com.facebook.sdk.APPLINK_INFO";
    public static final String CAMPAIGN_IDS_KEY = "campaign_ids";
    public static final String CLICK_ID_KEY = "click_id";
    public static final Companion Companion = new Companion(null);
    private static volatile AppLinkManager instance;
    private final d preferences$delegate;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final AppLinkManager getInstance() {
            AppLinkManager access$getInstance$cp = AppLinkManager.access$getInstance$cp();
            if (access$getInstance$cp != null) {
                return access$getInstance$cp;
            }
            synchronized (this) {
                f fVar = null;
                if (!w.f2000o.get()) {
                    return null;
                }
                AppLinkManager access$getInstance$cp2 = AppLinkManager.access$getInstance$cp();
                if (access$getInstance$cp2 == null) {
                    access$getInstance$cp2 = new AppLinkManager(fVar);
                    AppLinkManager.access$setInstance$cp(access$getInstance$cp2);
                }
                return access$getInstance$cp2;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ AppLinkManager(f fVar) {
        this();
    }

    public static final /* synthetic */ AppLinkManager access$getInstance$cp() {
        if (S1.a.b(AppLinkManager.class)) {
            return null;
        }
        try {
            return instance;
        } catch (Throwable th) {
            S1.a.a(AppLinkManager.class, th);
            return null;
        }
    }

    public static final /* synthetic */ void access$setInstance$cp(AppLinkManager appLinkManager) {
        if (S1.a.b(AppLinkManager.class)) {
            return;
        }
        try {
            instance = appLinkManager;
        } catch (Throwable th) {
            S1.a.a(AppLinkManager.class, th);
        }
    }

    private final SharedPreferences getPreferences() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            Object value = this.preferences$delegate.getValue();
            l.e(value, "<get-preferences>(...)");
            return (SharedPreferences) value;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final String getCampaignIDFromIntentExtra(Intent intent) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            l.f(intent, "intent");
            Bundle bundleExtra = intent.getBundleExtra(APPLINK_DATA_KEY);
            if (bundleExtra == null) {
                return null;
            }
            return bundleExtra.getString(CAMPAIGN_IDS_KEY);
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final String getCampaignIDFromUri(Uri uri) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            l.f(uri, "uri");
            String queryParameter = uri.getQueryParameter(APPLINK_DATA_KEY);
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter).getString(CAMPAIGN_IDS_KEY);
            } catch (Exception unused) {
                Log.d("AppLinkManager", "Fail to parse Applink data from Uri");
                return null;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final String getInfo(String key) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            l.f(key, "key");
            return getPreferences().getString(key, null);
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final void handleURL(Activity activity) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(activity, "activity");
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            l.e(intent, "activity.intent");
            processCampaignIds(data, intent);
            processClickId(data);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void processCampaignIds(Uri uri, Intent intent) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(uri, "uri");
            l.f(intent, "intent");
            String campaignIDFromUri = getCampaignIDFromUri(uri);
            if (campaignIDFromUri == null) {
                campaignIDFromUri = getCampaignIDFromIntentExtra(intent);
            }
            if (campaignIDFromUri != null) {
                getPreferences().edit().putString(CAMPAIGN_IDS_KEY, campaignIDFromUri).apply();
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void processClickId(Uri uri) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(uri, "uri");
            String queryParameter = uri.getQueryParameter("fbclid");
            if (queryParameter != null && queryParameter.length() != 0) {
                getPreferences().edit().putString(CLICK_ID_KEY, queryParameter).apply();
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void setupLifecycleListener(Application application) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l.f(application, "application");
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.facebook.appevents.internal.AppLinkManager$setupLifecycleListener$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    l.f(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    l.f(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    l.f(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    l.f(activity, "activity");
                    AppLinkManager companion = AppLinkManager.Companion.getInstance();
                    if (companion != null) {
                        companion.handleURL(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    l.f(activity, "activity");
                    l.f(bundle, "bundle");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    l.f(activity, "activity");
                    AppLinkManager companion = AppLinkManager.Companion.getInstance();
                    if (companion != null) {
                        companion.handleURL(activity);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    l.f(activity, "activity");
                }
            });
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    private AppLinkManager() {
        this.preferences$delegate = AbstractC0317s.b(AppLinkManager$preferences$2.INSTANCE);
    }
}
