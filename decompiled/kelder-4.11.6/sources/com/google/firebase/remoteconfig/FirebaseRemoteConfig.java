package com.google.firebase.remoteconfig;

import D.Y;
import N1.z;
import X2.AbstractC0352x4;
import android.content.Context;
import android.util.Log;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigCacheClient;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigGetParameterHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHandler;
import com.google.firebase.remoteconfig.internal.ConfigSharedPrefsClient;
import com.google.firebase.remoteconfig.internal.DefaultsXmlParser;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import k3.AbstractC1497j;
import k3.C1504q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class FirebaseRemoteConfig {
    public static final boolean DEFAULT_VALUE_FOR_BOOLEAN = false;
    public static final byte[] DEFAULT_VALUE_FOR_BYTE_ARRAY = new byte[0];
    public static final double DEFAULT_VALUE_FOR_DOUBLE = 0.0d;
    public static final long DEFAULT_VALUE_FOR_LONG = 0;
    public static final String DEFAULT_VALUE_FOR_STRING = "";
    public static final int LAST_FETCH_STATUS_FAILURE = 1;
    public static final int LAST_FETCH_STATUS_NO_FETCH_YET = 0;
    public static final int LAST_FETCH_STATUS_SUCCESS = -1;
    public static final int LAST_FETCH_STATUS_THROTTLED = 2;
    public static final String TAG = "FirebaseRemoteConfig";
    public static final int VALUE_SOURCE_DEFAULT = 1;
    public static final int VALUE_SOURCE_REMOTE = 2;
    public static final int VALUE_SOURCE_STATIC = 0;
    private final ConfigCacheClient activatedConfigsCache;
    private final ConfigRealtimeHandler configRealtimeHandler;
    private final Context context;
    private final ConfigCacheClient defaultConfigsCache;
    private final Executor executor;
    private final ConfigFetchHandler fetchHandler;
    private final ConfigCacheClient fetchedConfigsCache;
    private final FirebaseABTesting firebaseAbt;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallations;
    private final ConfigSharedPrefsClient frcSharedPrefs;
    private final ConfigGetParameterHandler getHandler;
    private final RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler;

    public FirebaseRemoteConfig(Context context, FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, FirebaseABTesting firebaseABTesting, Executor executor, ConfigCacheClient configCacheClient, ConfigCacheClient configCacheClient2, ConfigCacheClient configCacheClient3, ConfigFetchHandler configFetchHandler, ConfigGetParameterHandler configGetParameterHandler, ConfigSharedPrefsClient configSharedPrefsClient, ConfigRealtimeHandler configRealtimeHandler, RolloutsStateSubscriptionsHandler rolloutsStateSubscriptionsHandler) {
        this.context = context;
        this.firebaseApp = firebaseApp;
        this.firebaseInstallations = firebaseInstallationsApi;
        this.firebaseAbt = firebaseABTesting;
        this.executor = executor;
        this.fetchedConfigsCache = configCacheClient;
        this.activatedConfigsCache = configCacheClient2;
        this.defaultConfigsCache = configCacheClient3;
        this.fetchHandler = configFetchHandler;
        this.getHandler = configGetParameterHandler;
        this.frcSharedPrefs = configSharedPrefsClient;
        this.configRealtimeHandler = configRealtimeHandler;
        this.rolloutsStateSubscriptionsHandler = rolloutsStateSubscriptionsHandler;
    }

    public static FirebaseRemoteConfig getInstance() {
        return getInstance(FirebaseApp.getInstance());
    }

    private static boolean isFetchedFresh(ConfigContainer configContainer, ConfigContainer configContainer2) {
        return configContainer2 == null || !configContainer.getFetchTime().equals(configContainer2.getFetchTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC1497j lambda$activate$2(AbstractC1497j abstractC1497j, AbstractC1497j abstractC1497j2, AbstractC1497j abstractC1497j3) {
        if (!abstractC1497j.k() || abstractC1497j.i() == null) {
            return AbstractC0352x4.e(Boolean.FALSE);
        }
        ConfigContainer configContainer = (ConfigContainer) abstractC1497j.i();
        return (!abstractC1497j2.k() || isFetchedFresh(configContainer, (ConfigContainer) abstractC1497j2.i())) ? this.activatedConfigsCache.put(configContainer).f(this.executor, new a(0, this)) : AbstractC0352x4.e(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseRemoteConfigInfo lambda$ensureInitialized$0(AbstractC1497j abstractC1497j, AbstractC1497j abstractC1497j2) {
        return (FirebaseRemoteConfigInfo) abstractC1497j.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$fetch$3(ConfigFetchHandler.FetchResponse fetchResponse) {
        return AbstractC0352x4.e(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$fetch$4(ConfigFetchHandler.FetchResponse fetchResponse) {
        return AbstractC0352x4.e(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC1497j lambda$fetchAndActivate$1(Void r12) {
        return activate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$reset$6() {
        this.activatedConfigsCache.clear();
        this.fetchedConfigsCache.clear();
        this.defaultConfigsCache.clear();
        this.frcSharedPrefs.clear();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$setConfigSettingsAsync$5(FirebaseRemoteConfigSettings firebaseRemoteConfigSettings) {
        this.frcSharedPrefs.setConfigSettings(firebaseRemoteConfigSettings);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$setCustomSignals$8(CustomSignals customSignals) {
        this.frcSharedPrefs.setCustomSignals(customSignals.customSignals);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC1497j lambda$setDefaultsWithStringsMapAsync$7(ConfigContainer configContainer) {
        return AbstractC0352x4.e(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean processActivatePutTask(AbstractC1497j abstractC1497j) {
        if (!abstractC1497j.k()) {
            return false;
        }
        this.fetchedConfigsCache.clear();
        ConfigContainer configContainer = (ConfigContainer) abstractC1497j.i();
        if (configContainer == null) {
            Log.e(TAG, "Activated configs written to disk are null.");
            return true;
        }
        updateAbtWithActivatedExperiments(configContainer.getAbtExperiments());
        this.rolloutsStateSubscriptionsHandler.publishActiveRolloutsState(configContainer);
        return true;
    }

    private AbstractC1497j setDefaultsWithStringsMapAsync(Map<String, String> map) {
        try {
            return this.defaultConfigsCache.put(ConfigContainer.newBuilder().replaceConfigsWith(map).build()).l(FirebaseExecutors.directExecutor(), new com.google.firebase.c(11));
        } catch (JSONException e6) {
            Log.e(TAG, "The provided defaults map could not be processed.", e6);
            return AbstractC0352x4.e(null);
        }
    }

    public static List<Map<String, String>> toExperimentInfoMaps(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < jSONArray.length(); i5++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i5);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    public AbstractC1497j activate() {
        AbstractC1497j abstractC1497j = this.fetchedConfigsCache.get();
        AbstractC1497j abstractC1497j2 = this.activatedConfigsCache.get();
        return AbstractC0352x4.g(abstractC1497j, abstractC1497j2).g(this.executor, new Y(this, abstractC1497j, abstractC1497j2, 4));
    }

    public ConfigUpdateListenerRegistration addOnConfigUpdateListener(ConfigUpdateListener configUpdateListener) {
        return this.configRealtimeHandler.addRealtimeConfigUpdateListener(configUpdateListener);
    }

    public AbstractC1497j ensureInitialized() {
        AbstractC1497j abstractC1497j = this.activatedConfigsCache.get();
        AbstractC1497j abstractC1497j2 = this.defaultConfigsCache.get();
        AbstractC1497j abstractC1497j3 = this.fetchedConfigsCache.get();
        C1504q c6 = AbstractC0352x4.c(this.executor, new b(1, this));
        return AbstractC0352x4.g(abstractC1497j, abstractC1497j2, abstractC1497j3, c6, this.firebaseInstallations.getId(), this.firebaseInstallations.getToken(false)).f(this.executor, new a(2, c6));
    }

    public AbstractC1497j fetch() {
        return this.fetchHandler.fetch().l(FirebaseExecutors.directExecutor(), new com.google.firebase.c(10));
    }

    public AbstractC1497j fetchAndActivate() {
        return fetch().l(this.executor, new a(1, this));
    }

    public Map<String, FirebaseRemoteConfigValue> getAll() {
        return this.getHandler.getAll();
    }

    public boolean getBoolean(String str) {
        return this.getHandler.getBoolean(str);
    }

    public double getDouble(String str) {
        return this.getHandler.getDouble(str);
    }

    public FirebaseRemoteConfigInfo getInfo() {
        return this.frcSharedPrefs.getInfo();
    }

    public Set<String> getKeysByPrefix(String str) {
        return this.getHandler.getKeysByPrefix(str);
    }

    public long getLong(String str) {
        return this.getHandler.getLong(str);
    }

    public RolloutsStateSubscriptionsHandler getRolloutsStateSubscriptionsHandler() {
        return this.rolloutsStateSubscriptionsHandler;
    }

    public String getString(String str) {
        return this.getHandler.getString(str);
    }

    public FirebaseRemoteConfigValue getValue(String str) {
        return this.getHandler.getValue(str);
    }

    public AbstractC1497j reset() {
        return AbstractC0352x4.c(this.executor, new b(0, this));
    }

    public void schedule(Runnable runnable) {
        this.executor.execute(runnable);
    }

    public AbstractC1497j setConfigSettingsAsync(FirebaseRemoteConfigSettings firebaseRemoteConfigSettings) {
        return AbstractC0352x4.c(this.executor, new z(2, this, firebaseRemoteConfigSettings));
    }

    public void setConfigUpdateBackgroundState(boolean z2) {
        this.configRealtimeHandler.setBackgroundState(z2);
    }

    public AbstractC1497j setCustomSignals(CustomSignals customSignals) {
        return AbstractC0352x4.c(this.executor, new z(1, this, customSignals));
    }

    public AbstractC1497j setDefaultsAsync(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                hashMap.put(entry.getKey(), new String((byte[]) value));
            } else {
                hashMap.put(entry.getKey(), value.toString());
            }
        }
        return setDefaultsWithStringsMapAsync(hashMap);
    }

    public void startLoadingConfigsFromDisk() {
        this.activatedConfigsCache.get();
        this.defaultConfigsCache.get();
        this.fetchedConfigsCache.get();
    }

    public void updateAbtWithActivatedExperiments(JSONArray jSONArray) {
        if (this.firebaseAbt == null) {
            return;
        }
        try {
            this.firebaseAbt.replaceAllExperiments(toExperimentInfoMaps(jSONArray));
        } catch (AbtException e6) {
            Log.w(TAG, "Could not update ABT experiments.", e6);
        } catch (JSONException e7) {
            Log.e(TAG, "Could not parse ABT experiments from the JSON response.", e7);
        }
    }

    public static FirebaseRemoteConfig getInstance(FirebaseApp firebaseApp) {
        return ((RemoteConfigComponent) firebaseApp.get(RemoteConfigComponent.class)).getDefault();
    }

    public AbstractC1497j fetch(long j) {
        return this.fetchHandler.fetch(j).l(FirebaseExecutors.directExecutor(), new com.google.firebase.c(12));
    }

    public AbstractC1497j setDefaultsAsync(int i5) {
        return setDefaultsWithStringsMapAsync(DefaultsXmlParser.getDefaultsFromXml(this.context, i5));
    }
}
