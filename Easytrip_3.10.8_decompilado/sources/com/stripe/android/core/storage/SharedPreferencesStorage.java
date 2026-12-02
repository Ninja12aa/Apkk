package com.stripe.android.core.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Storage.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0013H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u0004\u0018\u00010\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/stripe/android/core/storage/SharedPreferencesStorage;", "Lcom/stripe/android/core/storage/Storage;", "context", "Landroid/content/Context;", "purpose", "", "(Landroid/content/Context;Ljava/lang/String;)V", "sharedPrefs", "Landroid/content/SharedPreferences;", "getSharedPrefs", "()Landroid/content/SharedPreferences;", "sharedPrefs$delegate", "Lkotlin/Lazy;", "clear", "", "getBoolean", SDKConstants.PARAM_KEY, "defaultValue", "getFloat", "", "getInt", "", "getLong", "", "getString", "remove", "storeValue", "value", "Companion", "stripe-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SharedPreferencesStorage implements Storage {

    @Deprecated
    private static final String logTag;
    private final Context context;
    private final String purpose;

    /* renamed from: sharedPrefs$delegate, reason: from kotlin metadata */
    private final Lazy sharedPrefs;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public SharedPreferencesStorage(Context context, String purpose) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        this.context = context;
        this.purpose = purpose;
        this.sharedPrefs = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.stripe.android.core.storage.SharedPreferencesStorage$sharedPrefs$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() {
                Context context2;
                context2 = SharedPreferencesStorage.this.context;
                return context2.getSharedPreferences("stripe_shared_prefs", 0);
            }
        });
    }

    private final SharedPreferences getSharedPrefs() {
        return (SharedPreferences) this.sharedPrefs.getValue();
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean storeValue(String key, String value) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.putString(this.purpose + '_' + key, value);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to store " + value + " for " + key);
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean storeValue(String key, long value) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.putLong(this.purpose + '_' + key, value);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to store " + value + " for " + key);
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean storeValue(String key, int value) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.putInt(this.purpose + '_' + key, value);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to store " + value + " for " + key);
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean storeValue(String key, float value) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.putFloat(this.purpose + '_' + key, value);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to store " + value + " for " + key);
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean storeValue(String key, boolean value) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.putBoolean(this.purpose + '_' + key, value);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to store " + value + " for " + key);
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public String getString(String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            SharedPreferences sharedPrefs = getSharedPrefs();
            if (sharedPrefs == null) {
                string = null;
            } else {
                string = sharedPrefs.getString(this.purpose + '_' + key, defaultValue);
            }
            if (string != null) {
                return string;
            }
            Log.e(logTag, Intrinsics.stringPlus("Unable to retrieve a String for ", key));
            return defaultValue;
        } catch (Throwable th) {
            if (th instanceof ClassCastException) {
                Log.e(logTag, Intrinsics.stringPlus(key, " is not a String"), th);
                return defaultValue;
            }
            Log.d(logTag, Intrinsics.stringPlus("Error retrieving String for ", key), th);
            return defaultValue;
        }
    }

    @Override // com.stripe.android.core.storage.Storage
    public long getLong(String key, long defaultValue) {
        Long valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences sharedPrefs = getSharedPrefs();
            if (sharedPrefs == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(sharedPrefs.getLong(this.purpose + '_' + key, defaultValue));
            }
            if (valueOf != null) {
                return valueOf.longValue();
            }
            Log.e(logTag, Intrinsics.stringPlus("Unable to retrieve a Long for ", key));
            return defaultValue;
        } catch (Throwable th) {
            if (th instanceof ClassCastException) {
                Log.e(logTag, Intrinsics.stringPlus(key, " is not a Long"), th);
                return defaultValue;
            }
            Log.d(logTag, Intrinsics.stringPlus("Error retrieving Long for ", key), th);
            return defaultValue;
        }
    }

    @Override // com.stripe.android.core.storage.Storage
    public int getInt(String key, int defaultValue) {
        Integer valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences sharedPrefs = getSharedPrefs();
            if (sharedPrefs == null) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(sharedPrefs.getInt(this.purpose + '_' + key, defaultValue));
            }
            if (valueOf != null) {
                return valueOf.intValue();
            }
            Log.e(logTag, Intrinsics.stringPlus("Unable to retrieve an Int for ", key));
            return defaultValue;
        } catch (Throwable th) {
            if (th instanceof ClassCastException) {
                Log.e(logTag, Intrinsics.stringPlus(key, " is not a Int"), th);
                return defaultValue;
            }
            Log.d(logTag, Intrinsics.stringPlus("Error retrieving Int for ", key), th);
            return defaultValue;
        }
    }

    @Override // com.stripe.android.core.storage.Storage
    public float getFloat(String key, float defaultValue) {
        Float valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences sharedPrefs = getSharedPrefs();
            if (sharedPrefs == null) {
                valueOf = null;
            } else {
                valueOf = Float.valueOf(sharedPrefs.getFloat(this.purpose + '_' + key, defaultValue));
            }
            if (valueOf != null) {
                return valueOf.floatValue();
            }
            Log.e(logTag, Intrinsics.stringPlus("Unable to retrieve a Float for ", key));
            return defaultValue;
        } catch (Throwable th) {
            if (th instanceof ClassCastException) {
                Log.e(logTag, Intrinsics.stringPlus(key, " is not a Float"), th);
                return defaultValue;
            }
            Log.d(logTag, Intrinsics.stringPlus("Error retrieving Float for ", key), th);
            return defaultValue;
        }
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean getBoolean(String key, boolean defaultValue) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences sharedPrefs = getSharedPrefs();
            if (sharedPrefs == null) {
                valueOf = null;
            } else {
                valueOf = Boolean.valueOf(sharedPrefs.getBoolean(this.purpose + '_' + key, defaultValue));
            }
            if (valueOf != null) {
                return valueOf.booleanValue();
            }
            Log.e(logTag, Intrinsics.stringPlus("Unable to retrieve a Boolean for ", key));
            return defaultValue;
        } catch (Throwable th) {
            if (th instanceof ClassCastException) {
                Log.e(logTag, Intrinsics.stringPlus(key, " is not a Boolean"), th);
                return defaultValue;
            }
            Log.d(logTag, Intrinsics.stringPlus("Error retrieving Boolean for ", key), th);
            return defaultValue;
        }
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean remove(String key) {
        Boolean valueOf;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.remove(key);
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to remove values");
        return false;
    }

    @Override // com.stripe.android.core.storage.Storage
    public boolean clear() {
        Boolean valueOf;
        SharedPreferences sharedPrefs = getSharedPrefs();
        if (sharedPrefs == null) {
            valueOf = null;
        } else {
            SharedPreferences.Editor edit = sharedPrefs.edit();
            edit.clear();
            valueOf = Boolean.valueOf(edit.commit());
        }
        if (valueOf != null) {
            return valueOf.booleanValue();
        }
        Log.e(logTag, "Shared preferences is unavailable to clear values");
        return false;
    }

    /* compiled from: Storage.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/stripe/android/core/storage/SharedPreferencesStorage$Companion;", "", "()V", "logTag", "", "getLogTag", "()Ljava/lang/String;", "stripe-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getLogTag() {
            return SharedPreferencesStorage.logTag;
        }
    }

    static {
        Intrinsics.checkNotNullExpressionValue("SharedPreferencesStorage", "SharedPreferencesStorage::class.java.simpleName");
        logTag = "SharedPreferencesStorage";
    }
}
