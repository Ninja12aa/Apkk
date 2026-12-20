package e3;

import w3.a;
import y3.p1;

/* loaded from: classes.dex */
public class i0 extends r3.k {

    /* renamed from: g, reason: collision with root package name */
    private x3.y f27139g;

    public String N0() {
        return k("@IntegratedSecurityLevel");
    }

    public String O0() {
        return k("@idNotificationSettingsPanel");
    }

    public p1.a P0() {
        p1.a aVar = p1.a.Auto;
        String k10 = k("@iOSNotificationsRegistrationMode");
        return (x3.v.d(k10) && !k10.equalsIgnoreCase("auto") && k10.equalsIgnoreCase("manual")) ? p1.a.Manual : aVar;
    }

    public a.b Q0() {
        String k10 = k("@LocalChangesProcessing");
        if (u3.g0.f34473r.i(k10)) {
            if (k10.equalsIgnoreCase("WhenConnected")) {
                return a.b.WhenConnected;
            }
            if (k10.equalsIgnoreCase("UserDefined")) {
                return a.b.UserDefined;
            }
            if (k10.equalsIgnoreCase("Never")) {
                return a.b.Never;
            }
        }
        return a.b.UserDefined;
    }

    public String R0() {
        String k10 = k("@idAppShortcuts");
        if (k10.isEmpty()) {
            return null;
        }
        if (!k10.contains("-")) {
            return k10;
        }
        return u3.g0.f34473r.I(k10, "-")[r0.length - 1];
    }

    public String S0() {
        return l3.i.a(k("@Synchronizer"));
    }

    public a.EnumC0312a T0() {
        String k10 = k("@idDataSyncCriteria");
        if (u3.g0.f34473r.i(k10)) {
            if (!k10.equalsIgnoreCase("idAutomatic") && !k10.equalsIgnoreCase("OnAppLaunch")) {
                if (k10.equalsIgnoreCase("ElapsedTime")) {
                    return a.EnumC0312a.AfterElapsedTime;
                }
                if (k10.equalsIgnoreCase("idManual")) {
                    return a.EnumC0312a.Manual;
                }
            }
            return a.EnumC0312a.Automatic;
        }
        return a.EnumC0312a.Manual;
    }

    public long V0() {
        return I0("@MinTimeBetweenSends");
    }

    public long W0() {
        return I0("@idMinTimeBetweenSync");
    }

    public long X0() {
        return I0("@idSyncTimeoutReceive");
    }

    public boolean Y0() {
        return N0().equalsIgnoreCase("SecurityNone");
    }

    @Override // r3.k, b2.h
    public Object a(String str) {
        String str2;
        Object a10 = super.a(str);
        if (a10 != null) {
            return a10;
        }
        if (str.startsWith("@")) {
            str2 = str.substring(1);
        } else {
            str2 = "@" + str;
        }
        return super.a(str2);
    }

    @Override // r3.k
    public void g0(t3.b bVar) {
        super.g0(bVar);
        this.f27139g = new x3.y(bVar.l("@Version"));
    }

    public f3.b h0() {
        String k10 = k("@idConnectivitySupport");
        if (u3.g0.f34473r.i(k10)) {
            if (k10.equalsIgnoreCase("idOffline")) {
                return f3.b.Offline;
            }
            if (k10.equalsIgnoreCase("idInherit")) {
                return f3.b.Inherit;
            }
        }
        return f3.b.Online;
    }
}
