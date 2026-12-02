package com.onesignal.core.internal.config.impl;

import com.onesignal.common.exceptions.BackendException;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.core.internal.backend.IParamsBackendService;
import com.onesignal.core.internal.backend.ParamsObject;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.subscriptions.ISubscriptionManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConfigModelStoreListener.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.config.impl.ConfigModelStoreListener$fetchParams$1", f = "ConfigModelStoreListener.kt", i = {0, 0, 1, 1}, l = {70, 120}, m = "invokeSuspend", n = {"androidParamsRetries", "success", "androidParamsRetries", "success"}, s = {"I$0", "I$1", "I$0", "I$1"})
/* loaded from: classes5.dex */
public final class ConfigModelStoreListener$fetchParams$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ String $appId;
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ ConfigModelStoreListener this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigModelStoreListener$fetchParams$1(String str, ConfigModelStoreListener configModelStoreListener, Continuation<? super ConfigModelStoreListener$fetchParams$1> continuation) {
        super(1, continuation);
        this.$appId = str;
        this.this$0 = configModelStoreListener;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ConfigModelStoreListener$fetchParams$1(this.$appId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ConfigModelStoreListener$fetchParams$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:5|6|(2:8|9)|11|12|(1:14)|15|(1:17)(45:18|19|(1:21)|22|(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|(1:36)|37|(1:39)|40|(1:42)|43|(1:45)|46|(1:48)|49|(1:51)|52|(1:54)|55|(1:57)|58|(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|74|(0)|11|12|(0)|15|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x021d, code lost:
    
        com.onesignal.debug.internal.logging.Logging.fatal$default("403 error getting OneSignal params, omitting further retries!", null, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0224, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0225, code lost:
    
        r11 = (r4 * 10000) + com.huawei.location.base.activity.constant.ActivityRecognitionConstants.DEFAULT_DETECTION_INTERVAL_MILLIS;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x022c, code lost:
    
        if (r11 > 90000) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x022e, code lost:
    
        r11 = 90000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x022f, code lost:
    
        com.onesignal.debug.internal.logging.Logging.info$default("Failed to get Android parameters, trying again in " + (r11 / 1000) + " seconds.", null, 2, null);
        r10.I$0 = r4;
        r10.I$1 = r1;
        r10.label = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0255, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r11, r10) == r0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0257, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0211, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0212, code lost:
    
        r1 = r11;
        r11 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d8 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e5 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f2 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ff A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0119 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0126 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0140 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014d A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0171 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0188 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019f A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b6 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01cd A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e2 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f7 A[Catch: BackendException -> 0x0029, TryCatch #1 {BackendException -> 0x0029, blocks: (B:19:0x007b, B:21:0x00d8, B:22:0x00df, B:24:0x00e5, B:25:0x00ec, B:27:0x00f2, B:28:0x00f9, B:30:0x00ff, B:31:0x0106, B:33:0x010c, B:34:0x0113, B:36:0x0119, B:37:0x0120, B:39:0x0126, B:40:0x012d, B:42:0x0133, B:43:0x013a, B:45:0x0140, B:46:0x0147, B:48:0x014d, B:49:0x0158, B:51:0x015e, B:52:0x0167, B:54:0x0171, B:55:0x017e, B:57:0x0188, B:58:0x0195, B:60:0x019f, B:61:0x01ac, B:63:0x01b6, B:64:0x01c3, B:66:0x01cd, B:67:0x01d8, B:69:0x01e2, B:70:0x01ed, B:72:0x01f7, B:73:0x0202, B:94:0x0025), top: B:93:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x025c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x020f -> B:7:0x025a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x0255 -> B:6:0x0258). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        ConfigModelStore configModelStore;
        Boolean enterprise;
        Boolean useIdentityVerification;
        Boolean firebaseAnalytics;
        Boolean restoreTTLFilter;
        Boolean clearGroupOnSummaryClick;
        Boolean receiveReceiptEnabled;
        Boolean disableGMSMissingPrompt;
        Boolean unsubscribeWhenNotificationsDisabled;
        Boolean locationShared;
        Boolean requiresUserPrivacyConsent;
        Long opRepoExecutionInterval;
        Integer notificationLimit;
        Integer indirectNotificationAttributionWindow;
        Integer iamLimit;
        Integer indirectIAMAttributionWindow;
        Boolean isDirectEnabled;
        Boolean isIndirectEnabled;
        Boolean isUnattributedEnabled;
        ConfigModelStore configModelStore2;
        IParamsBackendService iParamsBackendService;
        ISubscriptionManager iSubscriptionManager;
        String id;
        Object fetchParams;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        int i4 = 0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Logging.debug$default("ConfigModelListener: fetching parameters for appId: " + this.$appId, null, 2, null);
            i = 0;
            iParamsBackendService = this.this$0._paramsBackendService;
            String str = this.$appId;
            iSubscriptionManager = this.this$0._subscriptionManager;
            id = iSubscriptionManager.getSubscriptions().getPush().getId();
            if (id.length() == 0) {
            }
            this.I$0 = i4;
            this.I$1 = i;
            this.label = 1;
            fetchParams = iParamsBackendService.fetchParams(str, id, this);
            if (fetchParams == coroutine_suspended) {
            }
        } else if (i3 == 1) {
            i2 = this.I$1;
            i4 = this.I$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (BackendException e) {
                BackendException e2 = e;
                if (e2.getStatusCode() != 403) {
                }
            }
            ParamsObject paramsObject = (ParamsObject) obj;
            ConfigModel configModel = new ConfigModel();
            configModelStore = this.this$0._configModelStore;
            configModel.initializeFromModel(null, configModelStore.getModel());
            configModel.setInitializedWithRemote(true);
            configModel.setAppId(this.$appId);
            configModel.setNotificationChannels(paramsObject.getNotificationChannels());
            configModel.setGoogleProjectNumber(paramsObject.getGoogleProjectNumber());
            configModel.getFcmParams().setProjectId(paramsObject.getFcmParams().getProjectId());
            configModel.getFcmParams().setAppId(paramsObject.getFcmParams().getAppId());
            configModel.getFcmParams().setApiKey(paramsObject.getFcmParams().getApiKey());
            enterprise = paramsObject.getEnterprise();
            if (enterprise != null) {
            }
            useIdentityVerification = paramsObject.getUseIdentityVerification();
            if (useIdentityVerification != null) {
            }
            firebaseAnalytics = paramsObject.getFirebaseAnalytics();
            if (firebaseAnalytics != null) {
            }
            restoreTTLFilter = paramsObject.getRestoreTTLFilter();
            if (restoreTTLFilter != null) {
            }
            clearGroupOnSummaryClick = paramsObject.getClearGroupOnSummaryClick();
            if (clearGroupOnSummaryClick != null) {
            }
            receiveReceiptEnabled = paramsObject.getReceiveReceiptEnabled();
            if (receiveReceiptEnabled != null) {
            }
            disableGMSMissingPrompt = paramsObject.getDisableGMSMissingPrompt();
            if (disableGMSMissingPrompt != null) {
            }
            unsubscribeWhenNotificationsDisabled = paramsObject.getUnsubscribeWhenNotificationsDisabled();
            if (unsubscribeWhenNotificationsDisabled != null) {
            }
            locationShared = paramsObject.getLocationShared();
            if (locationShared != null) {
            }
            requiresUserPrivacyConsent = paramsObject.getRequiresUserPrivacyConsent();
            if (requiresUserPrivacyConsent != null) {
            }
            opRepoExecutionInterval = paramsObject.getOpRepoExecutionInterval();
            if (opRepoExecutionInterval != null) {
            }
            notificationLimit = paramsObject.getInfluenceParams().getNotificationLimit();
            if (notificationLimit != null) {
            }
            indirectNotificationAttributionWindow = paramsObject.getInfluenceParams().getIndirectNotificationAttributionWindow();
            if (indirectNotificationAttributionWindow != null) {
            }
            iamLimit = paramsObject.getInfluenceParams().getIamLimit();
            if (iamLimit != null) {
            }
            indirectIAMAttributionWindow = paramsObject.getInfluenceParams().getIndirectIAMAttributionWindow();
            if (indirectIAMAttributionWindow != null) {
            }
            isDirectEnabled = paramsObject.getInfluenceParams().getIsDirectEnabled();
            if (isDirectEnabled != null) {
            }
            isIndirectEnabled = paramsObject.getInfluenceParams().getIsIndirectEnabled();
            if (isIndirectEnabled != null) {
            }
            isUnattributedEnabled = paramsObject.getInfluenceParams().getIsUnattributedEnabled();
            if (isUnattributedEnabled != null) {
            }
            configModelStore2 = this.this$0._configModelStore;
            configModelStore2.replace(configModel, ModelChangeTags.HYDRATE);
            i = 1;
            if (i != 0) {
            }
            iParamsBackendService = this.this$0._paramsBackendService;
            String str2 = this.$appId;
            iSubscriptionManager = this.this$0._subscriptionManager;
            id = iSubscriptionManager.getSubscriptions().getPush().getId();
            if (id.length() == 0) {
            }
            this.I$0 = i4;
            this.I$1 = i;
            this.label = 1;
            fetchParams = iParamsBackendService.fetchParams(str2, id, this);
            if (fetchParams == coroutine_suspended) {
            }
        } else if (i3 == 2) {
            i2 = this.I$1;
            i4 = this.I$0;
            ResultKt.throwOnFailure(obj);
            i4++;
            i = i2;
            if (i != 0) {
                return Unit.INSTANCE;
            }
            iParamsBackendService = this.this$0._paramsBackendService;
            String str22 = this.$appId;
            iSubscriptionManager = this.this$0._subscriptionManager;
            id = iSubscriptionManager.getSubscriptions().getPush().getId();
            if (id.length() == 0) {
                id = null;
            }
            this.I$0 = i4;
            this.I$1 = i;
            this.label = 1;
            fetchParams = iParamsBackendService.fetchParams(str22, id, this);
            if (fetchParams == coroutine_suspended) {
                return coroutine_suspended;
            }
            i2 = i;
            obj = fetchParams;
            ParamsObject paramsObject2 = (ParamsObject) obj;
            ConfigModel configModel2 = new ConfigModel();
            configModelStore = this.this$0._configModelStore;
            configModel2.initializeFromModel(null, configModelStore.getModel());
            configModel2.setInitializedWithRemote(true);
            configModel2.setAppId(this.$appId);
            configModel2.setNotificationChannels(paramsObject2.getNotificationChannels());
            configModel2.setGoogleProjectNumber(paramsObject2.getGoogleProjectNumber());
            configModel2.getFcmParams().setProjectId(paramsObject2.getFcmParams().getProjectId());
            configModel2.getFcmParams().setAppId(paramsObject2.getFcmParams().getAppId());
            configModel2.getFcmParams().setApiKey(paramsObject2.getFcmParams().getApiKey());
            enterprise = paramsObject2.getEnterprise();
            if (enterprise != null) {
                configModel2.setEnterprise(enterprise.booleanValue());
            }
            useIdentityVerification = paramsObject2.getUseIdentityVerification();
            if (useIdentityVerification != null) {
                configModel2.setUseIdentityVerification(useIdentityVerification.booleanValue());
            }
            firebaseAnalytics = paramsObject2.getFirebaseAnalytics();
            if (firebaseAnalytics != null) {
                configModel2.setFirebaseAnalytics(firebaseAnalytics.booleanValue());
            }
            restoreTTLFilter = paramsObject2.getRestoreTTLFilter();
            if (restoreTTLFilter != null) {
                configModel2.setRestoreTTLFilter(restoreTTLFilter.booleanValue());
            }
            clearGroupOnSummaryClick = paramsObject2.getClearGroupOnSummaryClick();
            if (clearGroupOnSummaryClick != null) {
                configModel2.setClearGroupOnSummaryClick(clearGroupOnSummaryClick.booleanValue());
            }
            receiveReceiptEnabled = paramsObject2.getReceiveReceiptEnabled();
            if (receiveReceiptEnabled != null) {
                configModel2.setReceiveReceiptEnabled(receiveReceiptEnabled.booleanValue());
            }
            disableGMSMissingPrompt = paramsObject2.getDisableGMSMissingPrompt();
            if (disableGMSMissingPrompt != null) {
                configModel2.setDisableGMSMissingPrompt(disableGMSMissingPrompt.booleanValue());
            }
            unsubscribeWhenNotificationsDisabled = paramsObject2.getUnsubscribeWhenNotificationsDisabled();
            if (unsubscribeWhenNotificationsDisabled != null) {
                configModel2.setUnsubscribeWhenNotificationsDisabled(unsubscribeWhenNotificationsDisabled.booleanValue());
            }
            locationShared = paramsObject2.getLocationShared();
            if (locationShared != null) {
                configModel2.setLocationShared(locationShared.booleanValue());
            }
            requiresUserPrivacyConsent = paramsObject2.getRequiresUserPrivacyConsent();
            if (requiresUserPrivacyConsent != null) {
                configModel2.setConsentRequired(Boxing.boxBoolean(requiresUserPrivacyConsent.booleanValue()));
            }
            opRepoExecutionInterval = paramsObject2.getOpRepoExecutionInterval();
            if (opRepoExecutionInterval != null) {
                configModel2.setOpRepoExecutionInterval(opRepoExecutionInterval.longValue());
            }
            notificationLimit = paramsObject2.getInfluenceParams().getNotificationLimit();
            if (notificationLimit != null) {
                configModel2.getInfluenceParams().setNotificationLimit(notificationLimit.intValue());
            }
            indirectNotificationAttributionWindow = paramsObject2.getInfluenceParams().getIndirectNotificationAttributionWindow();
            if (indirectNotificationAttributionWindow != null) {
                configModel2.getInfluenceParams().setIndirectNotificationAttributionWindow(indirectNotificationAttributionWindow.intValue());
            }
            iamLimit = paramsObject2.getInfluenceParams().getIamLimit();
            if (iamLimit != null) {
                configModel2.getInfluenceParams().setIamLimit(iamLimit.intValue());
            }
            indirectIAMAttributionWindow = paramsObject2.getInfluenceParams().getIndirectIAMAttributionWindow();
            if (indirectIAMAttributionWindow != null) {
                configModel2.getInfluenceParams().setIndirectIAMAttributionWindow(indirectIAMAttributionWindow.intValue());
            }
            isDirectEnabled = paramsObject2.getInfluenceParams().getIsDirectEnabled();
            if (isDirectEnabled != null) {
                configModel2.getInfluenceParams().setDirectEnabled(isDirectEnabled.booleanValue());
            }
            isIndirectEnabled = paramsObject2.getInfluenceParams().getIsIndirectEnabled();
            if (isIndirectEnabled != null) {
                configModel2.getInfluenceParams().setIndirectEnabled(isIndirectEnabled.booleanValue());
            }
            isUnattributedEnabled = paramsObject2.getInfluenceParams().getIsUnattributedEnabled();
            if (isUnattributedEnabled != null) {
                configModel2.getInfluenceParams().setUnattributedEnabled(isUnattributedEnabled.booleanValue());
            }
            configModelStore2 = this.this$0._configModelStore;
            configModelStore2.replace(configModel2, ModelChangeTags.HYDRATE);
            i = 1;
            if (i != 0) {
            }
            iParamsBackendService = this.this$0._paramsBackendService;
            String str222 = this.$appId;
            iSubscriptionManager = this.this$0._subscriptionManager;
            id = iSubscriptionManager.getSubscriptions().getPush().getId();
            if (id.length() == 0) {
            }
            this.I$0 = i4;
            this.I$1 = i;
            this.label = 1;
            fetchParams = iParamsBackendService.fetchParams(str222, id, this);
            if (fetchParams == coroutine_suspended) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
