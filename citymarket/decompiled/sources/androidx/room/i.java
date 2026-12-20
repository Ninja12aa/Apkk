package androidx.room;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;
import t0.c;

/* loaded from: classes.dex */
public class i extends c.a {

    /* renamed from: b, reason: collision with root package name */
    private androidx.room.a f4553b;

    /* renamed from: c, reason: collision with root package name */
    private final a f4554c;

    /* renamed from: d, reason: collision with root package name */
    private final String f4555d;

    /* renamed from: e, reason: collision with root package name */
    private final String f4556e;

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4557a;

        public a(int i10) {
            this.f4557a = i10;
        }

        protected abstract void a(t0.b bVar);

        protected abstract void b(t0.b bVar);

        protected abstract void c(t0.b bVar);

        protected abstract void d(t0.b bVar);

        protected abstract void e(t0.b bVar);

        protected abstract void f(t0.b bVar);

        protected abstract b g(t0.b bVar);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f4558a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4559b;

        public b(boolean z10, String str) {
            this.f4558a = z10;
            this.f4559b = str;
        }
    }

    public i(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f4557a);
        this.f4553b = aVar;
        this.f4554c = aVar2;
        this.f4555d = str;
        this.f4556e = str2;
    }

    private void h(t0.b bVar) {
        if (!k(bVar)) {
            b g10 = this.f4554c.g(bVar);
            if (g10.f4558a) {
                this.f4554c.e(bVar);
                l(bVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g10.f4559b);
            }
        }
        Cursor c02 = bVar.c0(new t0.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = c02.moveToFirst() ? c02.getString(0) : null;
            c02.close();
            if (!this.f4555d.equals(string) && !this.f4556e.equals(string)) {
                throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
            }
        } catch (Throwable th) {
            c02.close();
            throw th;
        }
    }

    private void i(t0.b bVar) {
        bVar.z("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(t0.b bVar) {
        Cursor j02 = bVar.j0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (j02.moveToFirst()) {
                if (j02.getInt(0) == 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            j02.close();
        }
    }

    private static boolean k(t0.b bVar) {
        Cursor j02 = bVar.j0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = false;
            if (j02.moveToFirst()) {
                if (j02.getInt(0) != 0) {
                    z10 = true;
                }
            }
            return z10;
        } finally {
            j02.close();
        }
    }

    private void l(t0.b bVar) {
        i(bVar);
        bVar.z(p0.b.a(this.f4555d));
    }

    @Override // t0.c.a
    public void b(t0.b bVar) {
        super.b(bVar);
    }

    @Override // t0.c.a
    public void d(t0.b bVar) {
        boolean j10 = j(bVar);
        this.f4554c.a(bVar);
        if (!j10) {
            b g10 = this.f4554c.g(bVar);
            if (!g10.f4558a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g10.f4559b);
            }
        }
        l(bVar);
        this.f4554c.c(bVar);
    }

    @Override // t0.c.a
    public void e(t0.b bVar, int i10, int i11) {
        g(bVar, i10, i11);
    }

    @Override // t0.c.a
    public void f(t0.b bVar) {
        super.f(bVar);
        h(bVar);
        this.f4554c.d(bVar);
        this.f4553b = null;
    }

    @Override // t0.c.a
    public void g(t0.b bVar, int i10, int i11) {
        List c10;
        androidx.room.a aVar = this.f4553b;
        if (aVar == null || (c10 = aVar.f4459d.c(i10, i11)) == null) {
            androidx.room.a aVar2 = this.f4553b;
            if (aVar2 != null && !aVar2.a(i10, i11)) {
                this.f4554c.b(bVar);
                this.f4554c.a(bVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.f4554c.f(bVar);
        Iterator it = c10.iterator();
        while (it.hasNext()) {
            ((q0.a) it.next()).a(bVar);
        }
        b g10 = this.f4554c.g(bVar);
        if (g10.f4558a) {
            this.f4554c.e(bVar);
            l(bVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + g10.f4559b);
        }
    }
}
