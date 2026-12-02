package M1;

import U1.EnumC0615e;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import t5.AbstractC1728g;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final J f2006a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f2007b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f2008c;

    /* renamed from: d, reason: collision with root package name */
    public static final Integer[] f2009d;

    /* JADX WARN: Type inference failed for: r1v0, types: [M1.J, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2006a = obj;
        f2007b = obj.a();
        ArrayList arrayList = null;
        if (!R1.a.b(obj)) {
            try {
                ArrayList b6 = AbstractC1730i.b(new I(0));
                b6.addAll(obj.a());
                arrayList = b6;
            } catch (Throwable th) {
                R1.a.a(th, obj);
            }
        }
        J j = f2006a;
        if (!R1.a.b(j)) {
            try {
                HashMap hashMap = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new I(3));
                ArrayList arrayList3 = f2007b;
                hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                hashMap.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                R1.a.a(th2, j);
            }
        }
        f2008c = new AtomicBoolean(false);
        f2009d = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if ((r3 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        return java.lang.Math.min(r4, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(TreeSet treeSet, int i6, int[] iArr) {
        if (R1.a.b(J.class)) {
            return 0;
        }
        if (treeSet != null) {
            try {
                int length = iArr.length - 1;
                Iterator descendingIterator = treeSet.descendingIterator();
                int i7 = -1;
                while (true) {
                    if (!descendingIterator.hasNext()) {
                        break;
                    }
                    Integer num = (Integer) descendingIterator.next();
                    G5.i.e("fbAppVersion", num);
                    i7 = Math.max(i7, num.intValue());
                    while (length >= 0 && iArr[length] > num.intValue()) {
                        length--;
                    }
                    if (length < 0) {
                        break;
                    }
                    if (iArr[length] == num.intValue()) {
                        break;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, J.class);
                return 0;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[LOOP:0: B:7:0x0015->B:16:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent d(Context context) {
        ResolveInfo resolveService;
        if (!R1.a.b(J.class)) {
            try {
                G5.i.f("context", context);
                Iterator it = f2007b.iterator();
                while (it.hasNext()) {
                    Intent addCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((I) it.next()).b()).addCategory("android.intent.category.DEFAULT");
                    if (!R1.a.b(J.class) && addCategory != null) {
                        try {
                            resolveService = context.getPackageManager().resolveService(addCategory, 0);
                        } catch (Throwable th) {
                            R1.a.a(th, J.class);
                        }
                        if (resolveService != null) {
                            String str = resolveService.serviceInfo.packageName;
                            G5.i.e("resolveInfo.serviceInfo.packageName", str);
                            if (AbstractC0143o.a(context, str)) {
                                if (addCategory == null) {
                                    return addCategory;
                                }
                            }
                        }
                    }
                    addCategory = null;
                    if (addCategory == null) {
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, J.class);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:6:0x000a, B:11:0x0043, B:13:0x005f, B:16:0x0088, B:23:0x0084, B:24:0x008e, B:26:0x0093, B:44:0x003c, B:18:0x0069, B:20:0x007b, B:30:0x0016, B:32:0x0020, B:34:0x0026, B:37:0x0037, B:41:0x002f), top: B:5:0x000a, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent e(Intent intent, Bundle bundle, t1.n nVar) {
        String stringExtra;
        UUID fromString;
        Bundle bundle2;
        if (!R1.a.b(J.class)) {
            try {
                if (!R1.a.b(J.class)) {
                    try {
                        if (j(i(intent))) {
                            Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                            if (bundleExtra != null) {
                                stringExtra = bundleExtra.getString("action_id");
                            } else {
                                stringExtra = null;
                            }
                        } else {
                            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, J.class);
                    }
                    if (stringExtra != null) {
                        try {
                            fromString = UUID.fromString(stringExtra);
                        } catch (IllegalArgumentException unused) {
                        }
                        if (fromString != null) {
                            Intent intent2 = new Intent();
                            intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i(intent));
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("action_id", fromString.toString());
                            if (nVar != null) {
                                if (!R1.a.b(J.class)) {
                                    try {
                                        bundle2 = new Bundle();
                                        bundle2.putString("error_description", nVar.toString());
                                        if (nVar instanceof t1.p) {
                                            bundle2.putString("error_type", "UserCanceled");
                                        }
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, J.class);
                                    }
                                    bundle3.putBundle("error", bundle2);
                                }
                                bundle2 = null;
                                bundle3.putBundle("error", bundle2);
                            }
                            intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle3);
                            if (bundle != null) {
                                intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                            }
                            return intent2;
                        }
                    }
                }
                fromString = null;
                if (fromString != null) {
                }
            } catch (Throwable th3) {
                R1.a.a(th3, J.class);
                return null;
            }
        }
        return null;
    }

    public static final Bundle h(Intent intent) {
        if (R1.a.b(J.class)) {
            return null;
        }
        try {
            if (!j(i(intent))) {
                return intent.getExtras();
            }
            return intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            R1.a.a(th, J.class);
            return null;
        }
    }

    public static final int i(Intent intent) {
        if (R1.a.b(J.class)) {
            return 0;
        }
        try {
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            R1.a.a(th, J.class);
            return 0;
        }
    }

    public static final boolean j(int i6) {
        if (R1.a.b(J.class)) {
            return false;
        }
        try {
            if (!AbstractC1728g.b(f2009d, Integer.valueOf(i6)) || i6 < 20140701) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            R1.a.a(th, J.class);
            return false;
        }
    }

    public static final void k() {
        if (!R1.a.b(J.class)) {
            try {
                if (!f2008c.compareAndSet(false, true)) {
                    return;
                }
                t1.s.c().execute(new E1.c(8));
            } catch (Throwable th) {
                R1.a.a(th, J.class);
            }
        }
    }

    public final ArrayList a() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            return AbstractC1730i.b(new I(2), new I(4));
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:6:0x0008, B:12:0x0017, B:14:0x003b, B:19:0x004b, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent c(I i6, String str, Collection collection, String str2, boolean z3, EnumC0615e enumC0615e, String str3, String str4, boolean z4, String str5, boolean z6, U1.J j, boolean z7, boolean z8, String str6) {
        boolean z9;
        String str7;
        if (!R1.a.b(this)) {
            try {
                String str8 = "com.facebook.katana.ProxyAuth";
                switch (i6.f2005b) {
                    case 0:
                    case 3:
                        str8 = null;
                        break;
                    case 1:
                        str8 = "com.instagram.platform.AppAuthorizeActivity";
                        break;
                }
                if (str8 != null) {
                    Intent putExtra = new Intent().setClassName(i6.b(), str8).putExtra("client_id", str);
                    G5.i.e("Intent()\n            .se…PP_ID_KEY, applicationId)", putExtra);
                    t1.s sVar = t1.s.f12996a;
                    putExtra.putExtra("facebook_sdk_version", "18.1.3");
                    if (collection != null && !collection.isEmpty()) {
                        z9 = false;
                        if (!z9) {
                            putExtra.putExtra("scope", TextUtils.join(",", collection));
                        }
                        if (!T.y(str2)) {
                            putExtra.putExtra("e2e", str2);
                        }
                        putExtra.putExtra("state", str3);
                        switch (i6.f2005b) {
                            case 1:
                                str7 = "token,signed_request,graph_domain,granted_scopes";
                                break;
                            default:
                                str7 = "id_token,token,signed_request,graph_domain";
                                break;
                        }
                        putExtra.putExtra("response_type", str7);
                        putExtra.putExtra("nonce", str6);
                        putExtra.putExtra("return_scopes", "true");
                        if (z3) {
                            putExtra.putExtra("default_audience", enumC0615e.a());
                        }
                        putExtra.putExtra("legacy_override", t1.s.d());
                        putExtra.putExtra("auth_type", str4);
                        if (z4) {
                            putExtra.putExtra("fail_on_logged_out", true);
                        }
                        putExtra.putExtra("messenger_page_id", str5);
                        putExtra.putExtra("reset_messenger_state", z6);
                        if (z7) {
                            putExtra.putExtra("fx_app", j.toString());
                        }
                        if (z8) {
                            putExtra.putExtra("skip_dedupe", true);
                        }
                        return putExtra;
                    }
                    z9 = true;
                    if (!z9) {
                    }
                    if (!T.y(str2)) {
                    }
                    putExtra.putExtra("state", str3);
                    switch (i6.f2005b) {
                    }
                    putExtra.putExtra("response_type", str7);
                    putExtra.putExtra("nonce", str6);
                    putExtra.putExtra("return_scopes", "true");
                    if (z3) {
                    }
                    putExtra.putExtra("legacy_override", t1.s.d());
                    putExtra.putExtra("auth_type", str4);
                    if (z4) {
                    }
                    putExtra.putExtra("messenger_page_id", str5);
                    putExtra.putExtra("reset_messenger_state", z6);
                    if (z7) {
                    }
                    if (z8) {
                    }
                    return putExtra;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(11:47|48|49|9|10|11|12|13|(4:15|16|17|(2:(3:25|22|23)|26))(1:39)|(1:20)|21)|9|10|11|12|13|(0)(0)|(0)|21) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        android.util.Log.e("M1.J", "Failed to query content resolver.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006f, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[Catch: all -> 0x00ab, TRY_ENTER, TryCatch #4 {all -> 0x00ab, blocks: (B:6:0x0010, B:31:0x00b1, B:32:0x00b4, B:20:0x00a7, B:52:0x004c, B:48:0x002b), top: B:5:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089 A[EXC_TOP_SPLITTER, LOOP:0: B:22:0x0089->B:25:0x008f, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeSet f(I i6) {
        Uri uri;
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfo;
        Cursor cursor2;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = t1.s.a().getContentResolver();
            String[] strArr = {"version"};
            try {
                if (!R1.a.b(this)) {
                    try {
                        Uri parse = Uri.parse("content://" + i6.b() + ".provider.PlatformProvider/versions");
                        G5.i.e("parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)", parse);
                        uri = parse;
                    } catch (Throwable th2) {
                        R1.a.a(th2, this);
                    }
                    providerInfo = t1.s.a().getPackageManager().resolveContentProvider(i6.b().concat(".provider.PlatformProvider"), 0);
                    if (providerInfo == null) {
                        try {
                            try {
                                try {
                                    cursor2 = contentResolver.query(uri, strArr, null, null, null);
                                } catch (IllegalArgumentException unused) {
                                    Log.e("M1.J", "Failed to query content resolver.");
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                    }
                                    if (cursor2 != null) {
                                    }
                                    return treeSet;
                                }
                            } catch (NullPointerException unused2) {
                                Log.e("M1.J", "Failed to query content resolver.");
                                cursor2 = null;
                                if (cursor2 != null) {
                                }
                                if (cursor2 != null) {
                                }
                                return treeSet;
                            }
                        } catch (SecurityException unused3) {
                            Log.e("M1.J", "Failed to query content resolver.");
                            cursor2 = null;
                            if (cursor2 != null) {
                            }
                            if (cursor2 != null) {
                            }
                            return treeSet;
                        }
                        if (cursor2 != null) {
                            while (cursor2.moveToNext()) {
                                try {
                                    treeSet.add(Integer.valueOf(cursor2.getInt(cursor2.getColumnIndex("version"))));
                                } catch (Throwable th3) {
                                    cursor = cursor2;
                                    th = th3;
                                    if (cursor != null) {
                                        cursor.close();
                                        throw th;
                                    }
                                    throw th;
                                }
                            }
                        }
                    } else {
                        cursor2 = null;
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return treeSet;
                }
                providerInfo = t1.s.a().getPackageManager().resolveContentProvider(i6.b().concat(".provider.PlatformProvider"), 0);
                if (providerInfo == null) {
                }
                if (cursor2 != null) {
                }
                return treeSet;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
            uri = null;
        } catch (Throwable th5) {
            R1.a.a(th5, this);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [G2.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [G2.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [G2.l, java.lang.Object] */
    public final G2.l g(List list, int[] iArr) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            k();
            if (list == null) {
                ?? obj = new Object();
                obj.f1110H = -1;
                return obj;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                I i6 = (I) it.next();
                TreeSet treeSet = i6.f2004a;
                int i7 = 0;
                if (treeSet == null || treeSet.isEmpty()) {
                    i6.a(false);
                }
                TreeSet treeSet2 = i6.f2004a;
                if (!R1.a.b(J.class)) {
                    try {
                        i7 = f2009d[0].intValue();
                    } catch (Throwable th) {
                        R1.a.a(th, J.class);
                    }
                }
                int b6 = b(treeSet2, i7, iArr);
                if (b6 != -1) {
                    ?? obj2 = new Object();
                    obj2.f1110H = b6;
                    return obj2;
                }
            }
            ?? obj3 = new Object();
            obj3.f1110H = -1;
            return obj3;
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return null;
        }
    }
}
