package a1;

import android.text.TextUtils;
import androidx.work.l;
import androidx.work.o;
import androidx.work.t;
import androidx.work.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class g extends t {

    /* renamed from: j, reason: collision with root package name */
    private static final String f369j = l.f("WorkContinuationImpl");

    /* renamed from: a, reason: collision with root package name */
    private final j f370a;

    /* renamed from: b, reason: collision with root package name */
    private final String f371b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.work.f f372c;

    /* renamed from: d, reason: collision with root package name */
    private final List f373d;

    /* renamed from: e, reason: collision with root package name */
    private final List f374e;

    /* renamed from: f, reason: collision with root package name */
    private final List f375f;

    /* renamed from: g, reason: collision with root package name */
    private final List f376g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f377h;

    /* renamed from: i, reason: collision with root package name */
    private o f378i;

    public g(j jVar, String str, androidx.work.f fVar, List list) {
        this(jVar, str, fVar, list, null);
    }

    private static boolean i(g gVar, Set set) {
        set.addAll(gVar.c());
        Set l10 = l(gVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (l10.contains((String) it.next())) {
                return true;
            }
        }
        List e10 = gVar.e();
        if (e10 != null && !e10.isEmpty()) {
            Iterator it2 = e10.iterator();
            while (it2.hasNext()) {
                if (i((g) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.c());
        return false;
    }

    public static Set l(g gVar) {
        HashSet hashSet = new HashSet();
        List e10 = gVar.e();
        if (e10 != null && !e10.isEmpty()) {
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((g) it.next()).c());
            }
        }
        return hashSet;
    }

    public o a() {
        if (this.f377h) {
            l.c().h(f369j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f374e)), new Throwable[0]);
        } else {
            i1.b bVar = new i1.b(this);
            this.f370a.r().b(bVar);
            this.f378i = bVar.d();
        }
        return this.f378i;
    }

    public androidx.work.f b() {
        return this.f372c;
    }

    public List c() {
        return this.f374e;
    }

    public String d() {
        return this.f371b;
    }

    public List e() {
        return this.f376g;
    }

    public List f() {
        return this.f373d;
    }

    public j g() {
        return this.f370a;
    }

    public boolean h() {
        return i(this, new HashSet());
    }

    public boolean j() {
        return this.f377h;
    }

    public void k() {
        this.f377h = true;
    }

    public g(j jVar, String str, androidx.work.f fVar, List list, List list2) {
        this.f370a = jVar;
        this.f371b = str;
        this.f372c = fVar;
        this.f373d = list;
        this.f376g = list2;
        this.f374e = new ArrayList(list.size());
        this.f375f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f375f.addAll(((g) it.next()).f375f);
            }
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            String b10 = ((w) list.get(i10)).b();
            this.f374e.add(b10);
            this.f375f.add(b10);
        }
    }

    public g(j jVar, List list) {
        this(jVar, null, androidx.work.f.KEEP, list, null);
    }
}
