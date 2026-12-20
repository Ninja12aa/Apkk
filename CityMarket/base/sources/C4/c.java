package C4;

import com.emarsys.core.storage.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PredictRequestContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J=\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/emarsys/predict/request/PredictRequestContext;", "", "merchantId", "", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "keyValueStore", "Lcom/emarsys/core/storage/KeyValueStore;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/storage/KeyValueStore;)V", "getMerchantId", "()Ljava/lang/String;", "setMerchantId", "(Ljava/lang/String;)V", "getDeviceInfo", "()Lcom/emarsys/core/device/DeviceInfo;", "getTimestampProvider", "()Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "getUuidProvider", "()Lcom/emarsys/core/provider/uuid/UUIDProvider;", "getKeyValueStore", "()Lcom/emarsys/core/storage/KeyValueStore;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final F2.c f968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Q2.a f969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final R2.a f970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final f f971e;

    public c(@Nullable String str, @NotNull F2.c deviceInfo, @NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull f keyValueStore) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(keyValueStore, "keyValueStore");
        this.f967a = str;
        this.f968b = deviceInfo;
        this.f969c = timestampProvider;
        this.f970d = uuidProvider;
        this.f971e = keyValueStore;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof c)) {
            return false;
        }
        c cVar = (c) other;
        return Intrinsics.a(this.f967a, cVar.f967a) && Intrinsics.a(this.f968b, cVar.f968b) && Intrinsics.a(this.f969c, cVar.f969c) && Intrinsics.a(this.f970d, cVar.f970d) && Intrinsics.a(this.f971e, cVar.f971e);
    }

    public final int hashCode() {
        String str = this.f967a;
        return this.f971e.hashCode() + ((this.f970d.hashCode() + ((this.f969c.hashCode() + ((this.f968b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "PredictRequestContext(merchantId=" + this.f967a + ", deviceInfo=" + this.f968b + ", timestampProvider=" + this.f969c + ", uuidProvider=" + this.f970d + ", keyValueStore=" + this.f971e + ")";
    }
}
