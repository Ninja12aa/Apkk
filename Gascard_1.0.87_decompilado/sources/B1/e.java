package B1;

import G5.i;
import N5.h;
import O2.AbstractC0359u5;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;
import t1.s;
import u1.C1770e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f655a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final String f656b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f657c;

    /* renamed from: d, reason: collision with root package name */
    public static A1.a f658d;

    /* renamed from: e, reason: collision with root package name */
    public static String f659e;

    /* JADX WARN: Type inference failed for: r0v0, types: [B1.e, java.lang.Object] */
    static {
        String cls = e.class.toString();
        i.e("GpsAraTriggersManager::class.java.toString()", cls);
        f656b = cls;
    }

    public final boolean a() {
        String str = f656b;
        if (R1.a.b(this)) {
            return false;
        }
        try {
            if (!f657c) {
                return false;
            }
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                return true;
            } catch (Error e5) {
                Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                A1.a aVar = f658d;
                if (aVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_ara_failed_reason", e5.toString());
                    aVar.a("gps_ara_failed", bundle);
                    return false;
                }
                i.i("gpsDebugLogger");
                throw null;
            } catch (Exception e6) {
                Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                A1.a aVar2 = f658d;
                if (aVar2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("gps_ara_failed_reason", e6.toString());
                    aVar2.a("gps_ara_failed", bundle2);
                    return false;
                }
                i.i("gpsDebugLogger");
                throw null;
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
            return false;
        }
    }

    public final String b(C1770e c1770e) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = c1770e.f13443H;
            if (jSONObject != null && jSONObject.length() != 0) {
                Iterator<String> keys = jSONObject.keys();
                i.e("params.keys()", keys);
                N5.c cVar = new N5.c(new N5.c(new N5.a(new C5.d(2, keys)), new c(0, jSONObject), 1), new h(1), 0);
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                N5.b bVar = new N5.b(cVar);
                int i6 = 0;
                while (bVar.hasNext()) {
                    Object next = bVar.next();
                    i6++;
                    if (i6 > 1) {
                        sb.append((CharSequence) "&");
                    }
                    AbstractC0359u5.a(sb, next, null);
                }
                sb.append((CharSequence) "");
                return sb.toString();
            }
            return "";
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final void c(String str, C1770e c1770e) {
        String str2 = f656b;
        if (!R1.a.b(this)) {
            try {
                if (!R1.a.b(this)) {
                    try {
                        String string = c1770e.f13443H.getString("_eventName");
                        if (!i.a(string, "_removed_")) {
                            i.e("eventName", string);
                            if (!O5.h.h(string, "gps", false) && a()) {
                                Context a6 = s.a();
                                try {
                                    MeasurementManager measurementManager = (MeasurementManager) a6.getSystemService(MeasurementManager.class);
                                    if (measurementManager == null) {
                                        measurementManager = MeasurementManager.get(a6.getApplicationContext());
                                    }
                                    if (measurementManager == null) {
                                        Log.w(str2, "FAILURE_GET_MEASUREMENT_MANAGER");
                                        A1.a aVar = f658d;
                                        if (aVar != null) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                                            aVar.a("gps_ara_failed", bundle);
                                            return;
                                        }
                                        i.i("gpsDebugLogger");
                                        throw null;
                                    }
                                    String b6 = b(c1770e);
                                    StringBuilder sb = new StringBuilder();
                                    String str3 = f659e;
                                    if (str3 != null) {
                                        sb.append(str3);
                                        sb.append("?app_id=");
                                        sb.append(str);
                                        sb.append('&');
                                        sb.append(b6);
                                        Uri parse = Uri.parse(sb.toString());
                                        i.e("parse(\"$serverUri?$appId…=$applicationId&$params\")", parse);
                                        measurementManager.registerTrigger(parse, s.c(), new d(0));
                                        return;
                                    }
                                    i.i("serverUri");
                                    throw null;
                                } catch (Error e5) {
                                    Log.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                                    A1.a aVar2 = f658d;
                                    if (aVar2 != null) {
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putString("gps_ara_failed_reason", e5.toString());
                                        aVar2.a("gps_ara_failed", bundle2);
                                        return;
                                    }
                                    i.i("gpsDebugLogger");
                                    throw null;
                                } catch (Exception e6) {
                                    Log.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                                    A1.a aVar3 = f658d;
                                    if (aVar3 != null) {
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putString("gps_ara_failed_reason", e6.toString());
                                        aVar3.a("gps_ara_failed", bundle3);
                                        return;
                                    }
                                    i.i("gpsDebugLogger");
                                    throw null;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final void d(String str, C1770e c1770e) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            s.c().execute(new b(str, c1770e, 0));
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
