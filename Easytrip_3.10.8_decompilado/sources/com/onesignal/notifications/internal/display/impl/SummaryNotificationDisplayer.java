package com.onesignal.notifications.internal.display.impl;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.onesignal.common.JSONObjectExtensionsKt;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.notifications.BuildConfig;
import com.onesignal.notifications.internal.common.NotificationConstants;
import com.onesignal.notifications.internal.common.NotificationGenerationJob;
import com.onesignal.notifications.internal.common.NotificationHelper;
import com.onesignal.notifications.internal.data.INotificationRepository;
import com.onesignal.notifications.internal.display.INotificationDisplayBuilder;
import com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer;
import com.onesignal.notifications.internal.display.impl.NotificationDisplayBuilder;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONObject;

/* compiled from: SummaryNotificationDisplayer.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J2\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J1\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J+\u0010%\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010&2\u0006\u0010!\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'J\u0019\u0010(\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/onesignal/notifications/internal/display/impl/SummaryNotificationDisplayer;", "Lcom/onesignal/notifications/internal/display/ISummaryNotificationDisplayer;", "_applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "_dataController", "Lcom/onesignal/notifications/internal/data/INotificationRepository;", "_notificationDisplayBuilder", "Lcom/onesignal/notifications/internal/display/INotificationDisplayBuilder;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/notifications/internal/data/INotificationRepository;Lcom/onesignal/notifications/internal/display/INotificationDisplayBuilder;)V", "currentContext", "Landroid/content/Context;", "getCurrentContext", "()Landroid/content/Context;", "createBaseSummaryIntent", "Landroid/content/Intent;", "summaryNotificationId", "", "intentGenerator", "Lcom/onesignal/notifications/internal/display/impl/IntentGeneratorForAttachingToNotifications;", "fcmJson", "Lorg/json/JSONObject;", "group", "", "createGenericPendingIntentsForGroup", "", "notifBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "gcmBundle", "notificationId", "createGrouplessSummaryNotification", "notificationJob", "Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;", "grouplessNotifCount", "groupAlertBehavior", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lcom/onesignal/notifications/internal/display/impl/IntentGeneratorForAttachingToNotifications;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSingleNotificationBeforeSummaryBuilder", "Landroid/app/Notification;", "createSummaryNotification", "Lcom/onesignal/notifications/internal/display/impl/NotificationDisplayBuilder$OneSignalNotificationBuilder;", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lcom/onesignal/notifications/internal/display/impl/NotificationDisplayBuilder$OneSignalNotificationBuilder;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSummaryNotification", "(Lcom/onesignal/notifications/internal/common/NotificationGenerationJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class SummaryNotificationDisplayer implements ISummaryNotificationDisplayer {
    private final IApplicationService _applicationService;
    private final INotificationRepository _dataController;
    private final INotificationDisplayBuilder _notificationDisplayBuilder;

    public SummaryNotificationDisplayer(IApplicationService _applicationService, INotificationRepository _dataController, INotificationDisplayBuilder _notificationDisplayBuilder) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this._applicationService = _applicationService;
        this._dataController = _dataController;
        this._notificationDisplayBuilder = _notificationDisplayBuilder;
    }

    private final Context getCurrentContext() {
        return this._applicationService.getAppContext();
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public void createGenericPendingIntentsForGroup(NotificationCompat.Builder notifBuilder, IntentGeneratorForAttachingToNotifications intentGenerator, JSONObject gcmBundle, String group, int notificationId) {
        Intrinsics.checkNotNullParameter(intentGenerator, "intentGenerator");
        Intrinsics.checkNotNullParameter(gcmBundle, "gcmBundle");
        Intrinsics.checkNotNullParameter(group, "group");
        SecureRandom secureRandom = new SecureRandom();
        int nextInt = secureRandom.nextInt();
        Intent putExtra = intentGenerator.getNewBaseIntent(notificationId).putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, gcmBundle.toString()).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(putExtra, "intentGenerator.getNewBa…)).putExtra(\"grp\", group)");
        PendingIntent newActionPendingIntent = intentGenerator.getNewActionPendingIntent(nextInt, putExtra);
        Intrinsics.checkNotNull(notifBuilder);
        notifBuilder.setContentIntent(newActionPendingIntent);
        INotificationDisplayBuilder iNotificationDisplayBuilder = this._notificationDisplayBuilder;
        int nextInt2 = secureRandom.nextInt();
        Intent putExtra2 = this._notificationDisplayBuilder.getNewBaseDismissIntent(notificationId).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(putExtra2, "_notificationDisplayBuil…d).putExtra(\"grp\", group)");
        notifBuilder.setDeleteIntent(iNotificationDisplayBuilder.getNewDismissActionPendingIntent(nextInt2, putExtra2));
        notifBuilder.setGroup(group);
        try {
            notifBuilder.setGroupAlertBehavior(this._notificationDisplayBuilder.getGroupAlertBehavior());
        } catch (Throwable unused) {
        }
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Notification createSingleNotificationBeforeSummaryBuilder(NotificationGenerationJob notificationJob, NotificationCompat.Builder notifBuilder) {
        Intrinsics.checkNotNullParameter(notificationJob, "notificationJob");
        boolean z = Build.VERSION.SDK_INT < 24 && !notificationJob.getIsRestoring();
        if (z && notificationJob.getOverriddenSound() != null) {
            Uri overriddenSound = notificationJob.getOverriddenSound();
            Intrinsics.checkNotNull(overriddenSound);
            if (!overriddenSound.equals(notificationJob.getOrgSound())) {
                Intrinsics.checkNotNull(notifBuilder);
                notifBuilder.setSound(null);
            }
        }
        Intrinsics.checkNotNull(notifBuilder);
        Notification build = notifBuilder.build();
        Intrinsics.checkNotNullExpressionValue(build, "notifBuilder!!.build()");
        if (z) {
            notifBuilder.setSound(notificationJob.getOverriddenSound());
        }
        return build;
    }

    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    public Object updateSummaryNotification(NotificationGenerationJob notificationGenerationJob, Continuation<? super Unit> continuation) {
        Object createSummaryNotification = createSummaryNotification(notificationGenerationJob, null, this._notificationDisplayBuilder.getGroupAlertBehavior(), continuation);
        return createSummaryNotification == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createSummaryNotification : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x02b3, code lost:
    
        if (r7 == null) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0257 A[EDGE_INSN: B:34:0x0257->B:35:0x0257 BREAK  A[LOOP:0: B:13:0x01d4->B:21:0x024d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createSummaryNotification(NotificationGenerationJob notificationGenerationJob, NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder, int i, Continuation<? super Unit> continuation) {
        SummaryNotificationDisplayer$createSummaryNotification$1 summaryNotificationDisplayer$createSummaryNotification$1;
        int i2;
        String group;
        NotificationGenerationJob notificationGenerationJob2;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder2;
        int i3;
        JSONObject jSONObject;
        boolean z;
        PendingIntent pendingIntent;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications;
        SecureRandom secureRandom;
        SummaryNotificationDisplayer summaryNotificationDisplayer;
        Integer num;
        PendingIntent pendingIntent2;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder3;
        SecureRandom secureRandom2;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications2;
        NotificationGenerationJob notificationGenerationJob3;
        Integer num2;
        String group2;
        int i4;
        IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications3;
        Integer num3;
        SecureRandom secureRandom3;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder4;
        String str;
        NotificationGenerationJob notificationGenerationJob4;
        boolean z2;
        SummaryNotificationDisplayer summaryNotificationDisplayer2;
        int i5;
        JSONObject jSONObject2;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder5;
        Iterator it;
        NotificationDisplayBuilder.OneSignalNotificationBuilder oneSignalNotificationBuilder6;
        String str2;
        int i6;
        PendingIntent pendingIntent3;
        PendingIntent newActionPendingIntent;
        Notification build;
        String str3;
        String str4;
        String obj;
        int i7;
        PendingIntent pendingIntent4;
        if (continuation instanceof SummaryNotificationDisplayer$createSummaryNotification$1) {
            summaryNotificationDisplayer$createSummaryNotification$1 = (SummaryNotificationDisplayer$createSummaryNotification$1) continuation;
            if ((summaryNotificationDisplayer$createSummaryNotification$1.label & Integer.MIN_VALUE) != 0) {
                summaryNotificationDisplayer$createSummaryNotification$1.label -= Integer.MIN_VALUE;
                Object obj2 = summaryNotificationDisplayer$createSummaryNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i2 = summaryNotificationDisplayer$createSummaryNotification$1.label;
                if (i2 != 0) {
                    ResultKt.throwOnFailure(obj2);
                    boolean isRestoring = notificationGenerationJob.getIsRestoring();
                    JSONObject jsonPayload = notificationGenerationJob.getJsonPayload();
                    Intrinsics.checkNotNull(jsonPayload);
                    Context currentContext = getCurrentContext();
                    Intrinsics.checkNotNull(currentContext);
                    IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications4 = new IntentGeneratorForAttachingToNotifications(currentContext);
                    group = jsonPayload.optString("grp", null);
                    SecureRandom secureRandom4 = new SecureRandom();
                    INotificationDisplayBuilder iNotificationDisplayBuilder = this._notificationDisplayBuilder;
                    int nextInt = secureRandom4.nextInt();
                    Intent putExtra = this._notificationDisplayBuilder.getNewBaseDismissIntent(0).putExtra(ErrorBundle.SUMMARY_ENTRY, group);
                    Intrinsics.checkNotNullExpressionValue(putExtra, "_notificationDisplayBuil…utExtra(\"summary\", group)");
                    PendingIntent newDismissActionPendingIntent = iNotificationDisplayBuilder.getNewDismissActionPendingIntent(nextInt, putExtra);
                    INotificationRepository iNotificationRepository = this._dataController;
                    Intrinsics.checkNotNullExpressionValue(group, "group");
                    summaryNotificationDisplayer$createSummaryNotification$1.L$0 = this;
                    notificationGenerationJob2 = notificationGenerationJob;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$1 = notificationGenerationJob2;
                    oneSignalNotificationBuilder2 = oneSignalNotificationBuilder;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$2 = oneSignalNotificationBuilder2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$3 = jsonPayload;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$4 = intentGeneratorForAttachingToNotifications4;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$5 = group;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$6 = secureRandom4;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$7 = newDismissActionPendingIntent;
                    i3 = i;
                    summaryNotificationDisplayer$createSummaryNotification$1.I$0 = i3;
                    summaryNotificationDisplayer$createSummaryNotification$1.Z$0 = isRestoring;
                    summaryNotificationDisplayer$createSummaryNotification$1.label = 1;
                    Object androidIdForGroup = iNotificationRepository.getAndroidIdForGroup(group, true, summaryNotificationDisplayer$createSummaryNotification$1);
                    if (androidIdForGroup == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jSONObject = jsonPayload;
                    z = isRestoring;
                    obj2 = androidIdForGroup;
                    pendingIntent = newDismissActionPendingIntent;
                    intentGeneratorForAttachingToNotifications = intentGeneratorForAttachingToNotifications4;
                    secureRandom = secureRandom4;
                    summaryNotificationDisplayer = this;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            z = summaryNotificationDisplayer$createSummaryNotification$1.Z$0;
                            i4 = summaryNotificationDisplayer$createSummaryNotification$1.I$0;
                            num3 = (Integer) summaryNotificationDisplayer$createSummaryNotification$1.L$8;
                            pendingIntent = (PendingIntent) summaryNotificationDisplayer$createSummaryNotification$1.L$7;
                            secureRandom3 = (SecureRandom) summaryNotificationDisplayer$createSummaryNotification$1.L$6;
                            str = (String) summaryNotificationDisplayer$createSummaryNotification$1.L$5;
                            intentGeneratorForAttachingToNotifications3 = (IntentGeneratorForAttachingToNotifications) summaryNotificationDisplayer$createSummaryNotification$1.L$4;
                            jSONObject = (JSONObject) summaryNotificationDisplayer$createSummaryNotification$1.L$3;
                            oneSignalNotificationBuilder4 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) summaryNotificationDisplayer$createSummaryNotification$1.L$2;
                            notificationGenerationJob4 = (NotificationGenerationJob) summaryNotificationDisplayer$createSummaryNotification$1.L$1;
                            summaryNotificationDisplayer = (SummaryNotificationDisplayer) summaryNotificationDisplayer$createSummaryNotification$1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            oneSignalNotificationBuilder3 = oneSignalNotificationBuilder4;
                            num2 = num3;
                            notificationGenerationJob3 = notificationGenerationJob4;
                            IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications5 = intentGeneratorForAttachingToNotifications3;
                            i3 = i4;
                            pendingIntent2 = pendingIntent;
                            secureRandom2 = secureRandom3;
                            group2 = str;
                            intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications5;
                            INotificationRepository iNotificationRepository2 = summaryNotificationDisplayer._dataController;
                            Intrinsics.checkNotNullExpressionValue(group2, "group");
                            summaryNotificationDisplayer$createSummaryNotification$1.L$0 = summaryNotificationDisplayer;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$1 = notificationGenerationJob3;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$2 = oneSignalNotificationBuilder3;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$3 = jSONObject;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$4 = intentGeneratorForAttachingToNotifications2;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$5 = group2;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$6 = secureRandom2;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$7 = pendingIntent2;
                            summaryNotificationDisplayer$createSummaryNotification$1.L$8 = num2;
                            summaryNotificationDisplayer$createSummaryNotification$1.I$0 = i3;
                            summaryNotificationDisplayer$createSummaryNotification$1.Z$0 = z;
                            summaryNotificationDisplayer$createSummaryNotification$1.label = 3;
                            obj2 = iNotificationRepository2.listNotificationsForGroup(group2, summaryNotificationDisplayer$createSummaryNotification$1);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            z2 = z;
                            summaryNotificationDisplayer2 = summaryNotificationDisplayer;
                            i5 = i3;
                            jSONObject2 = jSONObject;
                            oneSignalNotificationBuilder5 = oneSignalNotificationBuilder3;
                            ArrayList arrayList = new ArrayList();
                            it = ((List) obj2).iterator();
                            String str5 = null;
                            while (true) {
                                oneSignalNotificationBuilder6 = oneSignalNotificationBuilder5;
                                str2 = "";
                                if (it.hasNext()) {
                                }
                                oneSignalNotificationBuilder5 = oneSignalNotificationBuilder6;
                                it = r29;
                                i5 = i7;
                                pendingIntent2 = pendingIntent4;
                            }
                            i6 = i5;
                            pendingIntent3 = pendingIntent2;
                            int nextInt2 = secureRandom2.nextInt();
                            Intrinsics.checkNotNull(num2);
                            int intValue = num2.intValue();
                            Intrinsics.checkNotNullExpressionValue(group2, "group");
                            newActionPendingIntent = intentGeneratorForAttachingToNotifications2.getNewActionPendingIntent(nextInt2, summaryNotificationDisplayer2.createBaseSummaryIntent(intValue, intentGeneratorForAttachingToNotifications2, jSONObject2, group2));
                            if (z2 != 0) {
                            }
                            Intrinsics.checkNotNull(oneSignalNotificationBuilder6);
                            NotificationCompat.Builder compatBuilder = oneSignalNotificationBuilder6.getCompatBuilder();
                            Intrinsics.checkNotNull(compatBuilder);
                            compatBuilder.mActions.clear();
                            summaryNotificationDisplayer2._notificationDisplayBuilder.addNotificationActionButtons(jSONObject2, intentGeneratorForAttachingToNotifications2, compatBuilder, num2.intValue(), group2);
                            compatBuilder.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent3).setOnlyAlertOnce(z2).setAutoCancel(false).setGroup(group2).setGroupSummary(true);
                            compatBuilder.setGroupAlertBehavior(i6);
                            build = compatBuilder.build();
                            Intrinsics.checkNotNullExpressionValue(build, "summaryBuilder.build()");
                            summaryNotificationDisplayer2._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder6, build);
                            Context currentContext2 = summaryNotificationDisplayer2.getCurrentContext();
                            Intrinsics.checkNotNull(currentContext2);
                            NotificationManagerCompat.from(currentContext2).notify(num2.intValue(), build);
                            return Unit.INSTANCE;
                        }
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z3 = summaryNotificationDisplayer$createSummaryNotification$1.Z$0;
                        i5 = summaryNotificationDisplayer$createSummaryNotification$1.I$0;
                        num2 = (Integer) summaryNotificationDisplayer$createSummaryNotification$1.L$8;
                        pendingIntent2 = (PendingIntent) summaryNotificationDisplayer$createSummaryNotification$1.L$7;
                        secureRandom2 = (SecureRandom) summaryNotificationDisplayer$createSummaryNotification$1.L$6;
                        group2 = (String) summaryNotificationDisplayer$createSummaryNotification$1.L$5;
                        intentGeneratorForAttachingToNotifications2 = (IntentGeneratorForAttachingToNotifications) summaryNotificationDisplayer$createSummaryNotification$1.L$4;
                        jSONObject2 = (JSONObject) summaryNotificationDisplayer$createSummaryNotification$1.L$3;
                        oneSignalNotificationBuilder5 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) summaryNotificationDisplayer$createSummaryNotification$1.L$2;
                        notificationGenerationJob3 = (NotificationGenerationJob) summaryNotificationDisplayer$createSummaryNotification$1.L$1;
                        summaryNotificationDisplayer2 = (SummaryNotificationDisplayer) summaryNotificationDisplayer$createSummaryNotification$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        z2 = z3;
                        ArrayList arrayList2 = new ArrayList();
                        it = ((List) obj2).iterator();
                        String str52 = null;
                        while (true) {
                            oneSignalNotificationBuilder6 = oneSignalNotificationBuilder5;
                            str2 = "";
                            if (it.hasNext()) {
                                break;
                            }
                            INotificationRepository.NotificationData notificationData = (INotificationRepository.NotificationData) it.next();
                            Iterator it2 = it;
                            if (z2 == 0) {
                                i7 = i5;
                                if (notificationData.getAndroidId() == notificationGenerationJob3.getAndroidId()) {
                                    pendingIntent4 = pendingIntent2;
                                    oneSignalNotificationBuilder5 = oneSignalNotificationBuilder6;
                                    it = it2;
                                    i5 = i7;
                                    pendingIntent2 = pendingIntent4;
                                }
                            } else {
                                i7 = i5;
                            }
                            String title = notificationData.getTitle();
                            if (title != null) {
                                str2 = title + ' ';
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append(str2);
                            pendingIntent4 = pendingIntent2;
                            sb.append(notificationData.getMessage());
                            SpannableString spannableString = new SpannableString(sb.toString());
                            if (str2.length() > 0) {
                                spannableString.setSpan(new StyleSpan(1), 0, str2.length(), 0);
                            }
                            arrayList2.add(spannableString);
                            if (str52 == null) {
                                str52 = notificationData.getFullData();
                            }
                            oneSignalNotificationBuilder5 = oneSignalNotificationBuilder6;
                            it = it2;
                            i5 = i7;
                            pendingIntent2 = pendingIntent4;
                        }
                        i6 = i5;
                        pendingIntent3 = pendingIntent2;
                        int nextInt22 = secureRandom2.nextInt();
                        Intrinsics.checkNotNull(num2);
                        int intValue2 = num2.intValue();
                        Intrinsics.checkNotNullExpressionValue(group2, "group");
                        newActionPendingIntent = intentGeneratorForAttachingToNotifications2.getNewActionPendingIntent(nextInt22, summaryNotificationDisplayer2.createBaseSummaryIntent(intValue2, intentGeneratorForAttachingToNotifications2, jSONObject2, group2));
                        if ((z2 != 0 || arrayList2.size() <= 1) && (z2 != 0 || arrayList2.size() <= 0)) {
                            Intrinsics.checkNotNull(oneSignalNotificationBuilder6);
                            NotificationCompat.Builder compatBuilder2 = oneSignalNotificationBuilder6.getCompatBuilder();
                            Intrinsics.checkNotNull(compatBuilder2);
                            compatBuilder2.mActions.clear();
                            summaryNotificationDisplayer2._notificationDisplayBuilder.addNotificationActionButtons(jSONObject2, intentGeneratorForAttachingToNotifications2, compatBuilder2, num2.intValue(), group2);
                            compatBuilder2.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent3).setOnlyAlertOnce(z2).setAutoCancel(false).setGroup(group2).setGroupSummary(true);
                            try {
                                compatBuilder2.setGroupAlertBehavior(i6);
                            } catch (Throwable unused) {
                            }
                            build = compatBuilder2.build();
                            Intrinsics.checkNotNullExpressionValue(build, "summaryBuilder.build()");
                            summaryNotificationDisplayer2._notificationDisplayBuilder.addXiaomiSettings(oneSignalNotificationBuilder6, build);
                        } else {
                            ArrayList arrayList3 = arrayList2;
                            int size = arrayList3.size() + (!z2);
                            String safeString = JSONObjectExtensionsKt.safeString(jSONObject2, "grp_msg");
                            if (safeString != null) {
                                str3 = StringsKt.replace$default(safeString, "$[notif_count]", "" + size, false, 4, (Object) null);
                            }
                            str3 = size + " new messages";
                            NotificationCompat.Builder compatBuilder3 = summaryNotificationDisplayer2._notificationDisplayBuilder.getBaseOneSignalNotificationBuilder(notificationGenerationJob3).getCompatBuilder();
                            if (z2 != 0) {
                                summaryNotificationDisplayer2._notificationDisplayBuilder.removeNotifyOptions(compatBuilder3);
                            } else {
                                if (notificationGenerationJob3.getOverriddenSound() != null) {
                                    Intrinsics.checkNotNull(compatBuilder3);
                                    compatBuilder3.setSound(notificationGenerationJob3.getOverriddenSound());
                                }
                                if (notificationGenerationJob3.getOverriddenFlags() != null) {
                                    Intrinsics.checkNotNull(compatBuilder3);
                                    Integer overriddenFlags = notificationGenerationJob3.getOverriddenFlags();
                                    Intrinsics.checkNotNull(overriddenFlags);
                                    compatBuilder3.setDefaults(overriddenFlags.intValue());
                                }
                            }
                            Intrinsics.checkNotNull(compatBuilder3);
                            NotificationCompat.Builder deleteIntent = compatBuilder3.setContentIntent(newActionPendingIntent).setDeleteIntent(pendingIntent3);
                            Context currentContext3 = summaryNotificationDisplayer2.getCurrentContext();
                            Intrinsics.checkNotNull(currentContext3);
                            PackageManager packageManager = currentContext3.getPackageManager();
                            Context currentContext4 = summaryNotificationDisplayer2.getCurrentContext();
                            Intrinsics.checkNotNull(currentContext4);
                            String str6 = str3;
                            deleteIntent.setContentTitle(packageManager.getApplicationLabel(currentContext4.getApplicationInfo())).setContentText(str6).setNumber(size).setSmallIcon(summaryNotificationDisplayer2._notificationDisplayBuilder.getDefaultSmallIconId()).setLargeIcon(summaryNotificationDisplayer2._notificationDisplayBuilder.getDefaultLargeIcon()).setOnlyAlertOnce(z2).setAutoCancel(false).setGroup(group2).setGroupSummary(true);
                            try {
                                compatBuilder3.setGroupAlertBehavior(i6);
                            } catch (Throwable unused2) {
                            }
                            if (z2 == 0) {
                                compatBuilder3.setTicker(str6);
                            }
                            NotificationCompat.InboxStyle inboxStyle = new NotificationCompat.InboxStyle();
                            if (z2 == 0) {
                                String valueOf = notificationGenerationJob3.getTitle() != null ? String.valueOf(notificationGenerationJob3.getTitle()) : null;
                                if (valueOf == null) {
                                    str4 = "";
                                } else {
                                    str4 = valueOf + ' ';
                                }
                                CharSequence body = notificationGenerationJob3.getBody();
                                if (body != null && (obj = body.toString()) != null) {
                                    str2 = obj;
                                }
                                SpannableString spannableString2 = new SpannableString(str4 + str2);
                                if (str4.length() > 0) {
                                    spannableString2.setSpan(new StyleSpan(1), 0, str4.length(), 0);
                                }
                                inboxStyle.addLine(spannableString2);
                            }
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                inboxStyle.addLine((SpannableString) it3.next());
                            }
                            inboxStyle.setBigContentTitle(str6);
                            compatBuilder3.setStyle(inboxStyle);
                            build = compatBuilder3.build();
                            Intrinsics.checkNotNullExpressionValue(build, "summaryBuilder.build()");
                        }
                        Context currentContext22 = summaryNotificationDisplayer2.getCurrentContext();
                        Intrinsics.checkNotNull(currentContext22);
                        NotificationManagerCompat.from(currentContext22).notify(num2.intValue(), build);
                        return Unit.INSTANCE;
                    }
                    z = summaryNotificationDisplayer$createSummaryNotification$1.Z$0;
                    int i8 = summaryNotificationDisplayer$createSummaryNotification$1.I$0;
                    PendingIntent pendingIntent5 = (PendingIntent) summaryNotificationDisplayer$createSummaryNotification$1.L$7;
                    SecureRandom secureRandom5 = (SecureRandom) summaryNotificationDisplayer$createSummaryNotification$1.L$6;
                    String str7 = (String) summaryNotificationDisplayer$createSummaryNotification$1.L$5;
                    IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications6 = (IntentGeneratorForAttachingToNotifications) summaryNotificationDisplayer$createSummaryNotification$1.L$4;
                    JSONObject jSONObject3 = (JSONObject) summaryNotificationDisplayer$createSummaryNotification$1.L$3;
                    oneSignalNotificationBuilder2 = (NotificationDisplayBuilder.OneSignalNotificationBuilder) summaryNotificationDisplayer$createSummaryNotification$1.L$2;
                    NotificationGenerationJob notificationGenerationJob5 = (NotificationGenerationJob) summaryNotificationDisplayer$createSummaryNotification$1.L$1;
                    SummaryNotificationDisplayer summaryNotificationDisplayer3 = (SummaryNotificationDisplayer) summaryNotificationDisplayer$createSummaryNotification$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    i3 = i8;
                    secureRandom = secureRandom5;
                    summaryNotificationDisplayer = summaryNotificationDisplayer3;
                    jSONObject = jSONObject3;
                    notificationGenerationJob2 = notificationGenerationJob5;
                    pendingIntent = pendingIntent5;
                    group = str7;
                    intentGeneratorForAttachingToNotifications = intentGeneratorForAttachingToNotifications6;
                }
                num = (Integer) obj2;
                if (num != null) {
                    Integer boxInt = Boxing.boxInt(secureRandom.nextInt());
                    INotificationRepository iNotificationRepository3 = summaryNotificationDisplayer._dataController;
                    int intValue3 = boxInt.intValue();
                    Intrinsics.checkNotNullExpressionValue(group, "group");
                    summaryNotificationDisplayer$createSummaryNotification$1.L$0 = summaryNotificationDisplayer;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$1 = notificationGenerationJob2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$2 = oneSignalNotificationBuilder2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$3 = jSONObject;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$4 = intentGeneratorForAttachingToNotifications;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$5 = group;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$6 = secureRandom;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$7 = pendingIntent;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$8 = boxInt;
                    summaryNotificationDisplayer$createSummaryNotification$1.I$0 = i3;
                    summaryNotificationDisplayer$createSummaryNotification$1.Z$0 = z;
                    summaryNotificationDisplayer$createSummaryNotification$1.label = 2;
                    if (iNotificationRepository3.createSummaryNotification(intValue3, group, summaryNotificationDisplayer$createSummaryNotification$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i4 = i3;
                    intentGeneratorForAttachingToNotifications3 = intentGeneratorForAttachingToNotifications;
                    num3 = boxInt;
                    NotificationGenerationJob notificationGenerationJob6 = notificationGenerationJob2;
                    secureRandom3 = secureRandom;
                    oneSignalNotificationBuilder4 = oneSignalNotificationBuilder2;
                    str = group;
                    notificationGenerationJob4 = notificationGenerationJob6;
                    oneSignalNotificationBuilder3 = oneSignalNotificationBuilder4;
                    num2 = num3;
                    notificationGenerationJob3 = notificationGenerationJob4;
                    IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications52 = intentGeneratorForAttachingToNotifications3;
                    i3 = i4;
                    pendingIntent2 = pendingIntent;
                    secureRandom2 = secureRandom3;
                    group2 = str;
                    intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications52;
                    INotificationRepository iNotificationRepository22 = summaryNotificationDisplayer._dataController;
                    Intrinsics.checkNotNullExpressionValue(group2, "group");
                    summaryNotificationDisplayer$createSummaryNotification$1.L$0 = summaryNotificationDisplayer;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$1 = notificationGenerationJob3;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$2 = oneSignalNotificationBuilder3;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$3 = jSONObject;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$4 = intentGeneratorForAttachingToNotifications2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$5 = group2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$6 = secureRandom2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$7 = pendingIntent2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$8 = num2;
                    summaryNotificationDisplayer$createSummaryNotification$1.I$0 = i3;
                    summaryNotificationDisplayer$createSummaryNotification$1.Z$0 = z;
                    summaryNotificationDisplayer$createSummaryNotification$1.label = 3;
                    obj2 = iNotificationRepository22.listNotificationsForGroup(group2, summaryNotificationDisplayer$createSummaryNotification$1);
                    if (obj2 == coroutine_suspended) {
                    }
                } else {
                    pendingIntent2 = pendingIntent;
                    oneSignalNotificationBuilder3 = oneSignalNotificationBuilder2;
                    secureRandom2 = secureRandom;
                    intentGeneratorForAttachingToNotifications2 = intentGeneratorForAttachingToNotifications;
                    notificationGenerationJob3 = notificationGenerationJob2;
                    num2 = num;
                    group2 = group;
                    INotificationRepository iNotificationRepository222 = summaryNotificationDisplayer._dataController;
                    Intrinsics.checkNotNullExpressionValue(group2, "group");
                    summaryNotificationDisplayer$createSummaryNotification$1.L$0 = summaryNotificationDisplayer;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$1 = notificationGenerationJob3;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$2 = oneSignalNotificationBuilder3;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$3 = jSONObject;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$4 = intentGeneratorForAttachingToNotifications2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$5 = group2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$6 = secureRandom2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$7 = pendingIntent2;
                    summaryNotificationDisplayer$createSummaryNotification$1.L$8 = num2;
                    summaryNotificationDisplayer$createSummaryNotification$1.I$0 = i3;
                    summaryNotificationDisplayer$createSummaryNotification$1.Z$0 = z;
                    summaryNotificationDisplayer$createSummaryNotification$1.label = 3;
                    obj2 = iNotificationRepository222.listNotificationsForGroup(group2, summaryNotificationDisplayer$createSummaryNotification$1);
                    if (obj2 == coroutine_suspended) {
                    }
                }
            }
        }
        summaryNotificationDisplayer$createSummaryNotification$1 = new SummaryNotificationDisplayer$createSummaryNotification$1(this, continuation);
        Object obj22 = summaryNotificationDisplayer$createSummaryNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i2 = summaryNotificationDisplayer$createSummaryNotification$1.label;
        if (i2 != 0) {
        }
        num = (Integer) obj22;
        if (num != null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:3|(12:5|6|(1:(1:9)(2:24|25))(2:26|(1:28)(1:29))|10|(1:12)|13|(1:15)|16|17|18|19|20))|30|6|(0)(0)|10|(0)|13|(0)|16|17|18|19|20) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.notifications.internal.display.ISummaryNotificationDisplayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createGrouplessSummaryNotification(NotificationGenerationJob notificationGenerationJob, IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications, int i, int i2, Continuation<? super Unit> continuation) {
        SummaryNotificationDisplayer$createGrouplessSummaryNotification$1 summaryNotificationDisplayer$createGrouplessSummaryNotification$1;
        int i3;
        JSONObject jsonPayload;
        SecureRandom secureRandom;
        String str;
        SummaryNotificationDisplayer summaryNotificationDisplayer;
        String str2;
        NotificationGenerationJob notificationGenerationJob2;
        int i4;
        if (continuation instanceof SummaryNotificationDisplayer$createGrouplessSummaryNotification$1) {
            summaryNotificationDisplayer$createGrouplessSummaryNotification$1 = (SummaryNotificationDisplayer$createGrouplessSummaryNotification$1) continuation;
            if ((summaryNotificationDisplayer$createGrouplessSummaryNotification$1.label & Integer.MIN_VALUE) != 0) {
                summaryNotificationDisplayer$createGrouplessSummaryNotification$1.label -= Integer.MIN_VALUE;
                Object obj = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i3 = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.label;
                if (i3 != 0) {
                    ResultKt.throwOnFailure(obj);
                    jsonPayload = notificationGenerationJob.getJsonPayload();
                    Intrinsics.checkNotNull(jsonPayload);
                    secureRandom = new SecureRandom();
                    str = i + " new messages";
                    INotificationRepository iNotificationRepository = this._dataController;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$0 = this;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$1 = notificationGenerationJob;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$2 = intentGeneratorForAttachingToNotifications;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$3 = jsonPayload;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$4 = secureRandom;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$5 = NotificationHelper.GROUPLESS_SUMMARY_KEY;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$6 = str;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$0 = i;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$1 = i2;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$2 = NotificationHelper.GROUPLESS_SUMMARY_ID;
                    summaryNotificationDisplayer$createGrouplessSummaryNotification$1.label = 1;
                    if (iNotificationRepository.createSummaryNotification(NotificationHelper.GROUPLESS_SUMMARY_ID, NotificationHelper.GROUPLESS_SUMMARY_KEY, summaryNotificationDisplayer$createGrouplessSummaryNotification$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    summaryNotificationDisplayer = this;
                    str2 = NotificationHelper.GROUPLESS_SUMMARY_KEY;
                    notificationGenerationJob2 = notificationGenerationJob;
                    i4 = -718463522;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$2;
                    i2 = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$1;
                    i = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.I$0;
                    String str3 = (String) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$6;
                    str2 = (String) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$5;
                    secureRandom = (SecureRandom) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$4;
                    jsonPayload = (JSONObject) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$3;
                    IntentGeneratorForAttachingToNotifications intentGeneratorForAttachingToNotifications2 = (IntentGeneratorForAttachingToNotifications) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$2;
                    notificationGenerationJob2 = (NotificationGenerationJob) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$1;
                    summaryNotificationDisplayer = (SummaryNotificationDisplayer) summaryNotificationDisplayer$createGrouplessSummaryNotification$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str3;
                    intentGeneratorForAttachingToNotifications = intentGeneratorForAttachingToNotifications2;
                }
                PendingIntent newActionPendingIntent = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), summaryNotificationDisplayer.createBaseSummaryIntent(i4, intentGeneratorForAttachingToNotifications, jsonPayload, str2));
                INotificationDisplayBuilder iNotificationDisplayBuilder = summaryNotificationDisplayer._notificationDisplayBuilder;
                int nextInt = secureRandom.nextInt();
                Intent putExtra = summaryNotificationDisplayer._notificationDisplayBuilder.getNewBaseDismissIntent(0).putExtra(ErrorBundle.SUMMARY_ENTRY, str2);
                Intrinsics.checkNotNullExpressionValue(putExtra, "_notificationDisplayBuil…utExtra(\"summary\", group)");
                PendingIntent newDismissActionPendingIntent = iNotificationDisplayBuilder.getNewDismissActionPendingIntent(nextInt, putExtra);
                NotificationCompat.Builder compatBuilder = summaryNotificationDisplayer._notificationDisplayBuilder.getBaseOneSignalNotificationBuilder(notificationGenerationJob2).getCompatBuilder();
                if (notificationGenerationJob2.getOverriddenSound() != null) {
                    Intrinsics.checkNotNull(compatBuilder);
                    compatBuilder.setSound(notificationGenerationJob2.getOverriddenSound());
                }
                if (notificationGenerationJob2.getOverriddenFlags() != null) {
                    Intrinsics.checkNotNull(compatBuilder);
                    Integer overriddenFlags = notificationGenerationJob2.getOverriddenFlags();
                    Intrinsics.checkNotNull(overriddenFlags);
                    compatBuilder.setDefaults(overriddenFlags.intValue());
                }
                Intrinsics.checkNotNull(compatBuilder);
                NotificationCompat.Builder deleteIntent = compatBuilder.setContentIntent(newActionPendingIntent).setDeleteIntent(newDismissActionPendingIntent);
                Context currentContext = summaryNotificationDisplayer.getCurrentContext();
                Intrinsics.checkNotNull(currentContext);
                PackageManager packageManager = currentContext.getPackageManager();
                Context currentContext2 = summaryNotificationDisplayer.getCurrentContext();
                Intrinsics.checkNotNull(currentContext2);
                String str4 = str;
                deleteIntent.setContentTitle(packageManager.getApplicationLabel(currentContext2.getApplicationInfo())).setContentText(str4).setNumber(i).setSmallIcon(summaryNotificationDisplayer._notificationDisplayBuilder.getDefaultSmallIconId()).setLargeIcon(summaryNotificationDisplayer._notificationDisplayBuilder.getDefaultLargeIcon()).setOnlyAlertOnce(true).setAutoCancel(false).setGroup(str2).setGroupSummary(true);
                compatBuilder.setGroupAlertBehavior(i2);
                NotificationCompat.InboxStyle inboxStyle = new NotificationCompat.InboxStyle();
                inboxStyle.setBigContentTitle(str4);
                compatBuilder.setStyle(inboxStyle);
                Notification build = compatBuilder.build();
                Intrinsics.checkNotNullExpressionValue(build, "summaryBuilder.build()");
                Context currentContext3 = summaryNotificationDisplayer.getCurrentContext();
                Intrinsics.checkNotNull(currentContext3);
                NotificationManagerCompat.from(currentContext3).notify(i4, build);
                return Unit.INSTANCE;
            }
        }
        summaryNotificationDisplayer$createGrouplessSummaryNotification$1 = new SummaryNotificationDisplayer$createGrouplessSummaryNotification$1(this, continuation);
        Object obj2 = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i3 = summaryNotificationDisplayer$createGrouplessSummaryNotification$1.label;
        if (i3 != 0) {
        }
        PendingIntent newActionPendingIntent2 = intentGeneratorForAttachingToNotifications.getNewActionPendingIntent(secureRandom.nextInt(), summaryNotificationDisplayer.createBaseSummaryIntent(i4, intentGeneratorForAttachingToNotifications, jsonPayload, str2));
        INotificationDisplayBuilder iNotificationDisplayBuilder2 = summaryNotificationDisplayer._notificationDisplayBuilder;
        int nextInt2 = secureRandom.nextInt();
        Intent putExtra2 = summaryNotificationDisplayer._notificationDisplayBuilder.getNewBaseDismissIntent(0).putExtra(ErrorBundle.SUMMARY_ENTRY, str2);
        Intrinsics.checkNotNullExpressionValue(putExtra2, "_notificationDisplayBuil…utExtra(\"summary\", group)");
        PendingIntent newDismissActionPendingIntent2 = iNotificationDisplayBuilder2.getNewDismissActionPendingIntent(nextInt2, putExtra2);
        NotificationCompat.Builder compatBuilder2 = summaryNotificationDisplayer._notificationDisplayBuilder.getBaseOneSignalNotificationBuilder(notificationGenerationJob2).getCompatBuilder();
        if (notificationGenerationJob2.getOverriddenSound() != null) {
        }
        if (notificationGenerationJob2.getOverriddenFlags() != null) {
        }
        Intrinsics.checkNotNull(compatBuilder2);
        NotificationCompat.Builder deleteIntent2 = compatBuilder2.setContentIntent(newActionPendingIntent2).setDeleteIntent(newDismissActionPendingIntent2);
        Context currentContext4 = summaryNotificationDisplayer.getCurrentContext();
        Intrinsics.checkNotNull(currentContext4);
        PackageManager packageManager2 = currentContext4.getPackageManager();
        Context currentContext22 = summaryNotificationDisplayer.getCurrentContext();
        Intrinsics.checkNotNull(currentContext22);
        String str42 = str;
        deleteIntent2.setContentTitle(packageManager2.getApplicationLabel(currentContext22.getApplicationInfo())).setContentText(str42).setNumber(i).setSmallIcon(summaryNotificationDisplayer._notificationDisplayBuilder.getDefaultSmallIconId()).setLargeIcon(summaryNotificationDisplayer._notificationDisplayBuilder.getDefaultLargeIcon()).setOnlyAlertOnce(true).setAutoCancel(false).setGroup(str2).setGroupSummary(true);
        compatBuilder2.setGroupAlertBehavior(i2);
        NotificationCompat.InboxStyle inboxStyle2 = new NotificationCompat.InboxStyle();
        inboxStyle2.setBigContentTitle(str42);
        compatBuilder2.setStyle(inboxStyle2);
        Notification build2 = compatBuilder2.build();
        Intrinsics.checkNotNullExpressionValue(build2, "summaryBuilder.build()");
        Context currentContext32 = summaryNotificationDisplayer.getCurrentContext();
        Intrinsics.checkNotNull(currentContext32);
        NotificationManagerCompat.from(currentContext32).notify(i4, build2);
        return Unit.INSTANCE;
    }

    private final Intent createBaseSummaryIntent(int summaryNotificationId, IntentGeneratorForAttachingToNotifications intentGenerator, JSONObject fcmJson, String group) {
        Intent putExtra = intentGenerator.getNewBaseIntent(summaryNotificationId).putExtra(NotificationConstants.BUNDLE_KEY_ONESIGNAL_DATA, fcmJson.toString()).putExtra(ErrorBundle.SUMMARY_ENTRY, group);
        Intrinsics.checkNotNullExpressionValue(putExtra, "intentGenerator.getNewBa…utExtra(\"summary\", group)");
        return putExtra;
    }
}
