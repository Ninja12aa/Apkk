package com.whitestein.securestorage;

import android.content.Context;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.nio.charset.Charset;

@CapacitorPlugin(name = "SecureStoragePlugin")
/* loaded from: classes3.dex */
public class SecureStoragePluginPlugin extends Plugin {
    private PasswordStorageHelper passwordStorageHelper;

    @Override // com.getcapacitor.Plugin
    public void load() {
        super.load();
        this.passwordStorageHelper = new PasswordStorageHelper(getContext());
    }

    public void loadTextContext(Context context) {
        this.passwordStorageHelper = new PasswordStorageHelper(context);
    }

    @PluginMethod
    public void set(PluginCall pluginCall) {
        String string = pluginCall.getString(SDKConstants.PARAM_KEY);
        String string2 = pluginCall.getString("value");
        if (string2 == null) {
            string2 = "";
        }
        try {
            pluginCall.resolve(_set(string, string2));
        } catch (Exception e) {
            pluginCall.reject(e.getMessage(), e);
        }
    }

    @PluginMethod
    public void get(PluginCall pluginCall) {
        try {
            pluginCall.resolve(_get(pluginCall.getString(SDKConstants.PARAM_KEY)));
        } catch (Exception e) {
            pluginCall.reject(e.getMessage(), e);
        }
    }

    @PluginMethod
    public void keys(PluginCall pluginCall) {
        pluginCall.resolve(_keys());
    }

    @PluginMethod
    public void remove(PluginCall pluginCall) {
        String string = pluginCall.getString(SDKConstants.PARAM_KEY);
        try {
            if (has(string)) {
                pluginCall.resolve(_remove(string));
            } else {
                pluginCall.reject("Item with given key does not exist");
            }
        } catch (Exception e) {
            pluginCall.reject(e.getMessage(), e);
        }
    }

    @PluginMethod
    public void clear(PluginCall pluginCall) {
        try {
            pluginCall.resolve(_clear());
        } catch (Exception e) {
            pluginCall.reject(e.getMessage(), e);
        }
    }

    @PluginMethod
    public void getPlatform(PluginCall pluginCall) {
        pluginCall.resolve(_getPlatform());
    }

    public JSObject _set(String str, String str2) {
        this.passwordStorageHelper.setData(str, str2.getBytes(Charset.forName("UTF-8")));
        JSObject jSObject = new JSObject();
        jSObject.put("value", true);
        return jSObject;
    }

    public boolean has(String str) throws Exception {
        return this.passwordStorageHelper.getData(str) != null;
    }

    public JSObject _get(String str) throws Exception {
        byte[] data = this.passwordStorageHelper.getData(str);
        if (data != null) {
            String str2 = new String(data, Charset.forName("UTF-8"));
            JSObject jSObject = new JSObject();
            jSObject.put("value", str2);
            return jSObject;
        }
        throw new Exception("Item with given key does not exist");
    }

    public JSObject _keys() {
        String[] keys = this.passwordStorageHelper.keys();
        JSObject jSObject = new JSObject();
        jSObject.put("value", (Object) JSArray.from(keys));
        return jSObject;
    }

    public JSObject _remove(String str) {
        this.passwordStorageHelper.remove(str);
        JSObject jSObject = new JSObject();
        jSObject.put("value", true);
        return jSObject;
    }

    public JSObject _clear() {
        this.passwordStorageHelper.clear();
        JSObject jSObject = new JSObject();
        jSObject.put("value", true);
        return jSObject;
    }

    public JSObject _getPlatform() {
        JSObject jSObject = new JSObject();
        jSObject.put("value", "android");
        return jSObject;
    }
}
