package x4;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.genexus.android.websockets.WebSocketClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
class f extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private final b f36106a;

    public f(Context context, b bVar) {
        super(context, bVar.getName(), (SQLiteDatabase.CursorFactory) null, bVar.e());
        this.f36106a = bVar;
    }

    private static Pair C(List list) {
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = new String[list.size()];
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (i10 != 0) {
                sb2.append(" AND ");
            }
            sb2.append((String) pair.first);
            String str = (String) pair.second;
            if (str != null) {
                sb2.append(" = ?");
                strArr[i10] = str;
                i10++;
            } else {
                sb2.append(" IS NULL");
            }
        }
        return new Pair(sb2.toString(), strArr);
    }

    private static Pair F(r3.b bVar, Collection collection, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            arrayList.add(Pair.create(aVar.a(), G(bVar, aVar)));
        }
        if (list != null) {
            arrayList.addAll(list);
        }
        return C(arrayList);
    }

    private static String G(r3.b bVar, a aVar) {
        Object a10 = bVar.a(aVar.getName());
        if (a10 == null) {
            return null;
        }
        String obj = a10.toString();
        int b10 = aVar.b();
        if (b10 == 1 || b10 == 2 || b10 == 3 || b10 == 4) {
            return obj;
        }
        if (b10 == 5) {
            return (obj == null || !obj.equalsIgnoreCase("true")) ? WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED : WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED;
        }
        if (b10 == 7) {
            return obj;
        }
        throw new IllegalArgumentException(String.format("Unexpected type in WHERE argument %s (%s)", aVar.getName(), Integer.valueOf(aVar.b())));
    }

    static String[] a(String str, Collection collection) {
        String str2;
        String[] strArr = new String[collection.size()];
        Iterator it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            int i11 = i10 + 1;
            StringBuilder sb2 = new StringBuilder();
            if (str != null) {
                str2 = str + ".";
            } else {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append(aVar.a());
            strArr[i10] = sb2.toString();
            i10 = i11;
        }
        return strArr;
    }

    private static List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Pair("QueryBaseUri", 1));
        arrayList2.add(new Pair("QueryParameters", 1));
        arrayList2.add(new Pair("QueryServerTimestamp", 4));
        arrayList2.add(new Pair("QueryClientTimestamp", 4));
        arrayList2.add(new Pair("QueryIsComplete", 5));
        arrayList2.add(new Pair("QueryRowCount", 2));
        arrayList2.add(new Pair("QueryHash", 1));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("QueryBaseUri");
        arrayList3.add("QueryParameters");
        arrayList.add(c("_Queries", arrayList2, arrayList3));
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new Pair("QueryId", 2));
        arrayList4.add(new Pair("EntityId", 2));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add("QueryId");
        arrayList5.add("EntityId");
        arrayList.add(c("_QueryEntities", arrayList4, arrayList5));
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new Pair("OperationUri", 1));
        arrayList6.add(new Pair("OperationType", 2));
        arrayList6.add(new Pair("OperationData", 1));
        arrayList6.add(new Pair("OperationDataKey", 1));
        arrayList6.add(new Pair("OperationStatus", 2));
        arrayList6.add(new Pair("OperationStartTimestamp", 4));
        arrayList6.add(new Pair("OperationStatusTimestamp", 4));
        arrayList.add(c("_Operations", arrayList6, null));
        return arrayList;
    }

    private static String c(String str, List list, List list2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CREATE TABLE ");
        sb2.append(str);
        sb2.append(" (");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(((String) pair.first) + " " + u(((Integer) pair.second).intValue()));
        }
        sb2.append(g0.f34473r.B(arrayList, ", "));
        if (list2 != null && list2.size() != 0) {
            sb2.append(", PRIMARY KEY (");
            sb2.append(g0.f34473r.B(list2, ", "));
            sb2.append(")");
        }
        sb2.append(")");
        return sb2.toString();
    }

    private static String d(k kVar) {
        ArrayList arrayList = new ArrayList();
        for (a aVar : kVar.a()) {
            arrayList.add(new Pair(aVar.a(), Integer.valueOf(aVar.b())));
        }
        if (arrayList.size() == 0) {
            arrayList.add(new Pair("__Dummy", 2));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = kVar.d().iterator();
        while (it.hasNext()) {
            arrayList2.add(((a) it.next()).a());
        }
        if (kVar.c().size() != 0) {
            arrayList.add(new Pair("__ExtraKeyHash", 1));
            arrayList2.add("__ExtraKeyHash");
        }
        return c(kVar.f(), arrayList, arrayList2);
    }

    private static void e(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        Cursor query = sQLiteDatabase.query("sqlite_master", new String[]{AppMeasurementSdk.ConditionalUserProperty.NAME}, "type = 'table'", null, null, null, AppMeasurementSdk.ConditionalUserProperty.NAME);
        while (query.moveToNext()) {
            try {
                String string = query.getString(0);
                if (!string.equalsIgnoreCase("android_metadata")) {
                    arrayList.add(string);
                }
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL("DROP TABLE " + r((String) it.next()));
        }
    }

    static void f(r3.b bVar, k kVar) {
        for (a aVar : kVar.d()) {
            if (bVar.a(aVar.getName()) == null) {
                bVar.b(aVar.getName(), "");
            }
        }
    }

    private static String g(k kVar, r3.b bVar) {
        if (kVar.c().size() == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (a aVar : kVar.c()) {
            sb2.append(aVar.a());
            sb2.append("=");
            sb2.append(p(bVar, aVar));
            sb2.append(";");
        }
        return g0.f34473r.k(sb2.toString());
    }

    static Pair h(r3.b bVar, k kVar) {
        ArrayList arrayList;
        if (kVar.c().size() != 0) {
            String g10 = g(kVar, bVar);
            arrayList = new ArrayList();
            arrayList.add(Pair.create("__ExtraKeyHash", g10));
        } else {
            arrayList = null;
        }
        return F(bVar, kVar.d(), arrayList);
    }

    static List i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("_Queries");
        arrayList.add("_QueryEntities");
        arrayList.add("_Operations");
        return arrayList;
    }

    private static Long j(String str) {
        String trim = str.trim();
        if (!v.d(trim)) {
            return 0L;
        }
        try {
            return Long.valueOf(Long.parseLong(trim));
        } catch (NumberFormatException e10) {
            try {
                return Long.valueOf(new BigDecimal(trim).longValue());
            } catch (NumberFormatException unused) {
                g0.f34465j.j("EntityDatabase", "putValueInt", e10);
                return null;
            }
        }
    }

    private static void k(r3.b bVar, a aVar, ContentValues contentValues) {
        String a10 = aVar.a();
        String p10 = p(bVar, aVar);
        if (p10 != null) {
            switch (aVar.b()) {
                case 1:
                case 3:
                case 4:
                case 7:
                case 8:
                    contentValues.put(a10, p10);
                    return;
                case 2:
                    contentValues.put(a10, j(p10));
                    return;
                case 5:
                    contentValues.put(a10, Boolean.valueOf(p10.equalsIgnoreCase("true")));
                    return;
                case 6:
                    break;
                default:
                    throw new IllegalArgumentException(String.format("Unexpected type in putValue %s (%s)", aVar.getName(), Integer.valueOf(aVar.b())));
            }
        }
        contentValues.putNull(a10);
    }

    static void n(Cursor cursor, a aVar, r3.b bVar) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow(aVar.getName()));
        if (string != null) {
            if (aVar.b() == 5) {
                string = string.toString().equalsIgnoreCase(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED) ? "true" : "false";
            }
            bVar.Q(aVar.getName(), string);
        }
    }

    private static String p(r3.b bVar, a aVar) {
        Object a10 = bVar.a(aVar.getName());
        if (a10 == null) {
            return null;
        }
        if (aVar.b() == 8) {
            if (a10 instanceof r3.a) {
                return ((p5.a) ((r3.a) a10).t((short) 2)).toString();
            }
            if (a10 instanceof r3.b) {
                return ((p5.b) ((r3.b) a10).u0((short) 2)).toString();
            }
        }
        return a10.toString();
    }

    static String r(String str) {
        return "[" + str + "]";
    }

    private static String u(int i10) {
        switch (i10) {
            case 1:
            case 7:
            case 8:
                return "CHARACTER";
            case 2:
            case 4:
            case 5:
                return "INT";
            case 3:
                return "CHARACTER";
            case 6:
                return "BLOB";
            default:
                throw new IllegalArgumentException(String.format("Unexpected type: %s", Integer.valueOf(i10)));
        }
    }

    static ContentValues v(r3.b bVar, Collection collection) {
        ContentValues contentValues = new ContentValues(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            k(bVar, (a) it.next(), contentValues);
        }
        return contentValues;
    }

    static ContentValues w(r3.b bVar, k kVar) {
        ContentValues v10 = v(bVar, kVar.a());
        if (kVar.c().size() != 0) {
            v10.put("__ExtraKeyHash", g(kVar, bVar));
        }
        return v10;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        g0.f34465j.v("EntityDatabase", "Creating local database...");
        e(sQLiteDatabase);
        Iterator it = b().iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL((String) it.next());
        }
        Iterator it2 = this.f36106a.c().iterator();
        while (it2.hasNext()) {
            sQLiteDatabase.execSQL(d((k) it2.next()));
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        g0.f34465j.v("EntityDatabase", "Erasing local database...");
        e(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        g0.f34465j.v("EntityDatabase", "Erasing local database...");
        e(sQLiteDatabase);
        onCreate(sQLiteDatabase);
    }
}
