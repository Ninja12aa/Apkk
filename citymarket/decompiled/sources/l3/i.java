package l3;

import android.content.Context;
import com.appsflyer.AppsFlyerProperties;
import e3.f0;
import e3.z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import u3.g0;
import x3.v;
import x3.y;

/* loaded from: classes.dex */
public abstract class i {
    public static String a(String str) {
        return j(str) ? str.substring(37) : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4 A[Catch: all -> 0x006f, FileNotFoundException -> 0x0071, TRY_LEAVE, TryCatch #1 {FileNotFoundException -> 0x0071, blocks: (B:5:0x0062, B:8:0x006a, B:10:0x0075, B:12:0x0098, B:14:0x00a4, B:25:0x0085, B:27:0x0093), top: B:4:0x0062, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd A[Catch: all -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x006f, blocks: (B:5:0x0062, B:8:0x006a, B:10:0x0075, B:12:0x0098, B:14:0x00a4, B:25:0x0085, B:27:0x0093, B:30:0x00bd), top: B:4:0x0062, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static t3.b b(Context context, String str, z zVar, boolean z10) {
        InputStream openFileInput;
        String str2 = zVar.getName() + str;
        y yVar = new y(g0.f34470o.d(zVar).d("DOWNLOADED_ZIP_VERSION", ""));
        y yVar2 = new y(zVar.o() + "." + zVar.p());
        InputStream e10 = zVar.E() ? e(context, v.i(str).replace('.', '_')) : null;
        try {
            try {
                if (!yVar.c(yVar2)) {
                    if (e10 == null) {
                        e10 = e(context, v.i(str).replace('.', '_'));
                    }
                    if (e10 == null) {
                        openFileInput = context.openFileInput(str2);
                        e10 = openFileInput;
                    }
                    String G = g0.f34473r.G(e10);
                    if (v.d(G)) {
                    }
                    if (e10 != null) {
                    }
                    return r4;
                }
                if (e10 == null) {
                    e10 = context.openFileInput(str2);
                }
                if (e10 == null) {
                    openFileInput = e(context, v.i(str).replace('.', '_'));
                    e10 = openFileInput;
                }
                String G2 = g0.f34473r.G(e10);
                t3.b c10 = v.d(G2) ? g0.f34472q.c(G2) : null;
                if (e10 != null) {
                    try {
                        e10.close();
                    } catch (IOException e11) {
                        g0.f34465j.t("MetadataLoader", e11.getMessage());
                    }
                }
                return c10;
            } catch (FileNotFoundException unused) {
                if (!z10) {
                }
                if (e10 != null) {
                }
                return null;
            }
            if (!z10) {
                g0.f34465j.t("MetadataLoader", "File not found: " + str2);
            }
            if (e10 != null) {
                try {
                    e10.close();
                } catch (IOException e12) {
                    g0.f34465j.t("MetadataLoader", e12.getMessage());
                }
            }
            return null;
        } catch (Throwable th) {
            if (e10 != null) {
                try {
                    e10.close();
                } catch (IOException e13) {
                    g0.f34465j.t("MetadataLoader", e13.getMessage());
                }
            }
            throw th;
        }
    }

    public static t3.b c(Context context, String str) {
        return d(context, str, g0.f34456a.get(), false);
    }

    public static t3.b d(Context context, String str, z zVar, boolean z10) {
        if (!zVar.Z()) {
            return b(context, str, zVar, z10);
        }
        zVar.a();
        return f(str, null, z10);
    }

    public static InputStream e(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "raw", context.getPackageName());
        if (identifier != 0) {
            return context.getResources().openRawResource(identifier);
        }
        return null;
    }

    public static t3.b f(String str, a5.a aVar, boolean z10) {
        throw null;
    }

    public static String g(String str) {
        return a(str);
    }

    public static String h(z zVar) {
        if (zVar.Z()) {
            throw null;
        }
        return "Metadata-" + zVar.getName() + "-" + zVar.e() + "-";
    }

    public static boolean i(Context context) {
        return context.getResources().getIdentifier(AppsFlyerProperties.APP_ID, "raw", context.getPackageName()) != 0;
    }

    private static boolean j(String str) {
        return str != null && str.length() > 36 && v.i(str.substring(0, 36)).matches("[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}");
    }

    public abstract f0 k(Context context, String str);
}
