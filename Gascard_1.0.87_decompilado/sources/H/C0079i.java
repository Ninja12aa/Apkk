package H;

import B.AbstractC0025m0;
import B.C0018j;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import c2.C0774e;
import d2.InterfaceC0907b;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import e3.AbstractC0923b;
import e3.AbstractC0924c;
import f3.C0958j;
import g2.C1004a;
import i2.InterfaceC1049d;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import m0.AbstractC1394c;
import q3.EnumC1617x0;
import r5.InterfaceC1637a;
import s5.C1682j;
import t5.AbstractC1729h;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0079i implements InterfaceC0907b {

    /* renamed from: H, reason: collision with root package name */
    public Object f1326H;

    /* renamed from: M, reason: collision with root package name */
    public Object f1328M = null;

    /* renamed from: L, reason: collision with root package name */
    public Object f1327L = null;

    /* renamed from: Q, reason: collision with root package name */
    public Object f1329Q = null;

    /* renamed from: X, reason: collision with root package name */
    public Object f1330X = null;

    public C0079i(io.sentry.android.core.E e5) {
        this.f1326H = e5;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [H.i, java.lang.Object] */
    public static C0079i e(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        ?? obj = new Object();
        obj.f1329Q = new ArrayDeque();
        obj.f1326H = sharedPreferences;
        obj.f1327L = "topic_operation_queue";
        obj.f1328M = ",";
        obj.f1330X = scheduledThreadPoolExecutor;
        synchronized (((ArrayDeque) obj.f1329Q)) {
            try {
                ((ArrayDeque) obj.f1329Q).clear();
                String string = ((SharedPreferences) obj.f1326H).getString((String) obj.f1327L, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) obj.f1328M)) {
                    String[] split = string.split((String) obj.f1328M, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : split) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) obj.f1329Q).add(str);
                        }
                    }
                    return obj;
                }
                return obj;
            } finally {
            }
        }
    }

    public static String f(String str) {
        if (str != null && O5.h.h(str, "/", false)) {
            String substring = str.substring(0, O5.h.l(str, "/", 0, false, 6));
            G5.i.e("substring(...)", substring);
            return substring;
        }
        return "*";
    }

    public void a(Object obj, Object obj2, q3.G0 g02, boolean z3) {
        byte[] array;
        if (((ConcurrentHashMap) this.f1327L) != null) {
            if (obj == null && obj2 == null) {
                throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
            }
            if (g02.D() == EnumC1617x0.ENABLED) {
                Integer valueOf = Integer.valueOf(g02.B());
                byte[] bArr = null;
                if (g02.C() == q3.X0.RAW) {
                    valueOf = null;
                }
                AbstractC0924c a6 = l3.k.f11514b.a(l3.q.i(g02.A().B(), g02.A().C(), g02.A().A(), g02.C(), valueOf));
                int i6 = AbstractC0923b.f7320a[g02.C().ordinal()];
                if (i6 != 1 && i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            array = AbstractC0924c.f7321a;
                        } else {
                            throw new GeneralSecurityException("unknown output prefix type");
                        }
                    } else {
                        array = ByteBuffer.allocate(5).put((byte) 1).putInt(g02.B()).array();
                    }
                } else {
                    array = ByteBuffer.allocate(5).put((byte) 0).putInt(g02.B()).array();
                }
                e3.p pVar = new e3.p(obj, obj2, array, g02.D(), g02.C(), g02.B(), g02.A().B(), a6);
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f1327L;
                ArrayList arrayList = (ArrayList) this.f1328M;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(pVar);
                byte[] bArr2 = pVar.f7342c;
                if (bArr2 != null) {
                    bArr = Arrays.copyOf(bArr2, bArr2.length);
                }
                e3.q qVar = new e3.q(bArr);
                List list = (List) concurrentHashMap.put(qVar, Collections.unmodifiableList(arrayList2));
                if (list != null) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.addAll(list);
                    arrayList3.add(pVar);
                    concurrentHashMap.put(qVar, Collections.unmodifiableList(arrayList3));
                }
                arrayList.add(pVar);
                if (z3) {
                    if (((e3.p) this.f1329Q) == null) {
                        this.f1329Q = pVar;
                        return;
                    }
                    throw new IllegalStateException("you cannot set two primary primitives");
                }
                return;
            }
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        throw new IllegalStateException("addPrimitive cannot be called after build");
    }

    public C0081j b() {
        String str;
        if (((Y) this.f1326H) == null) {
            str = " surface";
        } else {
            str = "";
        }
        if (((List) this.f1327L) == null) {
            str = str.concat(" sharedSurfaces");
        }
        if (((Integer) this.f1328M) == null) {
            str = AbstractC0025m0.l(str, " mirrorMode");
        }
        if (((Integer) this.f1329Q) == null) {
            str = AbstractC0025m0.l(str, " surfaceGroupId");
        }
        if (((B.E) this.f1330X) == null) {
            str = AbstractC0025m0.l(str, " dynamicRange");
        }
        if (str.isEmpty()) {
            return new C0081j((Y) this.f1326H, (List) this.f1327L, ((Integer) this.f1328M).intValue(), ((Integer) this.f1329Q).intValue(), (B.E) this.f1330X);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public f3.k c() {
        if (((Integer) this.f1328M) != null) {
            if (((Integer) this.f1329Q) != null) {
                Integer num = (Integer) this.f1326H;
                if (num != null) {
                    if (((C0958j) this.f1327L) != null) {
                        if (((C0958j) this.f1330X) != null) {
                            int intValue = num.intValue();
                            C0958j c0958j = (C0958j) this.f1327L;
                            if (c0958j == C0958j.f7429c) {
                                if (intValue > 20) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
                                }
                            } else if (c0958j == C0958j.f7430d) {
                                if (intValue > 28) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
                                }
                            } else if (c0958j == C0958j.f7431e) {
                                if (intValue > 32) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
                                }
                            } else if (c0958j == C0958j.f7432f) {
                                if (intValue > 48) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
                                }
                            } else if (c0958j == C0958j.f7433g) {
                                if (intValue > 64) {
                                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
                                }
                            } else {
                                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                            }
                            return new f3.k(((Integer) this.f1328M).intValue(), ((Integer) this.f1329Q).intValue(), ((Integer) this.f1326H).intValue(), (C0958j) this.f1330X, (C0958j) this.f1327L);
                        }
                        throw new GeneralSecurityException("variant is not set");
                    }
                    throw new GeneralSecurityException("hash type is not set");
                }
                throw new GeneralSecurityException("tag size is not set");
            }
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        throw new GeneralSecurityException("AES key size is not set");
    }

    public void d(E e5, E e6, P.l lVar, P.l lVar2, Map.Entry entry) {
        E e7;
        E e8;
        P.l lVar3 = (P.l) entry.getValue();
        E1.x.a("DualSurfaceProcessorNode", "     -> outputEdge = " + lVar3);
        Size size = lVar.f3375g.f1338a;
        Rect rect = ((Q.a) entry.getKey()).f3830a.f3886d;
        if (lVar.f3371c) {
            e7 = e5;
        } else {
            e7 = null;
        }
        C0018j c0018j = new C0018j(size, rect, e7, ((Q.a) entry.getKey()).f3830a.f3888f, ((Q.a) entry.getKey()).f3830a.f3889g);
        Size size2 = lVar2.f3375g.f1338a;
        Rect rect2 = ((Q.a) entry.getKey()).f3831b.f3886d;
        if (lVar2.f3371c) {
            e8 = e6;
        } else {
            e8 = null;
        }
        C0018j c0018j2 = new C0018j(size2, rect2, e8, ((Q.a) entry.getKey()).f3831b.f3888f, ((Q.a) entry.getKey()).f3831b.f3889g);
        int i6 = ((Q.a) entry.getKey()).f3830a.f3885c;
        lVar3.getClass();
        O2.M0.a();
        lVar3.a();
        AbstractC1394c.f("Consumer can only be linked once.", !lVar3.j);
        lVar3.j = true;
        P.k kVar = lVar3.f3379l;
        K.b g6 = K.i.g(kVar.c(), new P.i(lVar3, kVar, i6, c0018j, c0018j2), O2.O0.d());
        g6.a(new K.h(g6, 0, new io.sentry.internal.debugmeta.b(this, lVar3, 20)), O2.O0.d());
    }

    public File g() {
        Context context = (Activity) this.f1327L;
        if (context == null) {
            context = (Context) this.f1326H;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    @Override // r5.InterfaceC1637a
    public Object get() {
        return new C1004a((Executor) ((InterfaceC1637a) this.f1326H).get(), (C0774e) ((InterfaceC1637a) this.f1327L).get(), (e3.m) ((e3.m) this.f1328M).get(), (InterfaceC1049d) ((InterfaceC1637a) this.f1329Q).get(), (j2.c) ((InterfaceC1637a) this.f1330X).get());
    }

    public void h(String str, String str2) {
        Context context = (Context) this.f1326H;
        G5.i.f("text", str);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        if (str2 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        Intent createChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((C1682j) this.f1330X).getValue()).intValue() | 134217728).getIntentSender());
        G5.i.c(createChooser);
        j(createChooser);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i(List list, List list2, String str, String str2) {
        boolean z3;
        boolean z4;
        int i6;
        String substring;
        Context context = (Context) this.f1326H;
        File g6 = g();
        File[] listFiles = g6.listFiles();
        int i7 = 0;
        if (g6.exists() && listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                file.delete();
            }
            g6.delete();
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (true) {
            Map.Entry entry = null;
            if (it.hasNext()) {
                File file2 = new File((String) it.next());
                try {
                    String canonicalPath = file2.getCanonicalPath();
                    G5.i.c(canonicalPath);
                    String canonicalPath2 = g().getCanonicalPath();
                    G5.i.e("getCanonicalPath(...)", canonicalPath2);
                    i6 = O5.p.g(canonicalPath, canonicalPath2);
                } catch (IOException unused) {
                    i6 = i7;
                }
                if (i6 == 0) {
                    File g7 = g();
                    if (!g7.exists()) {
                        g7.mkdirs();
                    }
                    File file3 = new File(g7, file2.getName());
                    if (file2.exists()) {
                        if (file3.exists() && !file3.delete()) {
                            throw new C5.b(file2, file3, "Tried to overwrite the destination, but failed to delete it.");
                        }
                        if (file2.isDirectory()) {
                            if (!file3.mkdirs()) {
                                throw new C5.b(file2, file3, "Failed to create target directory.");
                            }
                        } else {
                            File parentFile = file3.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                try {
                                    byte[] bArr = new byte[8192];
                                    for (int read = fileInputStream.read(bArr); read >= 0; read = fileInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, i7, read);
                                    }
                                    fileOutputStream.close();
                                    fileInputStream.close();
                                } finally {
                                }
                            } finally {
                            }
                        }
                        Context context2 = (Activity) this.f1327L;
                        if (context2 == null) {
                            context2 = context;
                        }
                        d0.d c6 = d0.e.c(context2, (String) ((C1682j) this.f1329Q).getValue());
                        try {
                            String canonicalPath3 = file3.getCanonicalPath();
                            for (Map.Entry entry2 : c6.f7116b.entrySet()) {
                                String path = ((File) entry2.getValue()).getPath();
                                if (d0.e.a(canonicalPath3).startsWith(d0.e.a(path) + '/') && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                                    entry = entry2;
                                }
                            }
                            if (entry != null) {
                                String path2 = ((File) entry.getValue()).getPath();
                                if (path2.endsWith("/")) {
                                    substring = canonicalPath3.substring(path2.length());
                                } else {
                                    substring = canonicalPath3.substring(path2.length() + 1);
                                }
                                arrayList.add(new Uri.Builder().scheme("content").authority(c6.f7115a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(substring, "/")).build());
                                i7 = 0;
                            } else {
                                throw new IllegalArgumentException(AbstractC0025m0.C("Failed to find configured root that contains ", canonicalPath3));
                            }
                        } catch (IOException unused2) {
                            throw new IllegalArgumentException("Failed to resolve canonical path for " + file3);
                        }
                    } else {
                        throw new C5.b(file2, null, "The source file doesn't exist.");
                    }
                } else {
                    throw new IOException(AbstractC0025m0.D("Shared file can not be located in '", g().getCanonicalPath(), "'"));
                }
            } else {
                Intent intent = new Intent();
                if (arrayList.isEmpty()) {
                    if (str != null && !O5.h.m(str)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (!z4) {
                        h(str, str2);
                        return;
                    }
                }
                String str3 = "*/*";
                if (arrayList.size() == 1) {
                    if (list2 != null && !list2.isEmpty()) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        str3 = (String) AbstractC1729h.n(list2);
                    }
                    intent.setAction("android.intent.action.SEND");
                    intent.setType(str3);
                    intent.putExtra("android.intent.extra.STREAM", (Parcelable) AbstractC1729h.n(arrayList));
                } else {
                    intent.setAction("android.intent.action.SEND_MULTIPLE");
                    if (list2 != null && !list2.isEmpty()) {
                        if (list2.size() == 1) {
                            str3 = (String) AbstractC1729h.n(list2);
                        } else {
                            String str4 = (String) AbstractC1729h.n(list2);
                            int c7 = AbstractC1730i.c(list2);
                            if (1 <= c7) {
                                int i8 = 1;
                                while (true) {
                                    if (!G5.i.a(str4, list2.get(i8))) {
                                        if (!f(str4).equals(f((String) list2.get(i8)))) {
                                            break;
                                        } else {
                                            str4 = f((String) list2.get(i8)).concat("/*");
                                        }
                                    }
                                    if (i8 == c7) {
                                        break;
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                            str3 = str4;
                        }
                    }
                    intent.setType(str3);
                    intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                }
                if (str != null) {
                    intent.putExtra("android.intent.extra.TEXT", str);
                }
                if (str2 != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str2);
                }
                intent.addFlags(1);
                Intent createChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((C1682j) this.f1330X).getValue()).intValue() | 134217728).getIntentSender());
                Context context3 = (Activity) this.f1327L;
                if (context3 == null) {
                    context3 = context;
                }
                List<ResolveInfo> queryIntentActivities = context3.getPackageManager().queryIntentActivities(createChooser, 65536);
                G5.i.e("queryIntentActivities(...)", queryIntentActivities);
                Iterator<T> it2 = queryIntentActivities.iterator();
                while (it2.hasNext()) {
                    String str5 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                    Iterator<? extends Parcelable> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Uri uri = (Uri) it3.next();
                        Context context4 = (Activity) this.f1327L;
                        if (context4 == null) {
                            context4 = context;
                        }
                        context4.grantUriPermission(str5, uri, 3);
                    }
                }
                G5.i.c(createChooser);
                j(createChooser);
                return;
            }
        }
    }

    public void j(Intent intent) {
        io.flutter.plugin.common.a aVar;
        Activity activity = (Activity) this.f1327L;
        if (activity != null) {
            activity.startActivityForResult(intent, 22643);
            return;
        }
        intent.addFlags(268435456);
        Q4.d dVar = (Q4.d) this.f1328M;
        if (dVar.f3875L.compareAndSet(false, true) && (aVar = dVar.f3874H) != null) {
            aVar.a("dev.fluttercommunity.plus/share/unavailable");
            dVar.f3874H = null;
        }
        ((Context) this.f1326H).startActivity(intent);
    }
}
