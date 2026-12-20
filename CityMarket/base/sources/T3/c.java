package T3;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p083f3.d;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingClientServiceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/client/LoggingClientServiceInternal;", "Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "trackDeviceInfo", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f7947a;

    public c(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f7947a = klass;
    }

    @Override // T3.a
    public final void a(@Nullable p304t2.a aVar) {
        String strA = l.a();
        d.a aVar2 = d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f7947a, strA, null);
        aVar2.getClass();
        d.a.a(gVar, false);
    }
}
