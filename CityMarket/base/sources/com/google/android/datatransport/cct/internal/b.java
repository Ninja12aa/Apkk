package com.google.android.datatransport.cct.internal;

/* JADX INFO: compiled from: AutoValue_ClientInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ClientInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClientInfo.ClientType f17074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W4.a f17075b;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_ClientInfo.java */
    public static final class C0222b extends ClientInfo.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClientInfo.ClientType f17076a;
    }

    private b(ClientInfo.ClientType clientType, W4.a aVar) {
        this.f17074a = clientType;
        this.f17075b = aVar;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public final W4.a a() {
        return this.f17075b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    public final ClientInfo.ClientType b() {
        return this.f17074a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo clientInfo = (ClientInfo) obj;
        ClientInfo.ClientType clientType = this.f17074a;
        if (clientType != null ? clientType.equals(clientInfo.b()) : clientInfo.b() == null) {
            W4.a aVar = this.f17075b;
            if (aVar == null) {
                if (clientInfo.a() == null) {
                    return true;
                }
            } else if (aVar.equals(clientInfo.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ClientInfo.ClientType clientType = this.f17074a;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        W4.a aVar = this.f17075b;
        return (aVar != null ? aVar.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "ClientInfo{clientType=" + this.f17074a + ", androidClientInfo=" + this.f17075b + "}";
    }
}
