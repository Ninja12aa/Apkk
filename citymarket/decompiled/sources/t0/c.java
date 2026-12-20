package t0;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public interface c extends Closeable {

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f34209a;

        public a(int i10) {
            this.f34209a = i10;
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void b(t0.b bVar) {
        }

        public void c(t0.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.getPath());
            if (!bVar.isOpen()) {
                a(bVar.getPath());
                return;
            }
            List list = null;
            try {
                try {
                    list = bVar.s();
                } catch (SQLiteException unused) {
                }
                try {
                    bVar.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a((String) ((Pair) it.next()).second);
                    }
                } else {
                    a(bVar.getPath());
                }
            }
        }

        public abstract void d(t0.b bVar);

        public abstract void e(t0.b bVar, int i10, int i11);

        public void f(t0.b bVar) {
        }

        public abstract void g(t0.b bVar, int i10, int i11);
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Context f34210a;

        /* renamed from: b, reason: collision with root package name */
        public final String f34211b;

        /* renamed from: c, reason: collision with root package name */
        public final a f34212c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f34213d;

        public static class a {

            /* renamed from: a, reason: collision with root package name */
            Context f34214a;

            /* renamed from: b, reason: collision with root package name */
            String f34215b;

            /* renamed from: c, reason: collision with root package name */
            a f34216c;

            /* renamed from: d, reason: collision with root package name */
            boolean f34217d;

            a(Context context) {
                this.f34214a = context;
            }

            public b a() {
                if (this.f34216c == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f34214a == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                if (this.f34217d && TextUtils.isEmpty(this.f34215b)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f34214a, this.f34215b, this.f34216c, this.f34217d);
            }

            public a b(a aVar) {
                this.f34216c = aVar;
                return this;
            }

            public a c(String str) {
                this.f34215b = str;
                return this;
            }

            public a d(boolean z10) {
                this.f34217d = z10;
                return this;
            }
        }

        b(Context context, String str, a aVar, boolean z10) {
            this.f34210a = context;
            this.f34211b = str;
            this.f34212c = aVar;
            this.f34213d = z10;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* renamed from: t0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0289c {
        c a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    t0.b h0();

    void setWriteAheadLoggingEnabled(boolean z10);
}
