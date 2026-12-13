package com.capacitorjs.plugins.network;

/* loaded from: classes.dex */
public class NetworkStatus {
    public boolean connected = false;
    public ConnectionType connectionType = ConnectionType.NONE;

    public enum ConnectionType {
        WIFI("wifi"),
        CELLULAR("cellular"),
        NONE("none"),
        UNKNOWN("unknown");

        private String connectionType;

        public String getConnectionType() {
            return this.connectionType;
        }

        ConnectionType(String str) {
            this.connectionType = str;
        }
    }
}
