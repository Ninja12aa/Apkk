package p303t1;

import android.database.sqlite.SQLiteStatement;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.k;

/* JADX INFO: compiled from: FrameworkSQLiteStatement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lt1/f;", "Lt1/e;", "Ls1/k;", "Landroid/database/sqlite/SQLiteStatement;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteStatement;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f extends e implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SQLiteStatement f36033b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull SQLiteStatement delegate) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f36033b = delegate;
    }

    @Override // p287s1.k
    public final int G() {
        return this.f36033b.executeUpdateDelete();
    }

    @Override // p287s1.k
    public final long a1() {
        return this.f36033b.executeInsert();
    }
}
