package com.appsflyer.internal;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class AFa1qSDK {
    String AFInAppEventParameterName;
    public final Map<String, Object> AFInAppEventType;
    Map<String, Object> AFKeystoreWrapper;
    public String AFLogger;
    private byte[] AFLogger$LogLevel;
    String afDebugLog;
    public String afErrorLog;
    public int afInfoLog;
    String afRDLog;
    private final boolean getLevel;
    public Application valueOf;
    public AppsFlyerRequestListener values;

    public AFa1qSDK() {
        this(null, null, null, null);
    }

    public final AFa1qSDK AFInAppEventParameterName(int i10) {
        this.afInfoLog = i10;
        synchronized (this.AFInAppEventType) {
            try {
                if (this.AFInAppEventType.containsKey("counter")) {
                    this.AFInAppEventType.put("counter", Integer.toString(i10));
                }
                if (this.AFInAppEventType.containsKey("launch_counter")) {
                    this.AFInAppEventType.put("launch_counter", Integer.toString(i10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public AFa1qSDK AFInAppEventType(String str) {
        this.AFLogger = str;
        return this;
    }

    public final AFa1qSDK AFKeystoreWrapper(byte[] bArr) {
        this.AFLogger$LogLevel = bArr;
        return this;
    }

    public abstract AFc1fSDK AFKeystoreWrapper();

    public boolean AFLogger() {
        return true;
    }

    public boolean afDebugLog() {
        return true;
    }

    public boolean afRDLog() {
        return true;
    }

    public final AFa1qSDK valueOf(String str, Object obj) {
        synchronized (this.AFInAppEventType) {
            this.AFInAppEventType.put(str, obj);
        }
        return this;
    }

    public final AFa1qSDK values(Map<String, ?> map) {
        synchronized (map) {
            this.AFInAppEventType.putAll(map);
        }
        return this;
    }

    public AFa1qSDK(String str, String str2, Boolean bool, Context context) {
        this.AFInAppEventType = new HashMap();
        this.afDebugLog = str;
        this.AFLogger = str2;
        this.getLevel = bool != null ? bool.booleanValue() : true;
        if (context != null) {
            this.valueOf = (Application) context.getApplicationContext();
        }
    }

    public final byte[] AFInAppEventParameterName() {
        return this.AFLogger$LogLevel;
    }

    public final boolean AFInAppEventType() {
        return this.getLevel;
    }

    protected final String valueOf(String str) {
        String values = AFb1zSDK.AFInAppEventType().values(this.valueOf);
        return values != null ? Uri.parse(str).buildUpon().appendQueryParameter(AppsFlyerProperties.CHANNEL, values).build().toString() : str;
    }

    public final boolean values() {
        return this.afDebugLog == null && this.afErrorLog == null;
    }

    public final Map<String, Object> valueOf() {
        return this.AFInAppEventType;
    }
}
