package k4;

import com.google.gson.ExclusionStrategy;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import j4.o;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements TypeAdapterFactory, Cloneable {

    /* renamed from: j, reason: collision with root package name */
    public static final d f13253j = new d();

    /* renamed from: b, reason: collision with root package name */
    private double f13254b = -1.0d;

    /* renamed from: e, reason: collision with root package name */
    private int f13255e = 136;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13256f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f13257g;

    /* renamed from: h, reason: collision with root package name */
    private List f13258h;

    /* renamed from: i, reason: collision with root package name */
    private List f13259i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private o f13260a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f13261b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13262c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ j4.c f13263d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ p4.a f13264e;

        a(boolean z6, boolean z7, j4.c cVar, p4.a aVar) {
            this.f13261b = z6;
            this.f13262c = z7;
            this.f13263d = cVar;
            this.f13264e = aVar;
        }

        private o e() {
            o oVar = this.f13260a;
            if (oVar != null) {
                return oVar;
            }
            o m6 = this.f13263d.m(d.this, this.f13264e);
            this.f13260a = m6;
            return m6;
        }

        @Override // j4.o
        public Object b(q4.a aVar) {
            if (this.f13261b) {
                aVar.L0();
                return null;
            }
            return e().b(aVar);
        }

        @Override // j4.o
        public void d(q4.c cVar, Object obj) {
            if (this.f13262c) {
                cVar.f0();
            } else {
                e().d(cVar, obj);
            }
        }
    }

    public d() {
        List list = Collections.EMPTY_LIST;
        this.f13258h = list;
        this.f13259i = list;
    }

    private boolean d(Class cls) {
        if (this.f13254b != -1.0d && !l((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if ((!this.f13256f && h(cls)) || g(cls)) {
            return true;
        }
        return false;
    }

    private boolean e(Class cls, boolean z6) {
        List list;
        if (z6) {
            list = this.f13258h;
        } else {
            list = this.f13259i;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ExclusionStrategy) it.next()).a(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean g(Class cls) {
        if (!Enum.class.isAssignableFrom(cls) && !i(cls)) {
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean h(Class cls) {
        if (cls.isMemberClass() && !i(cls)) {
            return true;
        }
        return false;
    }

    private boolean i(Class cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    private boolean j(Since since) {
        if (since != null && since.value() > this.f13254b) {
            return false;
        }
        return true;
    }

    private boolean k(Until until) {
        if (until != null && until.value() <= this.f13254b) {
            return false;
        }
        return true;
    }

    private boolean l(Since since, Until until) {
        if (j(since) && k(until)) {
            return true;
        }
        return false;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public o a(j4.c cVar, p4.a aVar) {
        boolean z6;
        boolean z7;
        Class c7 = aVar.c();
        boolean d6 = d(c7);
        if (!d6 && !e(c7, true)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (!d6 && !e(c7, false)) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (!z6 && !z7) {
            return null;
        }
        return new a(z7, z6, cVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public boolean c(Class cls, boolean z6) {
        if (!d(cls) && !e(cls, z6)) {
            return false;
        }
        return true;
    }

    public boolean f(Field field, boolean z6) {
        List list;
        Expose expose;
        if ((this.f13255e & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f13254b != -1.0d && !l((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f13257g && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z6 ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.f13256f && h(field.getType())) || g(field.getType())) {
            return true;
        }
        if (z6) {
            list = this.f13258h;
        } else {
            list = this.f13259i;
        }
        if (!list.isEmpty()) {
            j4.a aVar = new j4.a(field);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ExclusionStrategy) it.next()).b(aVar)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
