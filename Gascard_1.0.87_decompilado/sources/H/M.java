package H;

import B.InterfaceC0026n;
import O2.AbstractC0379w5;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import m0.AbstractC1394c;
import u.C1737A;
import z.C1931a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f1195a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final Object f1196b;

    /* renamed from: c, reason: collision with root package name */
    public int f1197c;

    /* renamed from: d, reason: collision with root package name */
    public final C1931a f1198d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f1199e;

    /* renamed from: f, reason: collision with root package name */
    public int f1200f;

    public M(C1931a c1931a) {
        Object obj = new Object();
        this.f1196b = obj;
        this.f1199e = new HashMap();
        this.f1197c = 1;
        synchronized (obj) {
            this.f1198d = c1931a;
            this.f1200f = this.f1197c;
        }
    }

    public static void c(C1737A c1737a, D d6) {
        if (AbstractC0379w5.b()) {
            AbstractC0379w5.c(d6.ordinal(), "CX:State[" + c1737a + "]");
        }
    }

    public final L a(String str) {
        HashMap hashMap = this.f1199e;
        for (InterfaceC0026n interfaceC0026n : hashMap.keySet()) {
            if (str.equals(interfaceC0026n.a().d())) {
                return (L) hashMap.get(interfaceC0026n);
            }
        }
        return null;
    }

    public final void b() {
        String str;
        boolean j = E1.x.j("CameraStateRegistry");
        StringBuilder sb = this.f1195a;
        if (j) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i6 = 0;
        for (Map.Entry entry : this.f1199e.entrySet()) {
            if (E1.x.j("CameraStateRegistry")) {
                if (((L) entry.getValue()).f1191a != null) {
                    str = ((L) entry.getValue()).f1191a.toString();
                } else {
                    str = "UNKNOWN";
                }
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC0026n) entry.getKey()).toString(), str));
            }
            D d6 = ((L) entry.getValue()).f1191a;
            if (d6 != null && d6.a()) {
                i6++;
            }
        }
        if (E1.x.j("CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append("Open count: " + i6 + " (Max allowed: " + this.f1197c + ")");
            E1.x.a("CameraStateRegistry", sb.toString());
        }
        this.f1200f = Math.max(this.f1197c - i6, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0007, B:6:0x001e, B:8:0x002d, B:11:0x0039, B:13:0x0067, B:15:0x006b, B:17:0x006f, B:23:0x0084, B:25:0x008c, B:28:0x0097, B:31:0x00ab, B:32:0x00ae, B:37:0x007d), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0007, B:6:0x001e, B:8:0x002d, B:11:0x0039, B:13:0x0067, B:15:0x006b, B:17:0x006f, B:23:0x0084, B:25:0x008c, B:28:0x0097, B:31:0x00ab, B:32:0x00ae, B:37:0x007d), top: B:3:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(C1737A c1737a) {
        boolean z3;
        String str;
        boolean z4;
        boolean z6;
        synchronized (this.f1196b) {
            try {
                L l4 = (L) this.f1199e.get(c1737a);
                AbstractC1394c.e("Camera must first be registered with registerCamera()", l4);
                z3 = true;
                if (E1.x.j("CameraStateRegistry")) {
                    this.f1195a.setLength(0);
                    StringBuilder sb = this.f1195a;
                    Locale locale = Locale.US;
                    int i6 = this.f1200f;
                    D d6 = l4.f1191a;
                    if (d6 != null && d6.a()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    sb.append("tryOpenCamera(" + c1737a + ") [Available Cameras: " + i6 + ", Already Open: " + z6 + " (Previous state: " + l4.f1191a + ")]");
                }
                if (this.f1200f <= 0) {
                    D d7 = l4.f1191a;
                    if (d7 != null && d7.a()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        z3 = false;
                        if (E1.x.j("CameraStateRegistry")) {
                            StringBuilder sb2 = this.f1195a;
                            Locale locale2 = Locale.US;
                            if (z3) {
                                str = "SUCCESS";
                            } else {
                                str = "FAIL";
                            }
                            sb2.append(" --> ".concat(str));
                            E1.x.a("CameraStateRegistry", this.f1195a.toString());
                        }
                        if (z3) {
                            b();
                        }
                    }
                }
                D d8 = D.OPENING;
                l4.f1191a = d8;
                c(c1737a, d8);
                if (E1.x.j("CameraStateRegistry")) {
                }
                if (z3) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0051 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(String str, String str2) {
        D d6;
        L l4;
        boolean z3;
        boolean z4;
        synchronized (this.f1196b) {
            try {
                boolean z6 = true;
                if (this.f1198d.b() != 2) {
                    return true;
                }
                L a6 = a(str);
                D d7 = null;
                if (a6 != null) {
                    d6 = a6.f1191a;
                } else {
                    d6 = null;
                }
                if (str2 != null) {
                    l4 = a(str2);
                } else {
                    l4 = null;
                }
                if (l4 != null) {
                    d7 = l4.f1191a;
                }
                D d8 = D.OPEN;
                if (!d8.equals(d6) && !D.CONFIGURED.equals(d6)) {
                    z3 = false;
                    if (!d8.equals(d7) && !D.CONFIGURED.equals(d7)) {
                        z4 = false;
                        if (z3 || !z4) {
                            z6 = false;
                        }
                        return z6;
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z6 = false;
                    return z6;
                }
                z3 = true;
                if (!d8.equals(d7)) {
                    z4 = false;
                    if (z3) {
                    }
                    z6 = false;
                    return z6;
                }
                z4 = true;
                if (z3) {
                }
                z6 = false;
                return z6;
            } finally {
            }
        }
    }
}
