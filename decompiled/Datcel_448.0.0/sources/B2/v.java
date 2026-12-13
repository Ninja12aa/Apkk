package B2;

import J2.AbstractC0082i;
import a1.I;
import org.apache.tika.fork.ContentHandlerProxy;
import v0.C1371n;
import v0.C1372o;

/* loaded from: classes.dex */
public abstract /* synthetic */ class v {
    public static final boolean a(int i9) {
        return !G4.a.a();
    }

    public static final boolean b(int i9) {
        Boolean bool;
        if (G4.a.a()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception unused) {
                G4.a.f2438a.info("Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final String c(int i9) {
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            return "integrity_detect";
        }
        if (d4 == 1) {
            return "app_event_pred";
        }
        throw new B6.b();
    }

    public static final int d(int i9) {
        q2.s sVar = q2.s.f15565a;
        AbstractC0082i.k();
        return B.j.d(i9) + q2.s.f15573i;
    }

    public static final String e(int i9) {
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            return "MTML_INTEGRITY_DETECT";
        }
        if (d4 == 1) {
            return "MTML_APP_EVENT_PRED";
        }
        throw new B6.b();
    }

    public static /* synthetic */ boolean f(int i9) {
        switch (i9) {
            case 1:
                return true;
            case 2:
            case 3:
                return false;
            case 4:
            case 5:
                return true;
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String g(int i9) {
        if (i9 == 1) {
            return "success";
        }
        if (i9 == 2) {
            return "cancel";
        }
        if (i9 == 3) {
            return "error";
        }
        throw null;
    }

    public static /* synthetic */ String h(int i9) {
        if (i9 == 1) {
            return null;
        }
        if (i9 == 2) {
            return "only_me";
        }
        if (i9 == 3) {
            return "friends";
        }
        if (i9 == 4) {
            return "everyone";
        }
        throw null;
    }

    public static /* synthetic */ String i(int i9) {
        if (i9 == 1) {
            return "facebook";
        }
        if (i9 == 2) {
            return "instagram";
        }
        throw null;
    }

    public static String j(int i9, int i10, String str) {
        return str.substring(i10, str.length() - i9);
    }

    public static String k(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String l(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String m(StringBuilder sb, int i9, String str) {
        sb.append(i9);
        sb.append(str);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder o(String str, int i9, String str2, int i10, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i9);
        sb.append(str2);
        sb.append(i10);
        sb.append(str3);
        return sb;
    }

    public static void p(C1371n c1371n, I i9) {
        i9.c(new C1372o(c1371n));
    }

    public static /* synthetic */ String q(int i9) {
        switch (i9) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String r(int i9) {
        if (i9 == 1) {
            return "surface";
        }
        if (i9 == 2) {
            return "texture";
        }
        if (i9 == 3) {
            return "image";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i9) {
        if (i9 == 1) {
            return "opaque";
        }
        if (i9 == 2) {
            return "transparent";
        }
        throw null;
    }

    public static /* synthetic */ String t(int i9) {
        if (i9 == 1) {
            return "S256";
        }
        if (i9 == 2) {
            return "PLAIN";
        }
        throw null;
    }

    public static /* synthetic */ String u(int i9) {
        if (i9 == 1) {
            return "NONE";
        }
        if (i9 == 2) {
            return "ONLY_ME";
        }
        if (i9 == 3) {
            return "FRIENDS";
        }
        if (i9 == 4) {
            return "EVERYONE";
        }
        throw null;
    }

    public static /* synthetic */ String v(int i9) {
        switch (i9) {
            case 1:
                return "NATIVE_WITH_FALLBACK";
            case 2:
                return "NATIVE_ONLY";
            case 3:
                return "KATANA_ONLY";
            case 4:
                return "WEB_ONLY";
            case 5:
                return "DIALOG_ONLY";
            case 6:
                return "DEVICE_AUTH";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int w(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("surface")) {
            return 1;
        }
        if (str.equals("texture")) {
            return 2;
        }
        if (str.equals("image")) {
            return 3;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.RenderMode.".concat(str));
    }

    public static /* synthetic */ int x(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("opaque")) {
            return 1;
        }
        if (str.equals("transparent")) {
            return 2;
        }
        throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.TransparencyMode.".concat(str));
    }
}
