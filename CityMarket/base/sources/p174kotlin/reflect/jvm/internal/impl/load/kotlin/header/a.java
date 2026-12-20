package p174kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.load.java.F;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements x.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f31757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap f31758k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f31759a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f31760b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31761c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f31762d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String[] f31763e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f31764f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String[] f31765g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public KotlinClassHeader.Kind f31766h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String[] f31767i = null;

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public static abstract class b implements x.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f31768a = new ArrayList();

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
        public final void a() {
            f((String[]) this.f31768a.toArray(new String[0]));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
        public final void b(@Nullable Object obj) {
            if (obj instanceof String) {
                this.f31768a.add((String) obj);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
        public final void c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
        @Nullable
        public final x.a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
        public final void e(@NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar) {
        }

        public abstract void f(@NotNull String[] strArr);
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class c implements x.a {
        private c() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void b(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void c(@Nullable f fVar, @Nullable Object obj) {
            String strC = fVar.c();
            boolean zEquals = "k".equals(strC);
            a aVar = a.this;
            if (zEquals) {
                if (obj instanceof Integer) {
                    aVar.f31766h = KotlinClassHeader.Kind.getById(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strC)) {
                if (obj instanceof int[]) {
                    aVar.f31759a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strC)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    aVar.f31760b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strC)) {
                if (obj instanceof Integer) {
                    aVar.f31761c = ((Integer) obj).intValue();
                }
            } else if ("pn".equals(strC) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                aVar.f31762d = str2;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void e(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.b f(@Nullable f fVar) {
            String strC = fVar.c();
            if ("d1".equals(strC)) {
                return new p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.b(this);
            }
            if ("d2".equals(strC)) {
                return new p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.c(this);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class d implements x.a {
        private d() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void b(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void c(@Nullable f fVar, @Nullable Object obj) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void e(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.b f(@Nullable f fVar) {
            if ("b".equals(fVar.c())) {
                return new p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.d(this);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ReadKotlinClassHeaderAnnotationVisitor.java */
    public class e implements x.a {
        private e() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void b(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void c(@Nullable f fVar, @Nullable Object obj) {
            String strC = fVar.c();
            boolean zEquals = "version".equals(strC);
            a aVar = a.this;
            if (zEquals) {
                if (obj instanceof int[]) {
                    aVar.f31759a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strC)) {
                aVar.f31760b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable f fVar) {
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void e(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar2) {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.b f(@Nullable f fVar) {
            String strC = fVar.c();
            if ("data".equals(strC) || "filePartClassNames".equals(strC)) {
                return new p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.e(this);
            }
            if ("strings".equals(strC)) {
                return new f(this);
            }
            return null;
        }
    }

    static {
        try {
            f31757j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f31757j = false;
        }
        HashMap map = new HashMap();
        f31758k = map;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinClass");
        p174kotlin.reflect.jvm.internal.impl.name.b.f32384d.getClass();
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar), KotlinClassHeader.Kind.CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinFileFacade")), KotlinClassHeader.Kind.FILE_FACADE);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClass")), KotlinClassHeader.Kind.MULTIFILE_CLASS);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinMultifileClassPart")), KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);
        map.put(kotlin.reflect.jvm.internal.impl.name.b.a.b(new p174kotlin.reflect.jvm.internal.impl.name.c("kotlin.jvm.internal.KotlinSyntheticClass")), KotlinClassHeader.Kind.SYNTHETIC_CLASS);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
    public final void a() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.c
    @Nullable
    public final x.a b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull Dd.b bVar2) {
        KotlinClassHeader.Kind kind;
        p174kotlin.reflect.jvm.internal.impl.name.c cVarA = bVar.a();
        if (cVarA.equals(F.f31592a)) {
            return new c();
        }
        if (cVarA.equals(F.f31606o)) {
            return new d();
        }
        if (f31757j || this.f31766h != null || (kind = (KotlinClassHeader.Kind) f31758k.get(bVar)) == null) {
            return null;
        }
        this.f31766h = kind;
        return new e();
    }
}
