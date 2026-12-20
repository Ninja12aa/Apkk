package com.appsflyer.internal;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* loaded from: classes.dex */
public abstract class AFe1dSDK extends Observable {
    final Runnable AFInAppEventParameterName;
    long afDebugLog;
    public final String afInfoLog;
    public final String valueOf;
    public final Map<String, Object> AFKeystoreWrapper = new HashMap();
    public AFa1zSDK afErrorLog = AFa1zSDK.NOT_STARTED;

    /* renamed from: com.appsflyer.internal.AFe1dSDK$2, reason: invalid class name */
    final class AnonymousClass2 implements Observer {
        AnonymousClass2() {
        }

        @Override // java.util.Observer
        public final void update(Observable observable, Object obj) {
            AFe1dSDK.this.AFInAppEventParameterName.run();
        }
    }

    public enum AFa1zSDK {
        NOT_STARTED,
        STARTED,
        FINISHED
    }

    public AFe1dSDK(String str, String str2, Runnable runnable) {
        this.AFInAppEventParameterName = runnable;
        this.valueOf = str2;
        this.afInfoLog = str;
    }

    public abstract void AFInAppEventType(Context context);

    public final void values() {
        this.AFKeystoreWrapper.put("source", this.valueOf);
        this.AFKeystoreWrapper.put("type", this.afInfoLog);
        this.AFKeystoreWrapper.put("latency", Long.valueOf(System.currentTimeMillis() - this.afDebugLog));
        this.afErrorLog = AFa1zSDK.FINISHED;
        setChanged();
        notifyObservers();
    }
}
