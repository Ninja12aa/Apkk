package V1;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;

/* JADX INFO: compiled from: WorkNameDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8441b;

    /* JADX INFO: compiled from: WorkNameDao_Impl.java */
    public class a extends p207n1.h<l> {
        public a(n nVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, l lVar) {
            l lVar2 = lVar;
            String str = lVar2.f8438a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            String str2 = lVar2.f8439b;
            if (str2 == null) {
                kVar.A0(2);
            } else {
                kVar.A(2, str2);
            }
        }
    }

    public n(RoomDatabase roomDatabase) {
        this.f8440a = roomDatabase;
        this.f8441b = new a(this, roomDatabase);
    }

    @Override // V1.m
    public final void a(l lVar) {
        RoomDatabase roomDatabase = this.f8440a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8441b.f(lVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }

    @Override // V1.m
    public final ArrayList b(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT name FROM workname WHERE work_spec_id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8440a;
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
}
