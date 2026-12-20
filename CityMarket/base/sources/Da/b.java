package Da;

import Ca.k;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogFields.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDa/b;", "", "LCa/k;", "platformProvider", "<init>", "(LCa/k;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f1191a;

    public b(@NotNull k platformProvider) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        this.f1191a = platformProvider;
    }

    @NotNull
    public final Map<String, String> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("log.record.uid", string);
        k kVar = this.f1191a;
        a.a("ossdk.app_id", kVar.getAppId(), linkedHashMap);
        a.a("ossdk.onesignal_id", kVar.b(), linkedHashMap);
        a.a("ossdk.push_subscription_id", kVar.g(), linkedHashMap);
        linkedHashMap.put("app.state", kVar.t());
        linkedHashMap.put("process.uptime", String.valueOf(kVar.v()));
        linkedHashMap.put("thread.name", kVar.k());
        List<String> listO = kVar.o();
        if (!listO.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", CollectionsKt.N(CollectionsKt.d0(listO), ",", null, null, 0, null, 62));
        }
        return I.o(linkedHashMap);
    }
}
