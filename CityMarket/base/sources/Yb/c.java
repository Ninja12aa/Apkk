package Yb;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LYb/c;", "", "", "Lbc/e;", "collection", "Lbc/b;", "_fallbackPushSub", "<init>", "(Ljava/util/List;Lbc/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<p028bc.e> f10122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p028bc.b f10123b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends p028bc.e> collection, @NotNull p028bc.b _fallbackPushSub) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(_fallbackPushSub, "_fallbackPushSub");
        this.f10122a = collection;
        this.f10123b = _fallbackPushSub;
    }

    @NotNull
    public final p028bc.b a() {
        List<p028bc.e> list = this.f10122a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p028bc.b) {
                arrayList.add(obj);
            }
        }
        p028bc.b bVar = (p028bc.b) CollectionsKt.firstOrNull(arrayList);
        return bVar == null ? this.f10123b : bVar;
    }
}
