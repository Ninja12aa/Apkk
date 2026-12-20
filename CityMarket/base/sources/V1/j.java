package V1;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f8435d;

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    public class a extends p207n1.h<h> {
        public a(j jVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, h hVar) {
            h hVar2 = hVar;
            String str = hVar2.f8429a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            kVar.X(2, hVar2.f8430b);
            kVar.X(3, hVar2.f8431c);
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    public class b extends p207n1.u {
        public b(j jVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* JADX INFO: compiled from: SystemIdInfoDao_Impl.java */
    public class c extends p207n1.u {
        public c(j jVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public j(RoomDatabase roomDatabase) {
        this.f8432a = roomDatabase;
        this.f8433b = new a(this, roomDatabase);
        this.f8434c = new b(this, roomDatabase);
        this.f8435d = new c(this, roomDatabase);
    }

    @Override // V1.i
    public final ArrayList a() {
        p207n1.r rVarC = p207n1.r.c(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        RoomDatabase roomDatabase = this.f8432a;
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

    @Override // V1.i
    public final void b(h hVar) {
        RoomDatabase roomDatabase = this.f8432a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8433b.f(hVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }

    @Override // V1.i
    public final h c(k id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        String str = id2.f8436a;
        p207n1.r rVarC = p207n1.r.c(2, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
        if (str == null) {
            rVarC.A0(1);
        } else {
            rVarC.A(1, str);
        }
        rVarC.X(2, id2.f8437b);
        RoomDatabase roomDatabase = this.f8432a;
        roomDatabase.b();
        Cursor cursorA = p239p1.b.a(roomDatabase, rVarC);
        try {
            int iA = p239p1.a.a(cursorA, "work_spec_id");
            int iA2 = p239p1.a.a(cursorA, "generation");
            int iA3 = p239p1.a.a(cursorA, "system_id");
            h hVar = null;
            String string = null;
            if (cursorA.moveToFirst()) {
                if (!cursorA.isNull(iA)) {
                    string = cursorA.getString(iA);
                }
                hVar = new h(string, cursorA.getInt(iA2), cursorA.getInt(iA3));
            }
            return hVar;
        } finally {
            cursorA.close();
            rVarC.e();
        }
    }

    @Override // V1.i
    public final void d(k id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        String str = id2.f8436a;
        RoomDatabase roomDatabase = this.f8432a;
        roomDatabase.b();
        b bVar = this.f8434c;
        p287s1.k kVarA = bVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        kVarA.X(2, id2.f8437b);
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            bVar.d(kVarA);
        }
    }

    @Override // V1.i
    public final void e(String str) {
        RoomDatabase roomDatabase = this.f8432a;
        roomDatabase.b();
        c cVar = this.f8435d;
        p287s1.k kVarA = cVar.a();
        if (str == null) {
            kVarA.A0(1);
        } else {
            kVarA.A(1, str);
        }
        roomDatabase.c();
        try {
            kVarA.G();
            roomDatabase.o();
        } finally {
            roomDatabase.f();
            cVar.d(kVarA);
        }
    }
}
