package y2;

import E0.r;
import O7.c;
import O7.h;
import P7.i;
import S7.p;
import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import q2.s;
import r2.C1191e;
import x2.C1438a;

/* renamed from: y2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1537b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1537b f17826a = new C1537b();

    /* renamed from: b, reason: collision with root package name */
    public static final String f17827b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f17828c;

    /* renamed from: d, reason: collision with root package name */
    public static C1438a f17829d;

    /* renamed from: e, reason: collision with root package name */
    public static String f17830e;

    static {
        String cls = C1537b.class.toString();
        k.e(cls, "GpsAraTriggersManager::class.java.toString()");
        f17827b = cls;
    }

    public final boolean a() {
        String str = f17827b;
        if (O2.a.b(this)) {
            return false;
        }
        try {
            if (!f17828c) {
                return false;
            }
            try {
                Class.forName("android.adservices.measurement.MeasurementManager");
                return true;
            } catch (Error e9) {
                Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                C1438a c1438a = f17829d;
                if (c1438a == null) {
                    k.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_ara_failed_reason", e9.toString());
                c1438a.a("gps_ara_failed", bundle);
                return false;
            } catch (Exception e10) {
                Log.i(str, "FAILURE_NO_MEASUREMENT_MANAGER_CLASS");
                C1438a c1438a2 = f17829d;
                if (c1438a2 == null) {
                    k.k("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_ara_failed_reason", e10.toString());
                c1438a2.a("gps_ara_failed", bundle2);
                return false;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
            return false;
        }
    }

    public final String b(C1191e c1191e) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = c1191e.f15680a;
            if (jSONObject != null && jSONObject.length() != 0) {
                Iterator<String> keys = jSONObject.keys();
                k.e(keys, "params.keys()");
                c cVar = new c(0, new O7.k(0), new c(2, new p(jSONObject, 3), new O7.a(new h(keys, 1))));
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) StringUtils.EMPTY);
                O7.b bVar = new O7.b(cVar);
                int i9 = 0;
                while (bVar.hasNext()) {
                    Object next = bVar.next();
                    i9++;
                    if (i9 > 1) {
                        sb.append((CharSequence) "&");
                    }
                    i.b(sb, next, null);
                }
                sb.append((CharSequence) StringUtils.EMPTY);
                return sb.toString();
            }
            return StringUtils.EMPTY;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final void c(String str, C1191e c1191e) {
        String str2 = f17827b;
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (O2.a.b(this)) {
                return;
            }
            try {
                String eventName = c1191e.f15680a.getString("_eventName");
                if (k.a(eventName, "_removed_")) {
                    return;
                }
                k.e(eventName, "eventName");
                if (!P7.h.E(eventName, "gps") && a()) {
                    Context a2 = s.a();
                    try {
                        MeasurementManager s5 = r.s(a2.getSystemService(r.u()));
                        if (s5 == null) {
                            s5 = MeasurementManager.get(a2.getApplicationContext());
                        }
                        if (s5 == null) {
                            Log.w(str2, "FAILURE_GET_MEASUREMENT_MANAGER");
                            C1438a c1438a = f17829d;
                            if (c1438a == null) {
                                k.k("gpsDebugLogger");
                                throw null;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("gps_ara_failed_reason", "Failed to get measurement manager");
                            c1438a.a("gps_ara_failed", bundle);
                            return;
                        }
                        String b9 = b(c1191e);
                        StringBuilder sb = new StringBuilder();
                        String str3 = f17830e;
                        if (str3 == null) {
                            k.k("serverUri");
                            throw null;
                        }
                        sb.append(str3);
                        sb.append("?app_id=");
                        sb.append(str);
                        sb.append('&');
                        sb.append(b9);
                        Uri parse = Uri.parse(sb.toString());
                        k.e(parse, "parse(\"$serverUri?$appId…=$applicationId&$params\")");
                        s5.registerTrigger(parse, s.c(), new C1536a(0));
                    } catch (Error e9) {
                        Log.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                        C1438a c1438a2 = f17829d;
                        if (c1438a2 == null) {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("gps_ara_failed_reason", e9.toString());
                        c1438a2.a("gps_ara_failed", bundle2);
                    } catch (Exception e10) {
                        Log.w(str2, "FAILURE_TRIGGER_REGISTRATION_FAILED");
                        C1438a c1438a3 = f17829d;
                        if (c1438a3 == null) {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("gps_ara_failed_reason", e10.toString());
                        c1438a3.a("gps_ara_failed", bundle3);
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final void d(String str, C1191e c1191e) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            s.c().execute(new F2.a(str, c1191e, 1));
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
