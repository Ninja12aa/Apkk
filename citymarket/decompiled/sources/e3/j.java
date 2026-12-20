package e3;

import com.genexus.android.websockets.WebSocketClient;

/* loaded from: classes.dex */
abstract class j {
    private static boolean a(t3.b bVar, String str) {
        return u3.g0.f34473r.y(c(bVar, str), false);
    }

    public static void b(h hVar, t3.b bVar) {
        hVar.h1(a(bVar, "isCollection"));
        if (!hVar.d()) {
            hVar.h1(a(bVar, "IsCollection"));
        }
        String g10 = l3.i.g(c(bVar, "Domain"));
        String c10 = c(bVar, "Type");
        Object c11 = c(bVar, "TypeName");
        if (c10.equalsIgnoreCase("gx_sdt") || c10.equalsIgnoreCase("gx_buscomp") || c10.equalsIgnoreCase("gx_usrdeftyp") || c10.equalsIgnoreCase("gx_buscomp_level")) {
            hVar.b("Type", c10);
            hVar.b("TypeName", c11);
        } else {
            hVar.b("Type", c10);
            hVar.b("Length", d(bVar, "Length", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
            hVar.b("Decimals", d(bVar, "Decimals", WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED));
            hVar.b("Signed", c(bVar, "Signed"));
            hVar.b("InputPicture", d(bVar, "picture", ""));
            hVar.b("IsPassword", c(bVar, "isPassword"));
            if (u3.g0.f34473r.i(g10)) {
                hVar.b("Domain", g10);
            }
            String c12 = c(bVar, "MaximumUploadSize");
            if (u3.g0.f34473r.i(c12)) {
                hVar.b("MaximumUploadSize", c12);
            }
        }
        hVar.g1(f3.c.a(hVar.z0()));
    }

    private static String c(t3.b bVar, String str) {
        String l10 = bVar.l(str);
        if (x3.v.d(l10)) {
            return l10;
        }
        return bVar.l("@" + str);
    }

    private static String d(t3.b bVar, String str, String str2) {
        String c10 = c(bVar, str);
        return !x3.v.d(c10) ? str2 : c10;
    }
}
