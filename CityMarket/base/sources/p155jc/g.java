package p155jc;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ConstructorChannelHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.vinneren.lacomer.ConstructorChannelHandler", f = "ConstructorChannelHandler.kt", l = {670, 674, 675}, m = "withTimeoutRetry", v = 2)
public final class g<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function1 f30769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f30770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f30771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30772e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar, b<? super g> bVar) {
        super(bVar);
        this.f30771d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f30770c = obj;
        this.f30772e |= Integer.MIN_VALUE;
        return a.c(this.f30771d, null, null, this);
    }
}
