package com.genexus.android.core.externalobjects;

import com.artech.base.synchronization.dps.deletependingeventsbyid;
import com.artech.base.synchronization.dps.markpendingeventsbyid;
import com.genexus.android.websockets.WebSocketClient;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class v5 {
    public static r3.f a(Integer num) {
        return u3.g0.f34474s.i(num.toString());
    }

    public static boolean b(Integer num) {
        return u3.g0.f34474s.i(num.toString()).size() > 0;
    }

    public static void c(UUID uuid, boolean z10) {
        r3.k kVar = new r3.k();
        kVar.b("PendingEventId", uuid.toString());
        kVar.b("PendingEventStatus", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
        markpendingeventsbyid markpendingeventsbyidVar = new markpendingeventsbyid(u3.g0.f34456a.m().x());
        if (z10) {
            v4.k.a();
        }
        try {
            markpendingeventsbyidVar.a(kVar);
            if (z10) {
                v4.k.b();
            }
        } finally {
            if (z10) {
                v4.k.c();
            }
        }
    }

    public static void d(UUID uuid, boolean z10) {
        r3.k kVar = new r3.k();
        kVar.b("PendingEventId", uuid.toString());
        deletependingeventsbyid deletependingeventsbyidVar = new deletependingeventsbyid(u3.g0.f34456a.m().x());
        if (z10) {
            v4.k.a();
        }
        try {
            deletependingeventsbyidVar.a(kVar);
            if (z10) {
                v4.k.b();
            }
        } finally {
            if (z10) {
                v4.k.c();
            }
        }
    }
}
