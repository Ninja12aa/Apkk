package p207n1;

import androidx.room.RoomDatabase;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p287s1.k;

/* JADX INFO: compiled from: SharedSQLiteStatement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ln1/u;", "", "Landroidx/room/RoomDatabase;", "database", "<init>", "(Landroidx/room/RoomDatabase;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RoomDatabase f33549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f33550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33551c;

    /* JADX INFO: compiled from: SharedSQLiteStatement.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ls1/k;", "invoke", "()Ls1/k;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a extends Lambda implements Function0<k> {
        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final k invoke() {
            return u.this.b();
        }
    }

    public u(@NotNull RoomDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f33549a = database;
        this.f33550b = new AtomicBoolean(false);
        this.f33551c = m.b(new a());
    }

    @NotNull
    public final k a() {
        this.f33549a.a();
        return this.f33550b.compareAndSet(false, true) ? (k) this.f33551c.getValue() : b();
    }

    public final k b() {
        String sql = c();
        RoomDatabase roomDatabase = this.f33549a;
        roomDatabase.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        roomDatabase.a();
        roomDatabase.b();
        return roomDatabase.h().c0().I(sql);
    }

    @NotNull
    public abstract String c();

    public final void d(@NotNull k statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == ((k) this.f33551c.getValue())) {
            this.f33550b.set(false);
        }
    }
}
