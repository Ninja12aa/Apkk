package com.reactnativerestart;

import android.content.SharedPreferences;
import com.facebook.fbreact.specs.NativeRNRestartSpec;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.jakewharton.processphoenix.ProcessPhoenix;

/* loaded from: classes4.dex */
public class RestartModule extends NativeRNRestartSpec {
    private static final String PREFERENCES_NAME = "react-native-restart";
    private static final String RESTART_REASON_KEY = "restartReason";
    private static String restartReason = null;
    private static boolean restartReasonInitialized = false;

    public RestartModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        initializeRestartReason();
    }

    private SharedPreferences getPreferences() {
        return getReactApplicationContext().getSharedPreferences(PREFERENCES_NAME, 0);
    }

    private void initializeRestartReason() {
        if (restartReasonInitialized) {
            return;
        }
        SharedPreferences preferences = getPreferences();
        if (preferences.contains(RESTART_REASON_KEY)) {
            restartReason = preferences.getString(RESTART_REASON_KEY, null);
            preferences.edit().remove(RESTART_REASON_KEY).commit();
        }
        restartReasonInitialized = true;
    }

    private void restartApp(String str) {
        restartReason = str;
        SharedPreferences.Editor edit = getPreferences().edit();
        if (str == null) {
            edit.remove(RESTART_REASON_KEY);
        } else {
            edit.putString(RESTART_REASON_KEY, str);
        }
        edit.commit();
        ProcessPhoenix.triggerRebirth(getReactApplicationContext());
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void Restart(String str) {
        restartApp(str);
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void restart(String str) {
        restartApp(str);
    }

    @Override // com.facebook.fbreact.specs.NativeRNRestartSpec
    public void getReason(Promise promise) {
        promise.resolve(restartReason);
    }
}
