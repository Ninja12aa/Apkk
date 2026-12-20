package p348ve;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {361}, m = "awaitClose", v = 1)
public final class s extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f36775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function0 f36776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36778d;

    public s(b<? super s> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36777c = obj;
        this.f36778d |= Integer.MIN_VALUE;
        return u.a(null, null, this);
    }
}
