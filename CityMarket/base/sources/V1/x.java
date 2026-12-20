package V1;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkTagDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8485b;

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    public class a extends p207n1.h<v> {
        public a(x xVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, v vVar) {
            v vVar2 = vVar;
            String str = vVar2.f8482a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            String str2 = vVar2.f8483b;
            if (str2 == null) {
                kVar.A0(2);
            } else {
                kVar.A(2, str2);
            }
        }
    }

    /* JADX INFO: compiled from: WorkTagDao_Impl.java */
    public class b extends p207n1.u {
        public b(x xVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public x(RoomDatabase roomDatabase) {
        this.f8484a = roomDatabase;
        this.f8485b = new a(this, roomDatabase);
        new b(this, roomDatabase);
    }

    @Override // V1.w
    public final ArrayList a(String str) {
        p207n1.r rVarC = p207n1.r.c(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        RoomDatabase roomDatabase = this.f8484a;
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

    @Override // V1.w
    public final void b(String id2, Set<String> tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Iterator<T> it = tags.iterator();
        while (it.hasNext()) {
            v vVar = new v((String) it.next(), id2);
            RoomDatabase roomDatabase = this.f8484a;
            roomDatabase.b();
            roomDatabase.c();
            try {
                this.f8485b.f(vVar);
                roomDatabase.o();
                roomDatabase.f();
            } catch (Throwable th) {
                roomDatabase.f();
                throw th;
            }
        }
    }
}
