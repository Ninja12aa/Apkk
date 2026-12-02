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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f11409a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f11410b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11411c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f11412d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f11413a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11414b;

        /* renamed from: c, reason: collision with root package name */
        public final int f11415c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f11416d;

        /* renamed from: e, reason: collision with root package name */
        public final int f11417e;

        /* renamed from: f, reason: collision with root package name */
        public final String f11418f;

        /* renamed from: g, reason: collision with root package name */
        private final int f11419g;

        public a(String str, String str2, boolean z6, int i6, String str3, int i7) {
            this.f11413a = str;
            this.f11414b = str2;
            this.f11416d = z6;
            this.f11417e = i6;
            this.f11415c = a(str2);
            this.f11418f = str3;
            this.f11419g = i7;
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
                if (this.f11417e != aVar.f11417e || !this.f11413a.equals(aVar.f11413a) || this.f11416d != aVar.f11416d) {
                    return false;
                }
                if (this.f11419g == 1 && aVar.f11419g == 2 && (str3 = this.f11418f) != null && !str3.equals(aVar.f11418f)) {
                    return false;
                }
                if (this.f11419g == 2 && aVar.f11419g == 1 && (str2 = aVar.f11418f) != null && !str2.equals(this.f11418f)) {
                    return false;
                }
                int i6 = this.f11419g;
                if ((i6 == 0 || i6 != aVar.f11419g || ((str = this.f11418f) == null ? aVar.f11418f == null : str.equals(aVar.f11418f))) && this.f11415c == aVar.f11415c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i6;
            int hashCode = ((this.f11413a.hashCode() * 31) + this.f11415c) * 31;
            if (this.f11416d) {
                i6 = 1231;
            } else {
                i6 = 1237;
            }
            return ((hashCode + i6) * 31) + this.f11417e;
        }

        public String toString() {
            return "Column{name='" + this.f11413a + "', type='" + this.f11414b + "', affinity='" + this.f11415c + "', notNull=" + this.f11416d + ", primaryKeyPosition=" + this.f11417e + ", defaultValue='" + this.f11418f + "'}";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final String f11420a;

        /* renamed from: b, reason: collision with root package name */
        public final String f11421b;

        /* renamed from: c, reason: collision with root package name */
        public final String f11422c;

        /* renamed from: d, reason: collision with root package name */
        public final List f11423d;

        /* renamed from: e, reason: collision with root package name */
        public final List f11424e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.f11420a = str;
            this.f11421b = str2;
            this.f11422c = str3;
            this.f11423d = DesugarCollections.unmodifiableList(list);
            this.f11424e = DesugarCollections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.f11420a.equals(bVar.f11420a) || !this.f11421b.equals(bVar.f11421b) || !this.f11422c.equals(bVar.f11422c) || !this.f11423d.equals(bVar.f11423d)) {
                return false;
            }
            return this.f11424e.equals(bVar.f11424e);
        }

        public int hashCode() {
            return (((((((this.f11420a.hashCode() * 31) + this.f11421b.hashCode()) * 31) + this.f11422c.hashCode()) * 31) + this.f11423d.hashCode()) * 31) + this.f11424e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f11420a + "', onDelete='" + this.f11421b + "', onUpdate='" + this.f11422c + "', columnNames=" + this.f11423d + ", referenceColumnNames=" + this.f11424e + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements Comparable {

        /* renamed from: b, reason: collision with root package name */
        final int f11425b;

        /* renamed from: e, reason: collision with root package name */
        final int f11426e;

        /* renamed from: f, reason: collision with root package name */
        final String f11427f;

        /* renamed from: g, reason: collision with root package name */
        final String f11428g;

        c(int i6, int i7, String str, String str2) {
            this.f11425b = i6;
            this.f11426e = i7;
            this.f11427f = str;
            this.f11428g = str2;
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i6 = this.f11425b - cVar.f11425b;
            if (i6 == 0) {
                return this.f11426e - cVar.f11426e;
            }
            return i6;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final String f11429a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11430b;

        /* renamed from: c, reason: collision with root package name */
        public final List f11431c;

        public d(String str, boolean z6, List list) {
            this.f11429a = str;
            this.f11430b = z6;
            this.f11431c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f11430b != dVar.f11430b || !this.f11431c.equals(dVar.f11431c)) {
                return false;
            }
            if (this.f11429a.startsWith("index_")) {
                return dVar.f11429a.startsWith("index_");
            }
            return this.f11429a.equals(dVar.f11429a);
        }

        public int hashCode() {
            int hashCode;
            if (this.f11429a.startsWith("index_")) {
                hashCode = -1184239155;
            } else {
                hashCode = this.f11429a.hashCode();
            }
            return (((hashCode * 31) + (this.f11430b ? 1 : 0)) * 31) + this.f11431c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f11429a + "', unique=" + this.f11430b + ", columns=" + this.f11431c + '}';
        }
    }

    public f(String str, Map map, Set set, Set set2) {
        Set unmodifiableSet;
        this.f11409a = str;
        this.f11410b = DesugarCollections.unmodifiableMap(map);
        this.f11411c = DesugarCollections.unmodifiableSet(set);
        if (set2 == null) {
            unmodifiableSet = null;
        } else {
            unmodifiableSet = DesugarCollections.unmodifiableSet(set2);
        }
        this.f11412d = unmodifiableSet;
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
                        if (cVar.f11425b == i7) {
                            arrayList.add(cVar.f11427f);
                            arrayList2.add(cVar.f11428g);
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
        String str = this.f11409a;
        if (str == null ? fVar.f11409a != null : !str.equals(fVar.f11409a)) {
            return false;
        }
        Map map = this.f11410b;
        if (map == null ? fVar.f11410b != null : !map.equals(fVar.f11410b)) {
            return false;
        }
        Set set2 = this.f11411c;
        if (set2 == null ? fVar.f11411c != null : !set2.equals(fVar.f11411c)) {
            return false;
        }
        Set set3 = this.f11412d;
        if (set3 == null || (set = fVar.f11412d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        int i6;
        int i7;
        String str = this.f11409a;
        int i8 = 0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = i6 * 31;
        Map map = this.f11410b;
        if (map != null) {
            i7 = map.hashCode();
        } else {
            i7 = 0;
        }
        int i10 = (i9 + i7) * 31;
        Set set = this.f11411c;
        if (set != null) {
            i8 = set.hashCode();
        }
        return i10 + i8;
    }

    public String toString() {
        return "TableInfo{name='" + this.f11409a + "', columns=" + this.f11410b + ", foreignKeys=" + this.f11411c + ", indices=" + this.f11412d + '}';
    }
}
