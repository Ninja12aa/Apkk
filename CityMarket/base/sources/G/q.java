package G;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ProcessingQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.core.ProcessingQueue", f = "ProcessingQueue.kt", l = {MlKitException.MODEL_HASH_MISMATCH, 117}, m = "processingLoop", v = 1)
public final class q extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<Object> f2364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p<Object> pVar, p045cd.b<? super q> bVar) {
        super(bVar);
        this.f2364c = pVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2363b = obj;
        this.f2365d |= Integer.MIN_VALUE;
        return p.a(this.f2364c, this);
    }
}
