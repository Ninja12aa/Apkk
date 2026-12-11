package D;

import B.InterfaceC0027o;
import X2.AbstractC0239e4;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import n.C1610n;
import u.C1785z;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f922a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final Object f923b;

    /* renamed from: c, reason: collision with root package name */
    public int f924c;

    /* renamed from: d, reason: collision with root package name */
    public final C1610n f925d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f926e;

    /* renamed from: f, reason: collision with root package name */
    public int f927f;

    public K(C1610n c1610n) {
        Object obj = new Object();
        this.f923b = obj;
        this.f926e = new HashMap();
        this.f924c = 1;
        synchronized (obj) {
            this.f925d = c1610n;
            this.f927f = this.f924c;
        }
    }

    public static void c(C1785z c1785z, E e6) {
        if (AbstractC0239e4.b()) {
            AbstractC0239e4.c(e6.ordinal(), "CX:State[" + c1785z + "]");
        }
    }

    public final J a(String str) {
        HashMap hashMap = this.f926e;
        for (InterfaceC0027o interfaceC0027o : hashMap.keySet()) {
            if (str.equals(interfaceC0027o.b().f())) {
                return (J) hashMap.get(interfaceC0027o);
            }
        }
        return null;
    }

    public final void b() {
        boolean e6 = B5.a.e("CameraStateRegistry");
        StringBuilder sb = this.f922a;
        if (e6) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i5 = 0;
        for (Map.Entry entry : this.f926e.entrySet()) {
            if (B5.a.e("CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC0027o) entry.getKey()).toString(), ((J) entry.getValue()).f915a != null ? ((J) entry.getValue()).f915a.toString() : "UNKNOWN"));
            }
            E e7 = ((J) entry.getValue()).f915a;
            if (e7 != null && e7.f908S) {
                i5++;
            }
        }
        if (B5.a.e("CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append("Open count: " + i5 + " (Max allowed: " + this.f924c + ")");
            B5.a.b("CameraStateRegistry", sb.toString());
        }
        this.f927f = Math.max(this.f924c - i5, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0088 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:4:0x0007, B:6:0x001e, B:8:0x002d, B:11:0x0034, B:13:0x0065, B:15:0x0069, B:17:0x006d, B:23:0x0080, B:25:0x0088, B:28:0x0093, B:31:0x00a7, B:32:0x00aa, B:37:0x0079), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:4:0x0007, B:6:0x001e, B:8:0x002d, B:11:0x0034, B:13:0x0065, B:15:0x0069, B:17:0x006d, B:23:0x0080, B:25:0x0088, B:28:0x0093, B:31:0x00a7, B:32:0x00aa, B:37:0x0079), top: B:3:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(u.C1785z r12) {
        /*
            r11 = this;
            java.lang.String r0 = "tryOpenCamera("
            java.lang.String r1 = " --> "
            java.lang.Object r2 = r11.f923b
            monitor-enter(r2)
            java.util.HashMap r3 = r11.f926e     // Catch: java.lang.Throwable -> L63
            java.lang.Object r3 = r3.get(r12)     // Catch: java.lang.Throwable -> L63
            D.J r3 = (D.J) r3     // Catch: java.lang.Throwable -> L63
            java.lang.String r4 = "Camera must first be registered with registerCamera()"
            v0.e.f(r3, r4)     // Catch: java.lang.Throwable -> L63
            java.lang.String r4 = "CameraStateRegistry"
            boolean r4 = B5.a.e(r4)     // Catch: java.lang.Throwable -> L63
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L65
            java.lang.StringBuilder r4 = r11.f922a     // Catch: java.lang.Throwable -> L63
            r4.setLength(r6)     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r4 = r11.f922a     // Catch: java.lang.Throwable -> L63
            java.util.Locale r7 = java.util.Locale.US     // Catch: java.lang.Throwable -> L63
            int r7 = r11.f927f     // Catch: java.lang.Throwable -> L63
            D.E r8 = r3.f915a     // Catch: java.lang.Throwable -> L63
            if (r8 == 0) goto L33
            boolean r8 = r8.f908S     // Catch: java.lang.Throwable -> L63
            if (r8 == 0) goto L33
            r8 = r5
            goto L34
        L33:
            r8 = r6
        L34:
            D.E r9 = r3.f915a     // Catch: java.lang.Throwable -> L63
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L63
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L63
            r10.append(r12)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = ") [Available Cameras: "
            r10.append(r0)     // Catch: java.lang.Throwable -> L63
            r10.append(r7)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = ", Already Open: "
            r10.append(r0)     // Catch: java.lang.Throwable -> L63
            r10.append(r8)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = " (Previous state: "
            r10.append(r0)     // Catch: java.lang.Throwable -> L63
            r10.append(r9)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = ")]"
            r10.append(r0)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = r10.toString()     // Catch: java.lang.Throwable -> L63
            r4.append(r0)     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r12 = move-exception
            goto Lac
        L65:
            int r0 = r11.f927f     // Catch: java.lang.Throwable -> L63
            if (r0 > 0) goto L79
            D.E r0 = r3.f915a     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L73
            boolean r0 = r0.f908S     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L73
            r0 = r5
            goto L74
        L73:
            r0 = r6
        L74:
            if (r0 == 0) goto L77
            goto L79
        L77:
            r5 = r6
            goto L80
        L79:
            D.E r0 = D.E.f904Y     // Catch: java.lang.Throwable -> L63
            r3.f915a = r0     // Catch: java.lang.Throwable -> L63
            c(r12, r0)     // Catch: java.lang.Throwable -> L63
        L80:
            java.lang.String r12 = "CameraStateRegistry"
            boolean r12 = B5.a.e(r12)     // Catch: java.lang.Throwable -> L63
            if (r12 == 0) goto La5
            java.lang.StringBuilder r12 = r11.f922a     // Catch: java.lang.Throwable -> L63
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> L63
            if (r5 == 0) goto L91
            java.lang.String r0 = "SUCCESS"
            goto L93
        L91:
            java.lang.String r0 = "FAIL"
        L93:
            java.lang.String r0 = r1.concat(r0)     // Catch: java.lang.Throwable -> L63
            r12.append(r0)     // Catch: java.lang.Throwable -> L63
            java.lang.String r12 = "CameraStateRegistry"
            java.lang.StringBuilder r0 = r11.f922a     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L63
            B5.a.b(r12, r0)     // Catch: java.lang.Throwable -> L63
        La5:
            if (r5 == 0) goto Laa
            r11.b()     // Catch: java.lang.Throwable -> L63
        Laa:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L63
            return r5
        Lac:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L63
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: D.K.d(u.z):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f923b
            monitor-enter(r0)
            n.n r1 = r5.f925d     // Catch: java.lang.Throwable -> Ld
            int r1 = r1.f11189a     // Catch: java.lang.Throwable -> Ld
            r2 = 2
            r3 = 1
            if (r1 == r2) goto Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r3
        Ld:
            r6 = move-exception
            goto L55
        Lf:
            D.J r6 = r5.a(r6)     // Catch: java.lang.Throwable -> Ld
            r1 = 0
            if (r6 == 0) goto L19
            D.E r6 = r6.f915a     // Catch: java.lang.Throwable -> Ld
            goto L1a
        L19:
            r6 = r1
        L1a:
            if (r7 == 0) goto L21
            D.J r7 = r5.a(r7)     // Catch: java.lang.Throwable -> Ld
            goto L22
        L21:
            r7 = r1
        L22:
            if (r7 == 0) goto L26
            D.E r1 = r7.f915a     // Catch: java.lang.Throwable -> Ld
        L26:
            D.E r7 = D.E.f905Z     // Catch: java.lang.Throwable -> Ld
            boolean r2 = r7.equals(r6)     // Catch: java.lang.Throwable -> Ld
            r4 = 0
            if (r2 != 0) goto L3a
            D.E r2 = D.E.f906a0     // Catch: java.lang.Throwable -> Ld
            boolean r6 = r2.equals(r6)     // Catch: java.lang.Throwable -> Ld
            if (r6 == 0) goto L38
            goto L3a
        L38:
            r6 = r4
            goto L3b
        L3a:
            r6 = r3
        L3b:
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> Ld
            if (r7 != 0) goto L4c
            D.E r7 = D.E.f906a0     // Catch: java.lang.Throwable -> Ld
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto L4a
            goto L4c
        L4a:
            r7 = r4
            goto L4d
        L4c:
            r7 = r3
        L4d:
            if (r6 == 0) goto L52
            if (r7 == 0) goto L52
            goto L53
        L52:
            r3 = r4
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r3
        L55:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: D.K.e(java.lang.String, java.lang.String):boolean");
    }
}
