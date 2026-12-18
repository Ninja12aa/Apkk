package com.capacitorjs.plugins.network;

import android.os.Build;
import android.util.Log;
import com.capacitorjs.plugins.network.Network;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "Network")
/* loaded from: classes.dex */
public class NetworkPlugin extends Plugin {
    public static final String NETWORK_CHANGE_EVENT = "networkStatusChange";
    private Network implementation;
    private NetworkStatus prePauseNetworkStatus = null;

    @Override // com.getcapacitor.Plugin
    public void load() {
        this.implementation = new Network(getContext());
        this.implementation.setStatusChangeListener(new Network.NetworkStatusChangeListener() { // from class: com.capacitorjs.plugins.network.NetworkPlugin$$ExternalSyntheticLambda0
            @Override // com.capacitorjs.plugins.network.Network.NetworkStatusChangeListener
            public final void onNetworkStatusChanged(boolean z) {
                NetworkPlugin.this.lambda$load$0(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(boolean z) {
        if (z) {
            JSObject jSObject = new JSObject();
            jSObject.put("connected", false);
            jSObject.put("connectionType", "none");
            notifyListeners(NETWORK_CHANGE_EVENT, jSObject);
            return;
        }
        updateNetworkStatus();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.getcapacitor.Plugin
    public void handleOnDestroy() {
        this.implementation.setStatusChangeListener(null);
    }

    @PluginMethod
    public void getStatus(PluginCall pluginCall) {
        pluginCall.resolve(parseNetworkStatus(this.implementation.getNetworkStatus()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.getcapacitor.Plugin
    public void handleOnResume() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.implementation.startMonitoring();
        } else {
            this.implementation.startMonitoring(getActivity());
        }
        NetworkStatus networkStatus = this.implementation.getNetworkStatus();
        if (this.prePauseNetworkStatus != null && !networkStatus.connected && (this.prePauseNetworkStatus.connected || networkStatus.connectionType != this.prePauseNetworkStatus.connectionType)) {
            Log.d("Capacitor/NetworkPlugin", "Detected pre-pause and after-pause network status mismatch. Updating network status and notifying listeners.");
            updateNetworkStatus();
        }
        this.prePauseNetworkStatus = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.getcapacitor.Plugin
    public void handleOnPause() {
        this.prePauseNetworkStatus = this.implementation.getNetworkStatus();
        if (Build.VERSION.SDK_INT >= 24) {
            this.implementation.stopMonitoring();
        } else {
            this.implementation.stopMonitoring(getActivity());
        }
    }

    private void updateNetworkStatus() {
        notifyListeners(NETWORK_CHANGE_EVENT, parseNetworkStatus(this.implementation.getNetworkStatus()));
    }

    private JSObject parseNetworkStatus(NetworkStatus networkStatus) {
        JSObject jSObject = new JSObject();
        jSObject.put("connected", networkStatus.connected);
        jSObject.put("connectionType", networkStatus.connectionType.getConnectionType());
        return jSObject;
    }
}
