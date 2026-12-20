package B8;

import Ca.j;
import Fa.i;
import I8.W;
import K8.k;
import K8.l;
import K8.p;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Trace;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.internal.measurement.AbstractC1634f;
import com.google.android.gms.internal.measurement.Cf;
import com.google.android.gms.internal.measurement.Rd;
import com.google.android.gms.internal.measurement.Vf;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.support.log.HMSLog;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.zip.Deflater;
import kotlin.q;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2978n;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.types.K;
import p174kotlin.reflect.jvm.internal.impl.types.V;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p203md.n;
import p316te.C3279g;
import p316te.H;
import p316te.N0;
import p316te.X;
import p363we.C3331k;
import p363we.a0;
import p394yd.Y;
import p395ye.C3391d;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static /* synthetic */ boolean A(int i10, AbstractC1634f abstractC1634f, StringBuilder sb2) {
        if (i10 - 1 != 0 || abstractC1634f == AbstractC1634f.f17995a) {
            return false;
        }
        sb2.append(abstractC1634f.a());
        sb2.append('.');
        sb2.append(abstractC1634f.b());
        sb2.append(':');
        sb2.append(abstractC1634f.c());
        return true;
    }

    public static int B(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    public static int C(int i10) {
        switch (i10) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case 13:
                return 14;
            case 14:
                return 15;
            case 15:
            default:
                return 0;
            case 16:
                return 17;
        }
    }

    public static int D(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    public static Boolean E(byte b10) {
        if (b10 == 0) {
            return Boolean.FALSE;
        }
        if (b10 != 1) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static void F(Vf vf) {
        if (vf.zza() == Thread.currentThread() && vf.zzb() != null) {
            F(vf.zzb());
            H(vf);
        } else {
            Trace.beginSection(vf.zzd());
            H(vf);
        }
    }

    public static void G(Vf vf) {
        if (vf.zza() == Thread.currentThread() && vf.zzb() != null) {
            Trace.endSection();
            G(vf.zzb());
        } else {
            Trace.endSection();
            Trace.endSection();
        }
    }

    public static void H(Vf vf) {
        String strZze = vf.zze();
        AtomicReference atomicReference = Cf.f17330a;
        if (strZze.length() > 127) {
            strZze = strZze.substring(0, 127);
        }
        Trace.beginSection(strZze);
    }

    public static boolean I(byte b10) {
        return b10 > -65;
    }

    public static String a(Context context, String str) {
        Logger.d("c", "Io getConfigContent, fileName: " + str);
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStreamOpen = null;
        try {
            try {
                if (!new File(str).isDirectory()) {
                    inputStreamOpen = context.getAssets().open(str);
                    byte[] bArr = new byte[Segment.SIZE];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 == -1) {
                            byteArrayOutputStream.flush();
                            return byteArrayOutputStream.toString("UTF-8");
                        }
                        byteArrayOutputStream.write(bArr, 0, i10);
                    }
                }
            } catch (IOException unused) {
                Logger.w("c", "local config file is not exist.filename is {%s}", str);
            }
            return "";
        } finally {
            IoUtils.closeSecure((OutputStream) byteArrayOutputStream);
            IoUtils.closeSecure(inputStreamOpen);
        }
    }

    public static String b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } finally {
            f(byteArrayOutputStream);
        }
    }

    public static String c(String str, String str2) throws JSONException {
        if (str.equals(str2)) {
            return str;
        }
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("services");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                hashSet.add(jSONArray.getString(i10));
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            JSONArray jSONArray2 = new JSONObject(str2).getJSONArray("services");
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                hashSet.add(jSONArray2.getString(i11));
            }
        }
        if (hashSet.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            jSONArray3.put((String) it.next());
        }
        jSONObject.put("services", jSONArray3);
        return jSONObject.toString();
    }

    public static void d(Context context, Intent intent) {
        try {
            if (context == null || intent == null) {
                HMSLog.d("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");
                return;
            }
            String action = intent.getAction();
            if (!"com.huawei.intent.action.PUSH".equals(action) && !"com.huawei.push.msg.NOTIFY_MSG".equals(action) && !"com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action)) {
                return;
            }
            byte[] byteArrayExtra = intent.getByteArrayExtra("selfshow_info");
            byte[] byteArrayExtra2 = intent.getByteArrayExtra("selfshow_token");
            if (byteArrayExtra != null && byteArrayExtra2 != null && byteArrayExtra.length != 0 && byteArrayExtra2.length != 0) {
                e(context, intent, byteArrayExtra, byteArrayExtra2);
                return;
            }
            HMSLog.i("PushSelfShowLog", "self show info or token is null.");
        } catch (RuntimeException e10) {
            HMSLog.e("PushSelfShowLog", "onReceive RuntimeException.", e10);
        } catch (Exception unused) {
            HMSLog.d("PushSelfShowLog", "onReceive Exception.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0081  */
    /* JADX WARN: Code duplicated, block: B:19:0x0087  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:27:0x00dc A[LOOP:0: B:22:0x00c7->B:27:0x00dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x0087, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x00b0, please report this as an issue */
    public static void e(Context context, Intent intent, byte[] bArr, byte[] bArr2) {
        boolean zH;
        Context context2;
        k kVar;
        String str;
        String[] strArr;
        String stringExtra = intent.getStringExtra("selfshow_event_id");
        HMSLog.i("PushSelfShowLog", "get notifyId:" + intent.getIntExtra("selfshow_notify_id", 0));
        k kVar2 = new k(bArr, bArr2);
        String str2 = kVar2.f4267r;
        try {
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                kVar2.g(jSONObject);
                JSONObject jSONObject2 = jSONObject.getJSONObject("msgContent");
                if (kVar2.f(jSONObject2)) {
                    kVar2.f4255f = jSONObject2.optString("dispPkgName");
                    kVar2.d(jSONObject2);
                    kVar2.f4246B = jSONObject2.optInt("notifyId", -1);
                    kVar2.f4247C = jSONObject2.optString("data");
                    jSONObject2.optString("analyticInfo");
                    zH = kVar2.h(jSONObject2);
                }
                if (!zH) {
                    HMSLog.d("PushSelfShowLog", "parseMessage failed");
                    return;
                }
                HMSLog.i("PushSelfShowLog", "onReceive the msg id = " + kVar2.k() + ",and cmd is " + kVar2.f4256g + ",and the eventId is " + stringExtra);
                if (stringExtra == null) {
                    HMSLog.i("PushSelfShowLog", "receive a selfshow message, the cmd type is " + kVar2.f4256g);
                    str = kVar2.f4256g;
                    strArr = p.f4285c;
                    for (int i10 = 0; i10 < 4; i10++) {
                        if (strArr[i10].equals(str)) {
                            new l(context, kVar2).start();
                            return;
                        }
                    }
                    return;
                }
                HMSLog.d("PushSelfShowLog", "receive a selfshow user handle message eventId = ".concat(stringExtra));
                if ("1".equals(stringExtra)) {
                    if ("2".equals(stringExtra)) {
                        HMSLog.d("PushSelfShowLog", "other event");
                        return;
                    } else {
                        kVar2.k();
                        M8.a.C0064a.f4687a.getClass();
                        return;
                    }
                }
                p pVar = new p(context, kVar2);
                HMSLog.d("PushSelfShowLog", "enter launchNotify()");
                context2 = pVar.f4286a;
                if (context2 != null || (kVar = pVar.f4287b) == null) {
                    HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
                } else if ("app".equals(kVar.f4256g)) {
                    try {
                        HMSLog.i("PushSelfShowLog", "enter launchApp, appPackageName =" + kVar.f4261l);
                        if (K8.f.c(context2, kVar.f4261l)) {
                            pVar.a();
                        }
                    } catch (Exception e10) {
                        HMSLog.e("PushSelfShowLog", "launchApp error:" + e10.toString());
                    }
                } else if ("cosa".equals(kVar.f4256g)) {
                    pVar.a();
                } else if ("rp".equals(kVar.f4256g)) {
                    HMSLog.w("PushSelfShowLog", kVar.f4256g + " not support rich message.");
                } else if ("url".equals(kVar.f4256g)) {
                    HMSLog.w("PushSelfShowLog", kVar.f4256g + " not support URL.");
                } else {
                    HMSLog.d("PushSelfShowLog", kVar.f4256g + " is not exist in hShowType");
                }
                kVar2.k();
                M8.a.C0064a.f4687a.getClass();
                M8.a.C0064a.f4687a.getClass();
            }
            HMSLog.d("PushSelfShowLog", "msg is null");
        } catch (JSONException unused) {
            HMSLog.d("PushSelfShowLog", "parse message exception.");
        } catch (Exception e11) {
            HMSLog.d("PushSelfShowLog", e11.toString());
        }
        zH = false;
        if (!zH) {
            HMSLog.d("PushSelfShowLog", "parseMessage failed");
            return;
        }
        HMSLog.i("PushSelfShowLog", "onReceive the msg id = " + kVar2.k() + ",and cmd is " + kVar2.f4256g + ",and the eventId is " + stringExtra);
        if (stringExtra == null) {
            HMSLog.i("PushSelfShowLog", "receive a selfshow message, the cmd type is " + kVar2.f4256g);
            str = kVar2.f4256g;
            strArr = p.f4285c;
            while (i10 < 4) {
                if (strArr[i10].equals(str)) {
                    new l(context, kVar2).start();
                    return;
                }
            }
            return;
        }
        HMSLog.d("PushSelfShowLog", "receive a selfshow user handle message eventId = ".concat(stringExtra));
        if ("1".equals(stringExtra)) {
            if ("2".equals(stringExtra)) {
                HMSLog.d("PushSelfShowLog", "other event");
                return;
            } else {
                kVar2.k();
                M8.a.C0064a.f4687a.getClass();
                return;
            }
        }
        p pVar2 = new p(context, kVar2);
        HMSLog.d("PushSelfShowLog", "enter launchNotify()");
        context2 = pVar2.f4286a;
        if (context2 != null) {
            HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
        } else {
            HMSLog.d("PushSelfShowLog", "launchNotify  context or msg is null");
        }
        kVar2.k();
        M8.a.C0064a.f4687a.getClass();
        M8.a.C0064a.f4687a.getClass();
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                W.f("hmsSdk", "closeQuietly(): Exception when closing the closeable!");
            }
        }
    }

    public static void g(File file, String str) throws Throwable {
        String str2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(str.getBytes("UTF-8"));
                    fileOutputStream.flush();
                } catch (FileNotFoundException unused) {
                    fileOutputStream2 = fileOutputStream;
                    str2 = "saveInfoToFile(): No files need to be read";
                    fileOutputStream = fileOutputStream2;
                    W.f("hmsSdk", str2);
                } catch (IOException unused2) {
                    fileOutputStream2 = fileOutputStream;
                    str2 = "saveInfoToFile(): io exc from write info to file!";
                    fileOutputStream = fileOutputStream2;
                    W.f("hmsSdk", str2);
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream2 = fileOutputStream;
                f(fileOutputStream2);
                throw th;
            }
        } catch (FileNotFoundException unused3) {
        } catch (IOException unused4) {
        } catch (Throwable th2) {
            th = th2;
            f(fileOutputStream2);
            throw th;
        }
        f(fileOutputStream);
    }

    public static void h(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (Exception unused) {
            W.f("hmsSdk", "closeQuietly(): Exception when connHttp.getInputStream()!,There may be no network, or no INTERNET permission");
        }
        httpURLConnection.disconnect();
        W.a(" connHttp disconnect");
    }

    public static byte[] i(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[1024];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        deflater.end();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused) {
            W.f("hmsSdk", "closeStream(): Exception: close OutputStream error!");
        }
        return byteArray;
    }

    public static final p174kotlin.reflect.jvm.internal.impl.name.c j(String str, p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(str);
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        return cVar.a(fVarJ);
    }

    public static final Ea.e k(Ca.k platformProvider, Ca.e fileStore, j logger) {
        Ca.p.f1022a.getClass();
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        i crashTelemetry = new i(fileStore, new Da.d(platformProvider), new Da.b(platformProvider));
        Intrinsics.checkNotNullParameter(crashTelemetry, "crashTelemetry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return new Ea.e(crashTelemetry, logger);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(a0 a0Var, n nVar, Throwable th, p077ed.c cVar) {
        C3331k c3331k;
        if (cVar instanceof C3331k) {
            c3331k = (C3331k) cVar;
            int i10 = c3331k.f37048c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3331k.f37048c = i10 - Integer.MIN_VALUE;
            } else {
                c3331k = new C3331k(cVar);
            }
        } else {
            c3331k = new C3331k(cVar);
        }
        Object obj = c3331k.f37047b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c3331k.f37048c;
        try {
            if (i11 == 0) {
                q.b(obj);
                c3331k.f37046a = th;
                c3331k.f37048c = 1;
                if (nVar.a(a0Var, th, c3331k) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = c3331k.f37046a;
                q.b(obj);
            }
            return Unit.f31176a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kotlin.e.a(th2, th);
            }
            throw th2;
        }
    }

    public static final void m(int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final w0 n(w0 typeProjection, Y y10) {
        if (y10 == null || typeProjection.a() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (y10.o() != typeProjection.a()) {
            Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
            return new y0(new Ud.a(typeProjection, null, false, null, 14, null));
        }
        if (!typeProjection.c()) {
            return new y0(typeProjection.getType());
        }
        LockBasedStorageManager.a NO_LOCKS = LockBasedStorageManager.f32657e;
        Intrinsics.checkNotNullExpressionValue(NO_LOCKS, "NO_LOCKS");
        return new y0(new V(NO_LOCKS, new Ud.d(typeProjection)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0058, B:29:0x006d, B:31:0x0075, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [ve.i, ve.v] */
    /* JADX WARN: Type inference failed for: r8v1, types: [ve.y] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [ve.y] */
    /* JADX WARN: Type inference failed for: r8v3, types: [ve.y] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0087 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object o(p363we.InterfaceC3326f r7, p348ve.v r8, boolean r9, p077ed.c r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof p363we.C3329i
            if (r0 == 0) goto L13
            r0 = r10
            we.i r0 = (p363we.C3329i) r0
            int r1 = r0.f37043f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f37043f = r1
            goto L18
        L13:
            we.i r0 = new we.i
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f37042e
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f37043f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L3f
            if (r2 != r4) goto L37
            boolean r9 = r0.f37041d
            ve.j r7 = r0.f37040c
            ve.y r8 = r0.f37039b
            we.f r2 = r0.f37038a
            kotlin.q.b(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r2
            goto L58
        L35:
            r7 = move-exception
            goto L92
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            boolean r9 = r0.f37041d
            ve.j r7 = r0.f37040c
            ve.y r8 = r0.f37039b
            we.f r2 = r0.f37038a
            kotlin.q.b(r10)     // Catch: java.lang.Throwable -> L35
            goto L6d
        L4b:
            kotlin.q.b(r10)
            boolean r10 = r7 instanceof p363we.a0
            if (r10 != 0) goto Lad
            ve.h<E> r10 = r8.f36763d     // Catch: java.lang.Throwable -> L35
            ve.j r10 = r10.iterator()     // Catch: java.lang.Throwable -> L35
        L58:
            r0.f37038a = r7     // Catch: java.lang.Throwable -> L35
            r0.f37039b = r8     // Catch: java.lang.Throwable -> L35
            r0.f37040c = r10     // Catch: java.lang.Throwable -> L35
            r0.f37041d = r9     // Catch: java.lang.Throwable -> L35
            r0.f37043f = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r2 = r10.a(r0)     // Catch: java.lang.Throwable -> L35
            if (r2 != r1) goto L69
            return r1
        L69:
            r6 = r2
            r2 = r7
            r7 = r10
            r10 = r6
        L6d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L8a
            java.lang.Object r10 = r7.next()     // Catch: java.lang.Throwable -> L35
            r0.f37038a = r2     // Catch: java.lang.Throwable -> L35
            r0.f37039b = r8     // Catch: java.lang.Throwable -> L35
            r0.f37040c = r7     // Catch: java.lang.Throwable -> L35
            r0.f37041d = r9     // Catch: java.lang.Throwable -> L35
            r0.f37043f = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r2.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r1) goto L32
            return r1
        L8a:
            if (r9 == 0) goto L8f
            r8.b(r3)
        L8f:
            kotlin.Unit r7 = p174kotlin.Unit.f31176a
            return r7
        L92:
            throw r7     // Catch: java.lang.Throwable -> L93
        L93:
            r10 = move-exception
            if (r9 == 0) goto Lac
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9d
            r3 = r7
            java.util.concurrent.CancellationException r3 = (java.util.concurrent.CancellationException) r3
        L9d:
            if (r3 != 0) goto La9
            java.util.concurrent.CancellationException r3 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r3.<init>(r9)
            r3.initCause(r7)
        La9:
            r8.b(r3)
        Lac:
            throw r10
        Lad:
            we.a0 r7 = (p363we.a0) r7
            java.lang.Throwable r7 = r7.f37019a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.h.o(we.f, ve.v, boolean, ed.c):java.lang.Object");
    }

    public static int p(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int q(int i10, int i11, byte[] bArr) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            return p(b10, bArr[i10]);
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b11 = bArr[i10];
        byte b12 = bArr[i10 + 1];
        if (b10 > -12 || b11 > -65 || b12 > -65) {
            return -1;
        }
        return ((b11 << 8) ^ b10) ^ (b12 << 16);
    }

    public static int r(int i10, int i11, byte[] bArr) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        while (i10 < i11) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 < 0) {
                if (b10 < -32) {
                    if (i12 >= i11) {
                        return b10;
                    }
                    if (b10 >= -62) {
                        i10 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    if (i12 >= i11 - 1) {
                        return q(i12, i11, bArr);
                    }
                    int i13 = i10 + 2;
                    byte b11 = bArr[i12];
                    if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                        i10 += 3;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (i12 >= i11 - 2) {
                    return q(i12, i11, bArr);
                }
                int i14 = i10 + 2;
                byte b12 = bArr[i12];
                if (b12 <= -65) {
                    if ((((b12 + 112) + (b10 << 28)) >> 30) == 0) {
                        int i15 = i10 + 3;
                        if (bArr[i14] <= -65) {
                            i10 += 4;
                            if (bArr[i15] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i10 = i12;
        }
        return 0;
    }

    public static S0.c s(String name, Q0.b bVar, D7.b bVar2, int i10) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        Function1 produceMigrations = bVar2;
        if ((i10 & 4) != 0) {
            produceMigrations = S0.a.f6718a;
        }
        Ae.b bVar3 = X.f36277a;
        Ae.a aVar = Ae.a.f186c;
        N0 n0C = C3279g.c();
        aVar.getClass();
        C3391d scope = H.a(CoroutineContext.Element.a.c(n0C, aVar));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new S0.c(name, bVar, produceMigrations, scope);
    }

    public static final String t(boolean z10) {
        return z10 ? "1" : "0";
    }

    public static z0 u(z0 z0Var) {
        Intrinsics.checkNotNullParameter(z0Var, "<this>");
        if (!(z0Var instanceof K)) {
            return new Ud.e(z0Var, true);
        }
        K k10 = (K) z0Var;
        Y[] yArr = k10.f32701b;
        ArrayList<Pair> arrayListJ = C2978n.J(k10.f32702c, yArr);
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(arrayListJ, 10));
        for (Pair pair : arrayListJ) {
            arrayList.add(n((w0) pair.f31174a, (Y) pair.f31175b));
        }
        return new K(yArr, (w0[]) arrayList.toArray(new w0[0]), true);
    }

    public static byte v(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static int w(int i10) {
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 != 3) {
            return i10 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static final File x(Uri uri) throws Rd {
        if (!uri.getScheme().equals(Constants.FILE)) {
            throw new Rd("Scheme must be 'file'");
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new Rd("Did not expect uri to have query");
        }
        if (TextUtils.isEmpty(uri.getAuthority())) {
            return new File(uri.getPath());
        }
        throw new Rd("Did not expect uri to have authority");
    }

    public static String y(H0 h10) {
        StringBuilder sb2 = new StringBuilder(h10.e());
        for (int i10 = 0; i10 < h10.e(); i10++) {
            byte b10 = h10.b(i10);
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static String z(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i11 >= length) {
                break;
            }
            Object obj = objArr[i11];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e10) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    java.util.logging.Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e10);
                    StringBuilder sbQ = C1443e.q("<", str2, " threw ");
                    sbQ.append(e10.getClass().getName());
                    sbQ.append(">");
                    string = sbQ.toString();
                }
            }
            objArr[i11] = string;
            i11++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i12 = 0;
        while (true) {
            length2 = objArr.length;
            if (i10 >= length2 || (iIndexOf = str.indexOf("%s", i12)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i12, iIndexOf);
            sb2.append(objArr[i10]);
            i12 = iIndexOf + 2;
            i10++;
        }
        sb2.append((CharSequence) str, i12, str.length());
        if (i10 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb2.append(", ");
                sb2.append(objArr[i13]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
