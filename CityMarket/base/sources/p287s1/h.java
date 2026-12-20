package p287s1;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.Closeable;
import java.io.File;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
public interface h extends Closeable {

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ls1/h$a;", "", "", "version", "<init>", "(I)V", "a", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f35741a;

        /* JADX INFO: renamed from: s1.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ls1/h$a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class C0457a {
            private C0457a() {
            }

            public /* synthetic */ C0457a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            new C0457a(null);
        }

        public a(int i10) {
            this.f35741a = i10;
        }

        public static void a(String str) {
            if (n.j(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = Intrinsics.f(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                File file = new File(str);
                int i11 = p287s1.b.f35737a;
                Intrinsics.checkNotNullParameter(file, "file");
                SQLiteDatabase.deleteDatabase(file);
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        public void b(@NotNull p303t1.b db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public abstract void c(@NotNull p303t1.b bVar);

        public void d(@NotNull p303t1.b db2, int i10, int i11) {
            Intrinsics.checkNotNullParameter(db2, "db");
            throw new SQLiteException(android.support.v4.media.session.c.e(i10, i11, "Can't downgrade database from version ", " to "));
        }

        public void e(@NotNull p303t1.b db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public abstract void f(@NotNull p303t1.b bVar, int i10, int i11);
    }

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\r\u000eB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Ls1/h$b;", "", "Landroid/content/Context;", "context", "", Constants.NAME, "Ls1/h$a;", "callback", "", "useNoBackupDirectory", "allowDataLossOnRecovery", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ls1/h$a;ZZ)V", "a", "b", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public static final C0458b f35742f = new C0458b(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Context f35743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f35744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final a f35745c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f35746d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f35747e;

        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ls1/h$b$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final Context f35748a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public String f35749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            public a f35750c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f35751d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public boolean f35752e;

            public a(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                this.f35748a = context;
            }

            @NotNull
            public final b a() {
                String str;
                a aVar = this.f35750c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f35751d && ((str = this.f35749b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f35748a, this.f35749b, aVar, this.f35751d, this.f35752e);
            }
        }

        /* JADX INFO: renamed from: s1.h$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ls1/h$b$b;", "", "<init>", "()V", "sqlite_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class C0458b {
            private C0458b() {
            }

            public /* synthetic */ C0458b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public b(@NotNull Context context, @Nullable String str, @NotNull a callback, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f35743a = context;
            this.f35744b = str;
            this.f35745c = callback;
            this.f35746d = z10;
            this.f35747e = z11;
        }

        public /* synthetic */ b(Context context, String str, a aVar, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, str, aVar, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? false : z11);
        }
    }

    /* JADX INFO: compiled from: SupportSQLiteOpenHelper.kt */
    public interface c {
        @NotNull
        h a(@NotNull b bVar);
    }

    @NotNull
    g c0();

    @Nullable
    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);
}
