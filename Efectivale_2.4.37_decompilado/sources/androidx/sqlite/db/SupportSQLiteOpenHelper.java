package androidx.sqlite.db;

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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface SupportSQLiteOpenHelper extends Closeable {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Factory {
        SupportSQLiteOpenHelper a(b bVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Context f4454a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4455b;

        /* renamed from: c, reason: collision with root package name */
        public final a f4456c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f4457d;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            Context f4458a;

            /* renamed from: b, reason: collision with root package name */
            String f4459b;

            /* renamed from: c, reason: collision with root package name */
            a f4460c;

            /* renamed from: d, reason: collision with root package name */
            boolean f4461d;

            a(Context context) {
                this.f4458a = context;
            }

            public b a() {
                if (this.f4460c != null) {
                    if (this.f4458a != null) {
                        if (this.f4461d && TextUtils.isEmpty(this.f4459b)) {
                            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                        }
                        return new b(this.f4458a, this.f4459b, this.f4460c, this.f4461d);
                    }
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                throw new IllegalArgumentException("Must set a callback to create the configuration.");
            }

            public a b(a aVar) {
                this.f4460c = aVar;
                return this;
            }

            public a c(String str) {
                this.f4459b = str;
                return this;
            }

            public a d(boolean z6) {
                this.f4461d = z6;
                return this;
            }
        }

        b(Context context, String str, a aVar, boolean z6) {
            this.f4454a = context;
            this.f4455b = str;
            this.f4456c = aVar;
            this.f4457d = z6;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    SupportSQLiteDatabase I();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z6);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4453a;

        public a(int i6) {
            this.f4453a = i6;
        }

        private void a(String str) {
            if (!str.equalsIgnoreCase(":memory:") && str.trim().length() != 0) {
                Log.w("SupportSQLite", "deleting the database file: " + str);
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e6) {
                    Log.w("SupportSQLite", "delete failed: ", e6);
                }
            }
        }

        public void c(SupportSQLiteDatabase supportSQLiteDatabase) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + supportSQLiteDatabase.Z());
            if (!supportSQLiteDatabase.isOpen()) {
                a(supportSQLiteDatabase.Z());
                return;
            }
            List list = null;
            try {
                try {
                    list = supportSQLiteDatabase.h();
                } catch (SQLiteException unused) {
                }
                try {
                    supportSQLiteDatabase.close();
                } catch (IOException unused2) {
                }
            } finally {
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        a((String) ((Pair) it.next()).second);
                    }
                } else {
                    a(supportSQLiteDatabase.Z());
                }
            }
        }

        public abstract void d(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void e(SupportSQLiteDatabase supportSQLiteDatabase, int i6, int i7);

        public abstract void g(SupportSQLiteDatabase supportSQLiteDatabase, int i6, int i7);

        public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
        }

        public void f(SupportSQLiteDatabase supportSQLiteDatabase) {
        }
    }
}
