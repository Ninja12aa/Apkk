package F9;

import com.onesignal.common.threading.z;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OperationRepoIvExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final boolean a(@NotNull b bVar, @NotNull b.c startingOp, @NotNull List<b.c> ops, @NotNull Qb.c jwtTokenStore, boolean z10, @NotNull E9.a response) {
        boolean z11;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(startingOp, "startingOp");
        Intrinsics.checkNotNullParameter(ops, "ops");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        Intrinsics.checkNotNullParameter(response, "response");
        String externalId = startingOp.f2128a.getExternalId();
        if (!z10 || externalId == null) {
            return false;
        }
        jwtTokenStore.getClass();
        Intrinsics.checkNotNullParameter(externalId, "externalId");
        synchronized (jwtTokenStore.f6333b) {
            jwtTokenStore.a();
            z11 = jwtTokenStore.f6333b.remove(externalId) != null;
            if (z11) {
                jwtTokenStore.f6332a.f("OneSignal", "PREFS_OS_JWT_TOKENS", new JSONObject(I.o(jwtTokenStore.f6333b)).toString());
            }
            Unit unit = Unit.f31176a;
        }
        if (z11) {
            z zVar = z.f25743a;
            Qb.b bVar2 = new Qb.b(jwtTokenStore, externalId, null);
            zVar.getClass();
            z.b(bVar2);
        }
        S9.a.d("Operation execution failed with 401 Unauthorized, JWT invalidated for user: " + externalId + ". Operations re-queued.", null);
        Iterator<T> it = ops.iterator();
        while (it.hasNext()) {
            ((b.c) it.next()).b(o.a(response, false));
        }
        synchronized (bVar.f2118i) {
            try {
                for (b.c cVar : CollectionsKt.X(ops)) {
                    bVar.f2118i.add(0, new b.c(cVar.f2128a, null, cVar.f2129b, cVar.f2130c));
                }
                Unit unit2 = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }
}
