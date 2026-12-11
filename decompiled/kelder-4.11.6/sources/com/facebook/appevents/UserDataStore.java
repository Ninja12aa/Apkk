package com.facebook.appevents;

import H1.RunnableC0146c;
import H1.w;
import N1.K;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.facebook.appevents.aam.MetadataRule;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class UserDataStore {
    public static final String CITY = "ct";
    public static final String COUNTRY = "country";
    private static final String DATA_SEPARATOR = ",";
    public static final String DATE_OF_BIRTH = "db";
    public static final String EMAIL = "em";
    public static final String EXTERNAL_ID = "external_id";
    public static final String FIRST_NAME = "fn";
    public static final String GENDER = "ge";
    private static final String INTERNAL_USER_DATA_KEY = "com.facebook.appevents.UserDataStore.internalUserData";
    public static final String LAST_NAME = "ln";
    private static final int MAX_NUM = 5;
    public static final String PHONE = "ph";
    public static final String STATE = "st";
    private static final String USER_DATA_KEY = "com.facebook.appevents.UserDataStore.userData";
    public static final String ZIP = "zp";
    private static SharedPreferences sharedPreferences;
    public static final UserDataStore INSTANCE = new UserDataStore();
    private static final String TAG = "UserDataStore";
    private static final AtomicBoolean initialized = new AtomicBoolean(false);
    private static final ConcurrentHashMap<String, String> externalHashedUserData = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> internalHashedUserData = new ConcurrentHashMap<>();

    private UserDataStore() {
    }

    public static final void clear() {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            InternalAppEventsLogger.Companion.getAnalyticsExecutor().execute(new RunnableC0146c(12));
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clear$lambda$2() {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            if (!initialized.get()) {
                Log.w(TAG, "initStore should have been called before calling setUserData");
                INSTANCE.initAndWait();
            }
            externalHashedUserData.clear();
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putString(USER_DATA_KEY, null).apply();
            } else {
                l.k("sharedPreferences");
                throw null;
            }
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    public static final String getAllHashedUserData() {
        if (S1.a.b(UserDataStore.class)) {
            return null;
        }
        try {
            if (!initialized.get()) {
                INSTANCE.initAndWait();
            }
            HashMap hashMap = new HashMap();
            hashMap.putAll(externalHashedUserData);
            hashMap.putAll(INSTANCE.getEnabledInternalUserData());
            return K.C(hashMap);
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
            return null;
        }
    }

    private final Map<String, String> getEnabledInternalUserData() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            Set<String> enabledRuleNames = MetadataRule.Companion.getEnabledRuleNames();
            for (String str : internalHashedUserData.keySet()) {
                if (enabledRuleNames.contains(str)) {
                    hashMap.put(str, internalHashedUserData.get(str));
                }
            }
            return hashMap;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public static final String getHashedUserData$facebook_core_release() {
        if (S1.a.b(UserDataStore.class)) {
            return null;
        }
        try {
            if (!initialized.get()) {
                Log.w(TAG, "initStore should have been called before calling setUserID");
                INSTANCE.initAndWait();
            }
            return K.C(externalHashedUserData);
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
            return null;
        }
    }

    private final synchronized void initAndWait() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = initialized;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(w.a());
            l.e(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
            sharedPreferences = defaultSharedPreferences;
            String string = defaultSharedPreferences.getString(USER_DATA_KEY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            if (string == null) {
                string = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 == null) {
                l.k("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences2.getString(INTERNAL_USER_DATA_KEY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            if (string2 == null) {
                string2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            externalHashedUserData.putAll(K.B(string));
            internalHashedUserData.putAll(K.B(string2));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public static final void initStore() {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            if (initialized.get()) {
                return;
            }
            INSTANCE.initAndWait();
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    private final boolean maybeSHA256Hashed(String input) {
        if (S1.a.b(this)) {
            return false;
        }
        try {
            Pattern compile = Pattern.compile("[A-Fa-f0-9]{64}");
            l.e(compile, "compile(...)");
            l.f(input, "input");
            return compile.matcher(input).matches();
        } catch (Throwable th) {
            S1.a.a(this, th);
            return false;
        }
    }

    private final String normalizeData(String str, String str2) {
        String str3;
        if (S1.a.b(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i5 = 0;
            boolean z2 = false;
            while (i5 <= length) {
                boolean z6 = l.h(str2.charAt(!z2 ? i5 : length), 32) <= 0;
                if (z2) {
                    if (!z6) {
                        break;
                    }
                    length--;
                } else if (z6) {
                    i5++;
                } else {
                    z2 = true;
                }
            }
            String lowerCase = str2.subSequence(i5, length + 1).toString().toLowerCase();
            l.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if (EMAIL.equals(str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e(TAG, "Setting email failure: this is not a valid email address");
                    return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
            } else {
                if (PHONE.equals(str)) {
                    Pattern compile = Pattern.compile("[^0-9]");
                    l.e(compile, "compile(...)");
                    String replaceAll = compile.matcher(lowerCase).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                    l.e(replaceAll, "replaceAll(...)");
                    return replaceAll;
                }
                if (GENDER.equals(str)) {
                    if (lowerCase.length() > 0) {
                        str3 = lowerCase.substring(0, 1);
                        l.e(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        str3 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                    }
                    if (!"f".equals(str3) && !"m".equals(str3)) {
                        Log.e(TAG, "Setting gender failure: the supported value for gender is f or m");
                        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                    }
                    return str3;
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ec, code lost:
    
        if (r7 == null) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setInternalUd(java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.UserDataStore.setInternalUd(java.util.Map):void");
    }

    public static final void setUserDataAndHash(Bundle bundle) {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            InternalAppEventsLogger.Companion.getAnalyticsExecutor().execute(new b(1, bundle));
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    public static /* synthetic */ void setUserDataAndHash$default(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i5, Object obj) {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            setUserDataAndHash(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i5 & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 ? null : str11);
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUserDataAndHash$lambda$1(Bundle bundle) {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            if (!initialized.get()) {
                Log.w(TAG, "initStore should have been called before calling setUserData");
                INSTANCE.initAndWait();
            }
            UserDataStore userDataStore = INSTANCE;
            userDataStore.updateHashUserData(bundle);
            userDataStore.writeDataIntoCache(USER_DATA_KEY, K.C(externalHashedUserData));
            userDataStore.writeDataIntoCache(INTERNAL_USER_DATA_KEY, K.C(internalHashedUserData));
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    private final void updateHashUserData(Bundle bundle) {
        if (S1.a.b(this) || bundle == null) {
            return;
        }
        try {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (obj != null) {
                    String obj2 = obj.toString();
                    if (maybeSHA256Hashed(obj2)) {
                        ConcurrentHashMap<String, String> concurrentHashMap = externalHashedUserData;
                        String lowerCase = obj2.toLowerCase();
                        l.e(lowerCase, "this as java.lang.String).toLowerCase()");
                        concurrentHashMap.put(key, lowerCase);
                    } else {
                        l.e(key, "key");
                        String J5 = K.J(normalizeData(key, obj2));
                        if (J5 != null) {
                            externalHashedUserData.put(key, J5);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    private final void writeDataIntoCache(String str, String str2) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            w.c().execute(new L1.a(1, str, str2));
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeDataIntoCache$lambda$0(String key, String value) {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            l.f(key, "$key");
            l.f(value, "$value");
            if (!initialized.get()) {
                INSTANCE.initAndWait();
            }
            SharedPreferences sharedPreferences2 = sharedPreferences;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putString(key, value).apply();
            } else {
                l.k("sharedPreferences");
                throw null;
            }
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }

    public static final void setUserDataAndHash(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (S1.a.b(UserDataStore.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString(EMAIL, str);
            }
            if (str2 != null) {
                bundle.putString(FIRST_NAME, str2);
            }
            if (str3 != null) {
                bundle.putString(LAST_NAME, str3);
            }
            if (str4 != null) {
                bundle.putString(PHONE, str4);
            }
            if (str5 != null) {
                bundle.putString(DATE_OF_BIRTH, str5);
            }
            if (str6 != null) {
                bundle.putString(GENDER, str6);
            }
            if (str7 != null) {
                bundle.putString(CITY, str7);
            }
            if (str8 != null) {
                bundle.putString(STATE, str8);
            }
            if (str9 != null) {
                bundle.putString(ZIP, str9);
            }
            if (str10 != null) {
                bundle.putString(COUNTRY, str10);
            }
            if (str11 != null) {
                bundle.putString(EXTERNAL_ID, str11);
            }
            setUserDataAndHash(bundle);
        } catch (Throwable th) {
            S1.a.a(UserDataStore.class, th);
        }
    }
}
