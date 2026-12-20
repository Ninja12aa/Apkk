package U9;

import com.onesignal.features.StartupFlagsSource;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: StartupFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LU9/r;", "invoke", "()LU9/r;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
public final class u extends Lambda implements Function0<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f8384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0<n> f8385b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u(v vVar, Function0<? extends n> function0) {
        super(0);
        this.f8384a = vVar;
        this.f8385b = function0;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final r invoke() {
        v vVar = this.f8384a;
        r rVar = vVar.f8387b;
        if (rVar == null) {
            n nVarInvoke = this.f8385b.invoke();
            if (nVarInvoke == null) {
                rVar = new r(StartupFlagsSource.NO_STORE, EmptySet.f31178a);
            } else {
                try {
                    Set<String> set = nVarInvoke.read();
                    rVar = set == null ? new r(StartupFlagsSource.MISSING, EmptySet.f31178a) : new r(StartupFlagsSource.STORE, s.a(set));
                } catch (Throwable th) {
                    if (th instanceof CancellationException) {
                        throw th;
                    }
                    rVar = new r(StartupFlagsSource.UNREADABLE, EmptySet.f31178a);
                }
            }
            vVar.f8387b = rVar;
        }
        return rVar;
    }
}
