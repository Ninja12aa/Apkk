package N3;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileEngageRequestContext.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0097\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000207H\u0016J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eHÆ\u0003J\t\u0010C\u001a\u00020\u0014HÆ\u0003J´\u0001\u0010D\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001¢\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u0002052\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\u0005HÖ\u0001J\t\u0010I\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0018\"\u0004\b!\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R(\u00101\u001a\u0004\u0018\u00010\u00032\b\u00100\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u0010\u0018\"\u0004\b3\u0010\u001a¨\u0006J"}, d2 = {"Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "", "applicationCode", "", "contactFieldId", "", "openIdToken", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "clientStateStorage", "Lcom/emarsys/core/storage/Storage;", "contactTokenStorage", "refreshTokenStorage", "pushTokenStorage", "contactFieldValueStorage", "sessionIdHolder", "Lcom/emarsys/mobileengage/session/SessionIdHolder;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/session/SessionIdHolder;)V", "getApplicationCode", "()Ljava/lang/String;", "setApplicationCode", "(Ljava/lang/String;)V", "getContactFieldId", "()Ljava/lang/Integer;", "setContactFieldId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOpenIdToken", "setOpenIdToken", "getDeviceInfo", "()Lcom/emarsys/core/device/DeviceInfo;", "getTimestampProvider", "()Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "getUuidProvider", "()Lcom/emarsys/core/provider/uuid/UUIDProvider;", "getClientStateStorage", "()Lcom/emarsys/core/storage/Storage;", "getContactTokenStorage", "getRefreshTokenStorage", "getPushTokenStorage", "getContactFieldValueStorage", "getSessionIdHolder", "()Lcom/emarsys/mobileengage/session/SessionIdHolder;", "value", "contactFieldValue", "getContactFieldValue", "setContactFieldValue", "hasContactIdentification", "", "reset", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/provider/uuid/UUIDProvider;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/session/SessionIdHolder;)Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "equals", "other", "hashCode", "toString", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f4993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public Integer f4994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f4995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final F2.c f4996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Q2.a f4997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final R2.a f4998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<String> f4999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<String> f5000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<String> f5001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<String> f5002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<String> f5003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p322u4.b f5004l;

    public k(@Nullable String str, @Nullable Integer num, @Nullable String str2, @NotNull F2.c deviceInfo, @NotNull Q2.a timestampProvider, @NotNull R2.a uuidProvider, @NotNull com.emarsys.core.storage.i<String> clientStateStorage, @NotNull com.emarsys.core.storage.i<String> contactTokenStorage, @NotNull com.emarsys.core.storage.i<String> refreshTokenStorage, @NotNull com.emarsys.core.storage.i<String> pushTokenStorage, @NotNull com.emarsys.core.storage.i<String> contactFieldValueStorage, @NotNull p322u4.b sessionIdHolder) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(clientStateStorage, "clientStateStorage");
        Intrinsics.checkNotNullParameter(contactTokenStorage, "contactTokenStorage");
        Intrinsics.checkNotNullParameter(refreshTokenStorage, "refreshTokenStorage");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(contactFieldValueStorage, "contactFieldValueStorage");
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        this.f4993a = str;
        this.f4994b = num;
        this.f4995c = str2;
        this.f4996d = deviceInfo;
        this.f4997e = timestampProvider;
        this.f4998f = uuidProvider;
        this.f4999g = clientStateStorage;
        this.f5000h = contactTokenStorage;
        this.f5001i = refreshTokenStorage;
        this.f5002j = pushTokenStorage;
        this.f5003k = contactFieldValueStorage;
        this.f5004l = sessionIdHolder;
    }

    public /* synthetic */ k(String str, Integer num, String str2, F2.c cVar, Q2.a aVar, R2.a aVar2, com.emarsys.core.storage.i iVar, com.emarsys.core.storage.i iVar2, com.emarsys.core.storage.i iVar3, com.emarsys.core.storage.i iVar4, com.emarsys.core.storage.i iVar5, p322u4.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, (i10 & 4) != 0 ? null : str2, cVar, aVar, aVar2, iVar, iVar2, iVar3, iVar4, iVar5, bVar);
    }

    public final boolean a() {
        return (this.f4995c == null && this.f5003k.get() == null) ? false : true;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof k)) {
            return false;
        }
        k kVar = (k) other;
        return Intrinsics.a(this.f4993a, kVar.f4993a) && Intrinsics.a(this.f4994b, kVar.f4994b) && Intrinsics.a(this.f4995c, kVar.f4995c) && Intrinsics.a(this.f4996d, kVar.f4996d) && Intrinsics.a(this.f4997e, kVar.f4997e) && Intrinsics.a(this.f4998f, kVar.f4998f) && Intrinsics.a(this.f4999g, kVar.f4999g) && Intrinsics.a(this.f5000h, kVar.f5000h) && Intrinsics.a(this.f5001i, kVar.f5001i) && Intrinsics.a(this.f5002j, kVar.f5002j) && Intrinsics.a(this.f5003k, kVar.f5003k) && Intrinsics.a(this.f5004l, kVar.f5004l);
    }

    public final int hashCode() {
        String str = this.f4993a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f4994b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f4995c;
        return this.f5004l.hashCode() + ((this.f5003k.hashCode() + ((this.f5002j.hashCode() + ((this.f5001i.hashCode() + ((this.f5000h.hashCode() + ((this.f4999g.hashCode() + ((this.f4998f.hashCode() + ((this.f4997e.hashCode() + ((this.f4996d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "MobileEngageRequestContext(applicationCode=" + this.f4993a + ", contactFieldId=" + this.f4994b + ", openIdToken=" + this.f4995c + ", deviceInfo=" + this.f4996d + ", timestampProvider=" + this.f4997e + ", uuidProvider=" + this.f4998f + ", clientStateStorage=" + this.f4999g + ", contactTokenStorage=" + this.f5000h + ", refreshTokenStorage=" + this.f5001i + ", pushTokenStorage=" + this.f5002j + ", contactFieldValueStorage=" + this.f5003k + ", sessionIdHolder=" + this.f5004l + ")";
    }
}
