package c6;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import okio.BufferedSink;
import okio.Source;
import okio.j0;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.jvm.internal.c {

        /* renamed from: b, reason: collision with root package name */
        Object f5740b;

        /* renamed from: e, reason: collision with root package name */
        Object f5741e;

        /* renamed from: f, reason: collision with root package name */
        Object f5742f;

        /* renamed from: g, reason: collision with root package name */
        Object f5743g;

        /* renamed from: h, reason: collision with root package name */
        Object f5744h;

        /* renamed from: i, reason: collision with root package name */
        Object f5745i;

        /* renamed from: j, reason: collision with root package name */
        Object f5746j;

        /* renamed from: k, reason: collision with root package name */
        Object f5747k;

        /* renamed from: l, reason: collision with root package name */
        boolean f5748l;

        /* renamed from: m, reason: collision with root package name */
        boolean f5749m;

        /* renamed from: n, reason: collision with root package name */
        int f5750n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f5751o;

        /* renamed from: p, reason: collision with root package name */
        int f5752p;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f5751o = obj;
            this.f5752p |= Integer.MIN_VALUE;
            return d.a(null, null, null, null, false, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.h implements Function2 {

        /* renamed from: e, reason: collision with root package name */
        int f5753e;

        /* renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f5754f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ okio.j f5755g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ o0 f5756h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(okio.j jVar, o0 o0Var, Continuation continuation) {
            super(2, continuation);
            this.f5755g = jVar;
            this.f5756h = o0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object b(w5.f fVar, Continuation continuation) {
            return ((b) create(fVar, continuation)).invokeSuspend(g5.r.f11914a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(this.f5755g, this.f5756h, continuation);
            bVar.f5754f = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            w5.f fVar = (w5.f) this.f5754f;
            Object c7 = k5.b.c();
            int i6 = this.f5753e;
            if (i6 != 0) {
                if (i6 == 1) {
                    g5.m.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                g5.m.b(obj);
                okio.j jVar = this.f5755g;
                kotlin.collections.f fVar2 = new kotlin.collections.f();
                o0 o0Var = this.f5756h;
                this.f5754f = kotlin.coroutines.jvm.internal.i.a(fVar);
                this.f5753e = 1;
                if (d.a(fVar, jVar, fVar2, o0Var, false, true, this) == c7) {
                    return c7;
                }
            }
            return g5.r.f11914a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends kotlin.coroutines.jvm.internal.h implements Function2 {

        /* renamed from: e, reason: collision with root package name */
        Object f5757e;

        /* renamed from: f, reason: collision with root package name */
        Object f5758f;

        /* renamed from: g, reason: collision with root package name */
        Object f5759g;

        /* renamed from: h, reason: collision with root package name */
        int f5760h;

        /* renamed from: i, reason: collision with root package name */
        private /* synthetic */ Object f5761i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ o0 f5762j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ okio.j f5763k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f5764l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o0 o0Var, okio.j jVar, boolean z6, Continuation continuation) {
            super(2, continuation);
            this.f5762j = o0Var;
            this.f5763k = jVar;
            this.f5764l = z6;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object b(w5.f fVar, Continuation continuation) {
            return ((c) create(fVar, continuation)).invokeSuspend(g5.r.f11914a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation create(Object obj, Continuation continuation) {
            c cVar = new c(this.f5762j, this.f5763k, this.f5764l, continuation);
            cVar.f5761i = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            kotlin.collections.f fVar;
            w5.f fVar2 = (w5.f) this.f5761i;
            Object c7 = k5.b.c();
            int i6 = this.f5760h;
            if (i6 != 0) {
                if (i6 == 1) {
                    it = (Iterator) this.f5758f;
                    fVar = (kotlin.collections.f) this.f5757e;
                    g5.m.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                g5.m.b(obj);
                kotlin.collections.f fVar3 = new kotlin.collections.f();
                fVar3.addLast(this.f5762j);
                it = this.f5763k.list(this.f5762j).iterator();
                fVar = fVar3;
            }
            Iterator it2 = it;
            while (it2.hasNext()) {
                o0 o0Var = (o0) it2.next();
                okio.j jVar = this.f5763k;
                boolean z6 = this.f5764l;
                this.f5761i = fVar2;
                this.f5757e = fVar;
                this.f5758f = it2;
                this.f5759g = kotlin.coroutines.jvm.internal.i.a(o0Var);
                this.f5760h = 1;
                if (d.a(fVar2, jVar, fVar, o0Var, z6, false, this) == c7) {
                    return c7;
                }
            }
            return g5.r.f11914a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x01cb, code lost:
    
        if (r10.b(r1, r4) == r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0110, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0112, code lost:
    
        if (r11 != 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0114, code lost:
    
        r6.addLast(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011b, code lost:
    
        r13 = r1;
        r1 = r6;
        r6 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0190, code lost:
    
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c7, code lost:
    
        if (r17.b(r1, r4) == r5) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0127 A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #2 {all -> 0x017e, blocks: (B:23:0x0121, B:25:0x0127), top: B:22:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0173 -> B:21:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(w5.f fVar, okio.j jVar, kotlin.collections.f fVar2, o0 o0Var, boolean z6, boolean z7, Continuation continuation) {
        a aVar;
        int i6;
        okio.j jVar2;
        kotlin.collections.f fVar3;
        boolean z8;
        w5.f fVar4;
        boolean z9;
        okio.j jVar3;
        List listOrNull;
        int i7;
        o0 o0Var2;
        kotlin.collections.f fVar5;
        boolean z10;
        kotlin.collections.f fVar6;
        boolean z11;
        a aVar2;
        okio.j jVar4;
        w5.f fVar7;
        o0 o0Var3 = o0Var;
        boolean z12 = z7;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i8 = aVar.f5752p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f5752p = i8 - Integer.MIN_VALUE;
                Object obj = aVar.f5751o;
                Object c7 = k5.b.c();
                i6 = aVar.f5752p;
                if (i6 == 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                g5.m.b(obj);
                                return g5.r.f11914a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i9 = aVar.f5750n;
                        boolean z13 = aVar.f5749m;
                        boolean z14 = aVar.f5748l;
                        Iterator it = (Iterator) aVar.f5746j;
                        o0 o0Var4 = (o0) aVar.f5745i;
                        List list = (List) aVar.f5744h;
                        o0 o0Var5 = (o0) aVar.f5743g;
                        kotlin.collections.f fVar8 = (kotlin.collections.f) aVar.f5742f;
                        okio.j jVar5 = (okio.j) aVar.f5741e;
                        w5.f fVar9 = (w5.f) aVar.f5740b;
                        try {
                            g5.m.b(obj);
                            i7 = i9;
                            z9 = z14;
                            z12 = z13;
                            kotlin.collections.f fVar10 = fVar8;
                            o0Var2 = o0Var4;
                            jVar3 = jVar5;
                            o0 o0Var6 = o0Var5;
                            listOrNull = list;
                            fVar4 = fVar9;
                            try {
                                if (!it.hasNext()) {
                                    try {
                                        o0 o0Var7 = (o0) it.next();
                                        aVar.f5740b = fVar4;
                                        aVar.f5741e = jVar3;
                                        aVar.f5742f = fVar10;
                                        aVar.f5743g = o0Var6;
                                        aVar.f5744h = kotlin.coroutines.jvm.internal.i.a(listOrNull);
                                        aVar.f5745i = kotlin.coroutines.jvm.internal.i.a(o0Var2);
                                        aVar.f5746j = it;
                                        aVar.f5747k = kotlin.coroutines.jvm.internal.i.a(o0Var7);
                                        aVar.f5748l = z9;
                                        aVar.f5749m = z12;
                                        aVar.f5750n = i7;
                                        aVar.f5752p = 2;
                                        Object a7 = a(fVar7, jVar4, fVar6, o0Var7, z10, z11, aVar2);
                                        fVar9 = fVar7;
                                        aVar = aVar2;
                                        if (a7 != c7) {
                                            z9 = z10;
                                            z12 = z11;
                                            fVar10 = fVar6;
                                            jVar3 = jVar4;
                                            fVar4 = fVar9;
                                            if (!it.hasNext()) {
                                                w5.f fVar11 = fVar4;
                                                okio.j jVar6 = jVar3;
                                                kotlin.collections.f fVar12 = fVar10;
                                                fVar12.removeLast();
                                                fVar3 = fVar12;
                                                jVar3 = jVar6;
                                                fVar4 = fVar11;
                                                z12 = z12;
                                                o0Var3 = o0Var6;
                                                if (z12) {
                                                    aVar.f5740b = kotlin.coroutines.jvm.internal.i.a(fVar4);
                                                    aVar.f5741e = kotlin.coroutines.jvm.internal.i.a(jVar3);
                                                    aVar.f5742f = kotlin.coroutines.jvm.internal.i.a(fVar3);
                                                    aVar.f5743g = kotlin.coroutines.jvm.internal.i.a(o0Var3);
                                                    aVar.f5744h = kotlin.coroutines.jvm.internal.i.a(listOrNull);
                                                    aVar.f5745i = null;
                                                    aVar.f5746j = null;
                                                    aVar.f5747k = null;
                                                    aVar.f5748l = z9;
                                                    aVar.f5749m = z12;
                                                    aVar.f5752p = 3;
                                                } else {
                                                    return g5.r.f11914a;
                                                }
                                            }
                                        }
                                        return c7;
                                    } catch (Throwable th) {
                                        th = th;
                                        fVar5 = fVar6;
                                        fVar8 = fVar5;
                                        fVar8.removeLast();
                                        throw th;
                                    }
                                    z10 = z9;
                                    fVar6 = fVar10;
                                    z11 = z12;
                                    aVar2 = aVar;
                                    jVar4 = jVar3;
                                    fVar7 = fVar4;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fVar5 = fVar10;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fVar8.removeLast();
                            throw th;
                        }
                    } else {
                        boolean z15 = aVar.f5749m;
                        boolean z16 = aVar.f5748l;
                        o0 o0Var8 = (o0) aVar.f5743g;
                        fVar3 = (kotlin.collections.f) aVar.f5742f;
                        jVar3 = (okio.j) aVar.f5741e;
                        fVar4 = (w5.f) aVar.f5740b;
                        g5.m.b(obj);
                        z12 = z15;
                        z9 = z16;
                        o0Var3 = o0Var8;
                    }
                } else {
                    g5.m.b(obj);
                    if (!z12) {
                        aVar.f5740b = fVar;
                        jVar2 = jVar;
                        aVar.f5741e = jVar2;
                        fVar3 = fVar2;
                        aVar.f5742f = fVar3;
                        aVar.f5743g = o0Var3;
                        z8 = z6;
                        aVar.f5748l = z8;
                        aVar.f5749m = z12;
                        aVar.f5752p = 1;
                    } else {
                        jVar2 = jVar;
                        fVar3 = fVar2;
                        z8 = z6;
                    }
                    boolean z17 = z8;
                    fVar4 = fVar;
                    z9 = z17;
                    jVar3 = jVar2;
                }
                listOrNull = jVar3.listOrNull(o0Var3);
                if (listOrNull == null) {
                    listOrNull = kotlin.collections.m.j();
                }
                if (!listOrNull.isEmpty()) {
                    i7 = 0;
                    o0Var2 = o0Var3;
                    while (true) {
                        if (z9 && fVar3.contains(o0Var2)) {
                            throw new IOException("symlink cycle at " + o0Var3);
                        }
                        o0 h6 = h(jVar3, o0Var2);
                        if (h6 == null) {
                            break;
                        }
                        i7++;
                        o0Var2 = h6;
                    }
                }
                if (z12) {
                }
            }
        }
        aVar = new a(continuation);
        Object obj2 = aVar.f5751o;
        Object c72 = k5.b.c();
        i6 = aVar.f5752p;
        if (i6 == 0) {
        }
        listOrNull = jVar3.listOrNull(o0Var3);
        if (listOrNull == null) {
        }
        if (!listOrNull.isEmpty()) {
        }
        if (z12) {
        }
    }

    public static final void b(okio.j jVar, o0 o0Var, o0 o0Var2) {
        Throwable th;
        Long l6;
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "source");
        s5.h.f(o0Var2, "target");
        Source source = jVar.source(o0Var);
        Throwable th2 = null;
        try {
            BufferedSink b7 = j0.b(okio.j.sink$default(jVar, o0Var2, false, 2, null));
            try {
                l6 = Long.valueOf(b7.O(source));
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                th = null;
            } catch (Throwable th4) {
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th5) {
                        g5.b.a(th4, th5);
                    }
                }
                th = th4;
                l6 = null;
            }
        } catch (Throwable th6) {
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th7) {
                    g5.b.a(th6, th7);
                }
            }
            th2 = th6;
        }
        if (th == null) {
            l6.longValue();
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th8) {
                    th2 = th8;
                }
            }
            if (th2 == null) {
                return;
            } else {
                throw th2;
            }
        }
        throw th;
    }

    public static final void c(okio.j jVar, o0 o0Var, boolean z6) {
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "dir");
        kotlin.collections.f fVar = new kotlin.collections.f();
        for (o0 o0Var2 = o0Var; o0Var2 != null && !jVar.exists(o0Var2); o0Var2 = o0Var2.g()) {
            fVar.addFirst(o0Var2);
        }
        if (z6 && fVar.isEmpty()) {
            throw new IOException(o0Var + " already exists.");
        }
        Iterator<E> it = fVar.iterator();
        while (it.hasNext()) {
            okio.j.createDirectory$default(jVar, (o0) it.next(), false, 2, null);
        }
    }

    public static final void d(okio.j jVar, o0 o0Var, boolean z6) {
        boolean z7;
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "fileOrDirectory");
        Iterator it = w5.g.b(new b(jVar, o0Var, null)).iterator();
        while (it.hasNext()) {
            o0 o0Var2 = (o0) it.next();
            if (z6 && !it.hasNext()) {
                z7 = true;
            } else {
                z7 = false;
            }
            jVar.delete(o0Var2, z7);
        }
    }

    public static final boolean e(okio.j jVar, o0 o0Var) {
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "path");
        if (jVar.metadataOrNull(o0Var) != null) {
            return true;
        }
        return false;
    }

    public static final Sequence f(okio.j jVar, o0 o0Var, boolean z6) {
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "dir");
        return w5.g.b(new c(o0Var, jVar, z6, null));
    }

    public static final okio.i g(okio.j jVar, o0 o0Var) {
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "path");
        okio.i metadataOrNull = jVar.metadataOrNull(o0Var);
        if (metadataOrNull != null) {
            return metadataOrNull;
        }
        throw new FileNotFoundException("no such file: " + o0Var);
    }

    public static final o0 h(okio.j jVar, o0 o0Var) {
        s5.h.f(jVar, "<this>");
        s5.h.f(o0Var, "path");
        o0 d6 = jVar.metadata(o0Var).d();
        if (d6 == null) {
            return null;
        }
        o0 g6 = o0Var.g();
        s5.h.c(g6);
        return g6.j(d6);
    }
}
