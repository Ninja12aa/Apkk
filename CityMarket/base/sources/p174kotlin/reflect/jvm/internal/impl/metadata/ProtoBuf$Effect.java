package p174kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.reflect.jvm.internal.impl.protobuf.c;
import p174kotlin.reflect.jvm.internal.impl.protobuf.d;
import p174kotlin.reflect.jvm.internal.impl.protobuf.e;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.i;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBuf$Effect extends h implements q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ProtoBuf$Effect f31947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f31948j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EffectType f31951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<ProtoBuf$Expression> f31952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProtoBuf$Expression f31953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InvocationKind f31954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f31955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f31956h;

    public enum EffectType implements i.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);

        private static i.b<EffectType> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<EffectType> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return EffectType.valueOf(i10);
            }
        }

        EffectType(int i10, int i11) {
            this.value = i11;
        }

        public static EffectType valueOf(int i10) {
            if (i10 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public enum InvocationKind implements i.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);

        private static i.b<InvocationKind> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<InvocationKind> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return InvocationKind.valueOf(i10);
            }
        }

        InvocationKind(int i10, int i11) {
            this.value = i11;
        }

        public static InvocationKind valueOf(int i10) {
            if (i10 == 0) {
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Effect> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$Effect(dVar, fVar);
        }
    }

    public static final class b extends h.b<ProtoBuf$Effect, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public EffectType f31958c = EffectType.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<ProtoBuf$Expression> f31959d = Collections.emptyList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ProtoBuf$Expression f31960e = ProtoBuf$Expression.f31962l;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public InvocationKind f31961f = InvocationKind.AT_MOST_ONCE;

        private b() {
        }

        public static b m() {
            return new b();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final /* bridge */ /* synthetic */ p.a S(d dVar, f fVar) throws Throwable {
            p(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
        public final p b() {
            ProtoBuf$Effect protoBuf$EffectN = n();
            if (protoBuf$EffectN.a()) {
                return protoBuf$EffectN;
            }
            throw new v(protoBuf$EffectN);
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: clone */
        public final Object i() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: i */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
        /* JADX INFO: renamed from: j */
        public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(d dVar, f fVar) throws Throwable {
            p(dVar, fVar);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        /* JADX INFO: renamed from: k */
        public final h.b clone() {
            b bVar = new b();
            bVar.o(n());
            return bVar;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
        public final /* bridge */ /* synthetic */ h.b l(h hVar) {
            o((ProtoBuf$Effect) hVar);
            return this;
        }

        public final ProtoBuf$Effect n() {
            ProtoBuf$Effect protoBuf$Effect = new ProtoBuf$Effect(this);
            int i10 = this.f31957b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$Effect.f31951c = this.f31958c;
            if ((i10 & 2) == 2) {
                this.f31959d = Collections.unmodifiableList(this.f31959d);
                this.f31957b &= -3;
            }
            protoBuf$Effect.f31952d = this.f31959d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            protoBuf$Effect.f31953e = this.f31960e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            protoBuf$Effect.f31954f = this.f31961f;
            protoBuf$Effect.f31950b = i11;
            return protoBuf$Effect;
        }

        public final void o(ProtoBuf$Effect protoBuf$Effect) {
            ProtoBuf$Expression protoBuf$Expression;
            if (protoBuf$Effect == ProtoBuf$Effect.f31947i) {
                return;
            }
            if ((protoBuf$Effect.f31950b & 1) == 1) {
                EffectType effectType = protoBuf$Effect.f31951c;
                effectType.getClass();
                this.f31957b |= 1;
                this.f31958c = effectType;
            }
            if (!protoBuf$Effect.f31952d.isEmpty()) {
                if (this.f31959d.isEmpty()) {
                    this.f31959d = protoBuf$Effect.f31952d;
                    this.f31957b &= -3;
                } else {
                    if ((this.f31957b & 2) != 2) {
                        this.f31959d = new ArrayList(this.f31959d);
                        this.f31957b |= 2;
                    }
                    this.f31959d.addAll(protoBuf$Effect.f31952d);
                }
            }
            if ((protoBuf$Effect.f31950b & 2) == 2) {
                ProtoBuf$Expression protoBuf$Expression2 = protoBuf$Effect.f31953e;
                if ((this.f31957b & 4) != 4 || (protoBuf$Expression = this.f31960e) == ProtoBuf$Expression.f31962l) {
                    this.f31960e = protoBuf$Expression2;
                } else {
                    ProtoBuf$Expression.b bVarM = ProtoBuf$Expression.b.m();
                    bVarM.o(protoBuf$Expression);
                    bVarM.o(protoBuf$Expression2);
                    this.f31960e = bVarM.n();
                }
                this.f31957b |= 4;
            }
            if ((protoBuf$Effect.f31950b & 4) == 4) {
                InvocationKind invocationKind = protoBuf$Effect.f31954f;
                invocationKind.getClass();
                this.f31957b |= 8;
                this.f31961f = invocationKind;
            }
            this.f32467a = this.f32467a.c(protoBuf$Effect.f31949a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            ProtoBuf$Effect protoBuf$Effect = null;
            try {
                try {
                    o((ProtoBuf$Effect) ProtoBuf$Effect.f31948j.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$Effect protoBuf$Effect2 = (ProtoBuf$Effect) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Effect = protoBuf$Effect2;
                        if (protoBuf$Effect != null) {
                            o(protoBuf$Effect);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Effect != null) {
                    o(protoBuf$Effect);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$Effect protoBuf$Effect = new ProtoBuf$Effect(true);
        f31947i = protoBuf$Effect;
        protoBuf$Effect.f31951c = EffectType.RETURNS_CONSTANT;
        protoBuf$Effect.f31952d = Collections.emptyList();
        protoBuf$Effect.f31953e = ProtoBuf$Expression.f31962l;
        protoBuf$Effect.f31954f = InvocationKind.AT_MOST_ONCE;
    }

    private ProtoBuf$Effect(d dVar, f fVar) {
        ProtoBuf$Expression.b bVarM;
        this.f31955g = (byte) -1;
        this.f31956h = -1;
        this.f31951c = EffectType.RETURNS_CONSTANT;
        this.f31952d = Collections.emptyList();
        this.f31953e = ProtoBuf$Expression.f31962l;
        this.f31954f = InvocationKind.AT_MOST_ONCE;
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 8) {
                            int iL = dVar.l();
                            EffectType effectTypeValueOf = EffectType.valueOf(iL);
                            if (effectTypeValueOf == null) {
                                eVarJ.v(iO);
                                eVarJ.v(iL);
                            } else {
                                this.f31950b |= 1;
                                this.f31951c = effectTypeValueOf;
                            }
                        } else if (iO == 18) {
                            if ((c10 & 2) != 2) {
                                this.f31952d = new ArrayList();
                                c10 = 2;
                            }
                            this.f31952d.add((ProtoBuf$Expression) dVar.h(ProtoBuf$Expression.f31963m, fVar));
                        } else if (iO == 26) {
                            if ((this.f31950b & 2) == 2) {
                                ProtoBuf$Expression protoBuf$Expression = this.f31953e;
                                protoBuf$Expression.getClass();
                                bVarM = ProtoBuf$Expression.b.m();
                                bVarM.o(protoBuf$Expression);
                            } else {
                                bVarM = null;
                            }
                            ProtoBuf$Expression protoBuf$Expression2 = (ProtoBuf$Expression) dVar.h(ProtoBuf$Expression.f31963m, fVar);
                            this.f31953e = protoBuf$Expression2;
                            if (bVarM != null) {
                                bVarM.o(protoBuf$Expression2);
                                this.f31953e = bVarM.n();
                            }
                            this.f31950b |= 2;
                        } else if (iO == 32) {
                            int iL2 = dVar.l();
                            InvocationKind invocationKindValueOf = InvocationKind.valueOf(iL2);
                            if (invocationKindValueOf == null) {
                                eVarJ.v(iO);
                                eVarJ.v(iL2);
                            } else {
                                this.f31950b |= 4;
                                this.f31954f = invocationKindValueOf;
                            }
                        } else if (!dVar.r(iO, eVarJ)) {
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f31952d = Collections.unmodifiableList(this.f31952d);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f31949a = bVarP.c();
                    }
                    throw th;
                }
            } catch (j e10) {
                e10.f32485a = this;
                throw e10;
            } catch (IOException e11) {
                j jVar = new j(e11.getMessage());
                jVar.f32485a = this;
                throw jVar;
            }
        }
        if ((c10 & 2) == 2) {
            this.f31952d = Collections.unmodifiableList(this.f31952d);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f31949a = bVarP.c();
        }
    }

    private ProtoBuf$Effect(h.b bVar) {
        super(bVar);
        this.f31955g = (byte) -1;
        this.f31956h = -1;
        this.f31949a = bVar.f32467a;
    }

    private ProtoBuf$Effect(boolean z10) {
        this.f31955g = (byte) -1;
        this.f31956h = -1;
        this.f31949a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f31955g;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f31952d.size(); i10++) {
            if (!this.f31952d.get(i10).a()) {
                this.f31955g = (byte) 0;
                return false;
            }
        }
        if ((this.f31950b & 2) != 2 || this.f31953e.a()) {
            this.f31955g = (byte) 1;
            return true;
        }
        this.f31955g = (byte) 0;
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        b bVarM = b.m();
        bVarM.o(this);
        return bVarM;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f31956h;
        if (i10 != -1) {
            return i10;
        }
        int iA = (this.f31950b & 1) == 1 ? e.a(1, this.f31951c.getNumber()) : 0;
        for (int i11 = 0; i11 < this.f31952d.size(); i11++) {
            iA += e.d(2, this.f31952d.get(i11));
        }
        if ((this.f31950b & 2) == 2) {
            iA += e.d(3, this.f31953e);
        }
        if ((this.f31950b & 4) == 4) {
            iA += e.a(4, this.f31954f.getNumber());
        }
        int size = this.f31949a.size() + iA;
        this.f31956h = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        if ((this.f31950b & 1) == 1) {
            eVar.l(1, this.f31951c.getNumber());
        }
        for (int i10 = 0; i10 < this.f31952d.size(); i10++) {
            eVar.o(2, this.f31952d.get(i10));
        }
        if ((this.f31950b & 2) == 2) {
            eVar.o(3, this.f31953e);
        }
        if ((this.f31950b & 4) == 4) {
            eVar.l(4, this.f31954f.getNumber());
        }
        eVar.r(this.f31949a);
    }
}
