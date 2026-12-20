package p316te;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {156}, m = "withTimeoutOrNull", v = 1)
public final class U0<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f36271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f36272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36274d;

    public U0(b<? super U0> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36273c = obj;
        this.f36274d |= Integer.MIN_VALUE;
        return V0.c(0L, null, this);
    }
}
