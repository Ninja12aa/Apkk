package I8;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import okhttp3.internal.http2.Http2;
import org.json.JSONObject;

/* JADX INFO: renamed from: I8.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0645m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C0645m f3054b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3055a;

    static {
        new HashMap();
    }

    public static C0645m a() {
        C0645m c0645m;
        synchronized (C0645m.class) {
            try {
                if (f3054b == null) {
                    f3054b = new C0645m();
                }
                c0645m = f3054b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0645m;
    }

    public static void c(String str, int i10, String str2, JSONObject jSONObject) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (2 == i10) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                jCurrentTimeMillis = simpleDateFormat.parse(simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis))).getTime();
            } catch (ParseException unused) {
                W.f("hmsSdk/stringUtil", "getMillisOfDate(): Time conversion Exception !");
                jCurrentTimeMillis = 0;
            }
        }
        C0636d.f3031b.a(new C0634b(str2, jSONObject, str, AbstractC0635c.c(i10), jCurrentTimeMillis));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void b(Context context) {
        String str;
        String str2;
        this.f3055a = context;
        if (context == null) {
            str = "";
        } else {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), Http2.INITIAL_MAX_FRAME_SIZE);
                if (packageInfo != null) {
                    str = packageInfo.versionName;
                } else {
                    str = "";
                }
            } catch (PackageManager.NameNotFoundException unused) {
                W.f("hmsSdk", "getVersion(): The package name is not correct!");
            }
        }
        Q.a().f3002a.f3069d = str;
        if (M.f2981c.a()) {
            String strB = C0642j.b(context, "global_v2", "app_ver");
            C0642j.e(context, "global_v2", "app_ver", str);
            Q.a().f3002a.getClass();
            if (TextUtils.isEmpty(strB)) {
                str2 = "app ver is first save!";
            } else if (!strB.equals(str)) {
                W.c("hmsSdk", "the appVers are different!");
                a().d("", "alltype", strB);
            }
            Q.a().f3002a.f3066a = J.b();
        }
        str2 = "userManager.isUserUnlocked() == false";
        W.c("hmsSdk", str2);
        Q.a().f3002a.f3066a = J.b();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    public final void d(String str, String str2, String str3) {
        String str4;
        NetworkInfo activeNetworkInfo;
        Context context = this.f3055a;
        if (context == null) {
            W.e("hmsSdk", "onReport() null context or SDK was not init.");
            return;
        }
        int[] iArr = O.f2986a;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            try {
                W.b("hmsSdk", "cannot get network state, ensure permission android.permission.ACCESS_NETWORK_STATE in the manifest: " + th.getMessage());
            } catch (Throwable unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            str4 = "none";
        } else if (Arrays.binarySearch(O.f2986a, activeNetworkInfo.getType()) != -1) {
            str4 = "WIFI";
        } else if (Arrays.binarySearch(O.f2987b, activeNetworkInfo.getType()) != -1) {
            int subtype = activeNetworkInfo.getSubtype();
            O.a aVar = O.f2988c;
            String str5 = aVar.containsKey(Integer.valueOf(subtype)) ? aVar.get(Integer.valueOf(subtype)) : SystemUtils.UNKNOWN;
            if (!SystemUtils.UNKNOWN.equals(str5)) {
                str4 = str5;
            } else if (subtype == 16) {
                str4 = "2G";
            } else if (subtype != 17) {
                str4 = SystemUtils.UNKNOWN;
            } else {
                str4 = "3G";
            }
        } else {
            str4 = SystemUtils.UNKNOWN;
        }
        AbstractC0635c.r(str, str2);
        if (SystemUtils.UNKNOWN.equals(str4) || "none".equals(str4) || "2G".equals(str4)) {
            W.e("hmsSdk", "The network is bad.");
        } else {
            C0636d.f3031b.a(new V(str, str2, str3));
        }
    }
}
