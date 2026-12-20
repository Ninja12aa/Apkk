package p043cb;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.widget.RemoteViews;
import com.citymarket.nuevaapp.R;
import com.onesignal.common.AndroidUtils;
import java.math.BigInteger;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import p027bb.b;
import p027bb.c;
import p041c9.h;
import p122hb.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p215n9.e;
import p238p0.E;
import p238p0.w;

/* JADX INFO: compiled from: NotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcb/d;", "Lbb/b;", "Ln9/e;", "_applicationService", "Lhb/a;", "_notificationLimitManager", "Lbb/c;", "_summaryNotificationDisplayer", "Lbb/a;", "_notificationDisplayBuilder", "<init>", "(Ln9/e;Lhb/a;Lbb/c;Lbb/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f16671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f16672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f16673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p027bb.a f16674d;

    public d(@NotNull e _applicationService, @NotNull a _notificationLimitManager, @NotNull c _summaryNotificationDisplayer, @NotNull p027bb.a _notificationDisplayBuilder) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationLimitManager, "_notificationLimitManager");
        Intrinsics.checkNotNullParameter(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        Intrinsics.checkNotNullParameter(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this.f16671a = _applicationService;
        this.f16672b = _notificationLimitManager;
        this.f16673c = _summaryNotificationDisplayer;
        this.f16674d = _notificationDisplayBuilder;
    }

    @Override // p027bb.b
    @Nullable
    public final Object a(@NotNull Ya.d dVar, @NotNull p077ed.c cVar) {
        AndroidUtils.f25600a.getClass();
        if (AndroidUtils.h()) {
            throw new p120h9.b("Process for showing a notification should never been done on Main Thread!");
        }
        Unit unit = Unit.f31176a;
        return f(dVar, cVar);
    }

    public final void b(JSONObject jSONObject, w wVar) throws JSONException {
        Bitmap bitmapC;
        JSONObject jSONObject2;
        String string;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            S9.a.h("Cannot use background images in notifications for device on version: " + i10);
            return;
        }
        String strOptString = jSONObject.optString("bg_img", null);
        if (strOptString != null) {
            JSONObject jSONObject3 = new JSONObject(strOptString);
            String strOptString2 = jSONObject3.optString("img", null);
            if (strOptString2 == null) {
                bitmapC = null;
            } else {
                int length = strOptString2.length() - 1;
                int i11 = 0;
                boolean z10 = false;
                while (i11 <= length) {
                    boolean z11 = Intrinsics.f(strOptString2.charAt(!z10 ? i11 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i11++;
                    } else {
                        z10 = true;
                    }
                }
                String string2 = strOptString2.subSequence(i11, length + 1).toString();
                if (n.q(string2, "http://", false) || n.q(string2, "https://", false)) {
                    try {
                        bitmapC = BitmapFactory.decodeStream(new URL(string2).openConnection().getInputStream());
                    } catch (Throwable th) {
                        S9.a.i("Could not download image!", th);
                        bitmapC = null;
                    }
                } else {
                    bitmapC = c(strOptString2);
                }
            }
            jSONObject2 = jSONObject3;
        } else {
            bitmapC = null;
            jSONObject2 = null;
        }
        if (bitmapC == null) {
            bitmapC = c("onesignal_bgimage_default_image");
        }
        if (bitmapC != null) {
            e eVar = this.f16671a;
            RemoteViews remoteViews = new RemoteViews(eVar.f().getPackageName(), R.layout.onesignal_bgimage_notif_layout);
            remoteViews.setTextViewText(R.id.os_bgimage_notif_title, this.f16674d.d(jSONObject));
            remoteViews.setTextViewText(R.id.os_bgimage_notif_body, jSONObject.optString("alert"));
            JSONObject jSONObject4 = jSONObject2;
            e(remoteViews, jSONObject4, R.id.os_bgimage_notif_title, "tc", "onesignal_bgimage_notif_title_color");
            e(remoteViews, jSONObject4, R.id.os_bgimage_notif_body, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 == null || !jSONObject2.has("img_align")) {
                Resources resources = eVar.f().getResources();
                Intrinsics.c(resources);
                int identifier = resources.getIdentifier("onesignal_bgimage_notif_image_align", "string", eVar.f().getPackageName());
                if (identifier != 0) {
                    Resources resources2 = eVar.f().getResources();
                    Intrinsics.c(resources2);
                    string = resources2.getString(identifier);
                } else {
                    string = null;
                }
            } else {
                string = jSONObject2.getString("img_align");
            }
            if ("right".equals(string)) {
                remoteViews.setViewPadding(R.id.os_bgimage_notif_bgimage_align_layout, -5000, 0, 0, 0);
                remoteViews.setImageViewBitmap(R.id.os_bgimage_notif_bgimage_right_aligned, bitmapC);
                remoteViews.setViewVisibility(R.id.os_bgimage_notif_bgimage_right_aligned, 0);
                remoteViews.setViewVisibility(R.id.os_bgimage_notif_bgimage, 8);
            } else {
                remoteViews.setImageViewBitmap(R.id.os_bgimage_notif_bgimage, bitmapC);
            }
            Intrinsics.c(wVar);
            wVar.f34311N.contentView = remoteViews;
            wVar.h(null);
        }
    }

    public final Bitmap c(String str) {
        Bitmap bitmapDecodeStream;
        e eVar = this.f16671a;
        try {
            bitmapDecodeStream = BitmapFactory.decodeStream(eVar.f().getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(eVar.f().getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iD = d(str);
            if (iD != 0) {
                return BitmapFactory.decodeResource(eVar.f().getResources(), iD);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    public final int d(String str) {
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.f(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        AndroidUtils.f25600a.getClass();
        if (!AndroidUtils.i(string)) {
            return 0;
        }
        e eVar = this.f16671a;
        Resources resources = eVar.f().getResources();
        Intrinsics.c(resources);
        int identifier = resources.getIdentifier(string, "drawable", eVar.f().getPackageName());
        if (identifier != 0) {
            return identifier;
        }
        try {
            return android.R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final void e(RemoteViews remoteViews, JSONObject jSONObject, int i10, String str, String str2) {
        Integer numValueOf;
        if (jSONObject != null) {
            try {
                if (jSONObject.has(str)) {
                    numValueOf = Integer.valueOf(new BigInteger(jSONObject.optString(str), 16).intValue());
                } else {
                    numValueOf = null;
                }
            } catch (Throwable unused) {
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            remoteViews.setTextColor(i10, numValueOf.intValue());
            return;
        }
        e eVar = this.f16671a;
        Resources resources = eVar.f().getResources();
        Intrinsics.c(resources);
        int identifier = resources.getIdentifier(str2, "color", eVar.f().getPackageName());
        if (identifier != 0) {
            remoteViews.setTextColor(i10, r0.a.b.a(eVar.f(), identifier));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object f(Ya.d dVar, p077ed.c cVar) {
        c cVar2;
        String str;
        b.a aVarE;
        String str2;
        d dVar2;
        JSONObject jSONObject;
        a aVar;
        Ya.d dVar3;
        int i10;
        w wVar;
        ArrayList arrayList;
        StatusBarNotification[] statusBarNotificationArr;
        boolean z10;
        Notification notificationA;
        d dVar4;
        b.a aVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i11 = cVar2.f16670l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar2.f16670l = i11 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        c cVar3 = cVar2;
        Object obj = cVar3.f16668j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = cVar3.f16670l;
        if (i12 != 0) {
            if (i12 == 1) {
                i10 = cVar3.f16667i;
                wVar = cVar3.f16666h;
                b.a aVar3 = cVar3.f16665g;
                arrayList = cVar3.f16664f;
                a aVar4 = cVar3.f16663e;
                str = cVar3.f16662d;
                JSONObject jSONObject2 = (JSONObject) cVar3.f16661c;
                Ya.d dVar5 = (Ya.d) cVar3.f16660b;
                d dVar6 = cVar3.f16659a;
                q.b(obj);
                dVar2 = dVar6;
                jSONObject = jSONObject2;
                str2 = "build(...)";
                dVar3 = dVar5;
                aVarE = aVar3;
                aVar = aVar4;
            } else {
                if (i12 != 2 && i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = cVar3.f16667i;
                notificationA = (Notification) cVar3.f16661c;
                aVar2 = (b.a) cVar3.f16660b;
                dVar4 = cVar3.f16659a;
                q.b(obj);
            }
            aVarE = aVar2;
            dVar2 = dVar4;
            dVar2.f16674d.i(aVarE, notificationA);
            e eVar = dVar2.f16671a;
            E.b(eVar.f()).c(null, i10, notificationA);
            Ya.e eVar2 = Ya.e.f10116a;
            Context contextF = eVar.f();
            String channelId = notificationA.getChannelId();
            eVar2.getClass();
            return Boolean.valueOf(Ya.e.a(contextF, channelId));
        }
        q.b(obj);
        int iA = dVar.a();
        JSONObject jSONObject3 = dVar.f10111a;
        Intrinsics.c(jSONObject3);
        String strI = h.i("grp", jSONObject3);
        e eVar3 = this.f16671a;
        a aVar5 = new a(eVar3.f());
        new ArrayList();
        Ya.e eVar4 = Ya.e.f10116a;
        Context context = eVar3.f();
        eVar4.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<StatusBarNotification> grouplessNotifs = new ArrayList();
        StatusBarNotification[] statusBarNotificationArrC = Ya.e.c(context);
        int length = statusBarNotificationArrC.length;
        int i13 = 0;
        while (i13 < length) {
            StatusBarNotification statusBarNotification = statusBarNotificationArrC[i13];
            Notification notification = statusBarNotification.getNotification();
            boolean zG = Ya.e.g(statusBarNotification);
            if (notification.getGroup() != null) {
                statusBarNotificationArr = statusBarNotificationArrC;
                if (!Intrinsics.a(notification.getGroup(), "os_group_undefined")) {
                    z10 = false;
                }
                if (zG && z10) {
                    grouplessNotifs.add(statusBarNotification);
                }
                i13++;
                statusBarNotificationArrC = statusBarNotificationArr;
            } else {
                statusBarNotificationArr = statusBarNotificationArrC;
            }
            z10 = true;
            if (zG) {
            }
            i13++;
            statusBarNotificationArrC = statusBarNotificationArr;
        }
        if (strI != null || grouplessNotifs.size() < 3) {
            str = strI;
        } else {
            Ya.e eVar5 = Ya.e.f10116a;
            Context contextF2 = eVar3.f();
            eVar5.getClass();
            Intrinsics.checkNotNullParameter(grouplessNotifs, "grouplessNotifs");
            for (StatusBarNotification statusBarNotification2 : grouplessNotifs) {
                Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(contextF2, statusBarNotification2.getNotification());
                Intrinsics.checkNotNullExpressionValue(builderRecoverBuilder, "recoverBuilder(...)");
                Notification notificationBuild = builderRecoverBuilder.setGroup("os_group_undefined").setOnlyAlertOnce(true).build();
                Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
                E.b(contextF2).c(null, statusBarNotification2.getId(), notificationBuild);
            }
            str = "os_group_undefined";
        }
        p027bb.a aVar6 = this.f16674d;
        aVarE = aVar6.e(dVar);
        w wVar2 = aVarE.f16656a;
        this.f16674d.c(iA, aVar5, null, jSONObject3, wVar2);
        try {
            b(jSONObject3, wVar2);
        } catch (Throwable th) {
            S9.a.c("Could not set background notification image!", th);
        }
        Intrinsics.c(dVar.f10112b);
        if (dVar.f10113c) {
            String str3 = aVarE.f16658c;
            if (str3 != null) {
                str2 = "build(...)";
                S9.a.h("Restoring notification " + iA + " on channel " + str3);
                if (wVar2 != null) {
                    wVar2.f34303F = str3;
                }
            } else {
                str2 = "build(...)";
            }
            aVar6.b(wVar2);
        } else {
            str2 = "build(...)";
        }
        int i14 = str == null ? 1 : 2;
        cVar3.f16659a = this;
        cVar3.f16660b = dVar;
        cVar3.f16661c = jSONObject3;
        cVar3.f16662d = str;
        cVar3.f16663e = aVar5;
        cVar3.f16664f = grouplessNotifs;
        cVar3.f16665g = aVarE;
        cVar3.f16666h = wVar2;
        cVar3.f16667i = iA;
        cVar3.f16670l = 1;
        if (this.f16672b.a(i14, cVar3) == coroutineSingletons) {
            return coroutineSingletons;
        }
        dVar2 = this;
        jSONObject = jSONObject3;
        aVar = aVar5;
        dVar3 = dVar;
        i10 = iA;
        wVar = wVar2;
        arrayList = grouplessNotifs;
        if (str != null) {
            dVar2.f16673c.a(i10, aVar, str, jSONObject, wVar);
            c cVar4 = dVar2.f16673c;
            Notification notificationC = cVar4.c(dVar3, wVar);
            boolean zEquals = str.equals("os_group_undefined");
            p027bb.a aVar7 = dVar2.f16674d;
            if (zEquals) {
                int size = 1 + arrayList.size();
                aVar7.getClass();
                cVar3.f16659a = dVar2;
                cVar3.f16660b = aVarE;
                cVar3.f16661c = notificationC;
                cVar3.f16662d = null;
                cVar3.f16663e = null;
                cVar3.f16664f = null;
                cVar3.f16665g = null;
                cVar3.f16666h = null;
                cVar3.f16667i = i10;
                cVar3.f16670l = 2;
                if (dVar2.f16673c.e(dVar3, aVar, size, 2, cVar3) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                aVar7.getClass();
                cVar3.f16659a = dVar2;
                cVar3.f16660b = aVarE;
                cVar3.f16661c = notificationC;
                cVar3.f16662d = null;
                cVar3.f16663e = null;
                cVar3.f16664f = null;
                cVar3.f16665g = null;
                cVar3.f16666h = null;
                cVar3.f16667i = i10;
                cVar3.f16670l = 3;
                if (cVar4.d(dVar3, aVarE, 2, cVar3) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            dVar4 = dVar2;
            aVar2 = aVarE;
            notificationA = notificationC;
            aVarE = aVar2;
            dVar2 = dVar4;
        } else {
            dVar2.getClass();
            SecureRandom secureRandom = new SecureRandom();
            int iNextInt = secureRandom.nextInt();
            Intent intentPutExtra = aVar.b(i10).putExtra("onesignalData", jSONObject.toString());
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            PendingIntent pendingIntentA = aVar.a(iNextInt, intentPutExtra);
            Intrinsics.c(wVar);
            wVar.f34321g = pendingIntentA;
            int iNextInt2 = secureRandom.nextInt();
            p027bb.a aVar8 = dVar2.f16674d;
            wVar.f34311N.deleteIntent = aVar8.h(iNextInt2, aVar8.f(i10));
            notificationA = wVar.a();
            Intrinsics.checkNotNullExpressionValue(notificationA, str2);
        }
        dVar2.f16674d.i(aVarE, notificationA);
        e eVar6 = dVar2.f16671a;
        E.b(eVar6.f()).c(null, i10, notificationA);
        Ya.e eVar7 = Ya.e.f10116a;
        Context contextF3 = eVar6.f();
        String channelId2 = notificationA.getChannelId();
        eVar7.getClass();
        return Boolean.valueOf(Ya.e.a(contextF3, channelId2));
    }
}
