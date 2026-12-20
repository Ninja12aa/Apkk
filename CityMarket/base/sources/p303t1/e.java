package p303t1;

import android.database.sqlite.SQLiteProgram;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.i;

/* JADX INFO: compiled from: FrameworkSQLiteProgram.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lt1/e;", "Ls1/i;", "Landroid/database/sqlite/SQLiteProgram;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteProgram;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SQLiteProgram f36032a;

    public e(@NotNull SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f36032a = delegate;
    }

    @Override // p287s1.i
    public final void A(int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f36032a.bindString(i10, value);
    }

    @Override // p287s1.i
    public final void A0(int i10) {
        this.f36032a.bindNull(i10);
    }

    @Override // p287s1.i
    public final void N(int i10, double d10) {
        this.f36032a.bindDouble(i10, d10);
    }

    @Override // p287s1.i
    public final void X(int i10, long j10) {
        this.f36032a.bindLong(i10, j10);
    }

    @Override // p287s1.i
    public final void a0(int i10, @NotNull byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f36032a.bindBlob(i10, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f36032a.close();
    }
}
