package i3;

import aa.k;
import ha.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final String f29215a;

    /* renamed from: b, reason: collision with root package name */
    private final String f29216b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f29217c;

    /* renamed from: d, reason: collision with root package name */
    private final String f29218d;

    /* renamed from: e, reason: collision with root package name */
    private final List f29219e;

    public b(String str, String str2, boolean z10, String str3) {
        k.f(str, "language");
        k.f(str2, "theme");
        k.f(str3, "baseDirectory");
        this.f29215a = str;
        this.f29216b = str2;
        this.f29217c = z10;
        this.f29218d = str3;
        this.f29219e = new ArrayList();
    }

    public final void a(c cVar) {
        k.f(cVar, "file");
        this.f29219e.add(cVar);
    }

    public final c b(String str, float f10) {
        Object obj;
        k.f(str, "imageName");
        List list = this.f29219e;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (q.n(str, ((c) obj2).b(), true)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                d dVar = new d((c) next, f10);
                do {
                    Object next2 = it.next();
                    d dVar2 = new d((c) next2, f10);
                    if (dVar.compareTo(dVar2) < 0) {
                        next = next2;
                        dVar = dVar2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (c) obj;
    }

    public final String c() {
        return this.f29218d;
    }

    public final String d() {
        return this.f29215a;
    }

    public final String e() {
        return this.f29216b;
    }

    public final boolean f() {
        return this.f29217c;
    }
}
