package F9;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", l = {447, 563}, m = "executeOperations$com_onesignal_core")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f2160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.c f2161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f2162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f2164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2165g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, p045cd.b<? super g> bVar2) {
        super(bVar2);
        this.f2164f = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2163e = obj;
        this.f2165g |= Integer.MIN_VALUE;
        return this.f2164f.i(null, this);
    }
}
