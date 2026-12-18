package l4;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.ObjectConstructor;
import j4.o;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j implements TypeAdapterFactory {

    /* renamed from: b, reason: collision with root package name */
    private final k4.c f13570b;

    /* renamed from: e, reason: collision with root package name */
    private final FieldNamingStrategy f13571e;

    /* renamed from: f, reason: collision with root package name */
    private final k4.d f13572f;

    /* renamed from: g, reason: collision with root package name */
    private final e f13573g;

    /* renamed from: h, reason: collision with root package name */
    private final n4.b f13574h = n4.b.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ Field f13575d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f13576e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ o f13577f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j4.c f13578g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ p4.a f13579h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f13580i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z6, boolean z7, Field field, boolean z8, o oVar, j4.c cVar, p4.a aVar, boolean z9) {
            super(str, z6, z7);
            this.f13575d = field;
            this.f13576e = z8;
            this.f13577f = oVar;
            this.f13578g = cVar;
            this.f13579h = aVar;
            this.f13580i = z9;
        }

        @Override // l4.j.c
        void a(q4.a aVar, Object obj) {
            Object b7 = this.f13577f.b(aVar);
            if (b7 == null && this.f13580i) {
                return;
            }
            this.f13575d.set(obj, b7);
        }

        @Override // l4.j.c
        void b(q4.c cVar, Object obj) {
            o lVar;
            Object obj2 = this.f13575d.get(obj);
            if (this.f13576e) {
                lVar = this.f13577f;
            } else {
                lVar = new l(this.f13578g, this.f13577f, this.f13579h.d());
            }
            lVar.d(cVar, obj2);
        }

        @Override // l4.j.c
        public boolean c(Object obj) {
            if (!this.f13585b || this.f13575d.get(obj) == obj) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b extends o {

        /* renamed from: a, reason: collision with root package name */
        private final ObjectConstructor f13582a;

        /* renamed from: b, reason: collision with root package name */
        private final Map f13583b;

        b(ObjectConstructor objectConstructor, Map map) {
            this.f13582a = objectConstructor;
            this.f13583b = map;
        }

        @Override // j4.o
        public Object b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            Object a7 = this.f13582a.a();
            try {
                aVar.c();
                while (aVar.T()) {
                    c cVar = (c) this.f13583b.get(aVar.v0());
                    if (cVar != null && cVar.f13586c) {
                        cVar.a(aVar, a7);
                    }
                    aVar.L0();
                }
                aVar.R();
                return a7;
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (IllegalStateException e7) {
                throw new j4.l(e7);
            }
        }

        @Override // j4.o
        public void d(q4.c cVar, Object obj) {
            if (obj == null) {
                cVar.f0();
                return;
            }
            cVar.m();
            try {
                for (c cVar2 : this.f13583b.values()) {
                    if (cVar2.c(obj)) {
                        cVar.b0(cVar2.f13584a);
                        cVar2.b(cVar, obj);
                    }
                }
                cVar.R();
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final String f13584a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f13585b;

        /* renamed from: c, reason: collision with root package name */
        final boolean f13586c;

        protected c(String str, boolean z6, boolean z7) {
            this.f13584a = str;
            this.f13585b = z6;
            this.f13586c = z7;
        }

        abstract void a(q4.a aVar, Object obj);

        abstract void b(q4.c cVar, Object obj);

        abstract boolean c(Object obj);
    }

    public j(k4.c cVar, FieldNamingStrategy fieldNamingStrategy, k4.d dVar, e eVar) {
        this.f13570b = cVar;
        this.f13571e = fieldNamingStrategy;
        this.f13572f = dVar;
        this.f13573g = eVar;
    }

    private c b(j4.c cVar, Field field, String str, p4.a aVar, boolean z6, boolean z7) {
        o oVar;
        boolean z8;
        boolean a7 = k4.j.a(aVar.c());
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        if (jsonAdapter != null) {
            oVar = this.f13573g.b(this.f13570b, cVar, aVar, jsonAdapter);
        } else {
            oVar = null;
        }
        if (oVar != null) {
            z8 = true;
        } else {
            z8 = false;
        }
        boolean z9 = z8;
        if (oVar == null) {
            oVar = cVar.l(aVar);
        }
        return new a(str, z6, z7, field, z9, oVar, cVar, aVar, a7);
    }

    static boolean d(Field field, boolean z6, k4.d dVar) {
        if (!dVar.c(field.getType(), z6) && !dVar.f(field, z6)) {
            return true;
        }
        return false;
    }

    private Map e(j4.c cVar, p4.a aVar, Class cls) {
        p4.a aVar2;
        j jVar = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type d6 = aVar.d();
            p4.a aVar3 = aVar;
            Class cls2 = cls;
            while (cls2 != Object.class) {
                Field[] declaredFields = cls2.getDeclaredFields();
                int length = declaredFields.length;
                boolean z6 = false;
                int i6 = 0;
                j jVar2 = jVar;
                while (i6 < length) {
                    Field field = declaredFields[i6];
                    boolean c7 = jVar2.c(field, true);
                    boolean c8 = jVar2.c(field, z6);
                    if (!c7 && !c8) {
                        aVar2 = aVar3;
                    } else {
                        jVar2.f13574h.b(field);
                        Type p6 = k4.b.p(aVar3.d(), cls2, field.getGenericType());
                        List f6 = jVar2.f(field);
                        int size = f6.size();
                        c cVar2 = null;
                        j jVar3 = jVar2;
                        List list = f6;
                        for (int i7 = z6; i7 < size; i7++) {
                            String str = (String) list.get(i7);
                            if (i7 != 0) {
                                c7 = false;
                            }
                            int i8 = size;
                            List list2 = list;
                            p4.a aVar4 = aVar3;
                            c cVar3 = cVar2;
                            boolean z7 = c7;
                            c cVar4 = (c) linkedHashMap.put(str, jVar3.b(cVar, field, str, p4.a.b(p6), z7, c8));
                            if (cVar3 != null) {
                                cVar4 = cVar3;
                            }
                            aVar3 = aVar4;
                            c7 = z7;
                            list = list2;
                            size = i8;
                            cVar2 = cVar4;
                            jVar3 = this;
                        }
                        aVar2 = aVar3;
                        c cVar5 = cVar2;
                        if (cVar5 != null) {
                            throw new IllegalArgumentException(d6 + " declares multiple JSON fields named " + cVar5.f13584a);
                        }
                    }
                    i6++;
                    z6 = false;
                    jVar2 = this;
                    aVar3 = aVar2;
                }
                aVar3 = p4.a.b(k4.b.p(aVar3.d(), cls2, cls2.getGenericSuperclass()));
                cls2 = aVar3.c();
                jVar = this;
            }
        }
        return linkedHashMap;
    }

    private List f(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f13571e.a(field));
        }
        String value = serializedName.value();
        String[] alternate = serializedName.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public o a(j4.c cVar, p4.a aVar) {
        Class c7 = aVar.c();
        if (!Object.class.isAssignableFrom(c7)) {
            return null;
        }
        return new b(this.f13570b.a(aVar), e(cVar, aVar, c7));
    }

    public boolean c(Field field, boolean z6) {
        return d(field, z6, this.f13572f);
    }
}
