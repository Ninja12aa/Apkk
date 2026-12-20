package h1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class i implements h {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28338a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28339b;

    /* renamed from: c, reason: collision with root package name */
    private final p0.d f28340c;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, g gVar) {
            String str = gVar.f28336a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            fVar.U(2, gVar.f28337b);
        }
    }

    class b extends p0.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(androidx.room.h hVar) {
        this.f28338a = hVar;
        this.f28339b = new a(hVar);
        this.f28340c = new b(hVar);
    }

    @Override // h1.h
    public List a() {
        p0.c c10 = p0.c.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f28338a.b();
        Cursor b10 = r0.c.b(this.f28338a, c10, false, null);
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

    @Override // h1.h
    public void b(g gVar) {
        this.f28338a.b();
        this.f28338a.c();
        try {
            this.f28339b.h(gVar);
            this.f28338a.r();
        } finally {
            this.f28338a.g();
        }
    }

    @Override // h1.h
    public g c(String str) {
        p0.c c10 = p0.c.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28338a.b();
        Cursor b10 = r0.c.b(this.f28338a, c10, false, null);
        try {
            return b10.moveToFirst() ? new g(b10.getString(r0.b.b(b10, "work_spec_id")), b10.getInt(r0.b.b(b10, "system_id"))) : null;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.h
    public void d(String str) {
        this.f28338a.b();
        t0.f a10 = this.f28340c.a();
        if (str == null) {
            a10.w0(1);
        } else {
            a10.A(1, str);
        }
        this.f28338a.c();
        try {
            a10.D();
            this.f28338a.r();
        } finally {
            this.f28338a.g();
            this.f28340c.f(a10);
        }
    }
}
