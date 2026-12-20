package Q0;

import P0.C0984d;
import P0.InterfaceC0985e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReplaceFileCorruptionHandler.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LQ0/b;", "T", "LP0/e;", "Lkotlin/Function1;", "LP0/d;", "produceNewData", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b<T> implements InterfaceC0985e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<C0984d, T> f6102a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull Function1<? super C0984d, ? extends T> produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f6102a = produceNewData;
    }

    @Override // P0.InterfaceC0985e
    @Nullable
    public final Object a(@NotNull C0984d c0984d) {
        return this.f6102a.invoke(c0984d);
    }
}
