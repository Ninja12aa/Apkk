package V1;

import android.database.Cursor;
import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: PreferenceDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8428b;

    /* JADX INFO: compiled from: PreferenceDao_Impl.java */
    public class a extends p207n1.h<d> {
        public a(f fVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, d dVar) {
            d dVar2 = dVar;
            String str = dVar2.f8425a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            Long l9 = dVar2.f8426b;
            if (l9 == null) {
                kVar.A0(2);
            } else {
                kVar.X(2, l9.longValue());
            }
        }
    }

    public f(RoomDatabase roomDatabase) {
        this.f8427a = roomDatabase;
        this.f8428b = new a(this, roomDatabase);
    }

    @Override // V1.e
    public final Long a(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT long_value FROM Preference where `key`=?");
        rVarC.A(1, str);
        RoomDatabase roomDatabase = this.f8427a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            Long lValueOf = null;
            if (cursorA.moveToFirst() && !cursorA.isNull(0)) {
                lValueOf = Long.valueOf(cursorA.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.e
    public final void b(d dVar) {
        RoomDatabase roomDatabase = this.f8427a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8428b.f(dVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }
}
