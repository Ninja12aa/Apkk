package com.medallia.digital.mobilesdk;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2515d4 {

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d4$a */
    public enum a {
        CONFIGURATION_UUID,
        OCQ_UUID,
        C_UUID
    }

    private static String a(String str) {
        try {
            if (V.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getOcqCUuidUrlPrefix() != null) {
                return V.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getOcqCUuidUrlPrefix().concat(str);
            }
            return null;
        } catch (Exception unused) {
            J1.c("Cannot get ocqCuuidUrlPrefix from Configuration");
            return null;
        }
    }

    public static void a(a aVar) {
        C2638z3.a aVarD = d(aVar);
        C2638z3.a aVarE = e(aVar);
        if (aVarD != null) {
            C2638z3.b().b(aVarD, (String) null);
        }
        if (aVarE != null) {
            C2638z3.b().b(aVarE, (String) null);
        }
    }

    public static boolean a(a aVar, String str) {
        if (str == null) {
            return false;
        }
        String strB = b(aVar);
        if (strB == null) {
            J1.e("New UUID is not equal to previous using remote " + aVar.toString());
            return false;
        }
        if (strB.equals(str)) {
            J1.b("Uuid is equal -> using local " + aVar.toString());
            return true;
        }
        J1.e("New UUID is not equal to previous using remote " + aVar.toString());
        return false;
    }

    public static String b(a aVar) {
        C2638z3.a aVarD = d(aVar);
        if (aVarD != null) {
            return C2638z3.b().a(aVarD, (String) null);
        }
        return null;
    }

    public static void b(a aVar, String str) {
        C2638z3.a aVarD = d(aVar);
        if (aVarD != null) {
            C2638z3.b().b(aVarD, str);
        }
    }

    public static String c(a aVar) {
        C2638z3.a aVarE = e(aVar);
        if (aVarE != null) {
            return C2638z3.b().a(aVarE, (String) null);
        }
        return null;
    }

    public static void c(a aVar, String str) {
        C2638z3.a aVarE = e(aVar);
        if (aVarE != null) {
            if (a.C_UUID.equals(aVar)) {
                str = a(str);
            }
            C2638z3.b().b(aVarE, str);
        }
    }

    private static C2638z3.a d(a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return C2638z3.a.UUID;
        }
        if (iOrdinal == 1) {
            return C2638z3.a.OCQ_UUID;
        }
        if (iOrdinal == 2) {
            return C2638z3.a.C_UUID;
        }
        J1.b("couldn't find UUID Key for: " + aVar);
        return null;
    }

    private static C2638z3.a e(a aVar) {
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return C2638z3.a.UUID_URL;
            }
            if (iOrdinal == 2) {
                return C2638z3.a.OCQ_UUID_URL;
            }
        }
        StringBuilder sb2 = new StringBuilder("couldn't find UUID Url Key for: ");
        sb2.append(aVar != null ? aVar.toString() : "null");
        J1.b(sb2.toString());
        return null;
    }
}
