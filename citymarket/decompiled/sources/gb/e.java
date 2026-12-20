package gb;

import android.util.Log;
import ha.r;
import ha.t;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import o9.f0;
import org.apache.commons.io.IOUtils;
import va.z;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    private static final Map f28229b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f28230c = new e();

    /* renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArraySet f28228a = new CopyOnWriteArraySet();

    static {
        Map l10;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = z.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        String name2 = z.class.getName();
        aa.k.e(name2, "OkHttpClient::class.java.name");
        linkedHashMap.put(name2, "okhttp.OkHttpClient");
        String name3 = db.e.class.getName();
        aa.k.e(name3, "Http2::class.java.name");
        linkedHashMap.put(name3, "okhttp.Http2");
        String name4 = za.e.class.getName();
        aa.k.e(name4, "TaskRunner::class.java.name");
        linkedHashMap.put(name4, "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        l10 = f0.l(linkedHashMap);
        f28229b = l10;
    }

    private e() {
    }

    private final void c(String str, String str2) {
        Logger logger = Logger.getLogger(str);
        if (f28228a.add(logger)) {
            aa.k.e(logger, "logger");
            logger.setUseParentHandlers(false);
            logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
            logger.addHandler(f.f28231a);
        }
    }

    private final String d(String str) {
        String H0;
        String str2 = (String) f28229b.get(str);
        if (str2 != null) {
            return str2;
        }
        H0 = t.H0(str, 23);
        return H0;
    }

    public final void a(String str, int i10, String str2, Throwable th) {
        int min;
        aa.k.f(str, "loggerName");
        aa.k.f(str2, "message");
        String d10 = d(str);
        if (Log.isLoggable(d10, i10)) {
            if (th != null) {
                str2 = str2 + IOUtils.LINE_SEPARATOR_UNIX + Log.getStackTraceString(th);
            }
            int length = str2.length();
            int i11 = 0;
            while (i11 < length) {
                int Q = r.Q(str2, '\n', i11, false, 4, null);
                if (Q == -1) {
                    Q = length;
                }
                while (true) {
                    min = Math.min(Q, i11 + 4000);
                    String substring = str2.substring(i11, min);
                    aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i10, d10, substring);
                    if (min >= Q) {
                        break;
                    } else {
                        i11 = min;
                    }
                }
                i11 = min + 1;
            }
        }
    }

    public final void b() {
        for (Map.Entry entry : f28229b.entrySet()) {
            c((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
