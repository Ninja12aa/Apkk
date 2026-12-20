package N1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LN1/g;", "Lo1/a;", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class C0919g extends p223o1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0919g f4928c = new C0919g();

    private C0919g() {
        super(12, 13);
    }

    @Override // p223o1.a
    public final void a(@NotNull p303t1.b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.y("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.y("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
