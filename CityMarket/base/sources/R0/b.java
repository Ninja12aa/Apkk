package R0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SharedPreferencesMigration.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@e(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", l = {151}, m = "shouldMigrate")
public final class b extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f6452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f6453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Object> f6454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a<Object> aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f6454c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6453b = obj;
        this.f6455d |= Integer.MIN_VALUE;
        return this.f6454c.j(null, this);
    }
}
