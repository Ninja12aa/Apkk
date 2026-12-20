package p192m2;

import C4.c;
import N3.k;
import T3.a;
import U2.b;
import android.util.Base64;
import android.util.Log;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.request.model.RequestMethod;
import com.emarsys.core.storage.i;
import com.emarsys.core.util.log.LogLevel;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.security.Signature;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p079f.l;
import p161k2.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;
import p226o4.f;

/* JADX INFO: compiled from: DefaultConfigInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001BÏ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u001c\u0010A\u001a\u00020B2\b\u0010-\u001a\u0004\u0018\u00010\u00142\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u001e\u0010E\u001a\u0004\u0018\u00010F2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020B0HH\u0012J\u0012\u0010I\u001a\u00020B2\b\u0010-\u001a\u0004\u0018\u00010\u0014H\u0012J\n\u0010J\u001a\u0004\u0018\u00010FH\u0012J\n\u0010K\u001a\u0004\u0018\u00010FH\u0012J\u0012\u0010L\u001a\u0004\u0018\u00010F2\u0006\u0010M\u001a\u00020\u0014H\u0012J\n\u0010N\u001a\u0004\u0018\u00010FH\u0012J\u001c\u0010O\u001a\u00020B2\b\u00100\u001a\u0004\u0018\u00010\u00142\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u0012\u0010P\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\u001c\u0010Q\u001a\u00020B2\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140T0SH\u0016J\u001c\u0010U\u001a\u00020B2\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0T0SH\u0016J\u0010\u0010W\u001a\u00020B2\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u00020B2\u0006\u0010X\u001a\u00020YH\u0012J*\u0010[\u001a\u00020B2\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010]\u001a\u00020F2\b\u0010C\u001a\u0004\u0018\u00010DH\u0012J\b\u0010^\u001a\u00020BH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0092\u0004¢\u0006\u0002\n\u0000R$\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020'@PX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0016\u00102\u001a\u0004\u0018\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010/R\u0014\u00108\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010/R\u0014\u0010:\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010*R\u0014\u0010?\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010/¨\u0006_"}, d2 = {"Lcom/emarsys/config/DefaultConfigInternal;", "Lcom/emarsys/config/ConfigInternal;", "mobileEngageRequestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "mobileEngageInternal", "Lcom/emarsys/mobileengage/MobileEngageInternal;", "pushInternal", "Lcom/emarsys/mobileengage/push/PushInternal;", "predictRequestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "emarsysRequestModelFactory", "Lcom/emarsys/EmarsysRequestModelFactory;", "configResponseMapper", "Lcom/emarsys/config/RemoteConfigResponseMapper;", "clientServiceStorage", "Lcom/emarsys/core/storage/Storage;", "", "eventServiceStorage", "deeplinkServiceStorage", "predictServiceStorage", "messageInboxServiceStorage", "logLevelStorage", "crypto", "Lcom/emarsys/core/crypto/Crypto;", "clientServiceInternal", "Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "predictInternal", "Lcom/emarsys/predict/PredictInternal;", "connectionWatchDog", "Lcom/emarsys/core/connection/ConnectionWatchDog;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/MobileEngageInternal;Lcom/emarsys/mobileengage/push/PushInternal;Lcom/emarsys/predict/request/PredictRequestContext;Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/EmarsysRequestModelFactory;Lcom/emarsys/config/RemoteConfigResponseMapper;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/crypto/Crypto;Lcom/emarsys/mobileengage/client/ClientServiceInternal;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/predict/PredictInternal;Lcom/emarsys/core/connection/ConnectionWatchDog;)V", "value", "", "hasFetchedThisSession", "getHasFetchedThisSession", "()Z", "setHasFetchedThisSession$emarsys_release", "(Z)V", "applicationCode", "getApplicationCode", "()Ljava/lang/String;", "merchantId", "getMerchantId", "contactFieldId", "", "getContactFieldId", "()Ljava/lang/Integer;", "clientId", "getClientId", "language", "getLanguage", "notificationSettings", "Lcom/emarsys/core/api/notification/NotificationSettings;", "getNotificationSettings", "()Lcom/emarsys/core/api/notification/NotificationSettings;", "isAutomaticPushSendingEnabled", "sdkVersion", "getSdkVersion", "changeApplicationCode", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "synchronizeMethodWithRunnerCallback", "", "runnerCallback", "Lkotlin/Function1;", "handleAppCodeChange", "clearPushToken", "clearContact", "sendPushToken", "pushToken", "sendDeviceInfo", "changeMerchantId", "refreshRemoteConfig", "fetchRemoteConfigSignature", "resultListener", "Lcom/emarsys/core/api/result/ResultListener;", "Lcom/emarsys/core/api/result/Try;", "fetchRemoteConfig", "Lcom/emarsys/core/response/ResponseModel;", "applyRemoteConfig", "remoteConfig", "Lcom/emarsys/config/model/RemoteConfig;", "overrideFeatureFlippers", "handleError", "label", "throwable", "resetRemoteConfig", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f33181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N3.j f33182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final f f33183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c f33184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final F2.c f33185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final b f33186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final d f33187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final m f33188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final i<String> f33189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final i<String> f33190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final i<String> f33191k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final i<String> f33192l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final i<String> f33193m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final i<String> f33194n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final p399z2.b f33195o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final a f33196p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final J2.a f33197q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final p369x4.f f33198r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final p352w2.b f33199s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f33200t;

    public j(@NotNull k mobileEngageRequestContext, @NotNull N3.j mobileEngageInternal, @NotNull f pushInternal, @NotNull c predictRequestContext, @NotNull F2.c deviceInfo, @NotNull b requestManager, @NotNull d emarsysRequestModelFactory, @NotNull m configResponseMapper, @NotNull i<String> clientServiceStorage, @NotNull i<String> eventServiceStorage, @NotNull i<String> deeplinkServiceStorage, @NotNull i<String> predictServiceStorage, @NotNull i<String> messageInboxServiceStorage, @NotNull i<String> logLevelStorage, @NotNull p399z2.b crypto, @NotNull a clientServiceInternal, @NotNull J2.a concurrentHandlerHolder, @NotNull p369x4.f predictInternal, @NotNull p352w2.b connectionWatchDog) {
        Intrinsics.checkNotNullParameter(mobileEngageRequestContext, "mobileEngageRequestContext");
        Intrinsics.checkNotNullParameter(mobileEngageInternal, "mobileEngageInternal");
        Intrinsics.checkNotNullParameter(pushInternal, "pushInternal");
        Intrinsics.checkNotNullParameter(predictRequestContext, "predictRequestContext");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(emarsysRequestModelFactory, "emarsysRequestModelFactory");
        Intrinsics.checkNotNullParameter(configResponseMapper, "configResponseMapper");
        Intrinsics.checkNotNullParameter(clientServiceStorage, "clientServiceStorage");
        Intrinsics.checkNotNullParameter(eventServiceStorage, "eventServiceStorage");
        Intrinsics.checkNotNullParameter(deeplinkServiceStorage, "deeplinkServiceStorage");
        Intrinsics.checkNotNullParameter(predictServiceStorage, "predictServiceStorage");
        Intrinsics.checkNotNullParameter(messageInboxServiceStorage, "messageInboxServiceStorage");
        Intrinsics.checkNotNullParameter(logLevelStorage, "logLevelStorage");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        Intrinsics.checkNotNullParameter(clientServiceInternal, "clientServiceInternal");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(predictInternal, "predictInternal");
        Intrinsics.checkNotNullParameter(connectionWatchDog, "connectionWatchDog");
        this.f33181a = mobileEngageRequestContext;
        this.f33182b = mobileEngageInternal;
        this.f33183c = pushInternal;
        this.f33184d = predictRequestContext;
        this.f33185e = deviceInfo;
        this.f33186f = requestManager;
        this.f33187g = emarsysRequestModelFactory;
        this.f33188h = configResponseMapper;
        this.f33189i = clientServiceStorage;
        this.f33190j = eventServiceStorage;
        this.f33191k = deeplinkServiceStorage;
        this.f33192l = predictServiceStorage;
        this.f33193m = messageInboxServiceStorage;
        this.f33194n = logLevelStorage;
        this.f33195o = crypto;
        this.f33196p = clientServiceInternal;
        this.f33197q = concurrentHandlerHolder;
        this.f33198r = predictInternal;
        this.f33199s = connectionWatchDog;
    }

    @Override // p192m2.c
    public final void a(@Nullable final String str, @Nullable final p257q3.b bVar) {
        final String strC = this.f33183c.c();
        final boolean zA = this.f33181a.a();
        final I i10 = new I();
        Runnable runnable = new Runnable() { // from class: m2.f
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v12, types: [T, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v17, types: [T, java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r5v5, types: [T, java.lang.Throwable] */
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                I i11 = i10;
                String str2 = strC;
                j jVar = this;
                if (str2 != null && jVar.f33181a.f4993a != null) {
                    I i12 = new I();
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    N3.b it = new N3.b(1, i12, countDownLatch);
                    Intrinsics.checkNotNullParameter(it, "it");
                    jVar.f33183c.f(it);
                    Unit unit = Unit.f31176a;
                    countDownLatch.await();
                    i11.f31220a = (Throwable) i12.f31220a;
                }
                T t10 = i11.f31220a;
                boolean z10 = zA;
                if (t10 == 0 && jVar.f33181a.f4993a != null && z10) {
                    I i13 = new I();
                    CountDownLatch countDownLatch2 = new CountDownLatch(1);
                    N3.b it2 = new N3.b(1, i13, countDownLatch2);
                    Intrinsics.checkNotNullParameter(it2, "it");
                    jVar.f33182b.b(it2);
                    Unit unit2 = Unit.f31176a;
                    countDownLatch2.await();
                    i11.f31220a = (Throwable) i13.f31220a;
                }
                if (i11.f31220a == 0) {
                    jVar.j(str);
                    I i14 = new I();
                    CountDownLatch countDownLatch3 = new CountDownLatch(1);
                    N3.b it3 = new N3.b(1, i14, countDownLatch3);
                    Intrinsics.checkNotNullParameter(it3, "it");
                    jVar.f33196p.a(it3);
                    Unit unit3 = Unit.f31176a;
                    countDownLatch3.await();
                    i11.f31220a = (Throwable) i14.f31220a;
                    if (str2 != null) {
                        I i15 = new I();
                        CountDownLatch countDownLatch4 = new CountDownLatch(1);
                        N3.b it4 = new N3.b(1, i15, countDownLatch4);
                        Intrinsics.checkNotNullParameter(it4, "it");
                        jVar.f33183c.d(str2, it4);
                        Unit unit4 = Unit.f31176a;
                        countDownLatch4.await();
                        i11.f31220a = (Throwable) i15.f31220a;
                    }
                    if (i11.f31220a == 0 && !z10) {
                        I i16 = new I();
                        CountDownLatch countDownLatch5 = new CountDownLatch(1);
                        N3.b it5 = new N3.b(1, i16, countDownLatch5);
                        Intrinsics.checkNotNullParameter(it5, "it");
                        jVar.f33182b.b(it5);
                        Unit unit5 = Unit.f31176a;
                        countDownLatch5.await();
                        i11.f31220a = (Throwable) i16.f31220a;
                    }
                }
                if (i11.f31220a != 0) {
                    jVar.j(null);
                }
                jVar.f33197q.b(new l(4, bVar, i11));
            }
        };
        J2.a aVar = this.f33197q;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        aVar.f3393c.a(runnable);
    }

    @Override // p192m2.c
    @Nullable
    public final String b() {
        return this.f33184d.f967a;
    }

    @Override // p192m2.c
    @Nullable
    public final Integer c() {
        return this.f33181a.f4994b;
    }

    @Override // p192m2.c
    @NotNull
    public final String d() {
        return this.f33185e.f1978h;
    }

    @Override // p192m2.c
    @Nullable
    public final String e() {
        return this.f33181a.f4993a;
    }

    @Override // p192m2.c
    public final void f(@Nullable String str) {
        if (I2.a.c(InnerFeature.MOBILE_ENGAGE)) {
            this.f33182b.b(null);
        } else if (I2.a.c(InnerFeature.PREDICT)) {
            this.f33198r.f(null);
        }
        this.f33184d.f967a = str;
        I2.a.b(InnerFeature.PREDICT);
        this.f33197q.b(new com.appsflyer.internal.l(1));
    }

    @Override // p192m2.c
    @NotNull
    public final String g() {
        return this.f33185e.f1986p;
    }

    @Override // p192m2.c
    @NotNull
    public final String getLanguage() {
        return this.f33185e.f1979i;
    }

    @Override // p192m2.c
    @NotNull
    public final p288s2.b h() {
        return this.f33185e.f1975e;
    }

    @Override // p192m2.c
    public final void i() {
        final String str;
        if (this.f33199s.a() && (str = this.f33181a.f4993a) != null) {
            p304t2.b resultListener = new p304t2.b() { // from class: m2.e
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p304t2.b
                public final void a(p304t2.c signatureResponse) {
                    Intrinsics.checkNotNullParameter(signatureResponse, "signatureResponse");
                    final String str2 = (String) signatureResponse.f36035a;
                    final j jVar = this.f33168a;
                    final String str3 = str;
                    if (str2 != null) {
                        p304t2.b resultListener2 = new p304t2.b() { // from class: m2.g
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // p304t2.b
                            public final void a(p304t2.c it) throws Exception {
                                boolean zVerify;
                                Intrinsics.checkNotNullParameter(it, "it");
                                Z2.c cVar = (Z2.c) it.f36035a;
                                j jVar2 = jVar;
                                if (cVar != null) {
                                    p399z2.b bVar = jVar2.f33195o;
                                    String str4 = cVar.f10167e;
                                    Intrinsics.c(str4);
                                    byte[] messageBytes = str4.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(messageBytes, "getBytes(...)");
                                    bVar.getClass();
                                    Intrinsics.checkNotNullParameter(messageBytes, "messageBytes");
                                    String signatureBytes = str2;
                                    Intrinsics.checkNotNullParameter(signatureBytes, "signatureBytes");
                                    try {
                                        Signature signature = Signature.getInstance("SHA256withECDSA");
                                        signature.initVerify(bVar.f38219a);
                                        signature.update(messageBytes);
                                        zVerify = signature.verify(Base64.decode(signatureBytes, 0));
                                    } catch (Exception e10) {
                                        f3.d.a aVar = p083f3.d.f27256h;
                                        p098g3.b bVar2 = new p098g3.b(e10, null, 2, null);
                                        aVar.getClass();
                                        f3.d.a.b(bVar2);
                                        zVerify = false;
                                    }
                                    if (zVerify) {
                                        p208n2.a remoteConfig = jVar2.f33188h.a(cVar);
                                        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
                                        jVar2.f33189i.set(remoteConfig.f33558b);
                                        jVar2.f33190j.set(remoteConfig.f33557a);
                                        jVar2.f33191k.set(remoteConfig.f33561e);
                                        jVar2.f33192l.set(remoteConfig.f33559c);
                                        jVar2.f33193m.set(remoteConfig.f33563g);
                                        LogLevel logLevel = remoteConfig.f33564h;
                                        jVar2.f33194n.set(logLevel != null ? logLevel.name() : null);
                                        Map<InnerFeature, Boolean> map = remoteConfig.f33565i;
                                        if (map != null) {
                                            for (InnerFeature innerFeature : InnerFeature.values()) {
                                                if (Intrinsics.a(map.get(innerFeature), Boolean.TRUE)) {
                                                    I2.a.b(innerFeature);
                                                } else if (Intrinsics.a(map.get(innerFeature), Boolean.FALSE)) {
                                                    I2.a.a(innerFeature);
                                                }
                                            }
                                        }
                                        jVar2.f33200t = true;
                                    } else {
                                        jVar2.l();
                                    }
                                }
                                Throwable th = it.f36036b;
                                if (th != null) {
                                    jVar2.k("remoteConfigFetchingFailed", str3, th);
                                }
                            }
                        };
                        jVar.getClass();
                        Intrinsics.checkNotNullParameter(resultListener2, "resultListener");
                        k kVar = jVar.f33187g.f31021a;
                        W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
                        aVar.c(RequestMethod.GET);
                        H2.a aVar2 = H2.a.f2782a;
                        String str4 = kVar.f4993a;
                        aVar2.getClass();
                        aVar.e("https://mobile-sdk-config.gservice.emarsys.net/" + str4);
                        jVar.f33186f.c(aVar.a(), new h(resultListener2));
                    }
                    Throwable th = signatureResponse.f36036b;
                    if (th != null) {
                        jVar.k("remoteConfigSignatureFetchingFailed", str3, th);
                    }
                }
            };
            Intrinsics.checkNotNullParameter(resultListener, "resultListener");
            k kVar = this.f33187g.f31021a;
            W2.b.a aVar = new W2.b.a(kVar.f4997e, kVar.f4998f);
            aVar.c(RequestMethod.GET);
            H2.a aVar2 = H2.a.f2782a;
            String str2 = kVar.f4993a;
            aVar2.getClass();
            aVar.e("https://mobile-sdk-config.gservice.emarsys.net/signature/" + str2);
            this.f33186f.c(aVar.a(), new i(resultListener));
        }
    }

    public final void j(String str) {
        k kVar = this.f33181a;
        kVar.f4999g.remove();
        kVar.f5000h.remove();
        kVar.f5001i.remove();
        kVar.f5003k.remove();
        kVar.f5002j.remove();
        kVar.f5004l.f36517a = null;
        kVar.f4995c = null;
        kVar.f4993a = str;
        if (str != null) {
            I2.a.b(InnerFeature.MOBILE_ENGAGE);
            I2.a.b(InnerFeature.EVENT_SERVICE_V4);
        } else {
            I2.a.a(InnerFeature.MOBILE_ENGAGE);
            I2.a.a(InnerFeature.EVENT_SERVICE_V4);
        }
    }

    public final void k(String str, String str2, Throwable th) {
        p013ad.d builder = new p013ad.d();
        builder.put("source", str);
        if (th instanceof p256q2.f) {
            p256q2.f fVar = (p256q2.f) th;
            builder.put(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(fVar.f34891a));
            String str3 = fVar.f34892b;
            if (str3 != null) {
                builder.put("statusMessage", str3);
            }
            String str4 = fVar.f34893c;
            if (str4 != null) {
                builder.put("body", str4);
            }
        }
        String message = th.getMessage();
        if (message != null) {
            builder.put("message", message);
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        p013ad.d dVarC = builder.c();
        f3.d.a aVar = p083f3.d.f27256h;
        Class<?> cls = getClass();
        String strA = p051d3.l.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getCallerMethodName(...)");
        p098g3.k kVar = new p098g3.k(cls, strA, p174kotlin.collections.I.f(), dVarC);
        aVar.getClass();
        f3.d.a.b(kVar);
        l();
        Log.e("EmarsysSDK", "ApplicationCode(" + str2 + ") not found. Consult with your Implementation Consultant");
    }

    public final void l() {
        this.f33189i.set(null);
        this.f33190j.set(null);
        this.f33191k.set(null);
        this.f33192l.set(null);
        this.f33193m.set(null);
        this.f33194n.set(null);
    }
}
