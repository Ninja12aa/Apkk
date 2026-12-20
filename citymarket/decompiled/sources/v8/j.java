package v8;

import aa.k;
import aa.l;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public abstract class j {

    static final class a extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.l f34822b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ z9.l f34823c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(z9.l lVar, z9.l lVar2) {
            super(1);
            this.f34822b = lVar;
            this.f34823c = lVar2;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object j(Iterable iterable) {
            k.g(iterable, "receiver$0");
            z9.l lVar = this.f34822b;
            z9.l lVar2 = this.f34823c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (((Boolean) lVar2.j(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            return lVar.j(arrayList);
        }
    }

    static final class b extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z9.l[] f34824b;

        static final class a extends l implements z9.l {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f34825b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj) {
                super(1);
                this.f34825b = obj;
            }

            @Override // z9.l
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object j(z9.l lVar) {
                k.g(lVar, "it");
                return lVar.j(this.f34825b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z9.l[] lVarArr) {
            super(1);
            this.f34824b = lVarArr;
        }

        @Override // z9.l
        public final Object j(Object obj) {
            return j.c(this.f34824b, new a(obj));
        }
    }

    static final class c extends l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f34826b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj) {
            super(1);
            this.f34826b = obj;
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object j(Iterable iterable) {
            k.g(iterable, "receiver$0");
            for (Object obj : iterable) {
                if (k.a(obj, this.f34826b)) {
                    return obj;
                }
            }
            return null;
        }
    }

    public static final z9.l b(z9.l lVar, z9.l lVar2) {
        k.g(lVar, "selector");
        k.g(lVar2, "predicate");
        return new a(lVar, lVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(Object[] objArr, z9.l lVar) {
        for (Object obj : objArr) {
            Object j10 = lVar.j(obj);
            if (j10 != null) {
                return j10;
            }
        }
        return null;
    }

    public static final z9.l d(z9.l... lVarArr) {
        k.g(lVarArr, "functions");
        return new b(lVarArr);
    }

    public static final z9.l e(Object obj) {
        return new c(obj);
    }
}
