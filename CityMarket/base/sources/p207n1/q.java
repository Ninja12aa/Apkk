package p207n1;

import android.database.Cursor;
import androidx.camera.camera2.pipe.internal.j;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.h;

/* JADX INFO: compiled from: RoomOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u000b¨\u0006\u000f"}, d2 = {"Ln1/q;", "Ls1/h$a;", "Ln1/e;", "configuration", "Ln1/q$b;", "delegate", "", "identityHash", "legacyHash", "<init>", "(Ln1/e;Ln1/q$b;Ljava/lang/String;Ljava/lang/String;)V", "(Ln1/e;Ln1/q$b;Ljava/lang/String;)V", "a", "b", "c", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class q extends h.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f33522f = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public e f33523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f33524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f33525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f33526e;

    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln1/q$a;", "", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ln1/q$b;", "", "", "version", "<init>", "(I)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33527a;

        public b(int i10) {
            this.f33527a = i10;
        }

        public abstract void a(@NotNull p303t1.b bVar);

        public abstract void b(@NotNull p303t1.b bVar);

        public abstract void c(@NotNull p303t1.b bVar);

        public abstract void d(@NotNull p303t1.b bVar);

        public void e(@NotNull p303t1.b database) {
            Intrinsics.checkNotNullParameter(database, "database");
        }

        public void f(@NotNull p303t1.b database) {
            Intrinsics.checkNotNullParameter(database, "database");
        }

        @NotNull
        public c g(@NotNull p303t1.b db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Intrinsics.checkNotNullParameter(db2, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* JADX INFO: compiled from: RoomOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ln1/q$c;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f33528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f33529b;

        public c(boolean z10, @Nullable String str) {
            this.f33528a = z10;
            this.f33529b = str;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(@NotNull e configuration, @NotNull b delegate, @NotNull String legacyHash) {
        this(configuration, delegate, "", legacyHash);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(@NotNull e configuration, @NotNull b delegate, @NotNull String identityHash, @NotNull String legacyHash) {
        super(delegate.f33527a);
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(identityHash, "identityHash");
        Intrinsics.checkNotNullParameter(legacyHash, "legacyHash");
        this.f33523b = configuration;
        this.f33524c = delegate;
        this.f33525d = identityHash;
        this.f33526e = legacyHash;
    }

    @Override // s1.h.a
    public final void b(@NotNull p303t1.b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.b(db2);
    }

    @Override // s1.h.a
    public final void c(@NotNull p303t1.b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        f33522f.getClass();
        Intrinsics.checkNotNullParameter(db2, "db");
        Cursor cursorB = db2.b("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorB.moveToFirst() && cursorB.getInt(0) == 0) {
                z10 = true;
            }
            p156jd.c.a(cursorB, null);
            b bVar = this.f33524c;
            bVar.a(db2);
            if (!z10) {
                c cVarG = bVar.g(db2);
                if (!cVarG.f33528a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f33529b);
                }
            }
            g(db2);
            bVar.c(db2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p156jd.c.a(cursorB, th);
                throw th2;
            }
        }
    }

    @Override // s1.h.a
    public final void d(@NotNull p303t1.b db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
        f(db2, i10, i11);
    }

    @Override // s1.h.a
    public final void e(@NotNull p303t1.b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.e(db2);
        f33522f.getClass();
        Intrinsics.checkNotNullParameter(db2, "db");
        Cursor cursorB = db2.b("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = cursorB.moveToFirst() && cursorB.getInt(0) != 0;
            p156jd.c.a(cursorB, null);
            b bVar = this.f33524c;
            if (z10) {
                Cursor cursorT = db2.T(new p287s1.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorT.moveToFirst() ? cursorT.getString(0) : null;
                    p156jd.c.a(cursorT, null);
                    String str = this.f33525d;
                    if (!Intrinsics.a(str, string) && !Intrinsics.a(this.f33526e, string)) {
                        throw new IllegalStateException(j.m("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", str, ", found: ", string));
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p156jd.c.a(cursorT, th);
                        throw th2;
                    }
                }
            } else {
                c cVarG = bVar.g(db2);
                if (!cVarG.f33528a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarG.f33529b);
                }
                bVar.e(db2);
                g(db2);
            }
            bVar.d(db2);
            this.f33523b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                p156jd.c.a(cursorB, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:58:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[LOOP:1: B:12:0x002a->B:64:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0061 A[SYNTHETIC] */
    @Override // s1.h.a
    public final void f(@NotNull p303t1.b db2, int i10, int i11) {
        Iterable iterable;
        TreeMap treeMap;
        Set setKeySet;
        Iterator it;
        boolean z10;
        Integer targetVersion;
        int i12;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(db2, "db");
        e eVar = this.f33523b;
        b bVar = this.f33524c;
        if (eVar != null) {
            RoomDatabase.d dVar = eVar.f33460d;
            dVar.getClass();
            if (i10 == i11) {
                iterable = EmptyList.f31207a;
            } else {
                boolean z11 = i11 > i10;
                ArrayList arrayList = new ArrayList();
                int iIntValue3 = i10;
                while (true) {
                    if (z11) {
                        if (iIntValue3 < i11) {
                            treeMap = (TreeMap) dVar.f15952a.get(Integer.valueOf(iIntValue3));
                            if (treeMap != null) {
                                if (z11) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        z10 = false;
                                        break;
                                    }
                                    targetVersion = (Integer) it.next();
                                    if (!z11) {
                                        Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                        iIntValue2 = targetVersion.intValue();
                                        if (i11 <= iIntValue2 && iIntValue2 < iIntValue3) {
                                            Object obj = treeMap.get(targetVersion);
                                            Intrinsics.c(obj);
                                            arrayList.add(obj);
                                            iIntValue3 = targetVersion.intValue();
                                            z10 = true;
                                            break;
                                            break;
                                        }
                                    } else {
                                        i12 = iIntValue3 + 1;
                                        Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                        iIntValue = targetVersion.intValue();
                                        if (i12 <= iIntValue && iIntValue <= i11) {
                                            Object obj2 = treeMap.get(targetVersion);
                                            Intrinsics.c(obj2);
                                            arrayList.add(obj2);
                                            iIntValue3 = targetVersion.intValue();
                                            z10 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z10) {
                                }
                            }
                            iterable = null;
                        } else {
                            iterable = arrayList;
                        }
                    } else if (iIntValue3 > i11) {
                        treeMap = (TreeMap) dVar.f15952a.get(Integer.valueOf(iIntValue3));
                        if (treeMap != null) {
                            if (z11) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z10 = false;
                                    break;
                                    break;
                                }
                                targetVersion = (Integer) it.next();
                                if (!z11) {
                                    i12 = iIntValue3 + 1;
                                    Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                    iIntValue = targetVersion.intValue();
                                    if (i12 <= iIntValue) {
                                        continue;
                                    }
                                } else {
                                    Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                                    iIntValue2 = targetVersion.intValue();
                                    if (i11 <= iIntValue2) {
                                        continue;
                                    }
                                }
                            }
                            if (!z10) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                }
            }
            if (iterable != null) {
                bVar.f(db2);
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    ((p223o1.a) it2.next()).a(db2);
                }
                c cVarG = bVar.g(db2);
                if (cVarG.f33528a) {
                    bVar.e(db2);
                    g(db2);
                    return;
                } else {
                    throw new IllegalStateException("Migration didn't properly handle: " + cVarG.f33529b);
                }
            }
        }
        e eVar2 = this.f33523b;
        if (eVar2 != null && !eVar2.a(i10, i11)) {
            bVar.b(db2);
            bVar.a(db2);
            return;
        }
        throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public final void g(p303t1.b bVar) {
        bVar.y("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        int i10 = p.f33521a;
        String hash = this.f33525d;
        Intrinsics.checkNotNullParameter(hash, "hash");
        bVar.y("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')");
    }
}
