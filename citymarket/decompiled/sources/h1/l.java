package h1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class l implements k {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28345a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28346b;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, j jVar) {
            String str = jVar.f28343a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            String str2 = jVar.f28344b;
            if (str2 == null) {
                fVar.w0(2);
            } else {
                fVar.A(2, str2);
            }
        }
    }

    public l(androidx.room.h hVar) {
        this.f28345a = hVar;
        this.f28346b = new a(hVar);
    }

    @Override // h1.k
    public void a(j jVar) {
        this.f28345a.b();
        this.f28345a.c();
        try {
            this.f28346b.h(jVar);
            this.f28345a.r();
        } finally {
            this.f28345a.g();
        }
    }

    @Override // h1.k
    public List b(String str) {
        p0.c c10 = p0.c.c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28345a.b();
        Cursor b10 = r0.c.b(this.f28345a, c10, false, null);
        try {
            ArrayList arrayList = new ArrayList(b10.getCount());
            while (b10.moveToNext()) {
                arrayList.add(b10.getString(0));
            }
            return arrayList;
        } finally {
            b10.close();
            c10.release();
        }
    }
}
