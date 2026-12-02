package com.onesignal.notifications.internal.generation.impl;

import android.content.Context;
import androidx.work.WorkRequest;
import com.google.firebase.messaging.Constants;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.database.impl.OneSignalDbContract;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.Notification;
import com.onesignal.notifications.internal.NotificationReceivedEvent;
import com.onesignal.notifications.internal.NotificationWillDisplayEvent;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationGenerationJob;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.display.INotificationDisplayer;
import com.onesignal.notifications.internal.generation.INotificationGenerationProcessor;
import com.onesignal.notifications.internal.lifecycle.INotificationLifecycleService;
import com.onesignal.notifications.internal.summary.INotificationSummaryManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NotificationGenerationProcessor.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ)\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J\u0019\u0010$\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001dH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ+\u0010%\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#J9\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00152\u0006\u0010.\u001a\u00020/H\u0096@ø\u0001\u0000¢\u0006\u0002\u00100J!\u00101\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001dH\u0002J\u0010\u00105\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066"}, d2 = {"Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationProcessor;", "Lcom/onesignal/notifications/internal/generation/INotificationGenerationProcessor;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_notificationDisplayer", "Lcom/onesignal/notifications/internal/display/INotificationDisplayer;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_notificationSummaryManager", "Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;", "_lifecycleService", "Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/notifications/internal/display/INotificationDisplayer;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/notifications/internal/summary/INotificationSummaryManager;Lcom/onesignal/notifications/internal/lifecycle/INotificationLifecycleService;Lcom/onesignal/core/internal/time/ITime;)V", "getCustomJSONObject", "Lorg/json/JSONObject;", "jsonObject", "isDuplicateNotification", "", "notification", "Lcom/onesignal/notifications/internal/Notification;", "(Lcom/onesignal/notifications/internal/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isNotificationWithinTTL", "markNotificationAsDismissed", "", "notifiJob", "Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postProcessNotification", "notificationJob", "wasOpened", "wasDisplayed", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processCollapseKey", "processHandlerResponse", "wantsToDisplay", "isRestoring", "processNotificationData", "context", "Landroid/content/Context;", NotificationConstants.BUNDLE_KEY_ANDROID_NOTIFICATION_ID, "", "jsonPayload", "timestamp", "", "(Landroid/content/Context;ILorg/json/JSONObject;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotification", OneSignalDbContract.NotificationTable.COLUMN_NAME_OPENED, "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldDisplayNotification", "shouldFireForegroundHandlers", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class NotificationGenerationProcessor implements INotificationGenerationProcessor {
    private final IApplicationService _applicationService;
    private final ConfigModelStore _configModelStore;
    private final INotificationRepository _dataController;
    private final INotificationLifecycleService _lifecycleService;
    private final INotificationDisplayer _notificationDisplayer;
    private final INotificationSummaryManager _notificationSummaryManager;
    private final ITime _time;

    public NotificationGenerationProcessor(IApplicationService _applicationService, INotificationDisplayer _notificationDisplayer, ConfigModelStore _configModelStore, INotificationRepository _dataController, INotificationSummaryManager _notificationSummaryManager, INotificationLifecycleService _lifecycleService, ITime _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationDisplayer, "_notificationDisplayer");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationSummaryManager, "_notificationSummaryManager");
        Intrinsics.checkNotNullParameter(_lifecycleService, "_lifecycleService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this._applicationService = _applicationService;
        this._notificationDisplayer = _notificationDisplayer;
        this._configModelStore = _configModelStore;
        this._dataController = _dataController;
        this._notificationSummaryManager = _notificationSummaryManager;
        this._lifecycleService = _lifecycleService;
        this._time = _time;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0293 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0201 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0162  */
    @Override // com.onesignal.notifications.internal.generation.INotificationGenerationProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object processNotificationData(Context context, int i, JSONObject jSONObject, boolean z, long j, Continuation<? super Unit> continuation) {
        NotificationGenerationProcessor$processNotificationData$1 notificationGenerationProcessor$processNotificationData$1;
        int i2;
        JSONObject jSONObject2;
        boolean z2;
        long j2;
        Context context2;
        NotificationGenerationProcessor notificationGenerationProcessor;
        NotificationGenerationProcessor notificationGenerationProcessor2;
        Notification notification;
        boolean z3;
        Context context3;
        long j3;
        NotificationGenerationJob notificationGenerationJob;
        Ref.BooleanRef booleanRef;
        Notification notification2;
        NotificationGenerationJob notificationGenerationJob2;
        Ref.BooleanRef booleanRef2;
        int i3;
        boolean z4;
        NotificationGenerationProcessor$processNotificationData$2 notificationGenerationProcessor$processNotificationData$2;
        Ref.BooleanRef booleanRef3;
        NotificationGenerationProcessor notificationGenerationProcessor3;
        boolean z5;
        Boolean bool;
        boolean z6;
        int i4;
        boolean z7;
        NotificationGenerationProcessor notificationGenerationProcessor4;
        NotificationGenerationJob notificationGenerationJob3;
        NotificationGenerationProcessor$processNotificationData$3 notificationGenerationProcessor$processNotificationData$3;
        int i5;
        NotificationGenerationJob notificationGenerationJob4;
        NotificationGenerationProcessor notificationGenerationProcessor5;
        NotificationGenerationJob notificationGenerationJob5;
        Boolean bool2;
        int i6;
        if (continuation instanceof NotificationGenerationProcessor$processNotificationData$1) {
            notificationGenerationProcessor$processNotificationData$1 = (NotificationGenerationProcessor$processNotificationData$1) continuation;
            if ((notificationGenerationProcessor$processNotificationData$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$processNotificationData$1.label -= Integer.MIN_VALUE;
                Object obj = notificationGenerationProcessor$processNotificationData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (notificationGenerationProcessor$processNotificationData$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        INotificationLifecycleService iNotificationLifecycleService = this._lifecycleService;
                        notificationGenerationProcessor$processNotificationData$1.L$0 = this;
                        notificationGenerationProcessor$processNotificationData$1.L$1 = context;
                        notificationGenerationProcessor$processNotificationData$1.L$2 = jSONObject;
                        i2 = i;
                        notificationGenerationProcessor$processNotificationData$1.I$0 = i2;
                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z;
                        notificationGenerationProcessor$processNotificationData$1.J$0 = j;
                        notificationGenerationProcessor$processNotificationData$1.label = 1;
                        obj = iNotificationLifecycleService.canReceiveNotification(jSONObject, notificationGenerationProcessor$processNotificationData$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        jSONObject2 = jSONObject;
                        z2 = z;
                        j2 = j;
                        context2 = context;
                        notificationGenerationProcessor = this;
                        if (((Boolean) obj).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        Notification notification3 = new Notification(null, jSONObject2, i2, notificationGenerationProcessor._time);
                        if (!z2) {
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = context2;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = jSONObject2;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = notification3;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z2;
                            notificationGenerationProcessor$processNotificationData$1.J$0 = j2;
                            notificationGenerationProcessor$processNotificationData$1.label = 2;
                            Object isDuplicateNotification = notificationGenerationProcessor.isDuplicateNotification(notification3, notificationGenerationProcessor$processNotificationData$1);
                            if (isDuplicateNotification == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            NotificationGenerationProcessor notificationGenerationProcessor6 = notificationGenerationProcessor;
                            notification = notification3;
                            obj = isDuplicateNotification;
                            notificationGenerationProcessor2 = notificationGenerationProcessor6;
                            context3 = context2;
                            j3 = j2;
                            if (!((Boolean) obj).booleanValue()) {
                                return Unit.INSTANCE;
                            }
                            z3 = z2;
                            long j4 = j3;
                            context2 = context3;
                            j2 = j4;
                            notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                            notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                            notificationGenerationJob.setRestoring(z3);
                            booleanRef = new Ref.BooleanRef();
                            booleanRef.element = true;
                            Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                            try {
                                notificationGenerationProcessor$processNotificationData$2 = new NotificationGenerationProcessor$processNotificationData$2(notificationGenerationProcessor2, new NotificationReceivedEvent(context2, notification), booleanRef, notification, null);
                                notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                                notificationGenerationProcessor$processNotificationData$1.L$1 = notification;
                                notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob;
                                notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef;
                                notificationGenerationProcessor$processNotificationData$1.Z$0 = z3;
                                notificationGenerationProcessor$processNotificationData$1.I$0 = 0;
                                notificationGenerationProcessor$processNotificationData$1.label = 3;
                            } catch (TimeoutCancellationException e) {
                                e = e;
                                notification2 = notification;
                                notificationGenerationJob2 = notificationGenerationJob;
                                booleanRef2 = booleanRef;
                                i3 = 0;
                                z4 = z3;
                                Logging.error("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + booleanRef2.element + '.', e);
                                boolean z8 = booleanRef2.element;
                                notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                                notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                                notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                                notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                                notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                                notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                                notificationGenerationProcessor$processNotificationData$1.label = 4;
                                obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z8, z4, notificationGenerationProcessor$processNotificationData$1);
                                if (obj != coroutine_suspended) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                notification2 = notification;
                                notificationGenerationJob2 = notificationGenerationJob;
                                booleanRef2 = booleanRef;
                                i3 = 0;
                                z4 = z3;
                                Logging.error("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                                boolean z82 = booleanRef2.element;
                                notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                                notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                                notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                                notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                                notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                                notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                                notificationGenerationProcessor$processNotificationData$1.label = 4;
                                obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z82, z4, notificationGenerationProcessor$processNotificationData$1);
                                if (obj != coroutine_suspended) {
                                }
                            }
                            if (TimeoutKt.withTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, notificationGenerationProcessor$processNotificationData$2, notificationGenerationProcessor$processNotificationData$1) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            notification2 = notification;
                            notificationGenerationJob2 = notificationGenerationJob;
                            booleanRef2 = booleanRef;
                            i3 = 0;
                            z4 = z3;
                            boolean z822 = booleanRef2.element;
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                            notificationGenerationProcessor$processNotificationData$1.label = 4;
                            obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z822, z4, notificationGenerationProcessor$processNotificationData$1);
                            if (obj != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            booleanRef3 = booleanRef2;
                            notificationGenerationProcessor3 = notificationGenerationProcessor2;
                            z5 = z4;
                            bool = (Boolean) obj;
                            if (bool != null) {
                                return Unit.INSTANCE;
                            }
                            boolean booleanValue = bool.booleanValue();
                            if (booleanValue) {
                                if (notificationGenerationProcessor3.shouldFireForegroundHandlers(notificationGenerationJob2)) {
                                    Logging.info$default("Fire notificationWillShowInForegroundHandler", null, 2, null);
                                    booleanRef3.element = true;
                                    try {
                                        notificationGenerationProcessor$processNotificationData$3 = new NotificationGenerationProcessor$processNotificationData$3(notificationGenerationProcessor3, new NotificationWillDisplayEvent(notificationGenerationJob2.getNotification()), booleanRef3, notification2, null);
                                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor3;
                                        notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob2;
                                        notificationGenerationProcessor$processNotificationData$1.L$2 = booleanRef3;
                                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z5;
                                        notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                                        notificationGenerationProcessor$processNotificationData$1.label = 5;
                                    } catch (TimeoutCancellationException e2) {
                                        e = e2;
                                        notificationGenerationJob3 = notificationGenerationJob2;
                                        Logging.info("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + booleanRef3.element + '.', e);
                                        i5 = i3;
                                        z7 = z5;
                                        Ref.BooleanRef booleanRef4 = booleanRef3;
                                        notificationGenerationJob4 = notificationGenerationJob3;
                                        notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                        boolean z9 = booleanRef4.element;
                                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                                        notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                                        notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                                        notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                                        notificationGenerationProcessor$processNotificationData$1.label = 6;
                                        obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z9, z7, notificationGenerationProcessor$processNotificationData$1);
                                        if (obj == coroutine_suspended) {
                                        }
                                        bool2 = (Boolean) obj;
                                        if (bool2 == null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        notificationGenerationJob3 = notificationGenerationJob2;
                                        Logging.error("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                                        i5 = i3;
                                        z7 = z5;
                                        Ref.BooleanRef booleanRef42 = booleanRef3;
                                        notificationGenerationJob4 = notificationGenerationJob3;
                                        notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                        boolean z92 = booleanRef42.element;
                                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                                        notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                                        notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                                        notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                                        notificationGenerationProcessor$processNotificationData$1.label = 6;
                                        obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z92, z7, notificationGenerationProcessor$processNotificationData$1);
                                        if (obj == coroutine_suspended) {
                                        }
                                        bool2 = (Boolean) obj;
                                        if (bool2 == null) {
                                        }
                                    }
                                    if (TimeoutKt.withTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, notificationGenerationProcessor$processNotificationData$3, notificationGenerationProcessor$processNotificationData$1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    notificationGenerationJob3 = notificationGenerationJob2;
                                    i5 = i3;
                                    z7 = z5;
                                    Ref.BooleanRef booleanRef422 = booleanRef3;
                                    notificationGenerationJob4 = notificationGenerationJob3;
                                    notificationGenerationProcessor5 = notificationGenerationProcessor3;
                                    boolean z922 = booleanRef422.element;
                                    notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                                    notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                                    notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                    notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                    notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                                    notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                                    notificationGenerationProcessor$processNotificationData$1.label = 6;
                                    obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z922, z7, notificationGenerationProcessor$processNotificationData$1);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    bool2 = (Boolean) obj;
                                    if (bool2 == null) {
                                        return Unit.INSTANCE;
                                    }
                                    boolean booleanValue2 = bool2.booleanValue();
                                    notificationGenerationJob2 = notificationGenerationJob4;
                                    notificationGenerationProcessor4 = notificationGenerationProcessor5;
                                    i4 = i5;
                                    booleanValue = booleanValue2;
                                    if (!booleanValue) {
                                        INotificationDisplayer iNotificationDisplayer = notificationGenerationProcessor4._notificationDisplayer;
                                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor4;
                                        notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob2;
                                        notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                                        notificationGenerationProcessor$processNotificationData$1.label = 7;
                                        obj = iNotificationDisplayer.displayNotification(notificationGenerationJob2, notificationGenerationProcessor$processNotificationData$1);
                                        if (obj == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        z6 = z7;
                                        notificationGenerationJob5 = notificationGenerationJob2;
                                        notificationGenerationJob2 = notificationGenerationJob5;
                                        i6 = ((Boolean) obj).booleanValue();
                                        notificationGenerationProcessor3 = notificationGenerationProcessor4;
                                        i3 = i6;
                                        if (!notificationGenerationJob2.getIsRestoring()) {
                                            boolean z10 = i3 != 0;
                                            notificationGenerationProcessor$processNotificationData$1.L$0 = null;
                                            notificationGenerationProcessor$processNotificationData$1.L$1 = null;
                                            notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                            notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z6;
                                            notificationGenerationProcessor$processNotificationData$1.label = 8;
                                            if (notificationGenerationProcessor3.postProcessNotification(notificationGenerationJob2, false, z10, notificationGenerationProcessor$processNotificationData$1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                        if (!z6) {
                                            return Unit.INSTANCE;
                                        }
                                        notificationGenerationProcessor$processNotificationData$1.L$0 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$1 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                                        notificationGenerationProcessor$processNotificationData$1.label = 9;
                                        if (DelayKt.delay(100L, notificationGenerationProcessor$processNotificationData$1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    z6 = z7;
                                    i6 = i4;
                                    notificationGenerationProcessor3 = notificationGenerationProcessor4;
                                    i3 = i6;
                                    if (!notificationGenerationJob2.getIsRestoring()) {
                                    }
                                    if (!z6) {
                                    }
                                } else {
                                    i4 = i3;
                                    z7 = z5;
                                    notificationGenerationProcessor4 = notificationGenerationProcessor3;
                                    if (!booleanValue) {
                                    }
                                }
                            } else {
                                z6 = z5;
                                if (!notificationGenerationJob2.getIsRestoring()) {
                                }
                                if (!z6) {
                                }
                            }
                        } else {
                            notificationGenerationProcessor2 = notificationGenerationProcessor;
                            notification = notification3;
                            z3 = z2;
                            notificationGenerationJob = new NotificationGenerationJob(notification, jSONObject2);
                            notificationGenerationJob.setShownTimeStamp(Boxing.boxLong(j2));
                            notificationGenerationJob.setRestoring(z3);
                            booleanRef = new Ref.BooleanRef();
                            booleanRef.element = true;
                            Logging.info$default("Fire remoteNotificationReceived", null, 2, null);
                            notificationGenerationProcessor$processNotificationData$2 = new NotificationGenerationProcessor$processNotificationData$2(notificationGenerationProcessor2, new NotificationReceivedEvent(context2, notification), booleanRef, notification, null);
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notification;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z3;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = 0;
                            notificationGenerationProcessor$processNotificationData$1.label = 3;
                            if (TimeoutKt.withTimeout(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, notificationGenerationProcessor$processNotificationData$2, notificationGenerationProcessor$processNotificationData$1) != coroutine_suspended) {
                            }
                        }
                    case 1:
                        long j5 = notificationGenerationProcessor$processNotificationData$1.J$0;
                        z2 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        int i7 = notificationGenerationProcessor$processNotificationData$1.I$0;
                        jSONObject2 = (JSONObject) notificationGenerationProcessor$processNotificationData$1.L$2;
                        context2 = (Context) notificationGenerationProcessor$processNotificationData$1.L$1;
                        NotificationGenerationProcessor notificationGenerationProcessor7 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i7;
                        notificationGenerationProcessor = notificationGenerationProcessor7;
                        j2 = j5;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 2:
                        j3 = notificationGenerationProcessor$processNotificationData$1.J$0;
                        z2 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        notification = (Notification) notificationGenerationProcessor$processNotificationData$1.L$3;
                        jSONObject2 = (JSONObject) notificationGenerationProcessor$processNotificationData$1.L$2;
                        context3 = (Context) notificationGenerationProcessor$processNotificationData$1.L$1;
                        notificationGenerationProcessor2 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case 3:
                        i3 = notificationGenerationProcessor$processNotificationData$1.I$0;
                        z4 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        booleanRef2 = (Ref.BooleanRef) notificationGenerationProcessor$processNotificationData$1.L$3;
                        notificationGenerationJob2 = (NotificationGenerationJob) notificationGenerationProcessor$processNotificationData$1.L$2;
                        notification2 = (Notification) notificationGenerationProcessor$processNotificationData$1.L$1;
                        NotificationGenerationProcessor notificationGenerationProcessor8 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            notificationGenerationProcessor2 = notificationGenerationProcessor8;
                        } catch (TimeoutCancellationException e3) {
                            e = e3;
                            notificationGenerationProcessor2 = notificationGenerationProcessor8;
                            Logging.error("remoteNotificationReceived timed out, continuing with wantsToDisplay=" + booleanRef2.element + '.', e);
                            boolean z8222 = booleanRef2.element;
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                            notificationGenerationProcessor$processNotificationData$1.label = 4;
                            obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z8222, z4, notificationGenerationProcessor$processNotificationData$1);
                            if (obj != coroutine_suspended) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            notificationGenerationProcessor2 = notificationGenerationProcessor8;
                            Logging.error("remoteNotificationReceived threw an exception. Displaying normal OneSignal notification.", th);
                            boolean z82222 = booleanRef2.element;
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                            notificationGenerationProcessor$processNotificationData$1.label = 4;
                            obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z82222, z4, notificationGenerationProcessor$processNotificationData$1);
                            if (obj != coroutine_suspended) {
                            }
                        }
                        boolean z822222 = booleanRef2.element;
                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor2;
                        notificationGenerationProcessor$processNotificationData$1.L$1 = notification2;
                        notificationGenerationProcessor$processNotificationData$1.L$2 = notificationGenerationJob2;
                        notificationGenerationProcessor$processNotificationData$1.L$3 = booleanRef2;
                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z4;
                        notificationGenerationProcessor$processNotificationData$1.I$0 = i3;
                        notificationGenerationProcessor$processNotificationData$1.label = 4;
                        obj = notificationGenerationProcessor2.processHandlerResponse(notificationGenerationJob2, z822222, z4, notificationGenerationProcessor$processNotificationData$1);
                        if (obj != coroutine_suspended) {
                        }
                        break;
                    case 4:
                        int i8 = notificationGenerationProcessor$processNotificationData$1.I$0;
                        boolean z11 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) notificationGenerationProcessor$processNotificationData$1.L$3;
                        notificationGenerationJob2 = (NotificationGenerationJob) notificationGenerationProcessor$processNotificationData$1.L$2;
                        notification2 = (Notification) notificationGenerationProcessor$processNotificationData$1.L$1;
                        NotificationGenerationProcessor notificationGenerationProcessor9 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        z5 = z11;
                        booleanRef3 = booleanRef5;
                        i3 = i8;
                        notificationGenerationProcessor3 = notificationGenerationProcessor9;
                        bool = (Boolean) obj;
                        if (bool != null) {
                        }
                        break;
                    case 5:
                        i3 = notificationGenerationProcessor$processNotificationData$1.I$0;
                        z5 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        booleanRef3 = (Ref.BooleanRef) notificationGenerationProcessor$processNotificationData$1.L$2;
                        notificationGenerationJob3 = (NotificationGenerationJob) notificationGenerationProcessor$processNotificationData$1.L$1;
                        notificationGenerationProcessor3 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (TimeoutCancellationException e4) {
                            e = e4;
                            Logging.info("notificationWillShowInForegroundHandler timed out, continuing with wantsToDisplay=" + booleanRef3.element + '.', e);
                            i5 = i3;
                            z7 = z5;
                            Ref.BooleanRef booleanRef4222 = booleanRef3;
                            notificationGenerationJob4 = notificationGenerationJob3;
                            notificationGenerationProcessor5 = notificationGenerationProcessor3;
                            boolean z9222 = booleanRef4222.element;
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                            notificationGenerationProcessor$processNotificationData$1.label = 6;
                            obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z9222, z7, notificationGenerationProcessor$processNotificationData$1);
                            if (obj == coroutine_suspended) {
                            }
                            bool2 = (Boolean) obj;
                            if (bool2 == null) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            Logging.error("notificationWillShowInForegroundHandler threw an exception. Displaying normal OneSignal notification.", th);
                            i5 = i3;
                            z7 = z5;
                            Ref.BooleanRef booleanRef42222 = booleanRef3;
                            notificationGenerationJob4 = notificationGenerationJob3;
                            notificationGenerationProcessor5 = notificationGenerationProcessor3;
                            boolean z92222 = booleanRef42222.element;
                            notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                            notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                            notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                            notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                            notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                            notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                            notificationGenerationProcessor$processNotificationData$1.label = 6;
                            obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z92222, z7, notificationGenerationProcessor$processNotificationData$1);
                            if (obj == coroutine_suspended) {
                            }
                            bool2 = (Boolean) obj;
                            if (bool2 == null) {
                            }
                        }
                        i5 = i3;
                        z7 = z5;
                        Ref.BooleanRef booleanRef422222 = booleanRef3;
                        notificationGenerationJob4 = notificationGenerationJob3;
                        notificationGenerationProcessor5 = notificationGenerationProcessor3;
                        boolean z922222 = booleanRef422222.element;
                        notificationGenerationProcessor$processNotificationData$1.L$0 = notificationGenerationProcessor5;
                        notificationGenerationProcessor$processNotificationData$1.L$1 = notificationGenerationJob4;
                        notificationGenerationProcessor$processNotificationData$1.L$2 = null;
                        notificationGenerationProcessor$processNotificationData$1.L$3 = null;
                        notificationGenerationProcessor$processNotificationData$1.Z$0 = z7;
                        notificationGenerationProcessor$processNotificationData$1.I$0 = i5;
                        notificationGenerationProcessor$processNotificationData$1.label = 6;
                        obj = notificationGenerationProcessor5.processHandlerResponse(notificationGenerationJob4, z922222, z7, notificationGenerationProcessor$processNotificationData$1);
                        if (obj == coroutine_suspended) {
                        }
                        bool2 = (Boolean) obj;
                        if (bool2 == null) {
                        }
                        break;
                    case 6:
                        i5 = notificationGenerationProcessor$processNotificationData$1.I$0;
                        z7 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        notificationGenerationJob4 = (NotificationGenerationJob) notificationGenerationProcessor$processNotificationData$1.L$1;
                        notificationGenerationProcessor5 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        bool2 = (Boolean) obj;
                        if (bool2 == null) {
                        }
                        break;
                    case 7:
                        z6 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        notificationGenerationJob5 = (NotificationGenerationJob) notificationGenerationProcessor$processNotificationData$1.L$1;
                        notificationGenerationProcessor4 = (NotificationGenerationProcessor) notificationGenerationProcessor$processNotificationData$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        notificationGenerationJob2 = notificationGenerationJob5;
                        i6 = ((Boolean) obj).booleanValue();
                        notificationGenerationProcessor3 = notificationGenerationProcessor4;
                        i3 = i6;
                        if (!notificationGenerationJob2.getIsRestoring()) {
                        }
                        if (!z6) {
                        }
                        break;
                    case 8:
                        z6 = notificationGenerationProcessor$processNotificationData$1.Z$0;
                        ResultKt.throwOnFailure(obj);
                        if (!z6) {
                        }
                        break;
                    case 9:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        notificationGenerationProcessor$processNotificationData$1 = new NotificationGenerationProcessor$processNotificationData$1(this, continuation);
        Object obj2 = notificationGenerationProcessor$processNotificationData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (notificationGenerationProcessor$processNotificationData$1.label) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processHandlerResponse(NotificationGenerationJob notificationGenerationJob, boolean z, boolean z2, Continuation<? super Boolean> continuation) {
        NotificationGenerationProcessor$processHandlerResponse$1 notificationGenerationProcessor$processHandlerResponse$1;
        int i;
        NotificationGenerationProcessor notificationGenerationProcessor;
        if (continuation instanceof NotificationGenerationProcessor$processHandlerResponse$1) {
            notificationGenerationProcessor$processHandlerResponse$1 = (NotificationGenerationProcessor$processHandlerResponse$1) continuation;
            if ((notificationGenerationProcessor$processHandlerResponse$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$processHandlerResponse$1.label -= Integer.MIN_VALUE;
                Object obj = notificationGenerationProcessor$processHandlerResponse$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = notificationGenerationProcessor$processHandlerResponse$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        boolean isStringNotEmpty = AndroidUtils.INSTANCE.isStringNotEmpty(notificationGenerationJob.getNotification().getBody());
                        boolean isNotificationWithinTTL = isNotificationWithinTTL(notificationGenerationJob.getNotification());
                        if (isStringNotEmpty && isNotificationWithinTTL) {
                            notificationGenerationProcessor$processHandlerResponse$1.L$0 = this;
                            notificationGenerationProcessor$processHandlerResponse$1.L$1 = notificationGenerationJob;
                            notificationGenerationProcessor$processHandlerResponse$1.label = 1;
                            if (processCollapseKey(notificationGenerationJob, notificationGenerationProcessor$processHandlerResponse$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            notificationGenerationProcessor = this;
                        }
                    }
                    if (z2) {
                        notificationGenerationProcessor$processHandlerResponse$1.label = 2;
                        if (markNotificationAsDismissed(notificationGenerationJob, notificationGenerationProcessor$processHandlerResponse$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return null;
                    }
                    notificationGenerationJob.setNotificationToDisplay(false);
                    notificationGenerationProcessor$processHandlerResponse$1.label = 3;
                    if (postProcessNotification(notificationGenerationJob, true, false, notificationGenerationProcessor$processHandlerResponse$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return null;
                }
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return null;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                notificationGenerationJob = (NotificationGenerationJob) notificationGenerationProcessor$processHandlerResponse$1.L$1;
                notificationGenerationProcessor = (NotificationGenerationProcessor) notificationGenerationProcessor$processHandlerResponse$1.L$0;
                ResultKt.throwOnFailure(obj);
                if (!notificationGenerationProcessor.shouldDisplayNotification(notificationGenerationJob)) {
                    notificationGenerationJob.setNotificationToDisplay(true);
                    return Boxing.boxBoolean(true);
                }
                return Boxing.boxBoolean(false);
            }
        }
        notificationGenerationProcessor$processHandlerResponse$1 = new NotificationGenerationProcessor$processHandlerResponse$1(this, continuation);
        Object obj2 = notificationGenerationProcessor$processHandlerResponse$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = notificationGenerationProcessor$processHandlerResponse$1.label;
        if (i != 0) {
        }
        if (!notificationGenerationProcessor.shouldDisplayNotification(notificationGenerationJob)) {
        }
    }

    private final boolean isNotificationWithinTTL(Notification notification) {
        if (this._configModelStore.getModel().getRestoreTTLFilter()) {
            return notification.getSentTime() + ((long) notification.getTtl()) > this._time.getCurrentTimeMillis() / ((long) 1000);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isDuplicateNotification(Notification notification, Continuation<? super Boolean> continuation) {
        return this._dataController.doesNotificationExist(notification.getNotificationId(), continuation);
    }

    private final boolean shouldDisplayNotification(NotificationGenerationJob notificationJob) {
        return notificationJob.hasExtender() || AndroidUtils.INSTANCE.isStringNotEmpty(notificationJob.getJsonPayload().optString("alert"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object postProcessNotification(NotificationGenerationJob notificationGenerationJob, boolean z, boolean z2, Continuation<? super Unit> continuation) {
        NotificationGenerationProcessor$postProcessNotification$1 notificationGenerationProcessor$postProcessNotification$1;
        int i;
        NotificationGenerationProcessor notificationGenerationProcessor;
        if (continuation instanceof NotificationGenerationProcessor$postProcessNotification$1) {
            notificationGenerationProcessor$postProcessNotification$1 = (NotificationGenerationProcessor$postProcessNotification$1) continuation;
            if ((notificationGenerationProcessor$postProcessNotification$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$postProcessNotification$1.label -= Integer.MIN_VALUE;
                Object obj = notificationGenerationProcessor$postProcessNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = notificationGenerationProcessor$postProcessNotification$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    notificationGenerationProcessor$postProcessNotification$1.L$0 = this;
                    notificationGenerationProcessor$postProcessNotification$1.L$1 = notificationGenerationJob;
                    notificationGenerationProcessor$postProcessNotification$1.Z$0 = z2;
                    notificationGenerationProcessor$postProcessNotification$1.label = 1;
                    if (saveNotification(notificationGenerationJob, z, notificationGenerationProcessor$postProcessNotification$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    notificationGenerationProcessor = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z2 = notificationGenerationProcessor$postProcessNotification$1.Z$0;
                    notificationGenerationJob = (NotificationGenerationJob) notificationGenerationProcessor$postProcessNotification$1.L$1;
                    notificationGenerationProcessor = (NotificationGenerationProcessor) notificationGenerationProcessor$postProcessNotification$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (z2) {
                    notificationGenerationProcessor$postProcessNotification$1.L$0 = null;
                    notificationGenerationProcessor$postProcessNotification$1.L$1 = null;
                    notificationGenerationProcessor$postProcessNotification$1.label = 2;
                    if (notificationGenerationProcessor.markNotificationAsDismissed(notificationGenerationJob, notificationGenerationProcessor$postProcessNotification$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                INotificationLifecycleService iNotificationLifecycleService = notificationGenerationProcessor._lifecycleService;
                notificationGenerationProcessor$postProcessNotification$1.L$0 = null;
                notificationGenerationProcessor$postProcessNotification$1.L$1 = null;
                notificationGenerationProcessor$postProcessNotification$1.label = 3;
                if (iNotificationLifecycleService.notificationReceived(notificationGenerationJob, notificationGenerationProcessor$postProcessNotification$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
        notificationGenerationProcessor$postProcessNotification$1 = new NotificationGenerationProcessor$postProcessNotification$1(this, continuation);
        Object obj2 = notificationGenerationProcessor$postProcessNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = notificationGenerationProcessor$postProcessNotification$1.label;
        if (i != 0) {
        }
        if (z2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(6:5|6|7|(1:(1:10)(2:14|15))(9:16|17|(1:33)(1:21)|22|(1:24)(1:32)|25|(1:27)(1:31)|28|(1:30))|11|12))|36|6|7|(0)(0)|11|12) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0031, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object saveNotification(NotificationGenerationJob notificationGenerationJob, boolean z, Continuation<? super Unit> continuation) {
        NotificationGenerationProcessor$saveNotification$1 notificationGenerationProcessor$saveNotification$1;
        int i;
        String str;
        if (continuation instanceof NotificationGenerationProcessor$saveNotification$1) {
            notificationGenerationProcessor$saveNotification$1 = (NotificationGenerationProcessor$saveNotification$1) continuation;
            if ((notificationGenerationProcessor$saveNotification$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$saveNotification$1.label -= Integer.MIN_VALUE;
                Object obj = notificationGenerationProcessor$saveNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = notificationGenerationProcessor$saveNotification$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Logging.debug$default("Saving Notification job: " + notificationGenerationJob, null, 2, null);
                    JSONObject jsonPayload = notificationGenerationJob.getJsonPayload();
                    JSONObject customJSONObject = getCustomJSONObject(jsonPayload);
                    if (jsonPayload.has(Constants.MessagePayloadKeys.COLLAPSE_KEY) && !Intrinsics.areEqual("do_not_collapse", jsonPayload.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
                        str = jsonPayload.optString(Constants.MessagePayloadKeys.COLLAPSE_KEY);
                    } else {
                        str = null;
                    }
                    long optLong = (jsonPayload.optLong("google.sent_time", this._time.getCurrentTimeMillis()) / 1000) + jsonPayload.optInt("google.ttl", 259200);
                    INotificationRepository iNotificationRepository = this._dataController;
                    String optString = customJSONObject.optString("i");
                    Intrinsics.checkNotNullExpressionValue(optString, "customJSON.optString(\"i\")");
                    String safeString = JSONObjectExtensionsKt.safeString(jsonPayload, "grp");
                    boolean isNotificationToDisplay = notificationGenerationJob.getIsNotificationToDisplay();
                    int androidId = notificationGenerationJob.getAndroidId();
                    String valueOf = notificationGenerationJob.getTitle() != null ? String.valueOf(notificationGenerationJob.getTitle()) : null;
                    String valueOf2 = notificationGenerationJob.getBody() != null ? String.valueOf(notificationGenerationJob.getBody()) : null;
                    String jSONObject = jsonPayload.toString();
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "jsonPayload.toString()");
                    notificationGenerationProcessor$saveNotification$1.label = 1;
                    if (iNotificationRepository.createNotification(optString, safeString, str, isNotificationToDisplay, z, androidId, valueOf, valueOf2, optLong, jSONObject, notificationGenerationProcessor$saveNotification$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
        notificationGenerationProcessor$saveNotification$1 = new NotificationGenerationProcessor$saveNotification$1(this, continuation);
        Object obj2 = notificationGenerationProcessor$saveNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = notificationGenerationProcessor$saveNotification$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object markNotificationAsDismissed(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
        NotificationGenerationProcessor$markNotificationAsDismissed$1 notificationGenerationProcessor$markNotificationAsDismissed$1;
        Object obj;
        int i;
        NotificationGenerationProcessor notificationGenerationProcessor;
        if (continuation instanceof NotificationGenerationProcessor$markNotificationAsDismissed$1) {
            notificationGenerationProcessor$markNotificationAsDismissed$1 = (NotificationGenerationProcessor$markNotificationAsDismissed$1) continuation;
            if ((notificationGenerationProcessor$markNotificationAsDismissed$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$markNotificationAsDismissed$1.label -= Integer.MIN_VALUE;
                obj = notificationGenerationProcessor$markNotificationAsDismissed$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = notificationGenerationProcessor$markNotificationAsDismissed$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!notificationGenerationJob.getIsNotificationToDisplay()) {
                        return Unit.INSTANCE;
                    }
                    Logging.debug$default("Marking restored or disabled notifications as dismissed: " + notificationGenerationJob, null, 2, null);
                    INotificationRepository iNotificationRepository = this._dataController;
                    int androidId = notificationGenerationJob.getAndroidId();
                    notificationGenerationProcessor$markNotificationAsDismissed$1.L$0 = this;
                    notificationGenerationProcessor$markNotificationAsDismissed$1.L$1 = notificationGenerationJob;
                    notificationGenerationProcessor$markNotificationAsDismissed$1.label = 1;
                    obj = iNotificationRepository.markAsDismissed(androidId, notificationGenerationProcessor$markNotificationAsDismissed$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    notificationGenerationProcessor = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    notificationGenerationJob = (NotificationGenerationJob) notificationGenerationProcessor$markNotificationAsDismissed$1.L$1;
                    notificationGenerationProcessor = (NotificationGenerationProcessor) notificationGenerationProcessor$markNotificationAsDismissed$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                INotificationSummaryManager iNotificationSummaryManager = notificationGenerationProcessor._notificationSummaryManager;
                int androidId2 = notificationGenerationJob.getAndroidId();
                notificationGenerationProcessor$markNotificationAsDismissed$1.L$0 = null;
                notificationGenerationProcessor$markNotificationAsDismissed$1.L$1 = null;
                notificationGenerationProcessor$markNotificationAsDismissed$1.label = 2;
                if (iNotificationSummaryManager.updatePossibleDependentSummaryOnDismiss(androidId2, notificationGenerationProcessor$markNotificationAsDismissed$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
        notificationGenerationProcessor$markNotificationAsDismissed$1 = new NotificationGenerationProcessor$markNotificationAsDismissed$1(this, continuation);
        obj = notificationGenerationProcessor$markNotificationAsDismissed$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = notificationGenerationProcessor$markNotificationAsDismissed$1.label;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processCollapseKey(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
        NotificationGenerationProcessor$processCollapseKey$1 notificationGenerationProcessor$processCollapseKey$1;
        int i;
        Integer num;
        if (continuation instanceof NotificationGenerationProcessor$processCollapseKey$1) {
            notificationGenerationProcessor$processCollapseKey$1 = (NotificationGenerationProcessor$processCollapseKey$1) continuation;
            if ((notificationGenerationProcessor$processCollapseKey$1.label & Integer.MIN_VALUE) != 0) {
                notificationGenerationProcessor$processCollapseKey$1.label -= Integer.MIN_VALUE;
                Object obj = notificationGenerationProcessor$processCollapseKey$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = notificationGenerationProcessor$processCollapseKey$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (notificationGenerationJob.getIsRestoring()) {
                        return Unit.INSTANCE;
                    }
                    if (!notificationGenerationJob.getJsonPayload().has(Constants.MessagePayloadKeys.COLLAPSE_KEY) || Intrinsics.areEqual("do_not_collapse", notificationGenerationJob.getJsonPayload().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY))) {
                        return Unit.INSTANCE;
                    }
                    String collapseId = notificationGenerationJob.getJsonPayload().optString(Constants.MessagePayloadKeys.COLLAPSE_KEY);
                    INotificationRepository iNotificationRepository = this._dataController;
                    Intrinsics.checkNotNullExpressionValue(collapseId, "collapseId");
                    notificationGenerationProcessor$processCollapseKey$1.L$0 = notificationGenerationJob;
                    notificationGenerationProcessor$processCollapseKey$1.label = 1;
                    obj = iNotificationRepository.getAndroidIdFromCollapseKey(collapseId, notificationGenerationProcessor$processCollapseKey$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    notificationGenerationJob = (NotificationGenerationJob) notificationGenerationProcessor$processCollapseKey$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                num = (Integer) obj;
                if (num != null) {
                    notificationGenerationJob.getNotification().setAndroidNotificationId(num.intValue());
                }
                return Unit.INSTANCE;
            }
        }
        notificationGenerationProcessor$processCollapseKey$1 = new NotificationGenerationProcessor$processCollapseKey$1(this, continuation);
        Object obj2 = notificationGenerationProcessor$processCollapseKey$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = notificationGenerationProcessor$processCollapseKey$1.label;
        if (i != 0) {
        }
        num = (Integer) obj2;
        if (num != null) {
        }
        return Unit.INSTANCE;
    }

    public final JSONObject getCustomJSONObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return new JSONObject(jsonObject.optString("custom"));
    }

    private final boolean shouldFireForegroundHandlers(NotificationGenerationJob notificationJob) {
        if (!this._applicationService.isInForeground()) {
            Logging.info$default("App is in background, show notification", null, 2, null);
            return false;
        }
        if (!notificationJob.getIsRestoring()) {
            return true;
        }
        Logging.info$default("Not firing notificationWillShowInForegroundHandler for restored notifications", null, 2, null);
        return false;
    }
}
