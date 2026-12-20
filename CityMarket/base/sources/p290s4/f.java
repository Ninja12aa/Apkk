package p290s4;

import F2.c;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.camera.core.RunnableC1430q;
import androidx.core.graphics.drawable.IconCompat;
import com.emarsys.mobileengage.service.NotificationOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p051d3.e;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p210n4.i;
import p238p0.A;
import p238p0.H;
import p238p0.p;
import p238p0.t;
import p238p0.u;
import p238p0.w;
import p306t4.b;
import p306t4.d;

/* JADX INFO: compiled from: MessagingServiceUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\u00020\u001b2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\fJ\u001e\u0010\u001c\u001a\u00020\u001b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fH\u0002J\u001e\u0010\u001e\u001a\u00020\u001b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fH\u0002J\u001e\u0010\u001f\u001a\u00020\u001b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fH\u0007J&\u0010 \u001a\u00020!2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010$\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nH\u0002J$\u0010%\u001a\u00020#*\u00020#2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010&\u001a\u00020#*\u00020#2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0005J\u0018\u0010)\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\u0005J\u001a\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/emarsys/mobileengage/service/MessagingServiceUtils;", "", "<init>", "()V", "MESSAGE_FILTER", "", "V2_MESSAGE_FILTER", "handleMessage", "", "context", "Landroid/content/Context;", "remoteMessageData", "", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "fileDownloader", "Lcom/emarsys/core/util/FileDownloader;", "actionCommandFactory", "Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "remoteMessageMapperFactory", "Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperFactory;", "createSilentPushCommands", "", "Ljava/lang/Runnable;", "notificationData", "Lcom/emarsys/mobileengage/service/NotificationData;", "isSilent", "", "isV1Notification", "remoteMessage", "isV2Notification", "isMobileEngageNotification", "createNotification", "Landroid/app/Notification;", "createNotificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "handleChannelIdMismatch", "setupBuilder", "styleNotification", "getInAppDescriptor", "inappData", "createPreloadedRemoteMessageData", "inAppDescriptor", "isValidChannel", "notificationSettings", "Lcom/emarsys/core/api/notification/NotificationSettings;", "channelId", "createDebugChannel", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f35764a = new f();

    /* JADX INFO: compiled from: MessagingServiceUtils.kt */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35765a;

        static {
            int[] iArr = new int[NotificationOperation.values().length];
            try {
                iArr[NotificationOperation.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NotificationOperation.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NotificationOperation.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35765a = iArr;
        }
    }

    private f() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x039e  */
    /* JADX WARN: Code duplicated, block: B:113:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:115:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:118:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:165:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v4, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    public static final void a(@NotNull Context context, @NotNull HashMap remoteMessageData, @NotNull c deviceInfo, @NotNull e fileDownloader, @NotNull p194m4.a actionCommandFactory, @NotNull b remoteMessageMapperFactory) {
        int i10;
        JSONArray jSONArray;
        h notificationData;
        w builder;
        ?? arrayList;
        NotificationManager notificationManager;
        String string;
        IconCompat iconCompatC;
        JSONArray jSONArray2;
        p pVarA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(remoteMessageData, "remoteMessageData");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(actionCommandFactory, "actionCommandFactory");
        Intrinsics.checkNotNullParameter(remoteMessageMapperFactory, "remoteMessageMapperFactory");
        remoteMessageMapperFactory.getClass();
        Intrinsics.checkNotNullParameter(remoteMessageData, "remoteMessageData");
        boolean zContainsKey = remoteMessageData.containsKey("ems_msg");
        R2.a aVar = remoteMessageMapperFactory.f36044c;
        Context context2 = remoteMessageMapperFactory.f36043b;
        Y2.a aVar2 = remoteMessageMapperFactory.f36042a;
        h notificationData2 = (zContainsKey ? new p306t4.c(aVar2, context2, aVar) : new d(aVar2, context2, aVar)).a(remoteMessageData);
        f35764a.getClass();
        String str = (String) remoteMessageData.get("ems");
        boolean zOptBoolean = str != null ? new JSONObject(str).optBoolean("silent", false) : false;
        String str2 = (String) remoteMessageData.get("ems.silent");
        boolean z10 = str2 != null ? Boolean.parseBoolean(str2) : false;
        if (zOptBoolean || z10) {
            Intrinsics.checkNotNullParameter(actionCommandFactory, "actionCommandFactory");
            Intrinsics.checkNotNullParameter(notificationData2, "notificationData");
            String str3 = notificationData2.f35779m;
            JSONArray jSONArray3 = str3 != null ? new JSONArray(str3) : null;
            ArrayList arrayList2 = new ArrayList();
            String str4 = notificationData2.f35773g;
            if (str4 != null && str4.length() != 0) {
                arrayList2.add(new i(((j) W3.b.a()).L(), new S3.a(str4)));
            }
            if (jSONArray3 != null) {
                int length = jSONArray3.length();
                for (int i11 = 0; i11 < length; i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray3.optJSONObject(i11);
                    Intrinsics.c(jSONObjectOptJSONObject);
                    arrayList2.add(actionCommandFactory.a(jSONObjectOptJSONObject, null));
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((j) W3.b.a()).f33307f.b(new RunnableC1430q((Runnable) it.next(), 1));
            }
            return;
        }
        Object systemService = context.getSystemService("notification");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager2 = (NotificationManager) systemService;
        Context context3 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(context3, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(notificationData2, "notificationData");
        p051d3.a.f26437a.getClass();
        if (deviceInfo.f1985o) {
            ArrayList arrayListA = deviceInfo.f1975e.a();
            boolean zIsEmpty = arrayListA.isEmpty();
            String str5 = notificationData2.f35772f;
            if (!zIsEmpty) {
                Iterator it2 = arrayListA.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.a(((p288s2.a) it2.next()).f35753a, str5)) {
                            i10 = 0;
                            jSONArray = null;
                            notificationData = notificationData2;
                        }
                    }
                }
            }
            String strK = android.support.v4.media.session.c.k("DEBUG - channel_id mismatch: ", str5, " not found!");
            Object systemService2 = context3.getSystemService("notification");
            Intrinsics.d(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationChannel notificationChannel = new NotificationChannel("ems_debug", "Emarsys SDK Debug Messages", 4);
            ((NotificationManager) systemService2).createNotificationChannel(notificationChannel);
            String id2 = notificationChannel.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            jSONArray = null;
            i10 = 0;
            notificationData = h.a(notificationData2, "Emarsys SDK", strK, id2, null, 262087);
        } else {
            i10 = 0;
            jSONArray = null;
            notificationData = notificationData2;
        }
        String str6 = notificationData.f35772f;
        w wVar = str6 == null ? new w(context3) : new w(context3, str6);
        String str7 = notificationData.f35779m;
        JSONArray actionsData = str7 != null ? new JSONArray(str7) : jSONArray;
        if (actionsData != null) {
            g.f35766a.getClass();
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(actionsData, "actionsData");
            Intrinsics.checkNotNullParameter(notificationData, "notificationData");
            arrayList = new ArrayList();
            try {
                int length2 = actionsData.length();
                int i12 = i10;
                while (i12 < length2) {
                    JSONObject jSONObject = actionsData.getJSONObject(i12);
                    int i13 = length2;
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    try {
                        String string2 = jSONObject.getString("id");
                        if (g.a(jSONObject).isEmpty()) {
                            jSONArray2 = actionsData;
                            try {
                                builder = wVar;
                                try {
                                    pVarA = new p.a(0, jSONObject.getString("title"), d.a(context3, notificationData, string2)).a();
                                } catch (JSONException unused) {
                                    pVarA = null;
                                }
                            } catch (JSONException unused2) {
                                builder = wVar;
                            }
                            if (pVarA != null) {
                                try {
                                    arrayList.add(pVarA);
                                } catch (JSONException unused3) {
                                }
                            }
                            i12++;
                            length2 = i13;
                            actionsData = jSONArray2;
                            wVar = builder;
                        } else {
                            jSONArray2 = actionsData;
                        }
                    } catch (JSONException unused4) {
                    }
                    builder = wVar;
                    pVarA = null;
                    if (pVarA != null) {
                        arrayList.add(pVarA);
                    }
                    i12++;
                    length2 = i13;
                    actionsData = jSONArray2;
                    wVar = builder;
                }
            } catch (JSONException unused5) {
            }
            builder = wVar;
        } else {
            builder = wVar;
            arrayList = EmptyList.f31207a;
        }
        ?? r10 = arrayList;
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        String str8 = notificationData.f35781o;
        if (str8 != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str8);
                p146j3.a aVarA = p146j3.a.a(jSONObject2);
                aVarA.c("campaign_id");
                aVarA.c("url");
                if (aVarA.f30531b.isEmpty()) {
                    String string3 = jSONObject2.getString("url");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    JSONObject jSONObject3 = new JSONObject();
                    notificationManager = notificationManager2;
                    try {
                        jSONObject3.put("campaignId", jSONObject2.getString("campaign_id"));
                        jSONObject3.put("url", string3);
                        int i14 = e.f26442b;
                        jSONObject3.put("fileUrl", fileDownloader.a(0, string3));
                        string = jSONObject3.toString();
                    } catch (JSONException unused6) {
                        string = null;
                    }
                } else {
                    notificationManager = notificationManager2;
                }
            } catch (JSONException unused7) {
            }
            string = null;
        } else {
            notificationManager = notificationManager2;
            string = null;
        }
        Intrinsics.checkNotNullParameter(notificationData, r13);
        h hVarA = string != null ? h.a(notificationData, null, null, null, string, 245759) : h.a(notificationData, null, null, null, null, 262143);
        d.f35762a.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        Intrinsics.checkNotNullParameter(hVarA, r13);
        PendingIntent pendingIntentA = d.a(context3, hVarA, null);
        String str9 = notificationData.f35770d;
        builder.f34319e = w.b(str9);
        String str10 = notificationData.f35771e;
        builder.f34320f = w.b(str10);
        builder.f34311N.icon = notificationData.f35775i;
        builder.d(16, false);
        builder.f34321g = pendingIntentA;
        int size = ((Collection) r10).size();
        for (int i15 = 0; i15 < size; i15++) {
            p pVar = (p) r10.get(i15);
            if (pVar != null) {
                builder.f34316b.add(pVar);
            }
        }
        int i16 = notificationData.f35776j;
        if (i16 != 0) {
            builder.f34300C = r0.a.b.a(context3, i16);
        }
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(notificationData, r13);
        Intrinsics.checkNotNullParameter(fileDownloader, "fileDownloader");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        p051d3.f.f26444a.getClass();
        String str11 = notificationData.f35767a;
        Bitmap bitmapA = p051d3.f.a(fileDownloader, str11, deviceInfo);
        Bitmap bitmapA2 = p051d3.f.a(fileDownloader, notificationData.f35768b, deviceInfo);
        String str12 = notificationData.f35769c;
        if (str12 != null) {
            switch (str12) {
                case "BIG_PICTURE":
                    p290s4.a.f35759a.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    Intrinsics.checkNotNullParameter(notificationData, r13);
                    builder.e(bitmapA2);
                    t tVar = new t();
                    tVar.f34279e = bitmapA == null ? null : IconCompat.c(bitmapA);
                    tVar.f34175b = w.b(str9);
                    tVar.f34176c = w.b(str10);
                    tVar.f34177d = true;
                    builder.h(tVar);
                    Intrinsics.checkNotNullExpressionValue(builder, "setStyle(...)");
                    break;
                case "THUMBNAIL":
                    l.f35789a.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    Intrinsics.checkNotNullParameter(notificationData, r13);
                    builder.e(bitmapA);
                    builder.f34319e = w.b(str9);
                    builder.f34320f = w.b(str10);
                    u uVar = new u();
                    uVar.f34283e = w.b(str10);
                    uVar.f34175b = w.b(str9);
                    builder.h(uVar);
                    Intrinsics.checkNotNullExpressionValue(builder, "setStyle(...)");
                    break;
                case "BIG_TEXT":
                    b.f35760a.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    Intrinsics.checkNotNullParameter(notificationData, r13);
                    u uVar2 = new u();
                    uVar2.f34283e = w.b(str10);
                    uVar2.f34175b = w.b(str9);
                    builder.h(uVar2);
                    Intrinsics.checkNotNullExpressionValue(builder, "setStyle(...)");
                    break;
                case "MESSAGE":
                    e.f35763a.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    Intrinsics.checkNotNullParameter(notificationData, r13);
                    H.b bVar = new H.b();
                    bVar.f34211a = str9;
                    Intrinsics.c(bitmapA);
                    IconCompat iconCompat = new IconCompat(5);
                    iconCompat.f14562b = bitmapA;
                    bVar.f34212b = iconCompat;
                    H h10 = new H(bVar);
                    Intrinsics.checkNotNullExpressionValue(h10, "build(...)");
                    A a10 = new A(h10);
                    A.d dVar = new A.d(str10, System.currentTimeMillis(), h10);
                    ArrayList arrayList3 = a10.f34163e;
                    arrayList3.add(dVar);
                    if (arrayList3.size() > 25) {
                        arrayList3.remove(0);
                    }
                    a10.f34167i = Boolean.FALSE;
                    builder.h(a10);
                    Intrinsics.checkNotNullExpressionValue(builder, "setStyle(...)");
                    break;
                default:
                    c.f35761a.getClass();
                    Intrinsics.checkNotNullParameter(builder, "builder");
                    Intrinsics.checkNotNullParameter(notificationData, r13);
                    if (str11 != null) {
                        builder.e(bitmapA);
                        t tVar2 = new t();
                        if (bitmapA == null) {
                            iconCompatC = null;
                        } else {
                            iconCompatC = IconCompat.c(bitmapA);
                        }
                        tVar2.f34279e = iconCompatC;
                        tVar2.i(null);
                        tVar2.f34175b = w.b(str9);
                        tVar2.f34176c = w.b(str10);
                        tVar2.f34177d = true;
                        builder.h(tVar2);
                    } else {
                        u uVar3 = new u();
                        uVar3.f34283e = w.b(str10);
                        uVar3.f34175b = w.b(str9);
                        builder.h(uVar3);
                    }
                    break;
            }
        } else {
            c.f35761a.getClass();
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notificationData, r13);
            if (str11 != null) {
                builder.e(bitmapA);
                t tVar3 = new t();
                if (bitmapA == null) {
                    iconCompatC = null;
                } else {
                    iconCompatC = IconCompat.c(bitmapA);
                }
                tVar3.f34279e = iconCompatC;
                tVar3.i(null);
                tVar3.f34175b = w.b(str9);
                tVar3.f34176c = w.b(str10);
                tVar3.f34177d = true;
                builder.h(tVar3);
            } else {
                u uVar4 = new u();
                uVar4.f34283e = w.b(str10);
                uVar4.f34175b = w.b(str9);
                builder.h(uVar4);
            }
        }
        Notification notificationA = builder.a();
        Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
        int i17 = a.f35765a[NotificationOperation.valueOf(notificationData2.f35778l).ordinal()];
        String str13 = notificationData2.f35777k;
        if (i17 == 1 || i17 == 2) {
            notificationManager.notify(str13, str13.hashCode(), notificationA);
        } else {
            if (i17 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            notificationManager.cancel(str13, str13.hashCode());
        }
    }

    public static final boolean b(@NotNull HashMap remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        f35764a.getClass();
        return remoteMessage.containsKey("ems_msg") || remoteMessage.containsKey("ems.version");
    }
}
