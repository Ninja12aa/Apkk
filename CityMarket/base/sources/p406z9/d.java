package p406z9;

import U9.n;
import U9.r;
import U9.t;
import U9.u;
import U9.v;
import android.content.Context;
import android.util.Log;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: StartupFlagsCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz9/d;", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f38297a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static volatile v f38298b = new v();

    /* JADX INFO: compiled from: StartupFlagsCache.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LU9/n;", "invoke", "()LU9/n;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function0<n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0<Context> f38299a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends Context> function0) {
            super(0);
            this.f38299a = function0;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final n invoke() {
            d dVar = d.f38297a;
            Context contextInvoke = this.f38299a.invoke();
            if (contextInvoke == null) {
                p041c9.a.f16537a.getClass();
                contextInvoke = p041c9.a.f16538b;
            }
            dVar.getClass();
            if (contextInvoke == null) {
                Log.e("OneSignal", "startup flags: no application context, all off for this process");
            }
            if (contextInvoke != null) {
                return new c(contextInvoke);
            }
            return null;
        }
    }

    private d() {
    }

    @NotNull
    public static r a(@NotNull Function0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        v vVar = f38298b;
        a store = new a(context);
        vVar.getClass();
        Intrinsics.checkNotNullParameter(store, "store");
        return (r) vVar.f8386a.a(new u(vVar, store));
    }

    public static void b(@NotNull Context context, @NotNull z9.a.b currentKeys) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentKeys, "currentFlags");
        v vVar = f38298b;
        c store = new c(context);
        vVar.getClass();
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(currentKeys, "currentKeys");
        ((Boolean) vVar.f8388c.a(new t(currentKeys, store))).getClass();
    }
}
