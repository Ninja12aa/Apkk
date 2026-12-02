package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final h f8294b = new h(null, null);

    /* renamed from: a, reason: collision with root package name */
    private final EnumMap f8295a;

    public h(Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(g.class);
        this.f8295a = enumMap;
        enumMap.put((EnumMap) g.AD_STORAGE, (g) bool);
        enumMap.put((EnumMap) g.ANALYTICS_STORAGE, (g) bool2);
    }

    public static h a(Bundle bundle) {
        if (bundle == null) {
            return f8294b;
        }
        EnumMap enumMap = new EnumMap(g.class);
        for (g gVar : g.values()) {
            enumMap.put((EnumMap) gVar, (g) n(bundle.getString(gVar.f8273b)));
        }
        return new h(enumMap);
    }

    public static h b(String str) {
        EnumMap enumMap = new EnumMap(g.class);
        if (str != null) {
            int i6 = 0;
            while (true) {
                g[] gVarArr = g.f8271g;
                int length = gVarArr.length;
                if (i6 >= 2) {
                    break;
                }
                g gVar = gVarArr[i6];
                int i7 = i6 + 2;
                if (i7 < str.length()) {
                    char charAt = str.charAt(i7);
                    Boolean bool = null;
                    if (charAt != '-') {
                        if (charAt != '0') {
                            if (charAt == '1') {
                                bool = Boolean.TRUE;
                            }
                        } else {
                            bool = Boolean.FALSE;
                        }
                    }
                    enumMap.put((EnumMap) gVar, (g) bool);
                }
                i6++;
            }
        }
        return new h(enumMap);
    }

    public static String g(Bundle bundle) {
        String string;
        for (g gVar : g.values()) {
            if (bundle.containsKey(gVar.f8273b) && (string = bundle.getString(gVar.f8273b)) != null && n(string) == null) {
                return string;
            }
        }
        return null;
    }

    public static boolean j(int i6, int i7) {
        if (i6 <= i7) {
            return true;
        }
        return false;
    }

    static final int m(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        if (bool.booleanValue()) {
            return 1;
        }
        return 2;
    }

    private static Boolean n(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (!str.equals("denied")) {
            return null;
        }
        return Boolean.FALSE;
    }

    public final h c(h hVar) {
        boolean z6;
        EnumMap enumMap = new EnumMap(g.class);
        for (g gVar : g.values()) {
            Boolean bool = (Boolean) this.f8295a.get(gVar);
            Boolean bool2 = (Boolean) hVar.f8295a.get(gVar);
            if (bool == null) {
                bool = bool2;
            } else if (bool2 != null) {
                if (bool.booleanValue() && bool2.booleanValue()) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                bool = Boolean.valueOf(z6);
            }
            enumMap.put((EnumMap) gVar, (g) bool);
        }
        return new h(enumMap);
    }

    public final h d(h hVar) {
        EnumMap enumMap = new EnumMap(g.class);
        for (g gVar : g.values()) {
            Boolean bool = (Boolean) this.f8295a.get(gVar);
            if (bool == null) {
                bool = (Boolean) hVar.f8295a.get(gVar);
            }
            enumMap.put((EnumMap) gVar, (g) bool);
        }
        return new h(enumMap);
    }

    public final Boolean e() {
        return (Boolean) this.f8295a.get(g.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        for (g gVar : g.values()) {
            if (m((Boolean) this.f8295a.get(gVar)) != m((Boolean) hVar.f8295a.get(gVar))) {
                return false;
            }
        }
        return true;
    }

    public final Boolean f() {
        return (Boolean) this.f8295a.get(g.ANALYTICS_STORAGE);
    }

    public final String h() {
        char c7;
        StringBuilder sb = new StringBuilder("G1");
        g[] gVarArr = g.f8271g;
        int length = gVarArr.length;
        for (int i6 = 0; i6 < 2; i6++) {
            Boolean bool = (Boolean) this.f8295a.get(gVarArr[i6]);
            if (bool == null) {
                c7 = '-';
            } else if (bool.booleanValue()) {
                c7 = '1';
            } else {
                c7 = '0';
            }
            sb.append(c7);
        }
        return sb.toString();
    }

    public final int hashCode() {
        Iterator it = this.f8295a.values().iterator();
        int i6 = 17;
        while (it.hasNext()) {
            i6 = (i6 * 31) + m((Boolean) it.next());
        }
        return i6;
    }

    public final boolean i(g gVar) {
        Boolean bool = (Boolean) this.f8295a.get(gVar);
        if (bool != null && !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean k(h hVar) {
        return l(hVar, (g[]) this.f8295a.keySet().toArray(new g[0]));
    }

    public final boolean l(h hVar, g... gVarArr) {
        for (g gVar : gVarArr) {
            Boolean bool = (Boolean) this.f8295a.get(gVar);
            Boolean bool2 = (Boolean) hVar.f8295a.get(gVar);
            Boolean bool3 = Boolean.FALSE;
            if (bool == bool3 && bool2 != bool3) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("settings: ");
        g[] values = g.values();
        int length = values.length;
        for (int i6 = 0; i6 < length; i6++) {
            g gVar = values[i6];
            if (i6 != 0) {
                sb.append(", ");
            }
            sb.append(gVar.name());
            sb.append("=");
            Boolean bool = (Boolean) this.f8295a.get(gVar);
            if (bool == null) {
                sb.append("uninitialized");
            } else {
                if (true != bool.booleanValue()) {
                    str = "denied";
                } else {
                    str = "granted";
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public h(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(g.class);
        this.f8295a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
