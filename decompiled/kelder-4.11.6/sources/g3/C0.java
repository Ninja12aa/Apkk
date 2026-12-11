package g3;

import android.os.Bundle;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.EnumMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C0 f9016c = new C0(100);

    /* renamed from: a, reason: collision with root package name */
    public final EnumMap f9017a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9018b;

    public C0(int i5) {
        EnumMap enumMap = new EnumMap(B0.class);
        this.f9017a = enumMap;
        B0 b02 = B0.AD_STORAGE;
        EnumC1420z0 enumC1420z0 = EnumC1420z0.UNINITIALIZED;
        enumMap.put((EnumMap) b02, (B0) enumC1420z0);
        enumMap.put((EnumMap) B0.ANALYTICS_STORAGE, (B0) enumC1420z0);
        this.f9018b = i5;
    }

    public static String a(int i5) {
        return i5 != -30 ? i5 != -20 ? i5 != -10 ? i5 != 0 ? i5 != 30 ? i5 != 90 ? i5 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static C0 b(int i5, Bundle bundle) {
        if (bundle == null) {
            return new C0(i5);
        }
        EnumMap enumMap = new EnumMap(B0.class);
        for (B0 b02 : A0.STORAGE.f8977S) {
            enumMap.put((EnumMap) b02, (B0) d(bundle.getString(b02.f8999S)));
        }
        return new C0(enumMap, i5);
    }

    public static C0 c(int i5, String str) {
        EnumMap enumMap = new EnumMap(B0.class);
        A0 a02 = A0.STORAGE;
        int i6 = 0;
        while (true) {
            B0[] b0Arr = a02.f8977S;
            if (i6 >= b0Arr.length) {
                return new C0(enumMap, i5);
            }
            String str2 = str == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : str;
            B0 b02 = b0Arr[i6];
            int i7 = i6 + 2;
            if (i7 < str2.length()) {
                enumMap.put((EnumMap) b02, (B0) e(str2.charAt(i7)));
            } else {
                enumMap.put((EnumMap) b02, (B0) EnumC1420z0.UNINITIALIZED);
            }
            i6++;
        }
    }

    public static EnumC1420z0 d(String str) {
        EnumC1420z0 enumC1420z0 = EnumC1420z0.UNINITIALIZED;
        return str == null ? enumC1420z0 : str.equals("granted") ? EnumC1420z0.GRANTED : str.equals("denied") ? EnumC1420z0.DENIED : enumC1420z0;
    }

    public static EnumC1420z0 e(char c6) {
        return c6 != '+' ? c6 != '0' ? c6 != '1' ? EnumC1420z0.UNINITIALIZED : EnumC1420z0.GRANTED : EnumC1420z0.DENIED : EnumC1420z0.POLICY;
    }

    public static char h(EnumC1420z0 enumC1420z0) {
        if (enumC1420z0 == null) {
            return '-';
        }
        int ordinal = enumC1420z0.ordinal();
        if (ordinal == 1) {
            return '+';
        }
        if (ordinal != 2) {
            return ordinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean l(int i5, int i6) {
        int i7 = -30;
        if (i5 == -20) {
            if (i6 == -30) {
                return true;
            }
            i5 = -20;
        }
        if (i5 != -30) {
            i7 = i5;
        } else if (i6 == -20) {
            return true;
        }
        return i7 == i6 || i5 < i6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0)) {
            return false;
        }
        C0 c02 = (C0) obj;
        for (B0 b02 : A0.STORAGE.f8977S) {
            if (this.f9017a.get(b02) != c02.f9017a.get(b02)) {
                return false;
            }
        }
        return this.f9018b == c02.f9018b;
    }

    public final String f() {
        int ordinal;
        StringBuilder sb = new StringBuilder("G1");
        for (B0 b02 : A0.STORAGE.f8977S) {
            EnumC1420z0 enumC1420z0 = (EnumC1420z0) this.f9017a.get(b02);
            char c6 = '-';
            if (enumC1420z0 != null && (ordinal = enumC1420z0.ordinal()) != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        c6 = '0';
                    } else if (ordinal != 3) {
                    }
                }
                c6 = '1';
            }
            sb.append(c6);
        }
        return sb.toString();
    }

    public final String g() {
        StringBuilder sb = new StringBuilder("G1");
        for (B0 b02 : A0.STORAGE.f8977S) {
            sb.append(h((EnumC1420z0) this.f9017a.get(b02)));
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.f9017a.values().iterator();
        int i5 = this.f9018b * 17;
        while (it.hasNext()) {
            i5 = (i5 * 31) + ((EnumC1420z0) it.next()).hashCode();
        }
        return i5;
    }

    public final boolean i(B0 b02) {
        return ((EnumC1420z0) this.f9017a.get(b02)) != EnumC1420z0.DENIED;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final g3.C0 j(g3.C0 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<g3.B0> r1 = g3.B0.class
            r0.<init>(r1)
            g3.A0 r1 = g3.A0.STORAGE
            g3.B0[] r1 = r1.f8977S
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L48
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f9017a
            java.lang.Object r5 = r5.get(r4)
            g3.z0 r5 = (g3.EnumC1420z0) r5
            java.util.EnumMap r6 = r9.f9017a
            java.lang.Object r6 = r6.get(r4)
            g3.z0 r6 = (g3.EnumC1420z0) r6
            if (r5 != 0) goto L24
            goto L31
        L24:
            if (r6 == 0) goto L40
            g3.z0 r7 = g3.EnumC1420z0.UNINITIALIZED
            if (r5 != r7) goto L2b
            goto L31
        L2b:
            if (r6 == r7) goto L40
            g3.z0 r7 = g3.EnumC1420z0.POLICY
            if (r5 != r7) goto L33
        L31:
            r5 = r6
            goto L40
        L33:
            if (r6 == r7) goto L40
            g3.z0 r7 = g3.EnumC1420z0.DENIED
            if (r5 == r7) goto L3f
            if (r6 != r7) goto L3c
            goto L3f
        L3c:
            g3.z0 r5 = g3.EnumC1420z0.GRANTED
            goto L40
        L3f:
            r5 = r7
        L40:
            if (r5 == 0) goto L45
            r0.put(r4, r5)
        L45:
            int r3 = r3 + 1
            goto Ld
        L48:
            g3.C0 r9 = new g3.C0
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C0.j(g3.C0):g3.C0");
    }

    public final C0 k(C0 c02) {
        EnumMap enumMap = new EnumMap(B0.class);
        for (B0 b02 : A0.STORAGE.f8977S) {
            EnumC1420z0 enumC1420z0 = (EnumC1420z0) this.f9017a.get(b02);
            if (enumC1420z0 == EnumC1420z0.UNINITIALIZED) {
                enumC1420z0 = (EnumC1420z0) c02.f9017a.get(b02);
            }
            if (enumC1420z0 != null) {
                enumMap.put((EnumMap) b02, (B0) enumC1420z0);
            }
        }
        return new C0(enumMap, this.f9018b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(a(this.f9018b));
        for (B0 b02 : A0.STORAGE.f8977S) {
            sb.append(",");
            sb.append(b02.f8999S);
            sb.append("=");
            EnumC1420z0 enumC1420z0 = (EnumC1420z0) this.f9017a.get(b02);
            if (enumC1420z0 == null) {
                enumC1420z0 = EnumC1420z0.UNINITIALIZED;
            }
            sb.append(enumC1420z0);
        }
        return sb.toString();
    }

    public C0(EnumMap enumMap, int i5) {
        EnumMap enumMap2 = new EnumMap(B0.class);
        this.f9017a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f9018b = i5;
    }
}
