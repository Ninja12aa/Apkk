package x3;

import android.os.Bundle;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final b f36045b = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f36046a;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map f36047a = new LinkedHashMap();

        private final void d(String str, Object obj) {
            this.f36047a.put(str, obj);
        }

        public final e a() {
            return new e(this, null);
        }

        public final Map b() {
            return this.f36047a;
        }

        public final void c(String str, Object obj) {
            Boolean F0;
            Float g10;
            Double f10;
            Integer h10;
            Long j10;
            boolean E0;
            aa.k.f(str, "key");
            aa.k.f(obj, "value");
            String obj2 = obj.toString();
            F0 = ha.r.F0(obj2);
            if (F0 != null) {
                E0 = ha.r.E0(obj2);
                e(str, E0);
                return;
            }
            g10 = ha.o.g(obj2);
            if (g10 != null) {
                g(str, Float.parseFloat(obj2));
                return;
            }
            f10 = ha.o.f(obj2);
            if (f10 != null) {
                f(str, Double.parseDouble(obj2));
                return;
            }
            h10 = ha.p.h(obj2);
            if (h10 != null) {
                h(str, Integer.parseInt(obj2));
                return;
            }
            j10 = ha.p.j(obj2);
            if (j10 != null) {
                i(str, Long.parseLong(obj2));
            } else {
                j(str, obj2);
            }
        }

        public final a e(String str, boolean z10) {
            aa.k.f(str, "key");
            d(str, Boolean.valueOf(z10));
            return this;
        }

        public final a f(String str, double d10) {
            aa.k.f(str, "key");
            d(str, Double.valueOf(d10));
            return this;
        }

        public final a g(String str, float f10) {
            aa.k.f(str, "key");
            d(str, Float.valueOf(f10));
            return this;
        }

        public final a h(String str, int i10) {
            aa.k.f(str, "key");
            d(str, Integer.valueOf(i10));
            return this;
        }

        public final a i(String str, long j10) {
            aa.k.f(str, "key");
            d(str, Long.valueOf(j10));
            return this;
        }

        public final a j(String str, String str2) {
            aa.k.f(str, "key");
            aa.k.f(str2, "value");
            d(str, str2);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final e a(r3.f fVar) {
            aa.k.f(fVar, "entityList");
            a aVar = new a();
            Iterator<E> it = fVar.iterator();
            while (it.hasNext()) {
                r3.b bVar = (r3.b) it.next();
                String k10 = bVar.k(PropertyTypeAPI.PROPERTY_KEY);
                String k11 = bVar.k(PropertyTypeAPI.PROPERTY_VALUE);
                aa.k.e(k10, "key");
                aa.k.e(k11, "value");
                aVar.c(k10, k11);
            }
            return aVar.a();
        }

        public final e b(m9.c cVar) {
            aa.k.f(cVar, "jsonArray");
            a aVar = new a();
            int i10 = cVar.i();
            for (int i11 = 0; i11 < i10; i11++) {
                m9.e e10 = cVar.e(i11);
                Object b10 = e10.b(PropertyTypeAPI.PROPERTY_KEY);
                aa.k.d(b10, "null cannot be cast to non-null type kotlin.String");
                Object b11 = e10.b(PropertyTypeAPI.PROPERTY_VALUE);
                aa.k.e(b11, "value");
                aVar.c((String) b10, b11);
            }
            return aVar.a();
        }
    }

    private e(a aVar) {
        this.f36046a = aVar.b();
    }

    public final Map a() {
        return this.f36046a;
    }

    public final Bundle b() {
        Boolean F0;
        boolean E0;
        Float g10;
        Double f10;
        Integer h10;
        Long j10;
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f36046a.entrySet()) {
            String str = (String) entry.getKey();
            String obj = entry.getValue().toString();
            F0 = ha.r.F0(obj);
            if (F0 != null) {
                E0 = ha.r.E0(obj);
                bundle.putBoolean(str, E0);
            } else {
                g10 = ha.o.g(obj);
                if (g10 != null) {
                    bundle.putFloat(str, Float.parseFloat(obj));
                } else {
                    f10 = ha.o.f(obj);
                    if (f10 != null) {
                        bundle.putDouble(str, Double.parseDouble(obj));
                    } else {
                        h10 = ha.p.h(obj);
                        if (h10 != null) {
                            bundle.putInt(str, Integer.parseInt(obj));
                        } else {
                            j10 = ha.p.j(obj);
                            if (j10 != null) {
                                bundle.putLong(str, Long.parseLong(obj));
                            } else {
                                bundle.putString(str, obj);
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public /* synthetic */ e(a aVar, aa.g gVar) {
        this(aVar);
    }
}
