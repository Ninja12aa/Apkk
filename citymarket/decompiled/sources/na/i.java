package na;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Point;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.location.places.Place;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qa.g;

/* loaded from: classes3.dex */
final class i extends h {
    private JSONObject A;
    private JSONObject B;
    private JSONObject C;
    private JSONArray D;
    private JSONObject E;
    private JSONArray F;
    private qa.p G;

    /* renamed from: c, reason: collision with root package name */
    private String f31805c;

    /* renamed from: d, reason: collision with root package name */
    private String f31806d;

    /* renamed from: e, reason: collision with root package name */
    private String f31807e;

    /* renamed from: f, reason: collision with root package name */
    private String f31808f;

    /* renamed from: g, reason: collision with root package name */
    private String f31809g;

    /* renamed from: h, reason: collision with root package name */
    private String f31810h;

    /* renamed from: i, reason: collision with root package name */
    private String f31811i;

    /* renamed from: j, reason: collision with root package name */
    private String f31812j;

    /* renamed from: k, reason: collision with root package name */
    private String f31813k;

    /* renamed from: l, reason: collision with root package name */
    private String f31814l;

    /* renamed from: m, reason: collision with root package name */
    private String f31815m;

    /* renamed from: n, reason: collision with root package name */
    private String f31816n;

    /* renamed from: o, reason: collision with root package name */
    private String f31817o;

    /* renamed from: p, reason: collision with root package name */
    private String f31818p;

    /* renamed from: q, reason: collision with root package name */
    private int f31819q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f31820r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f31821s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f31822t;

    /* renamed from: u, reason: collision with root package name */
    private String f31823u;

    /* renamed from: v, reason: collision with root package name */
    private long f31824v = -1;

    /* renamed from: w, reason: collision with root package name */
    private long f31825w = -1;

    /* renamed from: x, reason: collision with root package name */
    private long f31826x = -1;

    /* renamed from: y, reason: collision with root package name */
    private JSONObject f31827y;

    /* renamed from: z, reason: collision with root package name */
    private JSONObject f31828z;

