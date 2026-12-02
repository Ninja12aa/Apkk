package F3;

import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import w3.C1870a;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements H3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f984b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f985c;

    public /* synthetic */ c(Object obj, int i6, Object obj2) {
        this.f983a = i6;
        this.f984b = obj;
        this.f985c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, l3.q] */
    @Override // H3.a
    public final Object get() {
        boolean z3;
        switch (this.f983a) {
            case 0:
                return new j((Context) this.f984b, (String) this.f985c);
            case 1:
                t3.f fVar = (t3.f) this.f985c;
                return new M3.a((Context) this.f984b, fVar.f(), (E3.b) fVar.f13054d.a(E3.b.class));
            default:
                w3.e eVar = (w3.e) this.f984b;
                C1870a c1870a = (C1870a) this.f985c;
                w3.c cVar = c1870a.f13949f;
                ?? obj = new Object();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<w3.h> set = c1870a.f13946c;
                Set set2 = c1870a.f13950g;
                for (w3.h hVar : set) {
                    int i6 = hVar.f13967c;
                    int i7 = hVar.f13966b;
                    if (i6 == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    r rVar = hVar.f13965a;
                    if (z3) {
                        if (i7 == 2) {
                            hashSet4.add(rVar);
                        } else {
                            hashSet.add(rVar);
                        }
                    } else if (i6 == 2) {
                        hashSet3.add(rVar);
                    } else if (i7 == 2) {
                        hashSet5.add(rVar);
                    } else {
                        hashSet2.add(rVar);
                    }
                }
                if (!set2.isEmpty()) {
                    hashSet.add(r.a(E3.b.class));
                }
                obj.f11524H = Collections.unmodifiableSet(hashSet);
                obj.f11525L = Collections.unmodifiableSet(hashSet2);
                Collections.unmodifiableSet(hashSet3);
                obj.f11526M = Collections.unmodifiableSet(hashSet4);
                obj.f11527Q = Collections.unmodifiableSet(hashSet5);
                obj.f11528X = set2;
                obj.f11529Y = eVar;
                return cVar.j(obj);
        }
    }

    public /* synthetic */ c(t3.f fVar, Context context) {
        this.f983a = 1;
        this.f985c = fVar;
        this.f984b = context;
    }
}
