package r0;

import android.database.Cursor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f33168a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f33169b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f33170c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f33171d;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f33172a;

        /* renamed from: b, reason: collision with root package name */
        public final String f33173b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33174c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f33175d;

        /* renamed from: e, reason: collision with root package name */
        public final int f33176e;

        /* renamed from: f, reason: collision with root package name */
        public final String f33177f;

        /* renamed from: g, reason: collision with root package name */
        private final int f33178g;

        public a(String str, String str2, boolean z10, int i10, String str3, int i11) {
            this.f33172a = str;
            this.f33173b = str2;
            this.f33175d = z10;
            this.f33176e = i10;
            this.f33174c = a(str2);
            this.f33177f = str3;
            this.f33178g = i11;
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f33176e != aVar.f33176e || !this.f33172a.equals(aVar.f33172a) || this.f33175d != aVar.f33175d) {
                return false;
            }
            if (this.f33178g == 1 && aVar.f33178g == 2 && (str3 = this.f33177f) != null && !str3.equals(aVar.f33177f)) {
                return false;
            }
            if (this.f33178g == 2 && aVar.f33178g == 1 && (str2 = aVar.f33177f) != null && !str2.equals(this.f33177f)) {
                return false;
            }
            int i10 = this.f33178g;
            return (i10 == 0 || i10 != aVar.f33178g || ((str = this.f33177f) == null ? aVar.f33177f == null : str.equals(aVar.f33177f))) && this.f33174c == aVar.f33174c;
        }

        public int hashCode() {
            return (((((this.f33172a.hashCode() * 31) + this.f33174c) * 31) + (this.f33175d ? 1231 : 1237)) * 31) + this.f33176e;
        }

        public String toString() {
            return "Column{name='" + this.f33172a + "', type='" + this.f33173b + "', affinity='" + this.f33174c + "', notNull=" + this.f33175d + ", primaryKeyPosition=" + this.f33176e + ", defaultValue='" + this.f33177f + "'}";
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f33179a;

        /* renamed from: b, reason: collision with root package name */
        public final String f33180b;

        /* renamed from: c, reason: collision with root package name */
        public final String f33181c;

        /* renamed from: d, reason: collision with root package name */
        public final List f33182d;

        /* renamed from: e, reason: collision with root package name */
        public final List f33183e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.f33179a = str;
            this.f33180b = str2;
            this.f33181c = str3;
            this.f33182d = Collections.unmodifiableList(list);
            this.f33183e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f33179a.equals(bVar.f33179a) && this.f33180b.equals(bVar.f33180b) && this.f33181c.equals(bVar.f33181c) && this.f33182d.equals(bVar.f33182d)) {
                return this.f33183e.equals(bVar.f33183e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f33179a.hashCode() * 31) + this.f33180b.hashCode()) * 31) + this.f33181c.hashCode()) * 31) + this.f33182d.hashCode()) * 31) + this.f33183e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f33179a + "', onDelete='" + this.f33180b + "', onUpdate='" + this.f33181c + "', columnNames=" + this.f33182d + ", referenceColumnNames=" + this.f33183e + '}';
        }
    }

    static class c implements Comparable {

        /* renamed from: a, reason: collision with root package name */
        final int f33184a;

        /* renamed from: b, reason: collision with root package name */
        final int f33185b;

        /* renamed from: c, reason: collision with root package name */
        final String f33186c;

        /* renamed from: d, reason: collision with root package name */
        final String f33187d;

        c(int i10, int i11, String str, String str2) {
            this.f33184a = i10;
            this.f33185b = i11;
            this.f33186c = str;
            this.f33187d = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i10 = this.f33184a - cVar.f33184a;
            return i10 == 0 ? this.f33185b - cVar.f33185b : i10;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f33188a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33189b;

        /* renamed from: c, reason: collision with root package name */
        public final List f33190c;

        public d(String str, boolean z10, List list) {
            this.f33188a = str;
            this.f33189b = z10;
            this.f33190c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f33189b == dVar.f33189b && this.f33190c.equals(dVar.f33190c)) {
                return this.f33188a.startsWith("index_") ? dVar.f33188a.startsWith("index_") : this.f33188a.equals(dVar.f33188a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f33188a.startsWith("index_") ? -1184239155 : this.f33188a.hashCode()) * 31) + (this.f33189b ? 1 : 0)) * 31) + this.f33190c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f33188a + "', unique=" + this.f33189b + ", columns=" + this.f33190c + '}';
        }
    }

    public f(String str, Map map, Set set, Set set2) {
        this.f33168a = str;
        this.f33169b = Collections.unmodifiableMap(map);
        this.f33170c = Collections.unmodifiableSet(set);
        this.f33171d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static f a(t0.b bVar, String str) {
        return new f(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map b(t0.b bVar, String str) {
        Cursor j02 = bVar.j0("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (j02.getColumnCount() > 0) {
                int columnIndex = j02.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
                int columnIndex2 = j02.getColumnIndex("type");
                int columnIndex3 = j02.getColumnIndex("notnull");
                int columnIndex4 = j02.getColumnIndex("pk");
                int columnIndex5 = j02.getColumnIndex("dflt_value");
                while (j02.moveToNext()) {
                    String string = j02.getString(columnIndex);
                    hashMap.put(string, new a(string, j02.getString(columnIndex2), j02.getInt(columnIndex3) != 0, j02.getInt(columnIndex4), j02.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            j02.close();
        }
    }

    private static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(Constants.MessagePayloadKeys.FROM);
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < count; i10++) {
            cursor.moveToPosition(i10);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set d(t0.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor j02 = bVar.j0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = j02.getColumnIndex("id");
            int columnIndex2 = j02.getColumnIndex("seq");
            int columnIndex3 = j02.getColumnIndex("table");
            int columnIndex4 = j02.getColumnIndex("on_delete");
            int columnIndex5 = j02.getColumnIndex("on_update");
            List<c> c10 = c(j02);
            int count = j02.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                j02.moveToPosition(i10);
                if (j02.getInt(columnIndex2) == 0) {
                    int i11 = j02.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : c10) {
                        if (cVar.f33184a == i11) {
                            arrayList.add(cVar.f33186c);
                            arrayList2.add(cVar.f33187d);
                        }
                    }
                    hashSet.add(new b(j02.getString(columnIndex3), j02.getString(columnIndex4), j02.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            j02.close();
            return hashSet;
        } catch (Throwable th) {
            j02.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static d e(t0.b bVar, String str, boolean z10) {
        Cursor j02 = bVar.j0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = j02.getColumnIndex("seqno");
            int columnIndex2 = j02.getColumnIndex("cid");
            int columnIndex3 = j02.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (j02.moveToNext()) {
                    if (j02.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(j02.getInt(columnIndex)), j02.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                d dVar = new d(str, z10, arrayList);
                j02.close();
                return dVar;
            }
            j02.close();
            return null;
        } catch (Throwable th) {
            j02.close();
            throw th;
        }
    }

    private static Set f(t0.b bVar, String str) {
        Cursor j02 = bVar.j0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = j02.getColumnIndex(AppMeasurementSdk.ConditionalUserProperty.NAME);
            int columnIndex2 = j02.getColumnIndex("origin");
            int columnIndex3 = j02.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (j02.moveToNext()) {
                    if ("c".equals(j02.getString(columnIndex2))) {
                        String string = j02.getString(columnIndex);
                        boolean z10 = true;
                        if (j02.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        d e10 = e(bVar, string, z10);
                        if (e10 == null) {
                            return null;
                        }
                        hashSet.add(e10);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            j02.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f33168a;
        if (str == null ? fVar.f33168a != null : !str.equals(fVar.f33168a)) {
            return false;
        }
        Map map = this.f33169b;
        if (map == null ? fVar.f33169b != null : !map.equals(fVar.f33169b)) {
            return false;
        }
        Set set2 = this.f33170c;
        if (set2 == null ? fVar.f33170c != null : !set2.equals(fVar.f33170c)) {
            return false;
        }
        Set set3 = this.f33171d;
        if (set3 == null || (set = fVar.f33171d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f33168a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f33169b;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.f33170c;
        return hashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f33168a + "', columns=" + this.f33169b + ", foreignKeys=" + this.f33170c + ", indices=" + this.f33171d + '}';
    }
}
