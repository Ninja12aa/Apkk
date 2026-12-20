package p168k9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceRegistration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lk9/e;", "T", "Lk9/d;", "Lkotlin/Function1;", "Lk9/a;", "create", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class e<T> extends d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<a, T> f31078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public T f31079c;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Function1<? super a, ? extends T> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.f31078b = create;
    }

    @Override // p168k9.d
    @Nullable
    public final Object b(@NotNull c provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        T t10 = this.f31079c;
        if (t10 != null) {
            return t10;
        }
        T tInvoke = this.f31078b.invoke(provider);
        this.f31079c = tInvoke;
        return tInvoke;
    }
}
