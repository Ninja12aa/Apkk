package P0;

import java.io.FileInputStream;
import java.nio.channels.FileLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: MultiProcessCoordinator.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.MultiProcessCoordinator", f = "MultiProcessCoordinator.android.kt", l = {62, 87}, m = "tryLock")
public final class d0<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ce.d f5686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f5687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileLock f5688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Y f5691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5692g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Y y10, p045cd.b<? super d0> bVar) {
        super(bVar);
        this.f5691f = y10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5690e = obj;
        this.f5692g |= Integer.MIN_VALUE;
        return this.f5691f.a(null, this);
    }
}
