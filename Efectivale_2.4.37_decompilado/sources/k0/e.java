package k0;

import android.text.TextUtils;
import androidx.work.Operation;
import androidx.work.i;
import androidx.work.n;
import androidx.work.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends n {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13139j = i.f("WorkContinuationImpl");

    /* renamed from: a, reason: collision with root package name */
    private final g f13140a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13141b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.work.e f13142c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13143d;

    /* renamed from: e, reason: collision with root package name */
    private final List f13144e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13145f;

    /* renamed from: g, reason: collision with root package name */
    private final List f13146g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13147h;

    /* renamed from: i, reason: collision with root package name */
    private Operation f13148i;

    public e(g gVar, List list) {
        this(gVar, null, androidx.work.e.KEEP, list, null);
    }

    private static boolean i(e eVar, Set set) {
        set.addAll(eVar.c());
        Set l6 = l(eVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (l6.contains((String) it.next())) {
                return true;
            }
        }
        List e6 = eVar.e();
        if (e6 != null && !e6.isEmpty()) {
            Iterator it2 = e6.iterator();
            while (it2.hasNext()) {
                if (i((e) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(eVar.c());
        return false;
    }

    public static Set l(e eVar) {
        HashSet hashSet = new HashSet();
        List e6 = eVar.e();
        if (e6 != null && !e6.isEmpty()) {
            Iterator it = e6.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((e) it.next()).c());
            }
        }
        return hashSet;
    }

    public Operation a() {
        if (!this.f13147h) {
            androidx.work.impl.utils.b bVar = new androidx.work.impl.utils.b(this);
            this.f13140a.r().b(bVar);
            this.f13148i = bVar.d();
        } else {
            i.c().h(f13139j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f13144e)), new Throwable[0]);
        }
        return this.f13148i;
    }

    public androidx.work.e b() {
        return this.f13142c;
    }

    public List c() {
        return this.f13144e;
    }

    public String d() {
        return this.f13141b;
    }

    public List e() {
        return this.f13146g;
    }

    public List f() {
        return this.f13143d;
    }

    public g g() {
        return this.f13140a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f13147h;
    }

    public void k() {
        this.f13147h = true;
    }

    public e(g gVar, String str, androidx.work.e eVar, List list) {
        this(gVar, str, eVar, list, null);
    }

    public e(g gVar, String str, androidx.work.e eVar, List list, List list2) {
        this.f13140a = gVar;
        this.f13141b = str;
        this.f13142c = eVar;
        this.f13143d = list;
        this.f13146g = list2;
        this.f13144e = new ArrayList(list.size());
        this.f13145f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f13145f.addAll(((e) it.next()).f13145f);
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            String a7 = ((q) list.get(i6)).a();
            this.f13144e.add(a7);
            this.f13145f.add(a7);
        }
    }
}
