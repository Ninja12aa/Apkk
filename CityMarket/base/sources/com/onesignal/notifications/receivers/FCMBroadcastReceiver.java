package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;

/* JADX INFO: compiled from: FCMBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FCMBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25987a = new a(null);

    /* JADX INFO: compiled from: FCMBroadcastReceiver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/onesignal/notifications/receivers/FCMBroadcastReceiver$a;", "", "<init>", "()V", "", "FCM_RECEIVE_ACTION", "Ljava/lang/String;", "FCM_TYPE", "MESSAGE_TYPE_EXTRA_KEY", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FCMBroadcastReceiver.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "ordered", "", "pendingResult", "Landroid/content/BroadcastReceiver$PendingResult;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.notifications.receivers.FCMBroadcastReceiver$onReceive$1", f = "FCMBroadcastReceiver.kt", l = {35}, m = "invokeSuspend")
    public static final class b extends i implements n<Boolean, BroadcastReceiver.PendingResult, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f25989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ BroadcastReceiver.PendingResult f25990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Intent f25991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ FCMBroadcastReceiver f25992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Context f25993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Bundle f25994g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, FCMBroadcastReceiver fCMBroadcastReceiver, Context context, Bundle bundle, p045cd.b<? super b> bVar) {
            super(3, bVar);
            this.f25991d = intent;
            this.f25992e = fCMBroadcastReceiver;
            this.f25993f = context;
            this.f25994g = bundle;
        }

        @Override // p203md.n
        public final Object a(Boolean bool, BroadcastReceiver.PendingResult pendingResult, p045cd.b<? super Unit> bVar) {
            boolean zBooleanValue = bool.booleanValue();
            Context context = this.f25993f;
            Bundle bundle = this.f25994g;
            b bVar2 = new b(this.f25991d, this.f25992e, context, bundle, bVar);
            bVar2.f25989b = zBooleanValue;
            bVar2.f25990c = pendingResult;
            return bVar2.invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws JSONException {
            BroadcastReceiver.PendingResult pendingResult;
            String stringExtra;
            boolean z10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25988a;
            FCMBroadcastReceiver fCMBroadcastReceiver = this.f25992e;
            if (i10 == 0) {
                q.b(obj);
                boolean z11 = this.f25989b;
                pendingResult = this.f25990c;
                FCMBroadcastReceiver.f25987a.getClass();
                Intent intent = this.f25991d;
                if (!"com.google.android.c2dm.intent.RECEIVE".equals(intent.getAction()) || ((stringExtra = intent.getStringExtra("message_type")) != null && !"gcm".equals(stringExtra))) {
                    fCMBroadcastReceiver.getClass();
                    if (z11 && pendingResult != null) {
                        pendingResult.setResultCode(-1);
                    }
                    return Unit.f31176a;
                }
                com.onesignal.notifications.internal.ingress.i iVar = com.onesignal.notifications.internal.ingress.i.f25954a;
                this.f25990c = pendingResult;
                this.f25989b = z11;
                this.f25988a = 1;
                Object objD = iVar.d(this.f25993f, intent, this.f25994g, this);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                z10 = z11;
                obj = objD;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f25989b;
                pendingResult = this.f25990c;
                q.b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                a aVar = FCMBroadcastReceiver.f25987a;
                fCMBroadcastReceiver.getClass();
                if (z10 && pendingResult != null) {
                    pendingResult.abortBroadcast();
                    pendingResult.setResultCode(-1);
                }
            } else {
                a aVar2 = FCMBroadcastReceiver.f25987a;
                fCMBroadcastReceiver.getClass();
                if (z10 && pendingResult != null) {
                    pendingResult.setResultCode(-1);
                }
            }
            return Unit.f31176a;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras == null || "google.com/iid".equals(extras.getString("from"))) {
            return;
        }
        p376xb.e.b(this, context, "FCMBroadcastReceiver", new b(intent, this, context, extras, null));
    }
}
