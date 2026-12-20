package h7;

import android.content.ContentValues;
import android.database.Cursor;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import com.onesignal.a3;
import com.onesignal.c4;
import com.onesignal.e2;
import f7.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final e2 f28709a;

    /* renamed from: b, reason: collision with root package name */
    private final c4 f28710b;

    /* renamed from: c, reason: collision with root package name */
    private final a3 f28711c;

    public b(e2 e2Var, c4 c4Var, a3 a3Var) {
        aa.k.f(e2Var, "logger");
        aa.k.f(c4Var, "dbHelper");
        aa.k.f(a3Var, "preferences");
        this.f28709a = e2Var;
        this.f28710b = c4Var;
        this.f28711c = a3Var;
    }

    private final void a(List list, JSONArray jSONArray, f7.b bVar) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    aa.k.e(string, "influenceId");
                    list.add(new i7.a(string, bVar));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private final void b(List list, i7.e eVar) {
        if (eVar != null) {
            JSONArray a10 = eVar.a();
            JSONArray b10 = eVar.b();
            a(list, a10, f7.b.IAM);
            a(list, b10, f7.b.NOTIFICATION);
        }
    }

    private final i7.d f(f7.c cVar, i7.e eVar, i7.e eVar2, String str, i7.d dVar) {
        i7.d c10;
        i7.d d10;
        int i10 = a.f28708b[cVar.ordinal()];
        if (i10 == 1) {
            eVar.c(new JSONArray(str));
            return (dVar == null || (c10 = dVar.c(eVar)) == null) ? new i7.d(eVar, null) : c10;
        }
        if (i10 != 2) {
            return dVar;
        }
        eVar2.c(new JSONArray(str));
        return (dVar == null || (d10 = dVar.d(eVar2)) == null) ? new i7.d(null, eVar2) : d10;
    }

    private final i7.d h(f7.c cVar, i7.e eVar, i7.e eVar2, String str) {
        i7.d dVar;
        int i10 = a.f28707a[cVar.ordinal()];
        if (i10 == 1) {
            eVar.d(new JSONArray(str));
            dVar = new i7.d(eVar, null);
        } else {
            if (i10 != 2) {
                return null;
            }
            eVar2.d(new JSONArray(str));
            dVar = new i7.d(null, eVar2);
        }
        return dVar;
    }

    public final synchronized void c(String str, String str2) {
        aa.k.f(str, "notificationTableName");
        aa.k.f(str2, "notificationIdColumnName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NOT EXISTS(SELECT NULL FROM ");
        sb2.append(str);
        sb2.append(" n ");
        sb2.append("WHERE");
        sb2.append(" n.");
        sb2.append(str2);
        sb2.append(" = ");
        sb2.append("channel_influence_id");
        sb2.append(" AND ");
        sb2.append("channel_type");
        sb2.append(" = \"");
        String bVar = f7.b.NOTIFICATION.toString();
        Locale locale = Locale.ROOT;
        aa.k.e(locale, "Locale.ROOT");
        if (bVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = bVar.toLowerCase(locale);
        aa.k.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        sb2.append(lowerCase);
        sb2.append("\")");
        this.f28710b.d("cached_unique_outcome", sb2.toString(), null);
    }

    public final synchronized void d(i7.b bVar) {
        aa.k.f(bVar, Constants.FirelogAnalytics.PARAM_EVENT);
        this.f28710b.d("outcome", "timestamp = ?", new String[]{String.valueOf(bVar.c())});
    }

    public final synchronized List e() {
        ArrayList arrayList;
        Cursor c10;
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            c10 = this.f28710b.c("outcome", null, null, null, null, null, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (c10.moveToFirst()) {
                do {
                    String string = c10.getString(c10.getColumnIndex("notification_influence_type"));
                    c.a aVar = f7.c.f27846f;
                    f7.c a10 = aVar.a(string);
                    f7.c a11 = aVar.a(c10.getString(c10.getColumnIndex("iam_influence_type")));
                    String string2 = c10.getString(c10.getColumnIndex("notification_ids"));
                    if (string2 == null) {
                        string2 = "[]";
                    }
                    String string3 = c10.getString(c10.getColumnIndex("iam_ids"));
                    if (string3 == null) {
                        string3 = "[]";
                    }
                    String str = string3;
                    String string4 = c10.getString(c10.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME));
                    float f10 = c10.getFloat(c10.getColumnIndex("weight"));
                    long j10 = c10.getLong(c10.getColumnIndex("timestamp"));
                    try {
                        i7.e eVar = new i7.e(null, null, 3, null);
                        i7.e eVar2 = new i7.e(null, null, 3, null);
                        i7.d h10 = h(a10, eVar, eVar2, string2);
                        f(a11, eVar, eVar2, str, h10);
                        if (h10 == null) {
                            h10 = new i7.d(null, null);
                        }
                        i7.d dVar = h10;
                        aa.k.e(string4, AppMeasurementSdk.ConditionalUserProperty.NAME);
                        arrayList.add(new i7.b(string4, dVar, f10, j10));
                    } catch (JSONException e10) {
                        this.f28709a.a("Generating JSONArray from notifications ids outcome:JSON Failed.", e10);
                    }
                } while (c10.moveToNext());
            }
            if (!c10.isClosed()) {
                c10.close();
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = c10;
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0095, code lost:
    
        if (r4.isClosed() == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a6, code lost:
    
        if (r4.isClosed() == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List g(String str, List list) {
        ArrayList arrayList;
        aa.k.f(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
        aa.k.f(list, "influences");
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    f7.a aVar = (f7.a) it.next();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray b10 = aVar.b();
                    if (b10 != null) {
                        int length = b10.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            String string = b10.getString(i10);
                            cursor = this.f28710b.b("cached_unique_outcome", new String[0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[]{string, aVar.c().toString(), str}, null, null, null, WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                            aa.k.e(cursor, "cursor");
                            if (cursor.getCount() == 0) {
                                jSONArray.put(string);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            f7.a a10 = aVar.a();
                            a10.e(jSONArray);
                            arrayList.add(a10);
                        }
                    }
                }
                if (cursor != null) {
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
                if (cursor != null) {
                }
            }
        } catch (Throwable th) {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
        return arrayList;
    }

    public final Set i() {
        a3 a3Var = this.f28711c;
        return a3Var.c(a3Var.f(), "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", null);
    }

    public final boolean j() {
        a3 a3Var = this.f28711c;
        return a3Var.j(a3Var.f(), this.f28711c.h(), false);
    }

    public final synchronized void k(i7.b bVar) {
        f7.c cVar;
        i7.e b10;
        i7.e a10;
        f7.c cVar2;
        try {
            aa.k.f(bVar, "eventParams");
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            f7.c cVar3 = f7.c.UNATTRIBUTED;
            i7.d b11 = bVar.b();
            if (b11 == null || (a10 = b11.a()) == null) {
                cVar = cVar3;
            } else {
                JSONArray b12 = a10.b();
                if (b12 == null || b12.length() <= 0) {
                    cVar2 = cVar3;
                } else {
                    cVar2 = f7.c.DIRECT;
                    jSONArray = b12;
                }
                JSONArray a11 = a10.a();
                if (a11 != null && a11.length() > 0) {
                    cVar3 = f7.c.DIRECT;
                    jSONArray2 = a11;
                }
                cVar = cVar3;
                cVar3 = cVar2;
            }
            i7.d b13 = bVar.b();
            if (b13 != null && (b10 = b13.b()) != null) {
                JSONArray b14 = b10.b();
                if (b14 != null && b14.length() > 0) {
                    cVar3 = f7.c.INDIRECT;
                    jSONArray = b14;
                }
                JSONArray a12 = b10.a();
                if (a12 != null && a12.length() > 0) {
                    cVar = f7.c.INDIRECT;
                    jSONArray2 = a12;
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("notification_ids", jSONArray.toString());
            contentValues.put("iam_ids", jSONArray2.toString());
            String obj = cVar3.toString();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = obj.toLowerCase();
            aa.k.e(lowerCase, "(this as java.lang.String).toLowerCase()");
            contentValues.put("notification_influence_type", lowerCase);
            String obj2 = cVar.toString();
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase2 = obj2.toLowerCase();
            aa.k.e(lowerCase2, "(this as java.lang.String).toLowerCase()");
            contentValues.put("iam_influence_type", lowerCase2);
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, bVar.a());
            contentValues.put("weight", Float.valueOf(bVar.d()));
            contentValues.put("timestamp", Long.valueOf(bVar.c()));
            this.f28710b.e("outcome", null, contentValues);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(Set set) {
        a3 a3Var = this.f28711c;
        String f10 = a3Var.f();
        aa.k.c(set);
        a3Var.g(f10, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", set);
    }

    public final synchronized void m(i7.b bVar) {
        try {
            aa.k.f(bVar, "eventParams");
            this.f28709a.b("OneSignal saveUniqueOutcomeEventParams: " + bVar);
            String a10 = bVar.a();
            ArrayList<i7.a> arrayList = new ArrayList();
            i7.d b10 = bVar.b();
            i7.e a11 = b10 != null ? b10.a() : null;
            i7.d b11 = bVar.b();
            i7.e b12 = b11 != null ? b11.b() : null;
            b(arrayList, a11);
            b(arrayList, b12);
            for (i7.a aVar : arrayList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("channel_influence_id", aVar.b());
                contentValues.put("channel_type", aVar.a().toString());
                contentValues.put(AppMeasurementSdk.ConditionalUserProperty.NAME, a10);
                this.f28710b.e("cached_unique_outcome", null, contentValues);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
