package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class z1 extends z2 {

    /* renamed from: b, reason: collision with root package name */
    private final Map f8854b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f8855c;

    /* renamed from: d, reason: collision with root package name */
    private long f8856d;

    public z1(v4 v4Var) {
        super(v4Var);
        this.f8855c = new k.a();
        this.f8854b = new k.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void i(z1 z1Var, String str, long j6) {
        z1Var.h();
        t1.e.g(str);
        if (z1Var.f8855c.isEmpty()) {
            z1Var.f8856d = j6;
        }
        Integer num = (Integer) z1Var.f8855c.get(str);
        if (num != null) {
            z1Var.f8855c.put(str, Integer.valueOf(num.intValue() + 1));
        } else if (z1Var.f8855c.size() >= 100) {
            z1Var.f8546a.b().w().a("Too many ads visible");
        } else {
            z1Var.f8855c.put(str, 1);
            z1Var.f8854b.put(str, Long.valueOf(j6));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void j(z1 z1Var, String str, long j6) {
        z1Var.h();
        t1.e.g(str);
        Integer num = (Integer) z1Var.f8855c.get(str);
        if (num != null) {
            f7 s6 = z1Var.f8546a.K().s(false);
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                z1Var.f8855c.remove(str);
                Long l6 = (Long) z1Var.f8854b.get(str);
                if (l6 == null) {
                    z1Var.f8546a.b().r().a("First ad unit exposure time was never set");
                } else {
                    long longValue = l6.longValue();
                    z1Var.f8854b.remove(str);
                    z1Var.p(str, j6 - longValue, s6);
                }
                if (z1Var.f8855c.isEmpty()) {
                    long j7 = z1Var.f8856d;
                    if (j7 == 0) {
                        z1Var.f8546a.b().r().a("First ad exposure time was never set");
                        return;
                    } else {
                        z1Var.o(j6 - j7, s6);
                        z1Var.f8856d = 0L;
                        return;
                    }
                }
                return;
            }
            z1Var.f8855c.put(str, Integer.valueOf(intValue));
            return;
        }
        z1Var.f8546a.b().r().b("Call to endAdUnitExposure for unknown ad unit id", str);
    }

    private final void o(long j6, f7 f7Var) {
        if (f7Var == null) {
            this.f8546a.b().v().a("Not logging ad exposure. No active activity");
            return;
        }
        if (j6 < 1000) {
            this.f8546a.b().v().b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j6));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j6);
        ba.y(f7Var, bundle, true);
        this.f8546a.I().u("am", "_xa", bundle);
    }

    private final void p(String str, long j6, f7 f7Var) {
        if (f7Var == null) {
            this.f8546a.b().v().a("Not logging ad unit exposure. No active activity");
            return;
        }
        if (j6 < 1000) {
            this.f8546a.b().v().b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j6));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j6);
        ba.y(f7Var, bundle, true);
        this.f8546a.I().u("am", "_xu", bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(long j6) {
        Iterator it = this.f8854b.keySet().iterator();
        while (it.hasNext()) {
            this.f8854b.put((String) it.next(), Long.valueOf(j6));
        }
        if (!this.f8854b.isEmpty()) {
            this.f8856d = j6;
        }
    }

    public final void l(String str, long j6) {
        if (str != null && str.length() != 0) {
            this.f8546a.a().z(new a(this, str, j6));
        } else {
            this.f8546a.b().r().a("Ad unit id must be a non-empty string");
        }
    }

    public final void m(String str, long j6) {
        if (str != null && str.length() != 0) {
            this.f8546a.a().z(new x(this, str, j6));
        } else {
            this.f8546a.b().r().a("Ad unit id must be a non-empty string");
        }
    }

    public final void n(long j6) {
        f7 s6 = this.f8546a.K().s(false);
        for (String str : this.f8854b.keySet()) {
            p(str, j6 - ((Long) this.f8854b.get(str)).longValue(), s6);
        }
        if (!this.f8854b.isEmpty()) {
            o(j6 - this.f8856d, s6);
        }
        q(j6);
    }
}
