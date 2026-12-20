package h1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class u implements t {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28400a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28401b;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, s sVar) {
            String str = sVar.f28398a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            String str2 = sVar.f28399b;
            if (str2 == null) {
                fVar.w0(2);
            } else {
                fVar.A(2, str2);
            }
        }
    }

    public u(androidx.room.h hVar) {
        this.f28400a = hVar;
        this.f28401b = new a(hVar);
    }

    @Override // h1.t
    public List a(String str) {
        p0.c c10 = p0.c.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28400a.b();
        Cursor b10 = r0.c.b(this.f28400a, c10, false, null);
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

    @Override // h1.t
    public void b(s sVar) {
        this.f28400a.b();
        this.f28400a.c();
        try {
            this.f28401b.h(sVar);
            this.f28400a.r();
        } finally {
            this.f28400a.g();
        }
    }
}
