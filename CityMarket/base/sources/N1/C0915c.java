package N1;

import androidx.room.RoomDatabase;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WorkDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LN1/c;", "Landroidx/room/RoomDatabase$b;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class C0915c extends RoomDatabase.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0915c f4925a = new C0915c();

    private C0915c() {
    }

    @Override // androidx.room.RoomDatabase.b
    public final void a(@NotNull p303t1.b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        super.a(db2);
        db2.s();
        try {
            db2.y("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - x.f4972a) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.Y();
        } finally {
            db2.k0();
        }
    }
}
