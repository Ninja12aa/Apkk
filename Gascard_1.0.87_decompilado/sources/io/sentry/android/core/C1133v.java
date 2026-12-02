package io.sentry.android.core;

import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import u.C1765z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1133v {

    /* renamed from: a, reason: collision with root package name */
    public final long f9422a;

    /* renamed from: b, reason: collision with root package name */
    public long f9423b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9424c;

    public C1133v(List list) {
        this.f9424c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            io.sentry.android.core.anr.f fVar = (io.sentry.android.core.anr.f) it.next();
            if (fVar != null) {
                ((ArrayList) this.f9424c).add(fVar);
            }
        }
        Collections.sort((ArrayList) this.f9424c);
        if (!((ArrayList) this.f9424c).isEmpty()) {
            this.f9422a = ((io.sentry.android.core.anr.f) ((ArrayList) this.f9424c).get(0)).f9081L;
            this.f9423b = ((io.sentry.android.core.anr.f) ((ArrayList) this.f9424c).get(r5.size() - 1)).f9081L + 10000;
        } else {
            this.f9422a = 0L;
            this.f9423b = 0L;
        }
    }

    public int a() {
        if (!((C1765z) this.f9424c).c()) {
            return 700;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f9423b == -1) {
            this.f9423b = uptimeMillis;
        }
        long j = uptimeMillis - this.f9423b;
        if (j <= 120000) {
            return 1000;
        }
        if (j <= 300000) {
            return 2000;
        }
        return 4000;
    }

    public int b() {
        boolean c6 = ((C1765z) this.f9424c).c();
        long j = this.f9422a;
        if (!c6) {
            if (j <= 0) {
                return ModuleDescriptor.MODULE_VERSION;
            }
            return Math.min((int) j, ModuleDescriptor.MODULE_VERSION);
        }
        if (j <= 0) {
            return 1800000;
        }
        return Math.min((int) j, 1800000);
    }

    public C1133v(long j, long j6, Date date) {
        this.f9422a = j;
        this.f9423b = j6;
        this.f9424c = date;
    }

    public C1133v(C1765z c1765z, long j) {
        this.f9424c = c1765z;
        this.f9423b = -1L;
        this.f9422a = j;
    }
}
