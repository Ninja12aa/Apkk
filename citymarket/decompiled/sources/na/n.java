package na;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.google.android.gms.location.places.Place;
import com.google.common.primitives.UnsignedBytes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class n extends h {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private List H;
    private List I;
    private List J;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private Map W;
    private NetworkInfo X;
    private WifiInfo Y;
    private GsmCellLocation Z;

    /* renamed from: a0, reason: collision with root package name */
    private CdmaCellLocation f31832a0;

    /* renamed from: b0, reason: collision with root package name */
    private TelephonyManager f31833b0;

    /* renamed from: c0, reason: collision with root package name */
    private WifiManager f31835c0;

    /* renamed from: d0, reason: collision with root package name */
    private ConnectivityManager f31837d0;

    /* renamed from: e0, reason: collision with root package name */
    private BatteryManager f31839e0;

    /* renamed from: f0, reason: collision with root package name */
    private LocationManager f31841f0;

    /* renamed from: g0, reason: collision with root package name */
    private PowerManager f31843g0;

    /* renamed from: h0, reason: collision with root package name */
    private PackageManager f31845h0;

    /* renamed from: i, reason: collision with root package name */
    private String f31846i;

    /* renamed from: i0, reason: collision with root package name */
    private Location f31847i0;

    /* renamed from: j, reason: collision with root package name */
    private String f31848j;

    /* renamed from: j0, reason: collision with root package name */
    private JSONObject f31849j0;

    /* renamed from: k, reason: collision with root package name */
    private String f31850k;

    /* renamed from: k0, reason: collision with root package name */
    private JSONObject f31851k0;

    /* renamed from: l, reason: collision with root package name */
    private String f31852l;

    /* renamed from: l0, reason: collision with root package name */
    private JSONObject f31853l0;

    /* renamed from: m, reason: collision with root package name */
    private String f31854m;

    /* renamed from: m0, reason: collision with root package name */
    private JSONObject f31855m0;

    /* renamed from: n, reason: collision with root package name */
    private String f31856n;

    /* renamed from: n0, reason: collision with root package name */
    private JSONObject f31857n0;

    /* renamed from: o, reason: collision with root package name */
    private String f31858o;

    /* renamed from: o0, reason: collision with root package name */
    private Handler f31859o0;

    /* renamed from: p, reason: collision with root package name */
    private String f31860p;

    /* renamed from: p0, reason: collision with root package name */
    private boolean f31861p0;

    /* renamed from: q, reason: collision with root package name */
    private String f31862q;

    /* renamed from: q0, reason: collision with root package name */
    private qa.p f31863q0;

    /* renamed from: r, reason: collision with root package name */
    private String f31864r;

    /* renamed from: r0, reason: collision with root package name */
    private JSONArray f31865r0;

    /* renamed from: s, reason: collision with root package name */
    private String f31866s;

    /* renamed from: t, reason: collision with root package name */
    private String f31868t;

    /* renamed from: u, reason: collision with root package name */
    private String f31869u;

    /* renamed from: v, reason: collision with root package name */
    private String f31870v;

    /* renamed from: w, reason: collision with root package name */
    private String f31871w;

    /* renamed from: x, reason: collision with root package name */
    private String f31872x;

    /* renamed from: y, reason: collision with root package name */
    private String f31873y;

    /* renamed from: z, reason: collision with root package name */
    private String f31874z;

    /* renamed from: c, reason: collision with root package name */
    private int f31834c = -1;

    /* renamed from: d, reason: collision with root package name */
    private int f31836d = -1;

    /* renamed from: e, reason: collision with root package name */
    private int f31838e = -1;

    /* renamed from: f, reason: collision with root package name */
    private int f31840f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f31842g = -1;

    /* renamed from: h, reason: collision with root package name */
    private int f31844h = -1;
    private long K = -1;
    private long L = -1;

    /* renamed from: s0, reason: collision with root package name */
    private o f31867s0 = o.u();

    n(boolean z10) {
        this.f31861p0 = z10;
    }

    private String A(TelephonyManager telephonyManager) {
        try {
            return telephonyManager.getSimOperatorName();
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
            return null;
        }
    }

    private String B(String str) {
        if (str == null || str.isEmpty()) {
            str = "invalid input in dc method";
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        messageDigest.update(str.getBytes());
        byte[] digest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : digest) {
            sb2.append(Integer.toString((b10 & UnsignedBytes.MAX_VALUE) + 256, 16).substring(1));
        }
        return sb2.toString().substring(0, 32);
    }

    private void C(JSONObject jSONObject) {
        Map map = this.W;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (Exception e10) {
                    pa.a.b(n.class, 3, e10);
                }
            }
        }
    }

    private long D(String str) {
        StatFs statFs = new StatFs(str);
        return statFs.getBlockSize() * statFs.getAvailableBlocks();
    }

    private String E() {
        String property;
        String property2 = System.getProperty("http.proxyHost");
        if (property2 == null || (property = System.getProperty("http.proxyPort")) == null) {
            return null;
        }
        return "host=" + property2 + ",port=" + property;
    }

    private boolean F(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) != 0;
    }

    private String G() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.isUp() && networkInterface.getInterfaceAddresses().size() != 0) {
                    String name = networkInterface.getName();
                    if (name.startsWith("ppp") || name.startsWith("tun") || name.startsWith("tap")) {
                        return name;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
            return null;
        }
    }

    private JSONObject H(Context context) {
        boolean z10;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        JSONObject jSONObject = new JSONObject();
        boolean z11 = false;
        if (sensorManager != null) {
            try {
            } catch (JSONException e10) {
                pa.a.b(n.class, 3, e10);
            }
            if (sensorManager.getDefaultSensor(1) != null) {
                z10 = true;
                jSONObject.put("ac", z10);
                if (sensorManager != null && sensorManager.getDefaultSensor(4) != null) {
                    z11 = true;
                }
                jSONObject.put("gy", z11);
                return jSONObject;
            }
        }
        z10 = false;
        jSONObject.put("ac", z10);
        if (sensorManager != null) {
            z11 = true;
        }
        jSONObject.put("gy", z11);
        return jSONObject;
    }

    private String I() {
        oa.a aVar = new oa.a();
        aVar.b(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/com.ebay.lid/");
        try {
            if (!this.S && !this.R) {
                return null;
            }
            return aVar.d("fb.bin");
        } catch (FileNotFoundException unused) {
            if (!this.S) {
                return null;
            }
            String d10 = g.d(true);
            aVar.c("fb.bin", d10.getBytes("UTF-8"));
            return d10;
        } catch (IOException e10) {
            pa.a.b(n.class, 3, e10);
            return null;
        }
    }

    private JSONObject J(Context context) {
        int i10;
        JSONObject jSONObject = new JSONObject();
        try {
            i10 = Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e10) {
            pa.a.b(n.class, 3, e10);
            i10 = -403;
        }
        try {
            jSONObject.put("brightness", b(Integer.valueOf(i10)));
        } catch (JSONException e11) {
            pa.a.b(n.class, 3, e11);
        }
        return jSONObject;
    }

    private String K() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.P ? 1 : 0);
        sb2.append(this.Q ? 1 : 0);
        sb2.append(this.T ? 1 : 0);
        sb2.append(this.U ? 1 : 0);
        sb2.append(this.R ? 1 : 0);
        sb2.append(this.S ? 1 : 0);
        return sb2.toString();
    }

    private String L(Context context) {
        return context.getSharedPreferences("RiskManagerCT", 0).getInt("RiskManagerCT", 0) + "";
    }

    private JSONObject M() {
        JSONObject jSONObject = new JSONObject();
        boolean z10 = Environment.isExternalStorageRemovable() && "mounted".equals(Environment.getExternalStorageState());
        long D = D(Environment.getDataDirectory().getPath());
        long a10 = super.a(600);
        try {
            jSONObject.put("mounted", z10);
            jSONObject.put("free_ud", b(Long.valueOf(D)));
            jSONObject.put("free_sd", b(Long.valueOf(a10)));
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
        }
        return jSONObject;
    }

    private void N(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("RiskManagerCT", 0);
        int i10 = sharedPreferences.getInt("RiskManagerCT", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        int i11 = 1;
        if (i10 > 0 && i10 < Integer.MAX_VALUE) {
            i11 = 1 + i10;
        }
        edit.putInt("RiskManagerCT", i11);
        edit.apply();
    }

    private JSONObject O(Context context) {
        long j10;
        long j11;
        JSONObject jSONObject = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long j12 = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            j10 = memoryInfo.availMem;
            j11 = memoryInfo.totalMem;
        } else {
            j10 = 12345;
            j11 = 12345;
        }
        try {
            jSONObject.put("free", b(Long.valueOf(j10)));
            jSONObject.put("total", b(Long.valueOf(j11)));
            jSONObject.put("max_runtime", b(Long.valueOf(maxMemory)));
            jSONObject.put("total_runtime", b(Long.valueOf(j12)));
            jSONObject.put("free_runtime", b(Long.valueOf(freeMemory)));
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
        }
        return jSONObject;
    }

    private Location q(LocationManager locationManager) {
        Location location = null;
        if (locationManager == null) {
            return null;
        }
        try {
            List<String> providers = locationManager.getProviders(true);
            for (int size = providers.size() - 1; size >= 0; size--) {
                location = locationManager.getLastKnownLocation(providers.get(size));
                if (location != null) {
                    break;
                }
            }
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
        }
        return location;
    }

    private String r(String str, String str2, long j10, String str3) {
        StringBuilder sb2;
        String sb3;
        if (g.l(str) && g.l(str2) && g.l(Long.valueOf(j10))) {
            sb3 = "invalid_input";
        } else {
            if (g.l(str)) {
                str = "";
            }
            if (g.l(str2)) {
                str2 = "";
            }
            if (g.l(Long.valueOf(j10))) {
                sb2 = new StringBuilder();
                sb2.append(str);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(j10);
            }
            sb2.append(str2);
            sb3 = sb2.toString();
        }
        String c10 = g.c("SG1hY1NIQTI1Ng==");
        String c11 = g.l(Long.valueOf(j10)) ? g.c(str3) : g.c(str3) + j10;
        Mac mac = Mac.getInstance(c10);
        mac.init(new SecretKeySpec(c11.getBytes(), c10));
        byte[] doFinal = mac.doFinal(sb3.getBytes());
        StringBuilder sb4 = new StringBuilder();
        for (byte b10 : doFinal) {
            sb4.append(Integer.toString((b10 & UnsignedBytes.MAX_VALUE) + 256, 16).substring(1));
        }
        return sb4.toString().substring(0, 32);
    }

    private ArrayList s(WifiManager wifiManager) {
        String bssid;
        int i10;
        if (wifiManager == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<ScanResult> scanResults = wifiManager.getScanResults();
        if (scanResults == null || scanResults.size() == 0 || (bssid = wifiManager.getConnectionInfo().getBSSID()) == null || bssid.equals("00:00:00:00:00:00")) {
            return null;
        }
        int i11 = Integer.MIN_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < scanResults.size(); i13++) {
            if (!bssid.equals(scanResults.get(i13).BSSID) && i11 < (i10 = scanResults.get(i13).level)) {
                i12 = i13;
                i11 = i10;
            }
        }
        arrayList.add(bssid);
        if (i12 != -1) {
            arrayList.add(scanResults.get(i12).BSSID);
        }
        return arrayList;
    }

    private List t(boolean z10) {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces != null) {
                if (!networkInterfaces.hasMoreElements()) {
                    break;
                }
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses != null && inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress()) {
                        String hostAddress = nextElement.getHostAddress();
                        if (!(nextElement instanceof Inet6Address) || z10) {
                            arrayList.add(hostAddress);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    private JSONObject u(Context context, BatteryManager batteryManager, PowerManager powerManager) {
        int i10;
        int i11;
        int i12;
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        JSONObject jSONObject = new JSONObject();
        int i13 = 12345;
        double d10 = 12345.0d;
        if (registerReceiver != null) {
            double intExtra = registerReceiver.getIntExtra(FirebaseAnalytics.Param.LEVEL, 12345);
            int intExtra2 = registerReceiver.getIntExtra("scale", 12345);
            int intExtra3 = registerReceiver.getIntExtra("temperature", 12345);
            i11 = registerReceiver.getIntExtra("voltage", 12345);
            i12 = registerReceiver.getIntExtra("status", 12345);
            i10 = registerReceiver.getIntExtra("plugged", 12345);
            d10 = (intExtra == 12345.0d || intExtra2 == 12345) ? intExtra : intExtra / intExtra2;
            i13 = intExtra3;
        } else {
            i10 = 12345;
            i11 = 12345;
            i12 = 12345;
        }
        int intProperty = batteryManager.getIntProperty(2);
        boolean isPowerSaveMode = powerManager.isPowerSaveMode();
        try {
            jSONObject.put("current", b(Integer.valueOf(intProperty)));
            jSONObject.put("powerSaveMode", b(Integer.valueOf(isPowerSaveMode ? 1 : 0)));
            jSONObject.put("temp", b(Integer.valueOf(i13)));
            jSONObject.put("voltage", b(Integer.valueOf(i11)));
            jSONObject.put("state", b(Integer.valueOf(i12)));
            jSONObject.put(FirebaseAnalytics.Param.METHOD, b(Integer.valueOf(i10)));
            jSONObject.put(FirebaseAnalytics.Param.LEVEL, new DecimalFormat(".##").format(b(Double.valueOf(d10))));
        } catch (JSONException e10) {
            pa.a.b(n.class, 3, e10);
        }
        return jSONObject;
    }

    private JSONObject v(Location location) {
        if (location != null) {
            try {
                return new JSONObject("{\"lat\":" + location.getLatitude() + ",\"lng\":" + location.getLongitude() + ",\"acc\":" + location.getAccuracy() + ",\"timestamp\":" + location.getTime() + "}");
            } catch (Exception e10) {
                pa.a.b(n.class, 3, e10);
            }
        }
        return null;
    }

    private void y(TelephonyManager telephonyManager) {
        String str;
        if (telephonyManager == null) {
            return;
        }
        int phoneType = telephonyManager.getPhoneType();
        if (phoneType != 0) {
            try {
                if (phoneType == 1) {
                    this.f31871w = "gsm";
                    this.Z = this.P ? (GsmCellLocation) g.a(telephonyManager.getCellLocation(), GsmCellLocation.class) : null;
                    return;
                } else if (phoneType == 2) {
                    this.f31871w = "cdma";
                    this.f31832a0 = this.P ? (CdmaCellLocation) g.a(telephonyManager.getCellLocation(), CdmaCellLocation.class) : null;
                    return;
                } else {
                    str = "unknown (" + telephonyManager.getPhoneType() + ")";
                }
            } catch (Exception e10) {
                pa.a.b(n.class, 3, e10);
                return;
            }
        } else {
            str = "none";
        }
        this.f31871w = str;
    }

    private String z() {
        List t10 = t(false);
        if (t10 == null) {
            return null;
        }
        return (String) t10.get(0);
    }

    @Override // na.h
    JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i10 = this.f31834c;
            Integer num = null;
            jSONObject.put("base_station_id", i10 == -1 ? null : Integer.valueOf(i10));
            jSONObject.put("bssid", this.f31846i);
            jSONObject.put("bssid_array", this.J == null ? null : new JSONArray((Collection) this.J));
            int i11 = this.f31836d;
            jSONObject.put("cell_id", i11 == -1 ? null : Integer.valueOf(i11));
            jSONObject.put("conn_type", this.f31862q);
            jSONObject.put("conf_version", this.B);
            jSONObject.put("dmo", this.V);
            jSONObject.put("device_id", this.f31864r);
            jSONObject.put("dc_id", this.f31860p);
            long j10 = this.L;
            jSONObject.put("device_uptime", j10 == -1 ? null : Long.valueOf(j10));
            jSONObject.put("ip_addrs", this.f31866s);
            jSONObject.put("ip_addresses", this.H == null ? null : new JSONArray((Collection) this.H));
            jSONObject.put("known_apps", this.I == null ? null : new JSONArray((Collection) this.I));
            jSONObject.put("locale_country", this.f31869u);
            jSONObject.put("locale_lang", this.f31870v);
            jSONObject.put(FirebaseAnalytics.Param.LOCATION, v(this.f31847i0));
            int i12 = this.f31844h;
            jSONObject.put("location_area_code", i12 == -1 ? null : Integer.valueOf(i12));
            jSONObject.put("phone_type", this.f31871w);
            jSONObject.put("risk_comp_session_id", this.f31872x);
            jSONObject.put("roaming", this.M);
            jSONObject.put("sim_operator_name", this.E);
            jSONObject.put("sim_serial_number", this.f31873y);
            jSONObject.put("ssid", this.f31874z);
            int i13 = this.f31842g;
            jSONObject.put("cdma_network_id", i13 == -1 ? null : Integer.valueOf(i13));
            int i14 = this.f31840f;
            jSONObject.put("cdma_system_id", i14 == -1 ? null : Integer.valueOf(i14));
            jSONObject.put("subscriber_id", this.A);
            long j11 = this.K;
            jSONObject.put("timestamp", j11 == -1 ? null : Long.valueOf(j11));
            jSONObject.put("tz_name", this.f31868t);
            jSONObject.put("ds", this.N);
            int i15 = this.f31838e;
            if (i15 != -1) {
                num = Integer.valueOf(i15);
            }
            jSONObject.put("tz", num);
            jSONObject.put("network_operator", this.f31848j);
            jSONObject.put("pairing_id", this.f31850k);
            jSONObject.put("serial_number", this.f31852l);
            jSONObject.put("VPN_setting", this.f31856n);
            jSONObject.put("proxy_setting", this.f31854m);
            jSONObject.put("c", this.f31858o);
            jSONObject.put("mg_id", this.C);
            jSONObject.put("linker_id", this.D);
            jSONObject.put("pl", this.F);
            jSONObject.put("battery", this.f31849j0);
            jSONObject.put("memory", this.f31851k0);
            jSONObject.put("disk", this.f31853l0);
            jSONObject.put("screen", this.f31855m0);
            jSONObject.put("sr", this.f31857n0);
            jSONObject.put("t", h.f31803a);
            jSONObject.put("s", this.f31865r0);
            C(jSONObject);
            return jSONObject;
        } catch (Exception e10) {
            pa.a.b(n.class, 3, e10);
            return jSONObject;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f5, code lost:
    
        if (r3 != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    JSONObject w(e eVar, qa.n nVar, qa.p pVar, String str, String str2, HashMap hashMap, Handler handler) {
        boolean hasCarrierPrivileges;
        pa.a.a(n.class, 0, "collecting RiskBlobDynamicData");
        this.f31863q0 = pVar;
        Context b10 = eVar.b();
        this.f31833b0 = (TelephonyManager) b10.getSystemService("phone");
        this.f31835c0 = (WifiManager) b10.getApplicationContext().getSystemService("wifi");
        this.f31841f0 = (LocationManager) b10.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.f31837d0 = (ConnectivityManager) b10.getSystemService("connectivity");
        int i10 = Build.VERSION.SDK_INT;
        this.f31839e0 = (BatteryManager) b10.getSystemService("batterymanager");
        this.f31843g0 = (PowerManager) b10.getSystemService("power");
        this.f31845h0 = b10.getPackageManager();
        boolean z10 = true;
        this.P = i(b10, "android.permission.ACCESS_COARSE_LOCATION") || i(b10, "android.permission.ACCESS_FINE_LOCATION");
        this.R = i(b10, "android.permission.READ_EXTERNAL_STORAGE");
        this.S = i(b10, "android.permission.WRITE_EXTERNAL_STORAGE");
        this.Q = i(b10, "android.permission.READ_PHONE_STATE");
        this.U = i(b10, "android.permission.ACCESS_NETWORK_STATE");
        this.T = i(b10, "android.permission.ACCESS_WIFI_STATE");
        this.W = hashMap;
        this.K = System.currentTimeMillis();
        this.B = pVar.g();
        this.f31850k = str2;
        this.G = str;
        this.f31859o0 = handler;
        if (str2 == null) {
            this.f31850k = g.d(false);
        }
        y(this.f31833b0);
        WifiManager wifiManager = this.f31835c0;
        if (wifiManager != null) {
            this.Y = this.T ? wifiManager.getConnectionInfo() : null;
        }
        ConnectivityManager connectivityManager = this.f31837d0;
        if (connectivityManager != null) {
            this.X = this.U ? connectivityManager.getActiveNetworkInfo() : null;
        }
        if (i10 >= 29) {
            if (!i(b10, "android.permission.READ_PRIVILEGED_PHONE_STATE")) {
                TelephonyManager telephonyManager = this.f31833b0;
                if (telephonyManager != null) {
                    hasCarrierPrivileges = telephonyManager.hasCarrierPrivileges();
                }
                z10 = false;
            }
            this.O = z10;
        }
        this.f31867s0.t(nVar, pVar, handler, eVar);
        x(82, eVar);
        x(81, eVar);
        x(16, eVar);
        x(21, eVar);
        x(75, eVar);
        x(23, eVar);
        x(27, eVar);
        x(28, eVar);
        x(25, eVar);
        x(56, eVar);
        x(72, eVar);
        x(42, eVar);
        x(43, eVar);
        x(45, eVar);
        x(53, eVar);
        x(80, eVar);
        x(71, eVar);
        x(4, eVar);
        x(57, eVar);
        x(58, eVar);
        x(6, eVar);
        x(30, eVar);
        x(29, eVar);
        x(13, eVar);
        x(68, eVar);
        x(49, eVar);
        x(84, eVar);
        x(5, eVar);
        x(48, eVar);
        x(11, eVar);
        x(85, eVar);
        x(46, eVar);
        x(79, eVar);
        x(87, eVar);
        x(98, eVar);
        x(99, eVar);
        h.f31803a = false;
        if (this.f31861p0 && m(nVar, eVar.e(), h.f31804b, "s", eVar.b())) {
            this.f31867s0.r(eVar, this.f31850k, this.f31857n0);
        }
        if (m(nVar, eVar.e(), h.f31804b, "hw", eVar.b())) {
            x(89, eVar);
            x(92, eVar);
            x(93, eVar);
            x(91, eVar);
        }
        pa.a.a(n.class, 0, "finishing RiskBlobDynamicData");
        return d();
    }

    void x(int i10, e eVar) {
        Context b10;
        int i11;
        TelephonyManager telephonyManager;
        TelephonyManager telephonyManager2;
        TelephonyManager telephonyManager3;
        String deviceId;
        String str;
        try {
            try {
                b10 = eVar.b();
                i11 = -1;
            } catch (Exception e10) {
                e = e10;
                pa.a.b(n.class, 3, e);
            }
        } catch (AssertionError e11) {
            e = e11;
            pa.a.b(n.class, 3, e);
        }
        if (i10 == 4) {
            if (this.f31863q0.e(i10)) {
                CdmaCellLocation cdmaCellLocation = this.f31832a0;
                if (cdmaCellLocation != null) {
                    i11 = cdmaCellLocation.getBaseStationId();
                }
                this.f31834c = i11;
                return;
            }
            return;
        }
        String str2 = null;
        String networkOperator = null;
        ArrayList arrayList = null;
        String typeName = null;
        String ssid = null;
        String A = null;
        if (i10 == 5) {
            if (this.f31863q0.e(i10)) {
                WifiInfo wifiInfo = this.Y;
                if (wifiInfo != null) {
                    str2 = wifiInfo.getBSSID();
                }
                this.f31846i = str2;
                return;
            }
            return;
        }
        if (i10 == 6) {
            if (this.f31863q0.e(i10)) {
                GsmCellLocation gsmCellLocation = this.Z;
                if (gsmCellLocation != null) {
                    i11 = gsmCellLocation.getCid();
                }
                this.f31836d = i11;
                return;
            }
            return;
        }
        if (i10 == 42) {
            if (this.f31863q0.e(i10)) {
                this.f31872x = g.d(true);
                return;
            }
            return;
        }
        if (i10 == 43) {
            if (this.f31863q0.e(i10)) {
                this.M = new ServiceState().getRoaming();
                return;
            }
            return;
        }
        if (i10 == 45) {
            if (this.f31863q0.e(i10)) {
                TelephonyManager telephonyManager4 = this.f31833b0;
                if (telephonyManager4 != null) {
                    A = A(telephonyManager4);
                }
                this.E = A;
                return;
            }
            return;
        }
        if (i10 == 46) {
            if (this.f31863q0.e(i10) && this.Q && (telephonyManager = this.f31833b0) != null) {
                if (Build.VERSION.SDK_INT < 29 || this.O) {
                    this.f31873y = telephonyManager.getSimSerialNumber();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 48) {
            if (this.f31863q0.e(i10)) {
                WifiInfo wifiInfo2 = this.Y;
                if (wifiInfo2 != null) {
                    ssid = wifiInfo2.getSSID();
                }
                this.f31874z = ssid;
                return;
            }
            return;
        }
        if (i10 == 49) {
            if (this.f31863q0.e(i10) && this.Q && (telephonyManager2 = this.f31833b0) != null) {
                if (Build.VERSION.SDK_INT < 29 || this.O) {
                    this.A = telephonyManager2.getSubscriberId();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 71) {
            if (this.f31863q0.e(i10)) {
                this.f31856n = G();
                return;
            }
            return;
        }
        if (i10 == 72) {
            if (this.f31863q0.e(i10)) {
                this.f31854m = E();
                return;
            }
            return;
        }
        if (i10 == 84) {
            if (this.f31863q0.e(i10)) {
                this.J = this.P ? s(this.f31835c0) : null;
                return;
            }
            return;
        }
        if (i10 == 85) {
            this.C = r(this.G, this.f31850k, this.K, this.f31863q0.j());
            return;
        }
        switch (i10) {
            case 11:
                if (this.f31863q0.e(i10)) {
                    NetworkInfo networkInfo = this.X;
                    if (networkInfo != null) {
                        typeName = networkInfo.getTypeName();
                    }
                    this.f31862q = typeName;
                    break;
                }
                break;
            case 13:
                if (this.f31863q0.e(i10) && this.Q && (telephonyManager3 = this.f31833b0) != null) {
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 < 26) {
                        deviceId = telephonyManager3.getDeviceId();
                    } else if (i12 < 29 || this.O) {
                        if (telephonyManager3.getPhoneType() == 1) {
                            deviceId = this.f31833b0.getImei();
                        } else if (this.f31833b0.getPhoneType() == 2) {
                            deviceId = this.f31833b0.getMeid();
                        }
                    }
                    this.f31864r = deviceId;
                    break;
                }
                break;
            case 16:
                if (this.f31863q0.e(i10)) {
                    this.L = SystemClock.uptimeMillis();
                    break;
                }
                break;
            case 21:
                if (this.f31863q0.e(i10)) {
                    this.f31866s = z();
                    break;
                }
                break;
            case 23:
                if (this.f31863q0.e(i10)) {
                    ArrayList arrayList2 = new ArrayList();
                    qa.p pVar = this.f31863q0;
                    if (pVar != null) {
                        try {
                            for (String str3 : pVar.i()) {
                                if (g.k(this.f31845h0, new Intent().setComponent(ComponentName.unflattenFromString(str3)))) {
                                    arrayList2.add(str3);
                                }
                            }
                        } catch (Exception e12) {
                            pa.a.b(n.class, 3, e12);
                        }
                    }
                    if (arrayList2.size() != 0) {
                        arrayList = arrayList2;
                    }
                    this.I = arrayList;
                    break;
                }
                break;
            case Place.TYPE_CLOTHING_STORE /* 25 */:
                if (this.f31863q0.e(i10)) {
                    this.D = I();
                    break;
                }
                break;
            case Place.TYPE_COURTHOUSE /* 27 */:
                if (this.f31863q0.e(i10)) {
                    this.f31869u = Locale.getDefault().getCountry();
                    break;
                }
                break;
            case Place.TYPE_DENTIST /* 28 */:
                if (this.f31863q0.e(i10)) {
                    this.f31870v = Locale.getDefault().getLanguage();
                    break;
                }
                break;
            case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                if (this.f31863q0.e(i10)) {
                    this.f31847i0 = this.P ? q(this.f31841f0) : null;
                    break;
                }
                break;
            case Place.TYPE_DOCTOR /* 30 */:
                if (this.f31863q0.e(i10)) {
                    GsmCellLocation gsmCellLocation2 = this.Z;
                    if (gsmCellLocation2 != null) {
                        i11 = gsmCellLocation2.getLac();
                    }
                    this.f31844h = i11;
                    break;
                }
                break;
            case Place.TYPE_LAUNDRY /* 53 */:
                if (this.f31863q0.e(i10)) {
                    this.f31868t = TimeZone.getDefault().getDisplayName(TimeZone.getDefault().inDaylightTime(new Date()), 1, Locale.ENGLISH);
                    break;
                }
                break;
            case Place.TYPE_PAINTER /* 68 */:
                if (this.f31863q0.e(i10) && this.Q && this.f31833b0 != null) {
                    int i13 = Build.VERSION.SDK_INT;
                    if (i13 < 26) {
                        str = Build.SERIAL;
                    } else if (i13 < 29 || this.O) {
                        str = Build.getSerial();
                    }
                    this.f31852l = str;
                    break;
                }
                break;
            case Place.TYPE_PLUMBER /* 75 */:
                if (this.f31863q0.e(i10)) {
                    this.H = t(true);
                    break;
                }
                break;
            case Place.TYPE_STORAGE /* 87 */:
                this.F = K();
                break;
            case Place.TYPE_SUBWAY_STATION /* 89 */:
                if (this.f31863q0.e(i10)) {
                    this.f31849j0 = u(b10, this.f31839e0, this.f31843g0);
                    break;
                }
                break;
            case 98:
                if (this.f31863q0.e(i10)) {
                    this.f31857n0 = H(b10);
                    break;
                }
                break;
            case 99:
                if (this.f31863q0.e(i10)) {
                    this.V = F(b10);
                    break;
                }
                break;
            default:
                switch (i10) {
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                        if (this.f31863q0.e(i10)) {
                            TelephonyManager telephonyManager5 = this.f31833b0;
                            if (telephonyManager5 != null) {
                                networkOperator = telephonyManager5.getNetworkOperator();
                            }
                            this.f31848j = networkOperator;
                            break;
                        }
                        break;
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        if (this.f31863q0.e(i10)) {
                            CdmaCellLocation cdmaCellLocation2 = this.f31832a0;
                            if (cdmaCellLocation2 != null) {
                                i11 = cdmaCellLocation2.getNetworkId();
                            }
                            this.f31842g = i11;
                            break;
                        }
                        break;
                    case Place.TYPE_LOCKSMITH /* 58 */:
                        if (this.f31863q0.e(i10)) {
                            CdmaCellLocation cdmaCellLocation3 = this.f31832a0;
                            if (cdmaCellLocation3 != null) {
                                i11 = cdmaCellLocation3.getSystemId();
                            }
                            this.f31840f = i11;
                            break;
                        }
                        break;
                    default:
                        switch (i10) {
                            case Place.TYPE_RESTAURANT /* 79 */:
                                if (this.f31863q0.e(i10)) {
                                    this.N = TimeZone.getDefault().inDaylightTime(new Date());
                                    break;
                                }
                                break;
                            case Place.TYPE_ROOFING_CONTRACTOR /* 80 */:
                                if (this.f31863q0.e(i10)) {
                                    this.f31838e = TimeZone.getDefault().getOffset(new Date().getTime());
                                    break;
                                }
                                break;
                            case Place.TYPE_RV_PARK /* 81 */:
                                this.f31860p = B(this.G + this.K);
                                break;
                            case Place.TYPE_SCHOOL /* 82 */:
                                if (this.f31863q0.e(i10) && d.h().f31770b.e() == f.PAYPAL.a()) {
                                    N(b10);
                                    this.f31858o = L(b10);
                                    break;
                                }
                                break;
                            default:
                                switch (i10) {
                                    case Place.TYPE_TAXI_STAND /* 91 */:
                                        if (this.f31863q0.e(i10)) {
                                            this.f31855m0 = J(b10);
                                            break;
                                        }
                                        break;
                                    case Place.TYPE_TRAIN_STATION /* 92 */:
                                        if (this.f31863q0.e(i10)) {
                                            this.f31851k0 = O(b10);
                                            break;
                                        }
                                        break;
                                    case Place.TYPE_TRAVEL_AGENCY /* 93 */:
                                        if (this.f31863q0.e(i10)) {
                                            this.f31853l0 = M();
                                            break;
                                        }
                                        break;
                                }
                        }
                }
        }
    }
}
