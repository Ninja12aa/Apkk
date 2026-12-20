package p083f3;

import W2.b;
import com.emarsys.core.request.model.RequestMethod;
import com.medallia.digital.mobilesdk.S0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.c;

/* JADX INFO: compiled from: LogShardListMerger.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B3\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J$\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0016\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/util/log/LogShardListMerger;", "Lcom/emarsys/core/Mapper;", "", "Lcom/emarsys/core/shard/ShardModel;", "Lcom/emarsys/core/request/model/RequestModel;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "applicationCode", "", "merchantId", "<init>", "(Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/device/DeviceInfo;Ljava/lang/String;Ljava/lang/String;)V", "map", "value", "createPayload", "", "", "shards", "createDeviceInfo", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements c<List<? extends p019b3.a>, b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Q2.a f27239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final R2.a f27240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final F2.c f27241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f27242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f27243e;

    public a(@NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull F2.c deviceInfo, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.f27239a = timestampProvider;
        this.f27240b = uuidProvider;
        this.f27241c = deviceInfo;
        this.f27242d = str;
        this.f27243e = str2;
    }

    @Override // p224o2.c
    public final b a(List<? extends p019b3.a> list) {
        List<? extends p019b3.a> value = list;
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.isEmpty()) {
            throw new IllegalArgumentException("Shards must not be empty!");
        }
        b.a aVar = new b.a(this.f27239a, this.f27240b);
        Intrinsics.checkNotNullParameter("https://log-dealer.eservice.emarsys.net/v1/log", "url");
        Intrinsics.checkNotNullParameter("https://log-dealer.eservice.emarsys.net/v1/log", "<set-?>");
        aVar.f8819a = "https://log-dealer.eservice.emarsys.net/v1/log";
        aVar.c(RequestMethod.POST);
        LinkedHashMap payload = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        F2.c cVar = this.f27241c;
        linkedHashMap.put("platform", cVar.f1977g ? "android" : "android-huawei");
        linkedHashMap.put("appVersion", cVar.a());
        linkedHashMap.put("sdkVersion", cVar.f1986p);
        linkedHashMap.put("osVersion", cVar.f1983m);
        linkedHashMap.put("model", cVar.f1982l);
        linkedHashMap.put("hwId", cVar.f1978h);
        linkedHashMap.put("isDebugMode", String.valueOf(cVar.f1985o));
        linkedHashMap.put("applicationCode", this.f27242d);
        linkedHashMap.put("merchantId", this.f27243e);
        for (p019b3.a aVar2 : value) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(S0.f24292a, aVar2.f16220b);
            linkedHashMap2.put("deviceInfo", linkedHashMap);
            Map<String, Object> map = aVar2.f16221c;
            Intrinsics.checkNotNullExpressionValue(map, "getData(...)");
            linkedHashMap2.putAll(map);
            arrayList.add(linkedHashMap2);
        }
        payload.put("logs", arrayList);
        Intrinsics.checkNotNullParameter(payload, "payload");
        aVar.f8821c = payload;
        return aVar.a();
    }
}
