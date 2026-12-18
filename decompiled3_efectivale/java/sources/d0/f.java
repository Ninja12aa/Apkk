package d0;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.onesignal.outcomes.OSOutcomeConstants;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f11406a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f11407b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11408c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f11409d;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f11410a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11411b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11412c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f11413d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11414e;

        /* renamed from: f, reason: collision with root package name */
        public final String f11415f;

        /* renamed from: g, reason: collision with root package name */
        private final int f11416g;

        public a(String str, String str2, boolean z6, int i6, String str3, int i7) {
            this.f11410a = str;
            this.f11411b = str2;
            this.f11413d = z6;
            this.f11414e = i6;
            this.f11412c = a(str2);
            this.f11415f = str3;
            this.f11416g = i7;
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (!upperCase.contains("CHAR") && !upperCase.contains("CLOB") && !upperCase.contains("TEXT")) {
                if (upperCase.contains("BLOB")) {
                    return 5;
                }
                if (!upperCase.contains("REAL") && !upperCase.contains("FLOA") && !upperCase.contains("DOUB")) {
                    return 1;
                }
                return 4;
            }
            return 2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f11414e != aVar.f11414e || !this.f11410a.equals(aVar.f11410a) || this.f11413d != aVar.f11413d) {
                    return false;
                }
                if (this.f11416g == 1 && aVar.f11416g == 2 && (str3 = this.f11415f) != null && !str3.equals(aVar.f11415f)) {
                    return false;
                }
                if (this.f11416g == 2 && aVar.f11416g == 1 && (str2 = aVar.f11415f) != null && !str2.equals(this.f11415f)) {
                    return false;
                }
                int i6 = this.f11416g;
                if ((i6 == 0 || i6 != aVar.f11416g || ((str = this.f11415f) == null ? aVar.f11415f == null : str.equals(aVar.f11415f))) && this.f11412c == aVar.f11412c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i6;
            int hashCode = ((this.f11410a.hashCode() * 31) + this.f11412c) * 31;
            if (this.f11413d) {
                i6 = 1231;
            } else {
                i6 = 1237;
            }
            return ((hashCode + i6) * 31) + this.f11414e;
        }

        public String toString() {
            return "Column{name='" + this.f11410a + "', type='" + this.f11411b + "', affinity='" + this.f11412c + "', notNull=" + this.f11413d + ", primaryKeyPosition=" + this.f11414e + ", defaultValue='" + this.f11415f + "'}";
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f11417a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11418b;

        /* renamed from: c, reason: collision with root package name */
        public final String f11419c;

        /* renamed from: d, reason: collision with root package name */
        public final List f11420d;

        /* renamed from: e, reason: collision with root package name */
        public final List f11421e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.f11417a = str;
            this.f11418b = str2;
            this.f11419c = str3;
            this.f11420d = DesugarCollections.unmodifiableList(list);
            this.f11421e = DesugarCollections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.f11417a.equals(bVar.f11417a) || !this.f11418b.equals(bVar.f11418b) || !this.f11419c.equals(bVar.f11419c) || !this.f11420d.equals(bVar.f11420d)) {
                return false;
            }
            return this.f11421e.equals(bVar.f11421e);
        }

        public int hashCode() {
            return (((((((this.f11417a.hashCode() * 31) + this.f11418b.hashCode()) * 31) + this.f11419c.hashCode()) * 31) + this.f11420d.hashCode()) * 31) + this.f11421e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f11417a + "', onDelete='" + this.f11418b + "', onUpdate='" + this.f11419c + "', columnNames=" + this.f11420d + ", referenceColumnNames=" + this.f11421e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class c implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        final int f11422b;

        /* renamed from: e, reason: collision with root package name */
        final int f11423e;

        /* renamed from: f, reason: collision with root package name */
        final String f11424f;

        /* renamed from: g, reason: collision with root package name */
        final String f11425g;

        c(int i6, int i7, String str, String str2) {
            this.f11422b = i6;
            this.f11423e = i7;
            this.f11424f = str;
            this.f11425g = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i6 = this.f11422b - cVar.f11422b;
            if (i6 == 0) {
                return this.f11423e - cVar.f11423e;
            }
            return i6;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f11426a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11427b;

        /* renamed from: c, reason: collision with root package name */
        public final List f11428c;

        public d(String str, boolean z6, List list) {
            this.f11426a = str;
            this.f11427b = z6;
            this.f11428c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f11427b != dVar.f11427b || !this.f11428c.equals(dVar.f11428c)) {
                return false;
            }
            if (this.f11426a.startsWith("index_")) {
                return dVar.f11426a.startsWith("index_");
            }
            return this.f11426a.equals(dVar.f11426a);
        }

        public int hashCode() {
            int hashCode;
            if (this.f11426a.startsWith("index_")) {
                hashCode = -1184239155;
            } else {
                hashCode = this.f11426a.hashCode();
            }
            return (((hashCode * 31) + (this.f11427b ? 1 : 0)) * 31) + this.f11428c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f11426a + "', unique=" + this.f11427b + ", columns=" + this.f11428c + '}';
        }
    }

    public f(String str, Map map, Set set, Set set2) {
        Set unmodifiableSet;
        this.f11406a = str;
        this.f11407b = DesugarCollections.unmodifiableMap(map);
        this.f11408c = DesugarCollections.unmodifiableSet(set);
        if (set2 == null) {
            unmodifiableSet = null;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set2);
        }
        this.f11409d = unmodifiableSet;
    }

    public static f a(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return new f(str, b(supportSQLiteDatabase, str), d(supportSQLiteDatabase, str), f(supportSQLiteDatabase, str));
    }

    private static Map b(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        boolean z6;
        Cursor J = supportSQLiteDatabase.J("PRAGMA table_info(`" + str + "`)");
        HashMap hashMap = new HashMap();
        try {
            if (J.getColumnCount() > 0) {
                int columnIndex = J.getColumnIndex("name");
                int columnIndex2 = J.getColumnIndex("type");
                int columnIndex3 = J.getColumnIndex("notnull");
                int columnIndex4 = J.getColumnIndex("pk");
                int columnIndex5 = J.getColumnIndex("dflt_value");
                while (J.moveToNext()) {
                    String string = J.getString(columnIndex);
                    String string2 = J.getString(columnIndex2);
                    if (J.getInt(columnIndex3) != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hashMap.put(string, new a(string, string2, z6, J.getInt(columnIndex4), J.getString(columnIndex5), 2));
                }
            }
            return hashMap;
        } finally {
            J.close();
        }
    }

    private static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(OSOutcomeConstants.OUTCOME_ID);
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < count; i6++) {
            cursor.moveToPosition(i6);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set d(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        Cursor J = supportSQLiteDatabase.J("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex(OSOutcomeConstants.OUTCOME_ID);
            int columnIndex2 = J.getColumnIndex("seq");
            int columnIndex3 = J.getColumnIndex("table");
            int columnIndex4 = J.getColumnIndex("on_delete");
            int columnIndex5 = J.getColumnIndex("on_update");
            List<c> c7 = c(J);
            int count = J.getCount();
            for (int i6 = 0; i6 < count; i6++) {
                J.moveToPosition(i6);
                if (J.getInt(columnIndex2) == 0) {
                    int i7 = J.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : c7) {
                        if (cVar.f11422b == i7) {
                            arrayList.add(cVar.f11424f);
                            arrayList2.add(cVar.f11425g);
                        }
                    }
                    hashSet.add(new b(J.getString(columnIndex3), J.getString(columnIndex4), J.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            J.close();
            return hashSet;
        } catch (Throwable th) {
            J.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static d e(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z6) {
        Cursor J = supportSQLiteDatabase.J("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex("seqno");
            int columnIndex2 = J.getColumnIndex("cid");
            int columnIndex3 = J.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (J.moveToNext()) {
                    if (J.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(J.getInt(columnIndex)), J.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                d dVar = new d(str, z6, arrayList);
                J.close();
                return dVar;
            }
            J.close();
            return null;
        } catch (Throwable th) {
            J.close();
            throw th;
        }
    }

    private static Set f(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Cursor J = supportSQLiteDatabase.J("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = J.getColumnIndex("name");
            int columnIndex2 = J.getColumnIndex("origin");
            int columnIndex3 = J.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (J.moveToNext()) {
                    if ("c".equals(J.getString(columnIndex2))) {
                        String string = J.getString(columnIndex);
                        boolean z6 = true;
                        if (J.getInt(columnIndex3) != 1) {
                            z6 = false;
                        }
                        d e6 = e(supportSQLiteDatabase, string, z6);
                        if (e6 == null) {
                            return null;
                        }
                        hashSet.add(e6);
                    }
                }
                return hashSet;
            }
            return null;
        } finally {
            J.close();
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
        String str = this.f11406a;
        if (str == null ? fVar.f11406a != null : !str.equals(fVar.f11406a)) {
            return false;
        }
        Map map = this.f11407b;
        if (map == null ? fVar.f11407b != null : !map.equals(fVar.f11407b)) {
            return false;
        }
        Set set2 = this.f11408c;
        if (set2 == null ? fVar.f11408c != null : !set2.equals(fVar.f11408c)) {
            return false;
        }
        Set set3 = this.f11409d;
        if (set3 == null || (set = fVar.f11409d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        int i6;
        int i7;
        String str = this.f11406a;
        int i8 = 0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = i6 * 31;
        Map map = this.f11407b;
        if (map != null) {
            i7 = map.hashCode();
        } else {
            i7 = 0;
        }
        int i10 = (i9 + i7) * 31;
        Set set = this.f11408c;
        if (set != null) {
            i8 = set.hashCode();
        }
        return i10 + i8;
    }

    public String toString() {
        return "TableInfo{name='" + this.f11406a + "', columns=" + this.f11407b + ", foreignKeys=" + this.f11408c + ", indices=" + this.f11409d + '}';
    }
}
