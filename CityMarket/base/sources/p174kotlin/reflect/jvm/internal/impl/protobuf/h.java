package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h extends p174kotlin.reflect.jvm.internal.impl.protobuf.a implements Serializable {

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32466a;

        static {
            int[] iArr = new int[WireFormat$JavaType.values().length];
            f32466a = iArr;
            try {
                iArr[WireFormat$JavaType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32466a[WireFormat$JavaType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends h, BuilderType extends b> extends p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a<BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p174kotlin.reflect.jvm.internal.impl.protobuf.c f32467a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType i() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public abstract BuilderType l(MessageType messagetype);
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g<e> f32468b = g.f32460d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f32469c;

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public final void n(MessageType messagetype) {
            t tVar;
            if (!this.f32469c) {
                this.f32468b = this.f32468b.clone();
                this.f32469c = true;
            }
            g<e> gVar = this.f32468b;
            g<e> gVar2 = messagetype.f32470a;
            gVar.getClass();
            int i10 = 0;
            while (true) {
                int size = gVar2.f32461a.f32511b.size();
                tVar = gVar2.f32461a;
                if (i10 >= size) {
                    break;
                }
                gVar.g(tVar.f32511b.get(i10));
                i10++;
            }
            Iterator<Map.Entry<Object, Object>> it = tVar.c().iterator();
            while (it.hasNext()) {
                gVar.g((Map.Entry) it.next());
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends d<MessageType>> extends h implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g<e> f32470a;

        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Iterator<Map.Entry<e, Object>> f32471a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Map.Entry<e, Object> f32472b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f32473c;

            private a(d dVar, boolean z10) {
                g<e> gVar = dVar.f32470a;
                boolean z11 = gVar.f32463c;
                t tVar = gVar.f32461a;
                Iterator cVar = z11 ? new k.c(tVar.entrySet().iterator()) : tVar.entrySet().iterator();
                this.f32471a = cVar;
                if (cVar.hasNext()) {
                    this.f32472b = (Map.Entry) cVar.next();
                }
                this.f32473c = z10;
            }

            public /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(dVar, z10);
            }

            public final void a(int i10, p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
                while (true) {
                    Map.Entry<e, Object> entry = this.f32472b;
                    if (entry == null || entry.getKey().f32475b >= i10) {
                        return;
                    }
                    e key = this.f32472b.getKey();
                    int iC = 0;
                    if (this.f32473c && key.f32476c.getJavaType() == WireFormat$JavaType.MESSAGE && !key.f32477d) {
                        p pVar = (p) this.f32472b.getValue();
                        eVar.x(1, 3);
                        eVar.x(2, 0);
                        eVar.v(key.f32475b);
                        eVar.o(3, pVar);
                        eVar.x(1, 4);
                    } else {
                        Object value = this.f32472b.getValue();
                        g gVar = g.f32460d;
                        WireFormat$FieldType wireFormat$FieldType = key.f32476c;
                        int i11 = key.f32475b;
                        if (key.f32477d) {
                            List list = (List) value;
                            if (key.f32478e) {
                                eVar.x(i11, 2);
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    iC += g.c(wireFormat$FieldType, it.next());
                                }
                                eVar.v(iC);
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    g.m(eVar, wireFormat$FieldType, it2.next());
                                }
                            } else {
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    g.l(eVar, wireFormat$FieldType, i11, it3.next());
                                }
                            }
                        } else if (value instanceof k) {
                            g.l(eVar, wireFormat$FieldType, i11, ((k) value).a());
                        } else {
                            g.l(eVar, wireFormat$FieldType, i11, value);
                        }
                    }
                    Iterator<Map.Entry<e, Object>> it4 = this.f32471a;
                    if (it4.hasNext()) {
                        this.f32472b = it4.next();
                    } else {
                        this.f32472b = null;
                    }
                }
            }
        }

        public d() {
            this.f32470a = g.h();
        }

        public d(c<MessageType, ?> cVar) {
            g<e> gVar = cVar.f32468b;
            if (!gVar.f32462b) {
                gVar.f32461a.e();
                gVar.f32462b = true;
            }
            cVar.f32469c = false;
            this.f32470a = cVar.f32468b;
        }

        public final boolean j() {
            int i10 = 0;
            while (true) {
                t tVar = this.f32470a.f32461a;
                if (i10 >= tVar.f32511b.size()) {
                    Iterator<Map.Entry<Object, Object>> it = tVar.c().iterator();
                    while (it.hasNext()) {
                        if (!g.f(it.next())) {
                            return false;
                        }
                    }
                    return true;
                }
                if (!g.f(tVar.f32511b.get(i10))) {
                    return false;
                }
                i10++;
            }
        }

        public final int k() {
            t tVar;
            int i10 = 0;
            int iD = 0;
            while (true) {
                tVar = this.f32470a.f32461a;
                if (i10 >= tVar.f32511b.size()) {
                    break;
                }
                u<K, V>.b bVar = tVar.f32511b.get(i10);
                iD += g.d((g.b) bVar.getKey(), bVar.getValue());
                i10++;
            }
            for (Map.Entry<Object, Object> entry : tVar.c()) {
                iD += g.d((g.b) entry.getKey(), entry.getValue());
            }
            return iD;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [Type, java.util.ArrayList] */
        public final <Type> Type l(f<MessageType, Type> fVar) {
            q(fVar);
            g<e> gVar = this.f32470a;
            e eVar = fVar.f32482d;
            Type type = (Type) gVar.e(eVar);
            if (type == null) {
                return fVar.f32480b;
            }
            if (!eVar.f32477d) {
                return (Type) fVar.a(type);
            }
            if (eVar.f32476c.getJavaType() != WireFormat$JavaType.ENUM) {
                return type;
            }
            ?? r10 = (Type) new ArrayList();
            Iterator it = ((List) type).iterator();
            while (it.hasNext()) {
                r10.add(fVar.a(it.next()));
            }
            return r10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean m(f<MessageType, Type> fVar) {
            q(fVar);
            g<e> gVar = this.f32470a;
            gVar.getClass();
            e eVar = fVar.f32482d;
            if (eVar.f32477d) {
                throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
            }
            return gVar.f32461a.get(eVar) != null;
        }

        public final void n() {
            g<e> gVar = this.f32470a;
            if (gVar.f32462b) {
                return;
            }
            gVar.f32461a.e();
            gVar.f32462b = true;
        }

        public final d<MessageType>.a o() {
            return new a(this, false, null);
        }

        /* JADX WARN: Code duplicated, block: B:4:0x001d  */
        public final boolean p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar, p174kotlin.reflect.jvm.internal.impl.protobuf.f fVar, int i10) throws j {
            boolean z10;
            boolean z11;
            Object objB;
            p pVar;
            int i11 = i10 & 7;
            fVar.getClass();
            f<?, ?> fVar2 = fVar.f32457a.get(new kotlin.reflect.jvm.internal.impl.protobuf.f.a(g(), i10 >>> 3));
            if (fVar2 == null) {
                z11 = false;
                z10 = true;
            } else {
                e eVar2 = fVar2.f32482d;
                WireFormat$FieldType wireFormat$FieldType = eVar2.f32476c;
                g gVar = g.f32460d;
                if (i11 == wireFormat$FieldType.getWireType()) {
                    z10 = false;
                    z11 = false;
                } else if (eVar2.f32477d && eVar2.f32476c.isPackable() && i11 == 2) {
                    z10 = false;
                    z11 = true;
                } else {
                    z11 = false;
                    z10 = true;
                }
            }
            if (z10) {
                return dVar.r(i10, eVar);
            }
            g<e> gVar2 = this.f32470a;
            if (z11) {
                int iE = dVar.e(dVar.l());
                e eVar3 = fVar2.f32482d;
                if (eVar3.f32476c == WireFormat$FieldType.ENUM) {
                    while (dVar.b() > 0) {
                        i.a aVarA = eVar3.f32474a.a(dVar.l());
                        if (aVarA == null) {
                            return true;
                        }
                        gVar2.a(eVar3, fVar2.b(aVarA));
                    }
                } else {
                    while (dVar.b() > 0) {
                        gVar2.a(eVar3, g.i(dVar, eVar3.f32476c));
                    }
                }
                dVar.d(iE);
                return true;
            }
            int i12 = a.f32466a[fVar2.f32482d.f32476c.getJavaType().ordinal()];
            e eVar4 = fVar2.f32482d;
            if (i12 == 1) {
                p.a aVarC = (eVar4.f32477d || (pVar = (p) gVar2.e(eVar4)) == null) ? null : pVar.c();
                if (aVarC == null) {
                    aVarC = fVar2.f32481c.f();
                }
                if (eVar4.f32476c == WireFormat$FieldType.GROUP) {
                    int i13 = dVar.f32451i;
                    if (i13 >= 64) {
                        throw new j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    dVar.f32451i = i13 + 1;
                    aVarC.S(dVar, fVar);
                    dVar.a((eVar4.f32475b << 3) | 4);
                    dVar.f32451i--;
                } else {
                    int iL = dVar.l();
                    if (dVar.f32451i >= 64) {
                        throw new j("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    int iE2 = dVar.e(iL);
                    dVar.f32451i++;
                    aVarC.S(dVar, fVar);
                    dVar.a(0);
                    dVar.f32451i--;
                    dVar.d(iE2);
                }
                objB = aVarC.b();
            } else if (i12 != 2) {
                objB = g.i(dVar, eVar4.f32476c);
            } else {
                int iL2 = dVar.l();
                i.a aVarA2 = eVar4.f32474a.a(iL2);
                if (aVarA2 == null) {
                    eVar.v(i10);
                    eVar.v(iL2);
                    return true;
                }
                objB = aVarA2;
            }
            if (eVar4.f32477d) {
                gVar2.a(eVar4, fVar2.b(objB));
                return true;
            }
            gVar2.j(eVar4, fVar2.b(objB));
            return true;
        }

        public final void q(f<MessageType, ?> fVar) {
            if (fVar.f32479a != g()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static final class e implements g.b<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i.b<?> f32474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat$FieldType f32476c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32477d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f32478e;

        public e(i.b<?> bVar, int i10, WireFormat$FieldType wireFormat$FieldType, boolean z10, boolean z11) {
            this.f32474a = bVar;
            this.f32475b = i10;
            this.f32476c = wireFormat$FieldType;
            this.f32477d = z10;
            this.f32478e = z11;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final b b(p.a aVar, p pVar) {
            return ((b) aVar).l((h) pVar);
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            return this.f32475b - ((e) obj).f32475b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final boolean g() {
            return this.f32477d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final int getNumber() {
            return this.f32475b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final WireFormat$FieldType h() {
            return this.f32476c;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final WireFormat$JavaType i() {
            return this.f32476c.getJavaType();
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.g.b
        public final boolean isPacked() {
            return this.f32478e;
        }
    }

    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class f<ContainingType extends p, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContainingType f32479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Type f32480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p f32481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final e f32482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Method f32483e;

        public f(ContainingType containingtype, Type type, p pVar, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.f32476c == WireFormat$FieldType.MESSAGE && pVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f32479a = containingtype;
            this.f32480b = type;
            this.f32481c = pVar;
            this.f32482d = eVar;
            if (!i.a.class.isAssignableFrom(cls)) {
                this.f32483e = null;
                return;
            }
            try {
                this.f32483e = cls.getMethod("valueOf", Integer.TYPE);
            } catch (NoSuchMethodException e10) {
                String name = cls.getName();
                throw new RuntimeException(Dc.a.m(new StringBuilder("valueOf".length() + name.length() + 45), "Generated message class \"", name, "\" missing method \"valueOf\"."), e10);
            }
        }

        public final Object a(Object obj) {
            if (this.f32482d.f32476c.getJavaType() != WireFormat$JavaType.ENUM) {
                return obj;
            }
            try {
                return this.f32483e.invoke(null, (Integer) obj);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }

        public final Object b(Object obj) {
            return this.f32482d.f32476c.getJavaType() == WireFormat$JavaType.ENUM ? Integer.valueOf(((i.a) obj).getNumber()) : obj;
        }
    }

    public h() {
    }

    public h(b bVar) {
    }

    public static f e(d dVar, h hVar, int i10, WireFormat$FieldType wireFormat$FieldType, Class cls) {
        return new f(dVar, Collections.emptyList(), hVar, new e(null, i10, wireFormat$FieldType, true, false), cls);
    }

    public static f i(d dVar, Serializable serializable, h hVar, int i10, WireFormat$FieldType wireFormat$FieldType, Class cls) {
        return new f(dVar, serializable, hVar, new e(null, i10, wireFormat$FieldType, false, false), cls);
    }
}
