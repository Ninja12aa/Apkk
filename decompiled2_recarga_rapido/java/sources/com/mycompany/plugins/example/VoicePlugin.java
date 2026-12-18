package com.mycompany.plugins.example;

import android.util.Log;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.mycompany.plugins.example.Voice;

@CapacitorPlugin(name = "Voice")
/* loaded from: classes3.dex */
public class VoicePlugin extends Plugin {
    private String accessToken = "";

    /* loaded from: classes3.dex */
    public interface MyCallback {
        void onCallback(String str);
    }

    @PluginMethod
    public void call(PluginCall pluginCall) {
        String string = pluginCall.getString("fromNumber", "empty");
        String string2 = pluginCall.getString("callNumber", "empty");
        String string3 = pluginCall.getString("reportActivityUrl", null);
        Log.e("fromNumber", string);
        Log.e("callNumber", string2);
        Voice.call(getContext(), string, string2, this.accessToken, string3);
        Voice.setOnRingingListener(new Voice.OnRingingListener() { // from class: com.mycompany.plugins.example.VoicePlugin.1
            @Override // com.mycompany.plugins.example.Voice.OnRingingListener
            public void onRinging() {
                VoicePlugin.this.notifyListeners("onRinging", new JSObject());
            }
        });
        Voice.setOnConnectFailureListener(new Voice.OnConnectFailureListener() { // from class: com.mycompany.plugins.example.VoicePlugin.2
            @Override // com.mycompany.plugins.example.Voice.OnConnectFailureListener
            public void onConnectFailure() {
                VoicePlugin.this.notifyListeners("onConnectFailure", new JSObject());
            }
        });
        Voice.setOnConnectedListener(new Voice.OnConnectedListener() { // from class: com.mycompany.plugins.example.VoicePlugin.3
            @Override // com.mycompany.plugins.example.Voice.OnConnectedListener
            public void onConnected() {
                VoicePlugin.this.notifyListeners("onConnected", new JSObject());
            }
        });
        Voice.setOnReconnectingListener(new Voice.OnReconnectingListener() { // from class: com.mycompany.plugins.example.VoicePlugin.4
            @Override // com.mycompany.plugins.example.Voice.OnReconnectingListener
            public void onReconnecting() {
                VoicePlugin.this.notifyListeners("onReconnecting", new JSObject());
            }
        });
        Voice.setOnReconnectedListener(new Voice.OnReconnectedListener() { // from class: com.mycompany.plugins.example.VoicePlugin.5
            @Override // com.mycompany.plugins.example.Voice.OnReconnectedListener
            public void onReconnected() {
                VoicePlugin.this.notifyListeners("onReconnected", new JSObject());
            }
        });
        Voice.setOnDisconnectedListener(new Voice.OnDisconnectedListener() { // from class: com.mycompany.plugins.example.VoicePlugin.6
            @Override // com.mycompany.plugins.example.Voice.OnDisconnectedListener
            public void onDisconnected() {
                VoicePlugin.this.notifyListeners("onDisconnected", new JSObject());
            }
        });
        Voice.setOnCallQualityWarningsChangedListener(new Voice.OnCallQualityWarningsChangedListener() { // from class: com.mycompany.plugins.example.VoicePlugin.7
            @Override // com.mycompany.plugins.example.Voice.OnCallQualityWarningsChangedListener
            public void onCallQualityWarningsChanged() {
                VoicePlugin.this.notifyListeners("onCallQualityWarningsChanged", new JSObject());
            }
        });
        pluginCall.resolve();
    }

    @PluginMethod
    public void sendAccessToken(PluginCall pluginCall) {
        String string = pluginCall.getString(SDKConstants.PARAM_ACCESS_TOKEN, "");
        this.accessToken = string;
        Log.e(SDKConstants.PARAM_ACCESS_TOKEN, string);
        pluginCall.resolve();
    }

    @PluginMethod
    public void microphone(PluginCall pluginCall) {
        Voice.microphone(getContext());
        pluginCall.resolve();
    }

    @PluginMethod
    public void cancel(PluginCall pluginCall) {
        Voice.cancel(getContext());
        pluginCall.resolve();
    }

    @PluginMethod
    public void earpiece(PluginCall pluginCall) {
        Voice.earpiece(getContext());
        pluginCall.resolve();
    }

    @PluginMethod
    public void speaker(PluginCall pluginCall) {
        Voice.speaker(getActivity().getApplicationContext());
        pluginCall.resolve();
    }

    @PluginMethod
    public void sendDigit(PluginCall pluginCall) {
        Voice.sendDigit(getContext(), pluginCall.getString("digit"));
        pluginCall.resolve();
    }
}
