package V1;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;

/* JADX INFO: compiled from: DependencyDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8424b;

    /* JADX INFO: compiled from: DependencyDao_Impl.java */
    public class a extends p207n1.h<V1.a> {
        public a(c cVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, V1.a aVar) {
            V1.a aVar2 = aVar;
            String str = aVar2.f8421a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            String str2 = aVar2.f8422b;
            if (str2 == null) {
                kVar.A0(2);
            } else {
                kVar.A(2, str2);
            }
        }
    }

    public c(RoomDatabase roomDatabase) {
        this.f8423a = roomDatabase;
        this.f8424b = new a(this, roomDatabase);
    }

    @Override // V1.b
    public final ArrayList a(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8423a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(cursorA.isNull(0) ? null : cursorA.getString(0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.b
    public final boolean b(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8423a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            boolean z10 = false;
            if (cursorA.moveToFirst()) {
                z10 = cursorA.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.b
    public final void c(V1.a aVar) {
        RoomDatabase roomDatabase = this.f8423a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8424b.f(aVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }

    @Override // V1.b
    public final boolean d(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8423a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            boolean z10 = false;
            if (cursorA.moveToFirst()) {
                z10 = cursorA.getInt(0) != 0;
            }
            return z10;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }
}
