package P0;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P0.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreFactory.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LP0/m;", "", "<init>", "()V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0993m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0993m f5734a = new C0993m();

    private C0993m() {
    }

    @NotNull
    public static C0994n a(@NotNull L storage, @Nullable Q0.b bVar, @NotNull List migrations, @NotNull p316te.G scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC0985e aVar = bVar;
        if (bVar == null) {
            aVar = new Q0.a();
        }
        C0991k.f5728a.getClass();
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        return new C0994n(storage, C2979o.c(new C0988h(migrations, null)), aVar, scope);
    }
}
