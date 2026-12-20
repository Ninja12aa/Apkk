package P0;

import java.io.FileOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.MultiProcessCoordinator$Companion", f = "MultiProcessCoordinator.android.kt", l = {182}, m = "getExclusiveFileLockWithRetryIfDeadlock")
public final class X extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileOutputStream f5655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y.a f5658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5659e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Y.a aVar, p045cd.b<? super X> bVar) {
        super(bVar);
        this.f5658d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5657c = obj;
        this.f5659e |= Integer.MIN_VALUE;
        return Y.a.a(this.f5658d, null, this);
    }
}
