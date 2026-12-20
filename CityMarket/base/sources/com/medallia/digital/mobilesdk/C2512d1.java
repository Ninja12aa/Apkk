package com.medallia.digital.mobilesdk;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2512d1 extends R2<String> {
    public C2512d1(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLinkLocalAddress() && !inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (SocketException e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24365l;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        return s();
    }
}
