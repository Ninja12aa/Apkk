package com.vinneren.lacomer;

import I4.a;
import android.R;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.y;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p193m3.n;
import p238p0.w;

/* JADX INFO: compiled from: EmarsysFirebaseMessagingService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/vinneren/lacomer/EmarsysFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "isEmarsysEnabled", "", "onMessageReceived", "", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "showFallbackNotification", "title", "", "body", "onNewToken", "token", "app_cityRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmarsysFirebaseMessagingService extends FirebaseMessagingService {
    public final void c(String str, String str2) {
        try {
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            intent.setFlags(603979776);
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
            int i10 = getApplicationInfo().icon;
            Integer numValueOf = Integer.valueOf(i10);
            if (i10 == 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : R.drawable.ic_dialog_info;
            w wVar = new w(this, "default_channel");
            wVar.f34311N.icon = iIntValue;
            wVar.f34319e = w.b(str);
            wVar.f34320f = w.b(str2);
            wVar.f34326l = 1;
            wVar.d(16, true);
            wVar.f34321g = activity;
            Intrinsics.checkNotNullExpressionValue(wVar, "setContentIntent(...)");
            Object systemService = getSystemService("notification");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).notify((int) System.currentTimeMillis(), wVar.a());
        } catch (Exception e10) {
            Log.e("EmarsysPush", "Error showing fallback notification", e10);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(@NotNull y remoteMessage) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        super.onMessageReceived(remoteMessage);
        try {
            boolean zA = false;
            if (remoteMessage.t().containsKey("ems_msg") || remoteMessage.t().containsKey("ems") || remoteMessage.t().containsKey("ems_title") || remoteMessage.t().containsKey("ems_body")) {
                if (!getSharedPreferences("emarsys_remote_config", 0).getBoolean("emarsys_enabled", false)) {
                    return;
                } else {
                    zA = a.a(this, remoteMessage);
                }
            }
            if (zA) {
                return;
            }
            HashMap mapT = remoteMessage.t();
            Intrinsics.checkNotNullExpressionValue(mapT, "getData(...)");
            if (mapT.isEmpty() && remoteMessage.v() == null) {
                return;
            }
            y.b bVarV = remoteMessage.v();
            if ((bVarV == null || (string = bVarV.f22405a) == null) && (string = (String) remoteMessage.t().get("title")) == null && (string = (String) remoteMessage.t().get("ems_title")) == null) {
                string = getApplicationInfo().loadLabel(getPackageManager()).toString();
                if (StringsKt.G(string)) {
                    string = null;
                }
                if (string == null) {
                    string = "La Comer";
                }
            }
            y.b bVarV2 = remoteMessage.v();
            if ((bVarV2 == null || (str = bVarV2.f22406b) == null) && (str = (String) remoteMessage.t().get("body")) == null && (str = (String) remoteMessage.t().get("message")) == null && (str = (String) remoteMessage.t().get("ems_body")) == null) {
                str = "";
            }
            c(string, str);
        } catch (Throwable unused) {
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        super.onNewToken(token);
        if (getSharedPreferences("emarsys_remote_config", 0).getBoolean("emarsys_enabled", false)) {
            try {
                c cVar = c.f31020a;
                n.b().d(token, null);
            } catch (Throwable unused) {
            }
        }
    }
}
