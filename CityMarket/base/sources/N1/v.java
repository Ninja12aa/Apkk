package N1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartStopToken.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LN1/v;", "", "<init>", "()V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Object f4960a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f4961b = new LinkedHashMap();

    public final boolean a(@NotNull V1.k id2) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f4960a) {
            zContainsKey = this.f4961b.containsKey(id2);
        }
        return zContainsKey;
    }

    @Nullable
    public final u b(@NotNull V1.k id2) {
        u uVar;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f4960a) {
            uVar = (u) this.f4961b.remove(id2);
        }
        return uVar;
    }

    @NotNull
    public final List<u> c(@NotNull String workSpecId) {
        List<u> listI0;
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        synchronized (this.f4960a) {
            try {
                LinkedHashMap linkedHashMap = this.f4961b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.a(((V1.k) entry.getKey()).f8436a, workSpecId)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap2.keySet().iterator();
                while (it.hasNext()) {
                    this.f4961b.remove((V1.k) it.next());
                }
                listI0 = CollectionsKt.i0(linkedHashMap2.values());
            } catch (Throwable th) {
                throw th;
            }
        }
        return listI0;
    }

    @NotNull
    public final u d(@NotNull V1.k id2) {
        u uVar;
        Intrinsics.checkNotNullParameter(id2, "id");
        synchronized (this.f4960a) {
            try {
                LinkedHashMap linkedHashMap = this.f4961b;
                Object uVar2 = linkedHashMap.get(id2);
                if (uVar2 == null) {
                    uVar2 = new u(id2);
                    linkedHashMap.put(id2, uVar2);
                }
                uVar = (u) uVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }
}
