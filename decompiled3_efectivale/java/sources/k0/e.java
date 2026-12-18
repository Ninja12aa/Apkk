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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends n {

    /* renamed from: j, reason: collision with root package name */
    private static final String f13136j = i.f("WorkContinuationImpl");

    /* renamed from: a, reason: collision with root package name */
    private final g f13137a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13138b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.work.e f13139c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13140d;

    /* renamed from: e, reason: collision with root package name */
    private final List f13141e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13142f;

    /* renamed from: g, reason: collision with root package name */
    private final List f13143g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13144h;

    /* renamed from: i, reason: collision with root package name */
    private Operation f13145i;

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
        if (!this.f13144h) {
            androidx.work.impl.utils.b bVar = new androidx.work.impl.utils.b(this);
            this.f13137a.r().b(bVar);
            this.f13145i = bVar.d();
        } else {
            i.c().h(f13136j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f13141e)), new Throwable[0]);
        }
        return this.f13145i;
    }

    public androidx.work.e b() {
        return this.f13139c;
    }

    public List c() {
        return this.f13141e;
    }

    public String d() {
        return this.f13138b;
    }

    public List e() {
        return this.f13143g;
    }

    public List f() {
        return this.f13140d;
    }

    public g g() {
        return this.f13137a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f13144h;
    }

    public void k() {
        this.f13144h = true;
    }

    public e(g gVar, String str, androidx.work.e eVar, List list) {
        this(gVar, str, eVar, list, null);
    }

    public e(g gVar, String str, androidx.work.e eVar, List list, List list2) {
        this.f13137a = gVar;
        this.f13138b = str;
        this.f13139c = eVar;
        this.f13140d = list;
        this.f13143g = list2;
        this.f13141e = new ArrayList(list.size());
        this.f13142f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f13142f.addAll(((e) it.next()).f13142f);
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            String a7 = ((q) list.get(i6)).a();
            this.f13141e.add(a7);
            this.f13142f.add(a7);
        }
    }
}
