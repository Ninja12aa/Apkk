package com.google.firebase.perf.transport;

import com.google.firebase.c;
import com.google.firebase.inject.Provider;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.v1.PerfMetric;
import j2.C1465a;
import j2.C1467c;
import j2.EnumC1468d;
import j2.InterfaceC1470f;
import j2.InterfaceC1471g;
import m2.o;
import m2.p;

/* loaded from: classes.dex */
final class FlgTransport {
    private static final AndroidLogger logger = AndroidLogger.getInstance();
    private InterfaceC1470f flgTransport;
    private final Provider<InterfaceC1471g> flgTransportFactoryProvider;
    private final String logSourceName;

    public FlgTransport(Provider<InterfaceC1471g> provider, String str) {
        this.logSourceName = str;
        this.flgTransportFactoryProvider = provider;
    }

    private boolean initializeFlgTransportClient() {
        if (this.flgTransport == null) {
            InterfaceC1471g interfaceC1471g = this.flgTransportFactoryProvider.get();
            if (interfaceC1471g != null) {
                this.flgTransport = ((o) interfaceC1471g).a(this.logSourceName, new C1467c("proto"), new c(9));
            } else {
                logger.warn("Flg TransportFactory is not available at the moment");
            }
        }
        return this.flgTransport != null;
    }

    public void log(PerfMetric perfMetric) {
        if (!initializeFlgTransportClient()) {
            logger.warn("Unable to dispatch event because Flg Transport is not available");
            return;
        }
        ((p) this.flgTransport).a(new C1465a(perfMetric, EnumC1468d.f10266S, null), new c(14));
    }
}
