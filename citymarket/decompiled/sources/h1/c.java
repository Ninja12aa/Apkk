package h1;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28328a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28329b;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, h1.a aVar) {
            String str = aVar.f28326a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            String str2 = aVar.f28327b;
            if (str2 == null) {
                fVar.w0(2);
            } else {
                fVar.A(2, str2);
            }
        }
    }

    public c(androidx.room.h hVar) {
        this.f28328a = hVar;
        this.f28329b = new a(hVar);
    }

    @Override // h1.b
    public List a(String str) {
        p0.c c10 = p0.c.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28328a.b();
        Cursor b10 = r0.c.b(this.f28328a, c10, false, null);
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

    @Override // h1.b
    public boolean b(String str) {
        p0.c c10 = p0.c.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28328a.b();
        boolean z10 = false;
        Cursor b10 = r0.c.b(this.f28328a, c10, false, null);
        try {
            if (b10.moveToFirst()) {
                z10 = b10.getInt(0) != 0;
            }
            return z10;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.b
    public boolean c(String str) {
        p0.c c10 = p0.c.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28328a.b();
        boolean z10 = false;
        Cursor b10 = r0.c.b(this.f28328a, c10, false, null);
        try {
            if (b10.moveToFirst()) {
                z10 = b10.getInt(0) != 0;
            }
            return z10;
        } finally {
            b10.close();
            c10.release();
        }
    }

    @Override // h1.b
    public void d(h1.a aVar) {
        this.f28328a.b();
        this.f28328a.c();
        try {
            this.f28329b.h(aVar);
            this.f28328a.r();
        } finally {
            this.f28328a.g();
        }
    }
}
