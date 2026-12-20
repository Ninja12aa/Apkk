package p207n1;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p013ad.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.I;
import p174kotlin.collections.M;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p287s1.g;
import p287s1.k;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0004\u000e\u000f\u0010\u0011BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00070\u0004\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fB%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\t\"\u00020\u0005¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u0012"}, d2 = {"Ln1/l;", "", "Landroidx/room/RoomDatabase;", "database", "", "", "shadowTablesMap", "", "viewTables", "", "tableNames", "<init>", "(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)V", "a", "b", "c", "d", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final a f33478o = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final String[] f33479p = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RoomDatabase f33480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f33481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, Set<String>> f33482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f33483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String[] f33484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public p207n1.a f33485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f33486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f33487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public volatile k f33488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final b f33489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final p285s.b<c, d> f33490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final Object f33491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final Object f33492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final e f33493n;

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Ln1/l$a;", "", "<init>", "()V", "", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static String a(@NotNull String tableName, @NotNull String triggerType) {
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ln1/l$b;", "", "", "tableCount", "<init>", "(I)V", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final long[] f33494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final boolean[] f33495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final int[] f33496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33497d;

        /* JADX INFO: compiled from: InvalidationTracker.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Ln1/l$b$a;", "", "<init>", "()V", "", "ADD", "I", "NO_OP", "REMOVE", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new a(null);
        }

        public b(int i10) {
            this.f33494a = new long[i10];
            this.f33495b = new boolean[i10];
            this.f33496c = new int[i10];
        }

        @Nullable
        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.f33497d) {
                        return null;
                    }
                    long[] jArr = this.f33494a;
                    int length = jArr.length;
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < length) {
                        int i12 = i11 + 1;
                        int i13 = 1;
                        boolean z10 = jArr[i10] > 0;
                        boolean[] zArr = this.f33495b;
                        if (z10 != zArr[i11]) {
                            int[] iArr = this.f33496c;
                            if (!z10) {
                                i13 = 2;
                            }
                            iArr[i11] = i13;
                        } else {
                            this.f33496c[i11] = 0;
                        }
                        zArr[i11] = z10;
                        i10++;
                        i11 = i12;
                    }
                    this.f33497d = false;
                    return (int[]) this.f33496c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0005\u0010\t¨\u0006\n"}, d2 = {"Ln1/l$c;", "", "", "", "tables", "<init>", "([Ljava/lang/String;)V", "firstTable", "rest", "(Ljava/lang/String;[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String[] f33498a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull String firstTable, @NotNull String... rest) {
            Intrinsics.checkNotNullParameter(firstTable, "firstTable");
            Intrinsics.checkNotNullParameter(rest, "rest");
            p013ad.b bVarB = C2979o.b();
            u.r(bVarB, rest);
            bVarB.add(firstTable);
            Object[] array = C2979o.a(bVarB).toArray(new String[0]);
            Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            this((String[]) array);
        }

        public c(@NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.f33498a = tables;
        }

        public abstract void a(@NotNull Set<String> set);
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln1/l$d;", "", "Ln1/l$c;", "observer", "", "tableIds", "", "", "tableNames", "<init>", "(Ln1/l$c;[I[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final c f33499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final int[] f33500b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final String[] f33501c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final Set<String> f33502d;

        public d(@NotNull c observer, @NotNull int[] tableIds, @NotNull String[] tableNames) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            this.f33499a = observer;
            this.f33500b = tableIds;
            this.f33501c = tableNames;
            this.f33502d = !(tableNames.length == 0) ? M.b(tableNames[0]) : EmptySet.f31178a;
            if (tableIds.length != tableNames.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        public final void a(@NotNull Set<Integer> invalidatedTablesIds) {
            Set<String> setA;
            Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f33500b;
            int length = iArr.length;
            if (length != 0) {
                int i10 = 0;
                if (length != 1) {
                    h hVar = new h();
                    int length2 = iArr.length;
                    int i11 = 0;
                    while (i10 < length2) {
                        int i12 = i11 + 1;
                        if (invalidatedTablesIds.contains(Integer.valueOf(iArr[i10]))) {
                            hVar.add(this.f33501c[i11]);
                        }
                        i10++;
                        i11 = i12;
                    }
                    setA = M.a(hVar);
                } else {
                    setA = invalidatedTablesIds.contains(Integer.valueOf(iArr[0])) ? this.f33502d : EmptySet.f31178a;
                }
            } else {
                setA = EmptySet.f31178a;
            }
            if (setA.isEmpty()) {
                return;
            }
            this.f33499a.a(setA);
        }

        public final void b(@NotNull String[] tables) {
            Set<String> setA;
            Intrinsics.checkNotNullParameter(tables, "tables");
            String[] strArr = this.f33501c;
            int length = strArr.length;
            if (length == 0) {
                setA = EmptySet.f31178a;
            } else if (length == 1) {
                int length2 = tables.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        setA = EmptySet.f31178a;
                        break;
                    } else {
                        if (n.j(tables[i10], strArr[0], true)) {
                            setA = this.f33502d;
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                h hVar = new h();
                for (String str : tables) {
                    for (String str2 : strArr) {
                        if (n.j(str2, str, true)) {
                            hVar.add(str2);
                        }
                    }
                }
                setA = M.a(hVar);
            }
            if (setA.isEmpty()) {
                return;
            }
            this.f33499a.a(setA);
        }
    }

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"n1/l$e", "Ljava/lang/Runnable;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class e implements Runnable {
        public e() {
        }

        public final h a() {
            l lVar = l.this;
            h hVar = new h();
            RoomDatabase roomDatabase = lVar.f33480a;
            p287s1.a aVar = new p287s1.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;");
            int i10 = RoomDatabase.f15922m;
            Cursor cursorM = roomDatabase.m(aVar, null);
            while (cursorM.moveToNext()) {
                try {
                    hVar.add(Integer.valueOf(cursorM.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p156jd.c.a(cursorM, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.f31176a;
            p156jd.c.a(cursorM, null);
            h hVarA = M.a(hVar);
            if (!hVarA.f10804a.isEmpty()) {
                if (l.this.f33488i == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                k kVar = l.this.f33488i;
                if (kVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                kVar.G();
            }
            return hVarA;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Set<Integer> setA;
            p207n1.a aVar;
            ReentrantReadWriteLock.ReadLock lock = l.this.f33480a.f15930h.readLock();
            Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
            lock.lock();
            try {
                try {
                    if (!l.this.b()) {
                        lock.unlock();
                        p207n1.a aVar2 = l.this.f33485f;
                        if (aVar2 != null) {
                            aVar2.a();
                            return;
                        }
                        return;
                    }
                    if (!l.this.f33486g.compareAndSet(true, false)) {
                        lock.unlock();
                        p207n1.a aVar3 = l.this.f33485f;
                        if (aVar3 != null) {
                            aVar3.a();
                            return;
                        }
                        return;
                    }
                    if (l.this.f33480a.h().c0().J0()) {
                        lock.unlock();
                        p207n1.a aVar4 = l.this.f33485f;
                        if (aVar4 != null) {
                            aVar4.a();
                            return;
                        }
                        return;
                    }
                    g gVarC0 = l.this.f33480a.h().c0();
                    gVarC0.Z();
                    try {
                        setA = a();
                        gVarC0.Y();
                        gVarC0.k0();
                        lock.unlock();
                        aVar = l.this.f33485f;
                        if (aVar != null) {
                            aVar.a();
                        }
                        if (setA.isEmpty()) {
                            return;
                        }
                        l lVar = l.this;
                        synchronized (lVar.f33490k) {
                            try {
                                Iterator<Map.Entry<c, d>> it = lVar.f33490k.iterator();
                                while (it.hasNext()) {
                                    it.next().getValue().a(setA);
                                }
                                Unit unit = Unit.f31176a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        gVarC0.k0();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    lock.unlock();
                    p207n1.a aVar5 = l.this.f33485f;
                    if (aVar5 != null) {
                        aVar5.a();
                    }
                    throw th3;
                }
            } catch (SQLiteException e10) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
                setA = EmptySet.f31178a;
                lock.unlock();
                aVar = l.this.f33485f;
                if (aVar != null) {
                }
            } catch (IllegalStateException e11) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
                setA = EmptySet.f31178a;
                lock.unlock();
                aVar = l.this.f33485f;
                if (aVar != null) {
                }
            }
        }
    }

    public l(@NotNull RoomDatabase database, @NotNull Map<String, String> shadowTablesMap, @NotNull Map<String, Set<String>> viewTables, @NotNull String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f33480a = database;
        this.f33481b = shadowTablesMap;
        this.f33482c = viewTables;
        this.f33486g = new AtomicBoolean(false);
        this.f33489j = new b(tableNames.length);
        new k(database);
        this.f33490k = new p285s.b<>();
        this.f33491l = new Object();
        this.f33492m = new Object();
        this.f33483d = new LinkedHashMap();
        int length = tableNames.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = tableNames[i10];
            Locale locale = Locale.US;
            String strI = p246p8.a.i(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            this.f33483d.put(strI, Integer.valueOf(i10));
            String str2 = this.f33481b.get(tableNames[i10]);
            String strI2 = str2 != null ? p246p8.a.i(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)") : null;
            if (strI2 != null) {
                strI = strI2;
            }
            strArr[i10] = strI;
        }
        this.f33484e = strArr;
        for (Map.Entry<String, String> entry : this.f33481b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            String strI3 = p246p8.a.i(locale2, "US", value, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f33483d.containsKey(strI3)) {
                String strI4 = p246p8.a.i(locale2, "US", entry.getKey(), locale2, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f33483d;
                linkedHashMap.put(strI4, I.g(linkedHashMap, strI3));
            }
        }
        this.f33493n = new e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(@NotNull RoomDatabase database, @NotNull String... tableNames) {
        this(database, I.f(), I.f(), (String[]) Arrays.copyOf(tableNames, tableNames.length));
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
    }

    @SuppressLint({"RestrictedApi"})
    public final void a(@NotNull c observer) {
        d dVar;
        d dVar2;
        boolean z10;
        Intrinsics.checkNotNullParameter(observer, "observer");
        String[] strArr = observer.f33498a;
        h hVar = new h();
        for (String str : strArr) {
            Locale locale = Locale.US;
            String strI = p246p8.a.i(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
            Map<String, Set<String>> map = this.f33482c;
            if (map.containsKey(strI)) {
                Set<String> set = map.get(p246p8.a.i(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)"));
                Intrinsics.c(set);
                hVar.addAll(set);
            } else {
                hVar.add(str);
            }
        }
        Object[] array = M.a(hVar).toArray(new String[0]);
        Intrinsics.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        String[] strArr2 = (String[]) array;
        ArrayList arrayList = new ArrayList(strArr2.length);
        for (String str2 : strArr2) {
            LinkedHashMap linkedHashMap = this.f33483d;
            Locale locale2 = Locale.US;
            Integer num = (Integer) linkedHashMap.get(p246p8.a.i(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)"));
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
            arrayList.add(num);
        }
        int[] iArrH0 = CollectionsKt.h0(arrayList);
        d dVar3 = new d(observer, iArrH0, strArr2);
        synchronized (this.f33490k) {
            p285s.b<c, d> bVar = this.f33490k;
            s.b.c<c, d> cVarB = bVar.b(observer);
            if (cVarB != null) {
                dVar = cVarB.f35726b;
            } else {
                s.b.c<K, V> cVar = new s.b.c<>(observer, dVar3);
                bVar.f35724d++;
                s.b.c cVar2 = bVar.f35722b;
                if (cVar2 == null) {
                    bVar.f35721a = cVar;
                    bVar.f35722b = cVar;
                } else {
                    cVar2.f35727c = cVar;
                    cVar.f35728d = cVar2;
                    bVar.f35722b = cVar;
                }
                dVar = null;
            }
            dVar2 = dVar;
        }
        if (dVar2 == null) {
            b bVar2 = this.f33489j;
            int[] tableIds = Arrays.copyOf(iArrH0, iArrH0.length);
            bVar2.getClass();
            Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (bVar2) {
                try {
                    z10 = false;
                    for (int i10 : tableIds) {
                        long[] jArr = bVar2.f33494a;
                        long j10 = jArr[i10];
                        jArr[i10] = 1 + j10;
                        if (j10 == 0) {
                            bVar2.f33497d = true;
                            z10 = true;
                        }
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                RoomDatabase roomDatabase = this.f33480a;
                if (roomDatabase.l()) {
                    e(roomDatabase.h().c0());
                }
            }
        }
    }

    public final boolean b() {
        if (!this.f33480a.l()) {
            return false;
        }
        if (!this.f33487h) {
            this.f33480a.h().c0();
        }
        if (this.f33487h) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void c(g gVar, int i10) {
        gVar.y("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f33484e[i10];
        for (String str2 : f33479p) {
            StringBuilder sb2 = new StringBuilder("CREATE TEMP TRIGGER IF NOT EXISTS ");
            f33478o.getClass();
            sb2.append(a.a(str, str2));
            sb2.append(" AFTER ");
            Dc.a.q(sb2, str2, " ON `", str, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
            sb2.append(i10);
            sb2.append(" AND invalidated = 0; END");
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            gVar.y(string);
        }
    }

    public final void d(g gVar, int i10) {
        String str = this.f33484e[i10];
        for (String str2 : f33479p) {
            StringBuilder sb2 = new StringBuilder("DROP TRIGGER IF EXISTS ");
            f33478o.getClass();
            sb2.append(a.a(str, str2));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
            gVar.y(string);
        }
    }

    public final void e(@NotNull g database) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (database.J0()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock lock = this.f33480a.f15930h.readLock();
            Intrinsics.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
            lock.lock();
            try {
                synchronized (this.f33491l) {
                    int[] iArrA = this.f33489j.a();
                    if (iArrA == null) {
                        lock.unlock();
                        return;
                    }
                    f33478o.getClass();
                    Intrinsics.checkNotNullParameter(database, "database");
                    if (database.R0()) {
                        database.Z();
                    } else {
                        database.s();
                    }
                    try {
                        int length = iArrA.length;
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < length) {
                            int i12 = iArrA[i10];
                            int i13 = i11 + 1;
                            if (i12 == 1) {
                                c(database, i11);
                            } else if (i12 == 2) {
                                d(database, i11);
                            }
                            i10++;
                            i11 = i13;
                        }
                        database.Y();
                        database.k0();
                        Unit unit = Unit.f31176a;
                        lock.unlock();
                    } catch (Throwable th) {
                        database.k0();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                lock.unlock();
                throw th2;
            }
        } catch (SQLiteException e10) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        } catch (IllegalStateException e11) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e11);
        }
    }
}
