package U9;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: StartupFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class t extends Lambda implements Function0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<Collection<String>> f8382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f8383b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t(Function0<? extends Collection<String>> function0, n nVar) {
        super(0);
        this.f8382a = function0;
        this.f8383b = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Set<String> set;
        n nVar = this.f8383b;
        LinkedHashSet linkedHashSetA = s.a(this.f8382a.invoke());
        try {
            set = nVar.read();
        } catch (Throwable th) {
            if (th instanceof CancellationException) {
                throw th;
            }
            set = null;
        }
        if (Intrinsics.a(set, linkedHashSetA)) {
            return Boolean.FALSE;
        }
        nVar.a(linkedHashSetA);
        return Boolean.TRUE;
    }
}