    class a implements FileFilter {
        a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    static final class b {
        static boolean a() {
            return b() || c() || d() || e() || f() || g() || h() || i();
        }

        private static boolean b() {
            String str = Build.MANUFACTURER;
            return str.equals("unknown") || str.equals("Genymotion") || str.contains("AndyOS");
        }

        private static boolean c() {
            String str = Build.BRAND;
            return str.equals("generic") || str.equals("generic_x86") || str.equals("Android") || str.equals("AndyOS");
        }

        private static boolean d() {
            String str = Build.DEVICE;
            return str.equals("AndyOSX") || str.equals("Droid4X") || str.equals("generic") || str.equals("generic_x86") || str.equals("vbox86p");
        }

        private static boolean e() {
            String str = Build.HARDWARE;
            return str.equals("goldfish") || str.equals("vbox86") || str.equals("andy");
        }

        private static boolean f() {
            String str = Build.MODEL;
            return str.equals("sdk") || str.equals("google_sdk") || str.equals("Android SDK built for x86");
        }

        private static boolean g() {
            return Build.FINGERPRINT.startsWith("generic");
        }

        private static boolean h() {
            String str = Build.PRODUCT;
            return str.matches(".*_?sdk_?.*") || str.equals("vbox86p") || str.equals("Genymotion") || str.equals("Driod4X") || str.equals("AndyOSX");
        }

        private static boolean i() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.getExternalStorageDirectory().toString());
            char c10 = File.separatorChar;
            sb2.append(c10);
            sb2.append("windows");
            sb2.append(c10);
            sb2.append("BstSharedFolder");
            return new File(sb2.toString()).exists();
        }
    }

    static final class c {

        /* renamed from: a, reason: collision with root package name */
        private static int f31830a = 7;

        /* renamed from: b, reason: collision with root package name */
        private static Boolean[] f31831b;

        private static boolean a() {
            try {
                return new File(f("suFileName")).exists();
            } catch (Exception e10) {
                pa.a.b(c.class, 3, e10);
                return false;
            }
        }

        static boolean b(Context context) {
            String e10 = e(context);
            if (e10 != null) {
                return e10.contains(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            }
            return false;
        }

        private static boolean c(Context context, List list) {
            PackageManager packageManager = context.getPackageManager();
            Iterator it = list.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    packageManager.getPackageInfo(str, 0);
                    pa.a.a(c.class, 3, str + " ROOT management app detected!");
                    z10 = true;
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            return z10;
        }

        private static boolean d(String str) {
            boolean z10 = false;
            for (String str2 : g.a.f33037c) {
                String str3 = str2 + str;
                if (new File(str2, str).exists()) {
                    pa.a.a(c.class, 3, str3 + " binary detected!");
                    z10 = true;
                }
            }
            return z10;
        }

        static String e(Context context) {
            boolean g10;
            String str;
            if (f31831b == null) {
                f31831b = new Boolean[f31830a];
                for (int i10 = 0; i10 < f31830a; i10++) {
                    switch (i10) {
                        case 0:
                            g10 = g();
                            continue;
                        case 1:
                            g10 = a();
                            continue;
                        case 2:
                            g10 = h();
                            continue;
                        case 3:
                            g10 = i(context);
                            continue;
                        case 4:
                            str = "su";
                            break;
                        case 5:
                            str = "busybox";
                            break;
                        case 6:
                            str = "magisk";
                            break;
                        default:
                            g10 = false;
                            continue;
                    }
                    g10 = d(str);
                    f31831b[i10] = Boolean.valueOf(g10);
                }
            }
            return g.e(f31831b);
        }

        private static String f(String str) {
            Properties properties = new Properties();
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream("suFileName=/system/xbin/su\nsuperUserApk=/system/app/Superuser.apk\nemptyIp=0.0.0.0".getBytes("UTF-8"));
            try {
                try {
                    properties.load(byteArrayInputStream);
                } catch (Exception e10) {
                    pa.a.b(c.class, 3, e10);
                }
                return properties.getProperty(str);
            } finally {
                byteArrayInputStream.close();
            }
        }

        private static boolean g() {
            String str = Build.TAGS;
            return str != null && str.contains("test-keys");
        }

        private static boolean h() {
            try {
                return new File(f("superUserApk")).exists();
            } catch (Exception e10) {
                pa.a.b(c.class, 3, e10);
                return false;
            }
        }

        private static boolean i(Context context) {
            return c(context, new ArrayList(Arrays.asList(g.a.f33035a)));
        }
    }

    private JSONObject A() {
        JSONObject jSONObject = new JSONObject();
        long u10 = u(Environment.getDataDirectory().getPath());
        try {
            jSONObject.put("total_sd", b(Long.valueOf(a(601))));
            jSONObject.put("total_ud", b(Long.valueOf(u10)));
        } catch (JSONException e10) {
            pa.a.b(i.class, 3, e10);
        }
        return jSONObject;
    }

    private String B(Context context) {
        WifiInfo connectionInfo = i(context, "android.permission.ACCESS_WIFI_STATE") ? ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo() : null;
        if (connectionInfo == null) {
            return null;
        }
        return connectionInfo.getMacAddress();
    }

    private JSONObject C() {
        JSONObject jSONObject = new JSONObject();
        try {
            int t10 = t(3);
            int t11 = t(2);
            int t12 = t(1);
            jSONObject.put("minFreq", b(Integer.valueOf(t11)));
            jSONObject.put("maxFreq", b(Integer.valueOf(t12)));
            jSONObject.put("cores", b(Integer.valueOf(t10)));
        } catch (JSONException e10) {
            pa.a.b(i.class, 3, e10);
        }
        return jSONObject;
    }

    private String D(Context context) {
        return g.b(context);
    }

    private JSONObject E() {
        JSONObject jSONObject = new JSONObject();
        try {
            String property = System.getProperty("os.name");
            String property2 = System.getProperty("os.version");
            Object[] objArr = new Object[2];
            if (TextUtils.isEmpty(property)) {
                property = "";
            }
            objArr[0] = property;
            if (TextUtils.isEmpty(property2)) {
                property2 = "";
            }
            objArr[1] = property2;
            String format = String.format("%s %s", objArr);
            if (!TextUtils.isEmpty(format)) {
                jSONObject.put("version", b(format.trim()));
            }
            jSONObject.put("board", b(Build.BOARD));
            jSONObject.put("bootloader", b(Build.BOOTLOADER));
            jSONObject.put("cpu_abi1", b(Build.CPU_ABI));
            jSONObject.put(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, b(Build.DISPLAY));
            jSONObject.put("radio", b(Build.getRadioVersion()));
            jSONObject.put("fingerprint", b(Build.FINGERPRINT));
            jSONObject.put("hardware", b(Build.HARDWARE));
            jSONObject.put("manufacturer", b(Build.MANUFACTURER));
            jSONObject.put("product", b(Build.PRODUCT));
            jSONObject.put("time", b(Long.valueOf(Build.TIME)));
        } catch (JSONException e10) {
            pa.a.b(i.class, 3, e10);
        }
        return jSONObject;
    }

    private long F(Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private long G(Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
    }

    private JSONObject H(Context context) {
        int i10;
        float f10;
        float f11;
        int i11;
        int i12;
        float f12;
        float f13;
        JSONObject jSONObject = new JSONObject();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            i10 = point.x;
            i11 = point.y;
            f10 = displayMetrics.density;
            i12 = displayMetrics.densityDpi;
            f12 = displayMetrics.scaledDensity;
            f13 = displayMetrics.xdpi;
            f11 = displayMetrics.ydpi;
        } else {
            i10 = 12345;
            f10 = 12345.0f;
            f11 = 12345.0f;
            i11 = 12345;
            i12 = 12345;
            f12 = 12345.0f;
            f13 = 12345.0f;
        }
        try {
            jSONObject.put("width", b(Integer.valueOf(i10)));
            jSONObject.put("height", b(Integer.valueOf(i11)));
            jSONObject.put("density", b(Float.valueOf(f10)));
            jSONObject.put("densityDpi", b(Integer.valueOf(i12)));
            jSONObject.put("scale", b(Float.valueOf(f12)));
            jSONObject.put("xdpi", b(Float.valueOf(f13)));
            jSONObject.put("ydpi", b(Float.valueOf(f11)));
        } catch (Exception e10) {
            pa.a.b(i.class, 3, e10);
        }
        return jSONObject;
    }

    private JSONObject I(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dua", b(WebSettings.getDefaultUserAgent(context)));
        } catch (Exception e10) {
            pa.a.b(i.class, 3, e10);
        }
        return jSONObject;
    }

    private JSONArray q(e eVar) {
        try {
            JSONArray jSONArray = new JSONArray();
            SensorManager sensorManager = (SensorManager) eVar.b().getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(1);
            Sensor defaultSensor2 = sensorManager.getDefaultSensor(4);
            Sensor defaultSensor3 = sensorManager.getDefaultSensor(2);
            if (defaultSensor != null) {
                JSONObject h10 = g.h(defaultSensor);
                h10.put("t", "ac");
                jSONArray.put(h10);
            }
            if (defaultSensor2 != null) {
                JSONObject h11 = g.h(defaultSensor2);
                h11.put("t", "gy");
                jSONArray.put(h11);
            }
            if (defaultSensor3 != null) {
                JSONObject h12 = g.h(defaultSensor3);
                h12.put("t", "mg");
                jSONArray.put(h12);
            }
            return jSONArray;
        } catch (Exception e10) {
            pa.a.b(i.class, 3, e10);
            return null;
        }
    }

    private int t(int i10) {
        int i11;
        File[] listFiles = new File("/sys/devices/system/cpu/").listFiles(new a());
        if (i10 == 3) {
            i11 = listFiles.length;
        } else {
            int i12 = 0;
            if (i10 == 2) {
                int length = listFiles.length;
                int i13 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                while (i12 < length) {
                    String c10 = oa.b.c(new File(listFiles[i12].getPath() + "/cpufreq/cpuinfo_min_freq"));
                    if (c10 != null && !c10.equals("-403")) {
                        int parseInt = Integer.parseInt(c10);
                        if (parseInt < i13) {
                            i13 = parseInt;
                        }
                        i12++;
                    }
                    i11 = -403;
                    break;
                }
                i11 = i13;
            } else if (i10 == 1) {
                for (File file : listFiles) {
                    File file2 = new File(file.getPath() + "/cpufreq/cpuinfo_max_freq");
                    String c11 = oa.b.c(file2);
                    if (c11 != null && !c11.equals("-403")) {
                        int parseInt2 = Integer.parseInt(oa.b.c(file2));
                        if (parseInt2 > i12) {
                            i12 = parseInt2;
                        }
                    }
                    i11 = -403;
                    break;
                }
                i11 = i12;
            } else {
                i11 = 12345;
            }
        }
        if (i11 == 0 || i11 == Integer.MAX_VALUE) {
            return 12345;
        }
        return i11;
    }

    private long u(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSize() * statFs.getBlockCount();
    }

    private String w(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerAG", 0);
        String string = sharedPreferences.getString("RiskManagerAG", "");
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (str == null || str.equals(string)) {
            if (!string.equals("")) {
                return string;
            }
            str = g.d(true);
        }
        edit.putString("RiskManagerAG", str);
        edit.apply();
        return str;
    }

    private long x() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getBlockSize() * statFs.getBlockCount();
    }

    private String y(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    private String z(Context context) {
        Uri uri;
        try {
            uri = Uri.parse("content://com.google.android.gsf.gservices");
        } catch (Exception unused) {
            uri = null;
        }
        if (uri == null || !i(context, "com.google.android.providers.gsf.permission.READ_GSERVICES")) {
            return null;
        }
        Cursor query = context.getContentResolver().query(uri, null, null, new String[]{"android_id"}, null);
        try {
            if (query == null) {
                return null;
            }
            if (query.moveToFirst() && query.getColumnCount() >= 2) {
                return Long.toHexString(Long.parseLong(query.getString(1)));
            }
            return null;
        } catch (NumberFormatException e10) {
            pa.a.b(i.class, 3, e10);
            return null;
        } finally {
            query.close();
        }
    }

    @Override // na.h
    public JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_guid", this.f31805c);
            jSONObject.put("app_id", this.f31806d);
            jSONObject.put("android_id", this.f31811i);
            jSONObject.put("app_version", this.f31807e);
            long j10 = this.f31825w;
            Long l10 = null;
            jSONObject.put("app_first_install_time", j10 == -1 ? null : Long.valueOf(j10));
            long j11 = this.f31826x;
            jSONObject.put("app_last_update_time", j11 == -1 ? null : Long.valueOf(j11));
            jSONObject.put("conf_url", this.f31817o);
            jSONObject.put("comp_version", this.f31818p);
            jSONObject.put("device_model", this.f31808f);
            jSONObject.put("device_name", this.f31809g);
            jSONObject.put("gsf_id", this.f31812j);
            jSONObject.put("is_emulator", this.f31821s);
            jSONObject.put("is_rooted", this.f31822t);
            jSONObject.put("rf", this.f31823u);
            jSONObject.put("os_type", "Android");
            jSONObject.put("os_version", this.f31810h);
            jSONObject.put("payload_type", this.f31814l);
            jSONObject.put("sms_enabled", this.f31820r);
            jSONObject.put("mac_addrs", this.f31813k);
            jSONObject.put("magnes_guid", this.f31827y);
            int i10 = this.f31819q;
            jSONObject.put("magnes_source", i10 == 0 ? null : Integer.valueOf(i10));
            jSONObject.put("notif_token", this.f31816n);
            jSONObject.put("source_app_version", this.f31815m);
            long j12 = this.f31824v;
            if (j12 != -1) {
                l10 = Long.valueOf(j12);
            }
            jSONObject.put("total_storage_space", l10);
            jSONObject.put("nc", this.D);
            jSONObject.put("smd", this.F);
            jSONObject.put("screen", this.f31828z);
            jSONObject.put("cpu", this.A);
            jSONObject.put("disk", this.B);
            jSONObject.put("system", this.C);
            jSONObject.put("user_agent", this.E);
            jSONObject.put("t", h.f31803a);
            return jSONObject;
        } catch (JSONException e10) {
            pa.a.b(i.class, 3, e10);
            return jSONObject;
        }
    }

    JSONObject r(e eVar, qa.n nVar, qa.p pVar) {
        this.G = pVar;
        pa.a.a(i.class, 0, "collecting RiskBlobCoreData");
        s(1, eVar);
        s(2, eVar);
        s(3, eVar);
        s(65, eVar);
        s(66, eVar);
        s(69, eVar);
        s(8, eVar);
        s(9, eVar);
        s(14, eVar);
        s(15, eVar);
        s(70, eVar);
        s(59, eVar);
        s(60, eVar);
        s(100, eVar);
        s(32, eVar);
        s(86, eVar);
        s(62, eVar);
        s(34, eVar);
        s(37, eVar);
        s(38, eVar);
        s(63, eVar);
        s(47, eVar);
        s(52, eVar);
        s(88, eVar);
        h.f31803a = false;
        if (m(nVar, eVar.e(), h.f31804b, "hw", eVar.b())) {
            s(91, eVar);
            s(90, eVar);
            s(93, eVar);
            s(94, eVar);
            s(95, eVar);
            s(101, eVar);
        }
        return d();
    }

    void s(int i10, e eVar) {
        try {
            Context b10 = eVar.b();
            switch (i10) {
                case 1:
                    this.f31805c = w(b10, eVar.a());
                    break;
                case 2:
                    this.f31806d = c(b10);
                    break;
                case 3:
                    if (this.G.e(i10)) {
                        this.f31807e = D(b10);
                        break;
                    }
                    break;
                case 8:
                    this.f31818p = "5.0.0.release";
                    break;
                case 9:
                    if (this.G.e(i10)) {
                        this.f31817o = "https://www.paypalobjects.com/rdaAssets/magnes/magnes_android_rec.json";
                        break;
                    }
                    break;
                case 14:
                    if (this.G.e(i10)) {
                        this.f31808f = Build.MODEL;
                        break;
                    }
                    break;
                case 15:
                    if (this.G.e(i10)) {
                        this.f31809g = Build.DEVICE;
                        break;
                    }
                    break;
                case 32:
                    if (this.G.e(i10)) {
                        this.f31813k = B(b10);
                        break;
                    }
                    break;
                case 34:
                    if (this.G.e(i10)) {
                        this.f31816n = eVar.f();
                        break;
                    }
                    break;
                case Place.TYPE_FLORIST /* 37 */:
                    if (this.G.e(i10)) {
                        this.f31810h = Build.VERSION.RELEASE;
                        break;
                    }
                    break;
                case Place.TYPE_FOOD /* 38 */:
                    if (this.G.e(i10)) {
                        this.f31814l = "full";
                        break;
                    }
                    break;
                case Place.TYPE_HEALTH /* 47 */:
                    if (this.G.e(i10)) {
                        this.f31820r = b10.getPackageManager().hasSystemFeature("android.hardware.telephony");
                        break;
                    }
                    break;
                case Place.TYPE_JEWELRY_STORE /* 52 */:
                    if (this.G.e(i10)) {
                        this.f31824v = x();
                        break;
                    }
                    break;
                case Place.TYPE_LODGING /* 59 */:
                    if (this.G.e(i10)) {
                        this.f31821s = b.a();
                        break;
                    }
                    break;
                case Place.TYPE_MEAL_DELIVERY /* 60 */:
                    if (this.G.e(i10)) {
                        this.f31822t = c.b(b10);
                        break;
                    }
                    break;
                case Place.TYPE_MOSQUE /* 62 */:
                    if (this.G.e(i10)) {
                        this.f31819q = eVar.e();
                        break;
                    }
                    break;
                case Place.TYPE_MOVIE_RENTAL /* 63 */:
                    if (this.G.e(i10)) {
                        this.f31815m = D(b10);
                        break;
                    }
                    break;
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                    if (this.G.e(i10)) {
                        this.f31825w = G(b10);
                        break;
                    }
                    break;
                case Place.TYPE_MUSEUM /* 66 */:
                    if (this.G.e(i10)) {
                        this.f31826x = F(b10);
                        break;
                    }
                    break;
                case Place.TYPE_PARK /* 69 */:
                    if (this.G.e(i10)) {
                        this.f31811i = y(b10);
                        break;
                    }
                    break;
                case Place.TYPE_PARKING /* 70 */:
                    if (this.G.e(i10)) {
                        this.f31812j = z(b10);
                        break;
                    }
                    break;
                case Place.TYPE_STADIUM /* 86 */:
                    JSONObject o10 = o(b10);
                    this.f31827y = o10;
                    h.f31804b = o10.optString("id");
                    break;
                case Place.TYPE_STORE /* 88 */:
                    if (this.G.m()) {
                        this.D = this.G.n();
                        break;
                    }
                    break;
                case Place.TYPE_SYNAGOGUE /* 90 */:
                    if (this.G.e(i10)) {
                        this.A = C();
                        break;
                    }
                    break;
                case Place.TYPE_TAXI_STAND /* 91 */:
                    if (this.G.e(i10)) {
                        this.f31828z = H(b10);
                        break;
                    }
                    break;
                case Place.TYPE_TRAVEL_AGENCY /* 93 */:
                    if (this.G.e(i10)) {
                        this.B = A();
                        break;
                    }
                    break;
                case Place.TYPE_UNIVERSITY /* 94 */:
                    if (this.G.e(i10)) {
                        this.C = E();
                        break;
                    }
                    break;
                case Place.TYPE_VETERINARY_CARE /* 95 */:
                    if (this.G.e(i10)) {
                        this.E = I(b10);
                        break;
                    }
                    break;
                case 100:
                    if (this.G.e(i10)) {
                        this.f31823u = c.e(b10);
                        break;
                    }
                    break;
                case 101:
                    if (this.G.e(i10)) {
                        this.F = q(eVar);
                        break;
                    }
                    break;
            }
        } catch (Exception e10) {
            pa.a.b(i.class, 3, e10);
        }
    }

    String v() {
        return this.f31805c;
    }
}
