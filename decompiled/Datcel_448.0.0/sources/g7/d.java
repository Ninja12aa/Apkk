package g7;

import B2.v;
import C0.C0010c;
import I.RunnableC0054c;
import J5.C0129g;
import L0.w;
import Q4.l;
import Z6.f;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import b5.C0445b;
import b5.g;
import b5.i;
import b5.m;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import g5.C0759b;
import g5.C0762e;
import g5.C0764g;
import g5.C0771n;
import g5.RunnableC0767j;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import j5.AbstractC0873k;
import j5.AbstractC0876n;
import j5.AbstractC0877o;
import j5.C0870h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import k5.AbstractC0915b;
import l5.h;
import o5.j;
import o5.k;
import o5.n;
import o5.s;
import o5.t;
import o5.u;
import o5.x;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public class d implements FlutterFirebasePlugin, V6.b, p {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f12297e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public int f12298a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f12299b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public r f12300c;

    /* renamed from: d, reason: collision with root package name */
    public f f12301d;

    public static i b(Map map) {
        i iVar;
        i c3;
        String str = (String) map.get("appName");
        if (str == null) {
            str = "[DEFAULT]";
        }
        String str2 = (String) map.get("databaseURL");
        if (str2 == null) {
            str2 = StringUtils.EMPTY;
        }
        String concat = str.concat(str2);
        HashMap hashMap = f12297e;
        synchronized (hashMap) {
            iVar = (i) hashMap.get(concat);
        }
        if (iVar != null) {
            return iVar;
        }
        Q4.i g2 = Q4.i.g(str);
        if (str2.isEmpty()) {
            g2.b();
            l lVar = g2.f5450c;
            String str3 = lVar.f5460c;
            if (str3 == null) {
                g2.b();
                if (lVar.f5464g == null) {
                    throw new b5.d("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
                }
                StringBuilder sb = new StringBuilder("https://");
                g2.b();
                str3 = v.n(sb, lVar.f5464g, "-default-rtdb.firebaseio.com");
            }
            c3 = i.c(g2, str3);
        } else {
            c3 = i.c(g2, str2);
        }
        Boolean bool = (Boolean) map.get("loggingEnabled");
        Boolean bool2 = (Boolean) map.get("persistenceEnabled");
        String str4 = (String) map.get("emulatorHost");
        Integer num = (Integer) map.get("emulatorPort");
        Object obj = map.get("cacheSizeBytes");
        if (bool != null) {
            try {
                int i9 = bool.booleanValue() ? 1 : 5;
                synchronized (c3) {
                    c3.a("setLogLevel");
                    c3.f9440b.e(i9);
                }
            } catch (b5.d e9) {
                String message = e9.getMessage();
                if (message == null) {
                    throw e9;
                }
                if (!message.contains("must be made before any other usage of FirebaseDatabase")) {
                    throw e9;
                }
            }
        }
        if (str4 != null && num != null) {
            int intValue = num.intValue();
            if (c3.f9442d != null) {
                throw new IllegalStateException("Cannot call useEmulator() after instance has already been initialized.");
            }
            c3.f9441c = new w(str4, intValue);
        }
        if (bool2 != null) {
            boolean booleanValue = bool2.booleanValue();
            synchronized (c3) {
                c3.a("setPersistenceEnabled");
                C0762e c0762e = c3.f9440b;
                synchronized (c0762e) {
                    c0762e.a();
                    c0762e.f12186i = booleanValue;
                }
            }
        }
        if (obj != null) {
            if (obj instanceof Long) {
                c3.d(((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                c3.d(((Integer) obj).intValue());
            }
        }
        HashMap hashMap2 = f12297e;
        synchronized (hashMap2) {
            try {
                if (((i) hashMap2.get(concat)) == null) {
                    hashMap2.put(concat, c3);
                }
            } finally {
            }
        }
        return c3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0021, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0010c c(Map map) {
        boolean z8;
        boolean z9;
        boolean z10;
        C0010c c0010c;
        C0010c c0010c2;
        C0010c c0010c3;
        C0010c d4 = d(map);
        Object obj = map.get("modifiers");
        Objects.requireNonNull(obj);
        List<Map> list = (List) obj;
        if (list.isEmpty()) {
            return d4;
        }
        for (Map map2 : list) {
            Object obj2 = map2.get("type");
            Objects.requireNonNull(obj2);
            String str = (String) obj2;
            n nVar = n.f14688a;
            switch (str.hashCode()) {
                case -1349119146:
                    if (str.equals("cursor")) {
                        z8 = false;
                        break;
                    }
                    z8 = -1;
                    break;
                case -1207110587:
                    if (str.equals("orderBy")) {
                        z8 = true;
                        break;
                    }
                    z8 = -1;
                    break;
                case 102976443:
                    if (str.equals("limit")) {
                        z8 = 2;
                        break;
                    }
                    z8 = -1;
                    break;
                default:
                    z8 = -1;
                    break;
            }
            switch (z8) {
                case false:
                    Object obj3 = map2.get("name");
                    Objects.requireNonNull(obj3);
                    String str2 = (String) obj3;
                    switch (str2.hashCode()) {
                        case -1897186251:
                            if (str2.equals("startAt")) {
                                z9 = false;
                                break;
                            }
                            z9 = -1;
                            break;
                        case -1601257830:
                            if (str2.equals("startAfter")) {
                                z9 = true;
                                break;
                            }
                            z9 = -1;
                            break;
                        case 96650862:
                            if (str2.equals("endAt")) {
                                z9 = 2;
                                break;
                            }
                            z9 = -1;
                            break;
                        case 1108304954:
                            if (str2.equals("endBefore")) {
                                z9 = 3;
                                break;
                            }
                            z9 = -1;
                            break;
                        default:
                            z9 = -1;
                            break;
                    }
                    switch (z9) {
                        case false:
                            Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                            String str3 = (String) map2.get(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                            if (obj4 instanceof Boolean) {
                                if (str3 == null) {
                                    Boolean bool = (Boolean) obj4;
                                    bool.booleanValue();
                                    d4.getClass();
                                    d4 = d4.t(null, new o5.a(bool, k.f14683e));
                                    break;
                                } else {
                                    Boolean bool2 = (Boolean) obj4;
                                    bool2.getClass();
                                    d4.getClass();
                                    d4 = d4.t(str3, new o5.a(bool2, k.f14683e));
                                    break;
                                }
                            } else if (obj4 instanceof Number) {
                                if (str3 == null) {
                                    double doubleValue = ((Number) obj4).doubleValue();
                                    d4.getClass();
                                    d4 = d4.t(null, new j(Double.valueOf(doubleValue), k.f14683e));
                                    break;
                                } else {
                                    double doubleValue2 = ((Number) obj4).doubleValue();
                                    d4.getClass();
                                    d4 = d4.t(str3, new j(Double.valueOf(doubleValue2), k.f14683e));
                                    break;
                                }
                            } else if (str3 == null) {
                                d4 = d4.s((String) obj4, null);
                                break;
                            } else {
                                d4 = d4.s((String) obj4, str3);
                                break;
                            }
                        case true:
                            Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                            String str4 = (String) map2.get(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                            if (obj5 instanceof Boolean) {
                                if (str4 == null) {
                                    Boolean bool3 = (Boolean) obj5;
                                    bool3.booleanValue();
                                    d4.getClass();
                                    d4 = d4.t("[MAX_KEY]", new o5.a(bool3, k.f14683e));
                                    break;
                                } else {
                                    Boolean bool4 = (Boolean) obj5;
                                    bool4.getClass();
                                    d4.getClass();
                                    d4 = d4.t(AbstractC0873k.b(str4), new o5.a(bool4, k.f14683e));
                                    break;
                                }
                            } else if (obj5 instanceof Number) {
                                if (str4 == null) {
                                    double doubleValue3 = ((Number) obj5).doubleValue();
                                    d4.getClass();
                                    d4 = d4.t("[MAX_KEY]", new j(Double.valueOf(doubleValue3), k.f14683e));
                                    break;
                                } else {
                                    double doubleValue4 = ((Number) obj5).doubleValue();
                                    d4.getClass();
                                    d4 = d4.t(AbstractC0873k.b(str4), new j(Double.valueOf(doubleValue4), k.f14683e));
                                    break;
                                }
                            } else if (str4 == null) {
                                String str5 = (String) obj5;
                                if (str5 == null || !((h) d4.f821d).f14187g.equals(nVar)) {
                                    d4 = d4.s(str5, "[MAX_KEY]");
                                    break;
                                } else {
                                    d4 = d4.s(AbstractC0873k.b(str5), null);
                                    break;
                                }
                            } else {
                                String str6 = (String) obj5;
                                if (str6 == null) {
                                    d4.getClass();
                                } else if (((h) d4.f821d).f14187g.equals(nVar)) {
                                    str6 = AbstractC0873k.b(str6);
                                }
                                s wVar = str6 != null ? new o5.w(str6, k.f14683e) : k.f14683e;
                                d4.getClass();
                                d4 = d4.t(AbstractC0873k.b(str4), wVar);
                                break;
                            }
                            break;
                        case true:
                            Object obj6 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                            String str7 = (String) map2.get(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                            if (obj6 instanceof Boolean) {
                                if (str7 == null) {
                                    Boolean bool5 = (Boolean) obj6;
                                    bool5.booleanValue();
                                    d4.getClass();
                                    d4 = d4.g(null, new o5.a(bool5, k.f14683e));
                                    break;
                                } else {
                                    Boolean bool6 = (Boolean) obj6;
                                    bool6.getClass();
                                    d4.getClass();
                                    d4 = d4.g(str7, new o5.a(bool6, k.f14683e));
                                    break;
                                }
                            } else if (obj6 instanceof Number) {
                                if (str7 == null) {
                                    double doubleValue5 = ((Number) obj6).doubleValue();
                                    d4.getClass();
                                    d4 = d4.g(null, new j(Double.valueOf(doubleValue5), k.f14683e));
                                    break;
                                } else {
                                    double doubleValue6 = ((Number) obj6).doubleValue();
                                    d4.getClass();
                                    d4 = d4.g(str7, new j(Double.valueOf(doubleValue6), k.f14683e));
                                    break;
                                }
                            } else if (str7 == null) {
                                d4 = d4.f((String) obj6, null);
                                break;
                            } else {
                                d4 = d4.f((String) obj6, str7);
                                break;
                            }
                        case true:
                            Object obj7 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                            String str8 = (String) map2.get(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                            if (obj7 instanceof Boolean) {
                                if (str8 == null) {
                                    Boolean bool7 = (Boolean) obj7;
                                    bool7.booleanValue();
                                    d4.getClass();
                                    d4 = d4.g("[MIN_NAME]", new o5.a(bool7, k.f14683e));
                                    break;
                                } else {
                                    Boolean bool8 = (Boolean) obj7;
                                    bool8.getClass();
                                    d4.getClass();
                                    d4 = d4.g(AbstractC0873k.a(str8), new o5.a(bool8, k.f14683e));
                                    break;
                                }
                            } else if (obj7 instanceof Number) {
                                if (str8 == null) {
                                    double doubleValue7 = ((Number) obj7).doubleValue();
                                    d4.getClass();
                                    d4 = d4.g("[MIN_NAME]", new j(Double.valueOf(doubleValue7), k.f14683e));
                                    break;
                                } else {
                                    double doubleValue8 = ((Number) obj7).doubleValue();
                                    d4.getClass();
                                    d4 = d4.g(AbstractC0873k.a(str8), new j(Double.valueOf(doubleValue8), k.f14683e));
                                    break;
                                }
                            } else if (str8 == null) {
                                String str9 = (String) obj7;
                                if (str9 == null || !((h) d4.f821d).f14187g.equals(nVar)) {
                                    d4 = d4.f(str9, "[MIN_NAME]");
                                    break;
                                } else {
                                    d4 = d4.f(AbstractC0873k.a(str9), null);
                                    break;
                                }
                            } else {
                                String str10 = (String) obj7;
                                if (str10 == null) {
                                    d4.getClass();
                                } else if (((h) d4.f821d).f14187g.equals(nVar)) {
                                    str10 = AbstractC0873k.a(str10);
                                }
                                s wVar2 = str10 != null ? new o5.w(str10, k.f14683e) : k.f14683e;
                                d4.getClass();
                                d4 = d4.g(AbstractC0873k.a(str8), wVar2);
                                break;
                            }
                    }
                case true:
                    Object obj8 = map2.get("name");
                    Objects.requireNonNull(obj8);
                    String str11 = (String) obj8;
                    switch (str11.hashCode()) {
                        case -626148087:
                            if (str11.equals("orderByPriority")) {
                                z10 = false;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 729747418:
                            if (str11.equals("orderByKey")) {
                                z10 = true;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 1200288727:
                            if (str11.equals("orderByChild")) {
                                z10 = 2;
                                break;
                            }
                            z10 = -1;
                            break;
                        case 1217630252:
                            if (str11.equals("orderByValue")) {
                                z10 = 3;
                                break;
                            }
                            z10 = -1;
                            break;
                        default:
                            z10 = -1;
                            break;
                    }
                    switch (z10) {
                        case false:
                            d4.v();
                            u uVar = u.f14698a;
                            h a2 = ((h) d4.f821d).a();
                            a2.f14187g = uVar;
                            C0010c.x(a2);
                            c0010c = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a2, true);
                            d4 = c0010c;
                            break;
                        case true:
                            d4.v();
                            h a4 = ((h) d4.f821d).a();
                            a4.f14187g = nVar;
                            C0010c.x(a4);
                            c0010c2 = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a4, true);
                            d4 = c0010c2;
                            break;
                        case true:
                            Object obj9 = map2.get("path");
                            Objects.requireNonNull(obj9);
                            String str12 = (String) obj9;
                            d4.getClass();
                            if (str12.equals("$key") || str12.equals(".key")) {
                                throw new IllegalArgumentException(v.k("Can't use '", str12, "' as path, please use orderByKey() instead!"));
                            }
                            if (str12.equals("$priority") || str12.equals(".priority")) {
                                throw new IllegalArgumentException(v.k("Can't use '", str12, "' as path, please use orderByPriority() instead!"));
                            }
                            if (str12.equals("$value") || str12.equals(".value")) {
                                throw new IllegalArgumentException(v.k("Can't use '", str12, "' as path, please use orderByValue() instead!"));
                            }
                            AbstractC0877o.c(str12);
                            d4.v();
                            C0764g c0764g = new C0764g(str12);
                            if (c0764g.size() == 0) {
                                throw new IllegalArgumentException("Can't use empty path, use orderByValue() instead!");
                            }
                            t tVar = new t(c0764g);
                            h a6 = ((h) d4.f821d).a();
                            a6.f14187g = tVar;
                            c0010c2 = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a6, true);
                            d4 = c0010c2;
                            break;
                            break;
                        case true:
                            d4.v();
                            x xVar = x.f14703a;
                            h a9 = ((h) d4.f821d).a();
                            a9.f14187g = xVar;
                            c0010c = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a9, true);
                            d4 = c0010c;
                            break;
                    }
                case true:
                    Object obj10 = map2.get("name");
                    Objects.requireNonNull(obj10);
                    String str13 = (String) obj10;
                    Object obj11 = map2.get("limit");
                    Objects.requireNonNull(obj11);
                    Integer num = (Integer) obj11;
                    int intValue = num.intValue();
                    if ("limitToFirst".equals(str13)) {
                        if (intValue <= 0) {
                            d4.getClass();
                            throw new IllegalArgumentException("Limit must be a positive integer!");
                        }
                        h hVar = (h) d4.f821d;
                        if (hVar.d()) {
                            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
                        }
                        h a10 = hVar.a();
                        a10.f14181a = num;
                        a10.f14182b = 1;
                        c0010c3 = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a10, d4.f818a);
                    } else if (!"limitToLast".equals(str13)) {
                        continue;
                    } else {
                        if (intValue <= 0) {
                            d4.getClass();
                            throw new IllegalArgumentException("Limit must be a positive integer!");
                        }
                        h hVar2 = (h) d4.f821d;
                        if (hVar2.d()) {
                            throw new IllegalArgumentException("Can't call limitToLast on query with previously set limit!");
                        }
                        h a11 = hVar2.a();
                        a11.f14181a = num;
                        a11.f14182b = 2;
                        c0010c3 = new C0010c((C0771n) d4.f819b, (C0764g) d4.f820c, a11, d4.f818a);
                    }
                    d4 = c0010c3;
                    break;
            }
        }
        return d4;
    }

    public static g d(Map map) {
        i b9 = b(map);
        Object obj = map.get("path");
        Objects.requireNonNull(obj);
        String str = (String) obj;
        b9.b();
        AbstractC0877o.d(str);
        return new g(b9.f9442d, new C0764g(str));
    }

    public final void a() {
        HashMap hashMap = this.f12299b;
        for (Z6.j jVar : hashMap.keySet()) {
            Z6.i iVar = (Z6.i) hashMap.get(jVar);
            if (iVar != null) {
                iVar.a();
                jVar.a(null);
            }
        }
        hashMap.clear();
        f12297e.clear();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new Z4.d(14, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(Q4.i iVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new f7.e(1, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        f fVar = aVar.f7108c;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_database", this);
        this.f12301d = fVar;
        r rVar = new r(fVar, "plugins.flutter.io/firebase_database");
        this.f12300c = rVar;
        rVar.b(this);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f12300c.b(null);
        a();
    }

    @Override // Z6.p
    public final void onMethodCall(o oVar, q qVar) {
        final int i9;
        final int i10;
        final int i11;
        final int i12;
        final int i13;
        final int i14;
        final int i15;
        final int i16;
        final int i17;
        final int i18;
        final int i19;
        final Map map;
        Task task;
        i9 = 14;
        i10 = 13;
        i11 = 10;
        i12 = 8;
        i13 = 7;
        i14 = 6;
        i15 = 4;
        i16 = 3;
        i17 = 1;
        i18 = 0;
        i19 = 2;
        map = (Map) oVar.f8215b;
        String str = oVar.f8214a;
        str.getClass();
        switch (str) {
            case "DatabaseReference#runTransaction":
                final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                final int i20 = 11;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i21 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                        Map map2 = map;
                        switch (i20) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource2.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource2.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i22 = dVar.f12298a;
                                    dVar.f12298a = 1 + i22;
                                    sb.append(i22);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource2.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource2.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i21));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource2.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource2.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource2.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource3, c0771n2, 4));
                                    taskCompletionSource2.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource3.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource2.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource2.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource2.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource2.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource2.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource2.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource2.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource2.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource2.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource2.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource2.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource.getTask();
                break;
            case "DatabaseReference#setPriority":
                final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                final int i21 = 5;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource2;
                        Map map2 = map;
                        switch (i21) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i22 = dVar.f12298a;
                                    dVar.f12298a = 1 + i22;
                                    sb.append(i22);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource3, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource3.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource2.getTask();
                break;
            case "FirebaseDatabase#purgeOutstandingWrites":
                final TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
                final int i22 = 9;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource3;
                        Map map2 = map;
                        switch (i22) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource3.getTask();
                break;
            case "DatabaseReference#setWithPriority":
                final TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
                final int i23 = 12;
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource4;
                        Map map2 = map;
                        switch (i23) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource4.getTask();
                break;
            case "DatabaseReference#update":
                final TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource5;
                        Map map2 = map;
                        switch (i13) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource5.getTask();
                break;
            case "FirebaseDatabase#goOffline":
                final TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource6;
                        Map map2 = map;
                        switch (i16) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource6.getTask();
                break;
            case "OnDisconnect#set":
                final TaskCompletionSource taskCompletionSource7 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource7;
                        Map map2 = map;
                        switch (i9) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource7.getTask();
                break;
            case "OnDisconnect#cancel":
                final TaskCompletionSource taskCompletionSource8 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource8;
                        Map map2 = map;
                        switch (i18) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource8.getTask();
                break;
            case "Query#get":
                final TaskCompletionSource taskCompletionSource9 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource9;
                        Map map2 = map;
                        switch (i14) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource9.getTask();
                break;
            case "Query#keepSynced":
                final TaskCompletionSource taskCompletionSource10 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource10;
                        Map map2 = map;
                        switch (i17) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource10.getTask();
                break;
            case "OnDisconnect#update":
                final TaskCompletionSource taskCompletionSource11 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource11;
                        Map map2 = map;
                        switch (i12) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource11.getTask();
                break;
            case "DatabaseReference#set":
                final TaskCompletionSource taskCompletionSource12 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource12;
                        Map map2 = map;
                        switch (i15) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource12.getTask();
                break;
            case "OnDisconnect#setWithPriority":
                final TaskCompletionSource taskCompletionSource13 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource13;
                        Map map2 = map;
                        switch (i11) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource13.getTask();
                break;
            case "FirebaseDatabase#goOnline":
                final TaskCompletionSource taskCompletionSource14 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource14;
                        Map map2 = map;
                        switch (i10) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource14.getTask();
                break;
            case "Query#observe":
                final TaskCompletionSource taskCompletionSource15 = new TaskCompletionSource();
                FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable(this) { // from class: g7.c

                    /* renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ d f12294b;

                    {
                        this.f12294b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Task T2;
                        int i212 = 1;
                        d dVar = this.f12294b;
                        TaskCompletionSource taskCompletionSource22 = taskCompletionSource15;
                        Map map2 = map;
                        switch (i19) {
                            case 0:
                                HashMap hashMap = d.f12297e;
                                dVar.getClass();
                                try {
                                    m z8 = d.d(map2).z();
                                    C0870h h9 = AbstractC0876n.h();
                                    ((C0771n) z8.f9451b).q(new RunnableC0054c(16, z8, h9, false));
                                    Tasks.await((Task) h9.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e9) {
                                    taskCompletionSource22.setException(e9);
                                    return;
                                }
                            case 1:
                                HashMap hashMap2 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c3 = d.c(map2);
                                    Object obj = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj);
                                    boolean booleanValue = ((Boolean) obj).booleanValue();
                                    C0764g c0764g = (C0764g) c3.f820c;
                                    if (!c0764g.isEmpty() && c0764g.z().equals(o5.c.f14663e)) {
                                        throw new b5.d("Can't call keepSynced() on .info paths.");
                                    }
                                    ((C0771n) c3.f819b).q(new b5.p(c3, booleanValue));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e10) {
                                    taskCompletionSource22.setException(e10);
                                    return;
                                }
                            case 2:
                                HashMap hashMap3 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c9 = d.c(map2);
                                    String str2 = (String) map2.get("eventChannelNamePrefix");
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("#");
                                    int i222 = dVar.f12298a;
                                    dVar.f12298a = 1 + i222;
                                    sb.append(i222);
                                    String sb2 = sb.toString();
                                    Z6.j jVar = new Z6.j(dVar.f12301d, sb2);
                                    C0774b c0774b = new C0774b(c9, new e3.g(jVar, 4));
                                    jVar.a(c0774b);
                                    dVar.f12299b.put(jVar, c0774b);
                                    taskCompletionSource22.setResult(sb2);
                                    return;
                                } catch (Exception e11) {
                                    taskCompletionSource22.setException(e11);
                                    return;
                                }
                            case 3:
                                HashMap hashMap4 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b9 = d.b(map2);
                                    b9.b();
                                    C0771n c0771n = b9.f9442d;
                                    g5.p pVar = g5.p.f12244b;
                                    c0771n.q(new RunnableC0767j(c0771n, i212));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e12) {
                                    taskCompletionSource22.setException(e12);
                                    return;
                                }
                            case 4:
                                HashMap hashMap5 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d4 = d.d(map2);
                                    Tasks.await(d4.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d4.f820c, null)));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e13) {
                                    taskCompletionSource22.setException(e13);
                                    return;
                                }
                            case 5:
                                HashMap hashMap6 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d7 = d.d(map2);
                                    Object obj2 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    C0764g c0764g2 = (C0764g) d7.f820c;
                                    s u6 = AbstractC1198l.u(c0764g2, obj2);
                                    AbstractC0877o.f(c0764g2);
                                    C0870h h10 = AbstractC0876n.h();
                                    ((C0771n) d7.f819b).q(new b5.e(d7, u6, h10, 1));
                                    Tasks.await((Task) h10.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e14) {
                                    taskCompletionSource22.setException(e14);
                                    return;
                                }
                            case 6:
                                HashMap hashMap7 = d.f12297e;
                                dVar.getClass();
                                try {
                                    C0010c c10 = d.c(map2);
                                    C0771n c0771n2 = (C0771n) c10.f819b;
                                    c0771n2.getClass();
                                    TaskCompletionSource taskCompletionSource32 = new TaskCompletionSource();
                                    c0771n2.q(new D6.n(c0771n2, c10, taskCompletionSource32, c0771n2, 4));
                                    taskCompletionSource22.setResult(new P6.f((C0445b) Tasks.await(taskCompletionSource32.getTask())).f5346a);
                                    return;
                                } catch (Exception e15) {
                                    taskCompletionSource22.setException(e15);
                                    return;
                                }
                            case 7:
                                HashMap hashMap8 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d9 = d.d(map2);
                                    Object obj3 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj3);
                                    Object a2 = AbstractC0915b.a((Map) obj3);
                                    AbstractC0876n.c(a2 instanceof Map);
                                    Map map3 = (Map) a2;
                                    C0759b y8 = C0759b.y(AbstractC0877o.a((C0764g) d9.f820c, map3));
                                    C0870h h11 = AbstractC0876n.h();
                                    ((C0771n) d9.f819b).q(new D6.n(d9, y8, h11, map3, 1));
                                    Tasks.await((Task) h11.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e16) {
                                    taskCompletionSource22.setException(e16);
                                    return;
                                }
                            case 8:
                                HashMap hashMap9 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d10 = d.d(map2);
                                    Object obj4 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Objects.requireNonNull(obj4);
                                    Map map4 = (Map) obj4;
                                    m z9 = d10.z();
                                    TreeMap a4 = AbstractC0877o.a((C0764g) z9.f9452c, map4);
                                    C0870h h12 = AbstractC0876n.h();
                                    ((C0771n) z9.f9451b).q(new D6.n(z9, a4, h12, map4, 2));
                                    Tasks.await((Task) h12.f13395a);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e17) {
                                    taskCompletionSource22.setException(e17);
                                    return;
                                }
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                HashMap hashMap10 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b10 = d.b(map2);
                                    b10.b();
                                    b10.f9442d.q(new C6.c(b10, 12));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e18) {
                                    taskCompletionSource22.setException(e18);
                                    return;
                                }
                            case 10:
                                HashMap hashMap11 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Object obj5 = map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                                    Object obj6 = map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR);
                                    m z10 = d.d(map2).z();
                                    if (obj6 instanceof Double) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, Double.valueOf(((Number) obj6).doubleValue())));
                                    } else if (obj6 instanceof String) {
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, (String) obj6));
                                    } else {
                                        if (obj6 != null) {
                                            throw new Exception("Invalid priority value for OnDisconnect.setWithPriority");
                                        }
                                        T2 = z10.T(obj5, AbstractC1198l.u((C0764g) z10.f9452c, null));
                                    }
                                    Tasks.await(T2);
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e19) {
                                    taskCompletionSource22.setException(e19);
                                    return;
                                }
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                HashMap hashMap12 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d11 = d.d(map2);
                                    Object obj7 = map2.get("transactionKey");
                                    Objects.requireNonNull(obj7);
                                    int intValue = ((Integer) obj7).intValue();
                                    Object obj8 = map2.get("transactionApplyLocally");
                                    Objects.requireNonNull(obj8);
                                    boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                                    r rVar = dVar.f12300c;
                                    D0.k kVar = new D0.k();
                                    kVar.f1285b = rVar;
                                    kVar.f1284a = intValue;
                                    kVar.f1286c = new TaskCompletionSource();
                                    AbstractC0877o.f((C0764g) d11.f820c);
                                    ((C0771n) d11.f819b).q(new b5.f(d11, kVar, booleanValue2));
                                    taskCompletionSource22.setResult((Map) Tasks.await(((TaskCompletionSource) kVar.f1286c).getTask()));
                                    return;
                                } catch (Exception e20) {
                                    taskCompletionSource22.setException(e20);
                                    return;
                                }
                            case 12:
                                HashMap hashMap13 = d.f12297e;
                                dVar.getClass();
                                try {
                                    g d12 = d.d(map2);
                                    Tasks.await(d12.A(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), AbstractC1198l.u((C0764g) d12.f820c, map2.get(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR))));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e21) {
                                    taskCompletionSource22.setException(e21);
                                    return;
                                }
                            case 13:
                                HashMap hashMap14 = d.f12297e;
                                dVar.getClass();
                                try {
                                    i b11 = d.b(map2);
                                    b11.b();
                                    C0771n c0771n3 = b11.f9442d;
                                    g5.p pVar2 = g5.p.f12244b;
                                    c0771n3.q(new RunnableC0767j(c0771n3, 2));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e22) {
                                    taskCompletionSource22.setException(e22);
                                    return;
                                }
                            default:
                                HashMap hashMap15 = d.f12297e;
                                dVar.getClass();
                                try {
                                    Tasks.await(d.d(map2).z().T(map2.get(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR), k.f14683e));
                                    taskCompletionSource22.setResult(null);
                                    return;
                                } catch (Exception e23) {
                                    taskCompletionSource22.setException(e23);
                                    return;
                                }
                        }
                    }
                });
                task = taskCompletionSource15.getTask();
                break;
            default:
                ((Y6.i) qVar).b();
                return;
        }
        task.addOnCompleteListener(new C0129g(i19, (Y6.i) qVar, oVar));
    }
}
