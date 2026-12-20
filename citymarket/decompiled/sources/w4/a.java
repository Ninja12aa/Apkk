package w4;

import android.os.Build;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import n9.u;
import o9.n;
import u3.g0;

/* loaded from: classes.dex */
public final class a extends HashMap {

    /* renamed from: a, reason: collision with root package name */
    public static final a f35432a;

    /* renamed from: w4.a$a, reason: collision with other inner class name */
    public static final class C0313a extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final C0313a f35433c = new C0313a();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private C0313a() {
            super("Bluetooth", r0, null);
            List c10;
            List a10;
            c10 = n.c();
            c10.add("android.permission.BLUETOOTH");
            c10.add("android.permission.BLUETOOTH_ADMIN");
            if (Build.VERSION.SDK_INT >= 31) {
                c10.add("android.permission.BLUETOOTH_CONNECT");
            }
            u uVar = u.f31761a;
            a10 = n.a(c10);
        }
    }

    public static final class b extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final b f35434c = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private b() {
            super("Calendar", r0, null);
            List c10;
            List a10;
            c10 = n.c();
            c10.add("android.permission.READ_CALENDAR");
            c10.add("android.permission.WRITE_CALENDAR");
            u uVar = u.f31761a;
            a10 = n.a(c10);
        }
    }

    public static final class c extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final c f35435c = new c();

        private c() {
            super("Camera", n.d("android.permission.CAMERA"), null);
        }
    }

    public static final class d extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final d f35436c = new d();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private d() {
            super("Contacts", r0, null);
            List c10;
            List a10;
            c10 = n.c();
            c10.add("android.permission.READ_CONTACTS");
            c10.add("android.permission.WRITE_CONTACTS");
            u uVar = u.f31761a;
            a10 = n.a(c10);
        }
    }

    public static final class e extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final e f35437c = new e();

        private e() {
            super("LocationAlways", n.d("android.permission.ACCESS_BACKGROUND_LOCATION"), null);
        }
    }

    public static final class f extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final f f35438c = new f();

        private f() {
            super("LocationBackground", n.d("android.permission.ACCESS_BACKGROUND_LOCATION"), null);
        }
    }

    public static final class g extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final g f35439c = new g();

        private g() {
            super("LocationCoarse", n.d("android.permission.ACCESS_COARSE_LOCATION"), null);
        }
    }

    public static final class h extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final h f35440c = new h();

        private h() {
            super("LocationFine", n.d("android.permission.ACCESS_FINE_LOCATION"), null);
        }
    }

    public static final class i extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final i f35441c = new i();

        private i() {
            super("Microphone", n.d("android.permission.RECORD_AUDIO"), null);
        }
    }

    public static final class j extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final j f35442c = new j();

        private j() {
            super("Notifications", n.d("android.permission.POST_NOTIFICATIONS"), null);
        }
    }

    public static abstract class k {

        /* renamed from: a, reason: collision with root package name */
        private final String f35443a;

        /* renamed from: b, reason: collision with root package name */
        private final List f35444b;

        private k(String str, List list) {
            this.f35443a = str;
            this.f35444b = list;
        }

        public final String a() {
            return this.f35443a;
        }

        public final List b() {
            return this.f35444b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!aa.k.a(getClass(), obj != null ? obj.getClass() : null)) {
                return false;
            }
            aa.k.d(obj, "null cannot be cast to non-null type com.genexus.android.core.permissions.Permissions.Permission");
            return aa.k.a(this.f35443a, ((k) obj).f35443a);
        }

        public int hashCode() {
            return (this.f35443a.hashCode() * 31) + this.f35444b.hashCode();
        }

        public /* synthetic */ k(String str, List list, aa.g gVar) {
            this(str, list);
        }
    }

    public static final class l extends k {

        /* renamed from: c, reason: collision with root package name */
        public static final l f35445c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private l() {
            super("Storage", r0, null);
            List c10;
            List a10;
            c10 = n.c();
            c10.add("android.permission.READ_EXTERNAL_STORAGE");
            c10.add("android.permission.WRITE_EXTERNAL_STORAGE");
            u uVar = u.f31761a;
            a10 = n.a(c10);
        }
    }

    static {
        a aVar = new a();
        f35432a = aVar;
        aVar.a(C0313a.f35433c);
        aVar.a(b.f35434c);
        aVar.a(c.f35435c);
        aVar.a(d.f35436c);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            aVar.a(e.f35437c);
            aVar.a(f.f35438c);
        }
        aVar.a(g.f35439c);
        aVar.a(h.f35440c);
        aVar.a(i.f35441c);
        if (i10 >= 33) {
            aVar.a(j.f35442c);
        }
        aVar.a(l.f35445c);
    }

    private a() {
    }

    private final void a(k kVar) {
        put(kVar.a(), kVar);
    }

    public /* bridge */ boolean b(String str) {
        return super.containsKey(str);
    }

    public /* bridge */ boolean c(k kVar) {
        return super.containsValue(kVar);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return b((String) obj);
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof k) {
            return c((k) obj);
        }
        return false;
    }

    public k d(String str) {
        aa.k.f(str, "key");
        if (str.length() == 0) {
            return null;
        }
        k kVar = (k) super.get(str);
        if (kVar == null) {
            g0.f34465j.c("Permission request for '" + str + "' not supported");
            return null;
        }
        if ((aa.k.a(kVar, e.f35437c) || aa.k.a(kVar, f.f35438c)) && Build.VERSION.SDK_INT >= 29) {
            g0.f34465j.g("Tried to add Background Location permission in API <= 29");
        }
        if (aa.k.a(kVar, j.f35442c) && Build.VERSION.SDK_INT >= 33) {
            g0.f34465j.g("Tried to add Notifications permission in API < 33");
        }
        return kVar;
    }

    public /* bridge */ Set e() {
        return super.entrySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        return e();
    }

    public /* bridge */ Set f() {
        return super.keySet();
    }

    public /* bridge */ k g(String str, k kVar) {
        return (k) super.getOrDefault(str, kVar);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof String) {
            return d((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof String) ? obj2 : g((String) obj, (k) obj2);
    }

    public /* bridge */ int h() {
        return super.size();
    }

    public /* bridge */ Collection i() {
        return super.values();
    }

    public /* bridge */ k j(String str) {
        return (k) super.remove(str);
    }

    public /* bridge */ boolean k(String str, k kVar) {
        return super.remove(str, kVar);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        return f();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj instanceof String) {
            return j((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return h();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        return i();
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof k)) {
            return k((String) obj, (k) obj2);
        }
        return false;
    }
}
