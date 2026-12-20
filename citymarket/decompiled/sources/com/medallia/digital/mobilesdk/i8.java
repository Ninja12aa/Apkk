package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.c7;

/* loaded from: classes3.dex */
class i8 {

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23679a;

        static {
            int[] iArr = new int[b.values().length];
            f23679a = iArr;
            try {
                iArr[b.CONFIGURATION_UUID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23679a[b.OCQ_UUID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23679a[b.C_UUID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected enum b {
        CONFIGURATION_UUID,
        OCQ_UUID,
        C_UUID
    }

    i8() {
    }

    private static String a(String str) {
        try {
            if (t0.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getOcqCUuidUrlPrefix() != null) {
                return t0.c().a().getSdkConfiguration().getMedalliaDigitalClientConfig().getOcqCUuidUrlPrefix().concat(str);
            }
            return null;
        } catch (Exception unused) {
            z3.c("Cannot get ocqCuuidUrlPrefix from Configuration");
            return null;
        }
    }

    protected static String b(b bVar) {
        c7.a d10 = d(bVar);
        if (d10 != null) {
            return c7.b().a(d10, (String) null);
        }
        return null;
    }

    protected static String c(b bVar) {
        c7.a e10 = e(bVar);
        if (e10 != null) {
            return c7.b().a(e10, (String) null);
        }
        return null;
    }

    private static c7.a d(b bVar) {
        int i10 = a.f23679a[bVar.ordinal()];
        if (i10 == 1) {
            return c7.a.UUID;
        }
        if (i10 == 2) {
            return c7.a.OCQ_UUID;
        }
        if (i10 == 3) {
            return c7.a.C_UUID;
        }
        z3.b("couldn't find UUID Key for: " + bVar.toString());
        return null;
    }

    private static c7.a e(b bVar) {
        if (bVar != null) {
            int i10 = a.f23679a[bVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return c7.a.UUID_URL;
            }
            if (i10 == 3) {
                return c7.a.OCQ_UUID_URL;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("couldn't find UUID Url Key for: ");
        sb2.append(bVar != null ? bVar.toString() : com.google.maps.android.BuildConfig.TRAVIS);
        z3.b(sb2.toString());
        return null;
    }

    protected static void a(b bVar) {
        c7.a d10 = d(bVar);
        c7.a e10 = e(bVar);
        if (d10 != null) {
            c7.b().b(d10, (String) null);
        }
        if (e10 != null) {
            c7.b().b(e10, (String) null);
        }
    }

    protected static void b(b bVar, String str) {
        c7.a d10 = d(bVar);
        if (d10 != null) {
            c7.b().b(d10, str);
        }
    }

    protected static void c(b bVar, String str) {
        c7.a e10 = e(bVar);
        if (e10 != null) {
            if (b.C_UUID.equals(bVar)) {
                str = a(str);
            }
            c7.b().b(e10, str);
        }
    }

    protected static boolean a(b bVar, String str) {
        StringBuilder sb2;
        if (str == null) {
            return false;
        }
        String b10 = b(bVar);
        if (b10 == null) {
            sb2 = new StringBuilder();
        } else {
            if (b10.equals(str)) {
                z3.b("Uuid is equal -> using local " + bVar.toString());
                return true;
            }
            sb2 = new StringBuilder();
        }
        sb2.append("New UUID is not equal to previous using remote ");
        sb2.append(bVar.toString());
        z3.e(sb2.toString());
        return false;
    }
}
