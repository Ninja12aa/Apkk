package com.onesignal.notifications.internal.data.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NotificationRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.notifications.internal.data.impl.NotificationRepository$markAsConsumed$2", f = "NotificationRepository.kt", i = {0, 0}, l = {322}, m = "invokeSuspend", n = {"whereStr", "isGroupless"}, s = {"L$0", "Z$0"})
/* loaded from: classes4.dex */
final class NotificationRepository$markAsConsumed$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $androidId;
    final /* synthetic */ boolean $clearGroupOnSummaryClick;
    final /* synthetic */ boolean $dismissed;
    final /* synthetic */ String $summaryGroup;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ NotificationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotificationRepository$markAsConsumed$2(String str, boolean z, boolean z2, NotificationRepository notificationRepository, int i, Continuation<? super NotificationRepository$markAsConsumed$2> continuation) {
        super(2, continuation);
        this.$summaryGroup = str;
        this.$dismissed = z;
        this.$clearGroupOnSummaryClick = z2;
        this.this$0 = notificationRepository;
        this.$androidId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationRepository$markAsConsumed$2(this.$summaryGroup, this.$dismissed, this.$clearGroupOnSummaryClick, this.this$0, this.$androidId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NotificationRepository$markAsConsumed$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 != r3) goto L16
            boolean r0 = r8.Z$0
            java.lang.Object r1 = r8.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5a
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = r8.$summaryGroup
            r1 = 0
            if (r9 == 0) goto L84
            java.lang.String r4 = "os_group_undefined"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r4)
            if (r9 == 0) goto L31
            java.lang.String r4 = "group_id IS NULL"
            goto L39
        L31:
            java.lang.String[] r1 = new java.lang.String[r3]
            java.lang.String r4 = r8.$summaryGroup
            r1[r2] = r4
            java.lang.String r4 = "group_id = ?"
        L39:
            r7 = r4
            r4 = r1
            r1 = r7
            boolean r5 = r8.$dismissed
            if (r5 != 0) goto L82
            boolean r5 = r8.$clearGroupOnSummaryClick
            if (r5 != 0) goto L82
            com.onesignal.notifications.internal.data.impl.NotificationRepository r4 = r8.this$0
            java.lang.String r5 = r8.$summaryGroup
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.L$0 = r1
            r8.Z$0 = r9
            r8.label = r3
            java.lang.Object r4 = r4.getAndroidIdForGroup(r5, r2, r6)
            if (r4 != r0) goto L58
            return r0
        L58:
            r0 = r9
            r9 = r4
        L5a:
            java.lang.String r9 = java.lang.String.valueOf(r9)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r4 = " AND android_notification_id = ?"
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            if (r0 == 0) goto L78
            java.lang.String[] r0 = new java.lang.String[r3]
            r0[r2] = r9
            goto L97
        L78:
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r4 = r8.$summaryGroup
            r0[r2] = r4
            r0[r3] = r9
            goto L97
        L82:
            r0 = r4
            goto L97
        L84:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "android_notification_id = "
            r9.<init>(r0)
            int r0 = r8.$androidId
            java.lang.StringBuilder r9 = r9.append(r0)
            java.lang.String r9 = r9.toString()
            r0 = r1
            r1 = r9
        L97:
            android.content.ContentValues r9 = new android.content.ContentValues
            r9.<init>()
            boolean r2 = r8.$dismissed
            if (r2 == 0) goto Laa
            java.lang.String r2 = "dismissed"
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r9.put(r2, r3)
            goto Lb3
        Laa:
            java.lang.String r2 = "opened"
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r9.put(r2, r3)
        Lb3:
            com.onesignal.notifications.internal.data.impl.NotificationRepository r2 = r8.this$0
            com.onesignal.core.internal.database.IDatabaseProvider r2 = com.onesignal.notifications.internal.data.impl.NotificationRepository.access$get_databaseProvider$p(r2)
            com.onesignal.core.internal.database.IDatabase r2 = r2.getOs()
            java.lang.String r3 = "notification"
            r2.update(r3, r9, r1, r0)
            com.onesignal.notifications.internal.data.impl.NotificationRepository r9 = r8.this$0
            com.onesignal.notifications.internal.badges.IBadgeCountUpdater r9 = com.onesignal.notifications.internal.data.impl.NotificationRepository.access$get_badgeCountUpdater$p(r9)
            r9.update()
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.data.impl.NotificationRepository$markAsConsumed$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
