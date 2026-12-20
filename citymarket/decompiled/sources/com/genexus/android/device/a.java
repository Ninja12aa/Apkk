package com.genexus.android.device;

import android.content.Context;
import java.util.UUID;
import u3.c;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private static UUID f7643a;

    public a(Context context) {
        synchronized (a.class) {
            try {
                if (f7643a == null) {
                    c b10 = g0.f34470o.b("device_install.xml");
                    String string = b10.getString("device_install_id");
                    if (v.d(string)) {
                        f7643a = UUID.fromString(string);
                    } else {
                        UUID randomUUID = UUID.randomUUID();
                        f7643a = randomUUID;
                        b10.setString("device_install_id", randomUUID.toString());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public UUID a() {
        return f7643a;
    }
}
