package V1;

import androidx.room.RoomDatabase;

/* JADX INFO: compiled from: WorkProgressDao_Impl.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f8444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f8447d;

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    public class a extends p207n1.h<o> {
        public a(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p207n1.h
        public final void e(p287s1.k kVar, o oVar) throws Throwable {
            o oVar2 = oVar;
            String str = oVar2.f8442a;
            if (str == null) {
                kVar.A0(1);
            } else {
                kVar.A(1, str);
            }
            byte[] bArrC = androidx.work.d.c(oVar2.f8443b);
            if (bArrC == null) {
                kVar.A0(2);
            } else {
                kVar.a0(2, bArrC);
            }
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    public class b extends p207n1.u {
        public b(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* JADX INFO: compiled from: WorkProgressDao_Impl.java */
    public class c extends p207n1.u {
        public c(q qVar, RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // p207n1.u
        public final String c() {
            return "DELETE FROM WorkProgress";
        }
    }

    public q(RoomDatabase roomDatabase) {
        this.f8444a = roomDatabase;
        this.f8445b = new a(this, roomDatabase);
        this.f8446c = new b(this, roomDatabase);
        this.f8447d = new c(this, roomDatabase);
    }

    @Override // V1.p
    public final void a(String str) {
        RoomDatabase roomDatabase = this.f8444a;
        roomDatabase.b();
        b bVar = this.f8446c;
        p287s1.k kVarA = bVar.a();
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
            bVar.d(kVarA);
        }
    }

    @Override // V1.p
    public final void b(o oVar) {
        RoomDatabase roomDatabase = this.f8444a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            this.f8445b.f(oVar);
            roomDatabase.o();
        } finally {
            roomDatabase.f();
        }
    }

    @Override // V1.p
    public final void c() {
        RoomDatabase roomDatabase = this.f8444a;
        roomDatabase.b();
        c cVar = this.f8447d;
        p287s1.k kVarA = cVar.a();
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
