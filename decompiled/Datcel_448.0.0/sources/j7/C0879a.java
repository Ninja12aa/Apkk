package j7;

import Z6.r;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import g7.C0774b;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;

/* renamed from: j7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0879a implements FlutterFirebasePlugin, V6.b, d {

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f13419c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f13420d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public r f13421a;

    /* renamed from: b, reason: collision with root package name */
    public Z6.f f13422b;

    public static i b(com.google.firebase.storage.h hVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = hVar.f11022b.iterator();
        while (it.hasNext()) {
            arrayList.add(c((com.google.firebase.storage.n) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = hVar.f11021a.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c((com.google.firebase.storage.n) it2.next()));
        }
        i iVar = new i();
        iVar.f13441a = arrayList;
        iVar.f13442b = hVar.f11023c;
        iVar.f13443c = arrayList2;
        return iVar;
    }

    public static l c(com.google.firebase.storage.n nVar) {
        String authority = nVar.f11046a.getAuthority();
        String path = nVar.f11046a.getPath();
        String a2 = nVar.a();
        l lVar = new l();
        if (authority == null) {
            throw new IllegalStateException("Nonnull field \"bucket\" is null.");
        }
        lVar.f13453a = authority;
        if (path == null) {
            throw new IllegalStateException("Nonnull field \"fullPath\" is null.");
        }
        lVar.f13454b = path;
        if (a2 == null) {
            throw new IllegalStateException("Nonnull field \"name\" is null.");
        }
        lVar.f13455c = a2;
        return lVar;
    }

    public static com.google.firebase.storage.k d(j jVar) {
        D2.p pVar = new D2.p(9);
        pVar.f1425c = new com.google.firebase.storage.k();
        String str = jVar.f13448e;
        if (str != null) {
            ((com.google.firebase.storage.k) pVar.f1425c).f11035d = D2.p.k(str);
        }
        String str2 = jVar.f13444a;
        if (str2 != null) {
            ((com.google.firebase.storage.k) pVar.f1425c).f11041j = D2.p.k(str2);
        }
        String str3 = jVar.f13445b;
        if (str3 != null) {
            ((com.google.firebase.storage.k) pVar.f1425c).f11042k = D2.p.k(str3);
        }
        String str4 = jVar.f13446c;
        if (str4 != null) {
            ((com.google.firebase.storage.k) pVar.f1425c).l = D2.p.k(str4);
        }
        String str5 = jVar.f13447d;
        if (str5 != null) {
            ((com.google.firebase.storage.k) pVar.f1425c).m = D2.p.k(str5);
        }
        Map map = jVar.f13449f;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                pVar.i((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return pVar.b();
    }

    public static com.google.firebase.storage.f e(k kVar) {
        Q4.i g2 = Q4.i.g(kVar.f13450a);
        String str = "gs://" + kVar.f13452c;
        D.a("Null is not a valid value for the Firebase Storage URL.", str != null);
        if (!str.toLowerCase().startsWith("gs://")) {
            throw new IllegalArgumentException("Please use a gs:// URL for your Firebase Storage bucket.");
        }
        try {
            return com.google.firebase.storage.f.c(g2, p8.a.r(str));
        } catch (UnsupportedEncodingException e9) {
            Log.e("FirebaseStorage", "Unable to parse url:".concat(str), e9);
            throw new IllegalArgumentException("The storage Uri could not be parsed.");
        }
    }

    public static HashMap f(com.google.firebase.storage.k kVar) {
        if (kVar == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        String str = kVar.f11032a;
        if (str == null) {
            str = StringUtils.EMPTY;
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        } else {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf != -1) {
                str = str.substring(lastIndexOf + 1);
            }
        }
        if (str != null) {
            String str2 = kVar.f11032a;
            if (str2 == null) {
                str2 = StringUtils.EMPTY;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = null;
            } else {
                int lastIndexOf2 = str2.lastIndexOf(47);
                if (lastIndexOf2 != -1) {
                    str2 = str2.substring(lastIndexOf2 + 1);
                }
            }
            hashMap.put("name", str2);
        }
        String str3 = kVar.f11033b;
        if (str3 != null) {
            hashMap.put("bucket", str3);
        }
        String str4 = kVar.f11034c;
        if (str4 != null) {
            hashMap.put("generation", str4);
        }
        String str5 = kVar.f11036e;
        if (str5 != null) {
            hashMap.put("metadataGeneration", str5);
        }
        String str6 = kVar.f11032a;
        if (str6 == null) {
            str6 = StringUtils.EMPTY;
        }
        hashMap.put("fullPath", str6);
        hashMap.put("size", Long.valueOf(kVar.f11039h));
        hashMap.put("creationTimeMillis", Long.valueOf(p8.a.t(kVar.f11037f)));
        hashMap.put("updatedTimeMillis", Long.valueOf(p8.a.t(kVar.f11038g)));
        String str7 = kVar.f11040i;
        if (str7 != null) {
            hashMap.put("md5Hash", str7);
        }
        Object obj = kVar.f11041j.f1425c;
        if (((String) obj) != null) {
            hashMap.put("cacheControl", (String) obj);
        }
        Object obj2 = kVar.f11042k.f1425c;
        if (((String) obj2) != null) {
            hashMap.put("contentDisposition", (String) obj2);
        }
        Object obj3 = kVar.l.f1425c;
        if (((String) obj3) != null) {
            hashMap.put("contentEncoding", (String) obj3);
        }
        Object obj4 = kVar.m.f1425c;
        if (((String) obj4) != null) {
            hashMap.put("contentLanguage", (String) obj4);
        }
        Object obj5 = kVar.f11035d.f1425c;
        if (((String) obj5) != null) {
            hashMap.put("contentType", (String) obj5);
        }
        HashMap hashMap2 = new HashMap();
        for (String str8 : ((Map) kVar.f11043n.f1425c).keySet()) {
            if ((TextUtils.isEmpty(str8) ? null : (String) ((Map) kVar.f11043n.f1425c).get(str8)) == null) {
                hashMap2.put(str8, StringUtils.EMPTY);
            } else {
                String str9 = TextUtils.isEmpty(str8) ? null : (String) ((Map) kVar.f11043n.f1425c).get(str8);
                Objects.requireNonNull(str9);
                hashMap2.put(str8, str9);
            }
        }
        hashMap.put("customMetadata", hashMap2);
        return hashMap;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Z4.d(18, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final void g(String str, C0774b c0774b) {
        Z6.j jVar = new Z6.j(this.f13422b, U4.e.h("plugins.flutter.io/firebase_storage/taskEvent/", str));
        jVar.a(c0774b);
        f13419c.put(str, jVar);
        f13420d.put(str, c0774b);
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(Q4.i iVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f7.e(5, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final synchronized void h() {
        try {
            Iterator it = new ArrayList(f13419c.keySet()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                HashMap hashMap = f13419c;
                Z6.j jVar = (Z6.j) hashMap.get(str);
                if (jVar != null) {
                    jVar.a(null);
                }
                hashMap.remove(str);
            }
            Iterator it2 = new ArrayList(f13420d.keySet()).iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                HashMap hashMap2 = f13420d;
                Z6.i iVar = (Z6.i) hashMap2.get(str2);
                if (iVar != null) {
                    iVar.a();
                }
                hashMap2.remove(str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Z6.f fVar = aVar.f7108c;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_storage", this);
        this.f13421a = new r(fVar, "plugins.flutter.io/firebase_storage");
        d.a(fVar, this);
        this.f13422b = fVar;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        C0880b.a();
        this.f13421a.b(null);
        d.a(this.f13422b, null);
        this.f13421a = null;
        this.f13422b = null;
        h();
    }
}
