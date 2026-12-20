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
public final class ProtoBuf$Expression extends h implements q {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ProtoBuf$Expression f31962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f31963m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConstantValue f31968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ProtoBuf$Type f31969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List<ProtoBuf$Expression> f31971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<ProtoBuf$Expression> f31972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte f31973j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f31974k;

    public enum ConstantValue implements i.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);

        private static i.b<ConstantValue> internalValueMap = new a();
        private final int value;

        public static class a implements i.b<ConstantValue> {
            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
            public final i.a a(int i10) {
                return ConstantValue.valueOf(i10);
            }
        }

        ConstantValue(int i10, int i11) {
            this.value = i11;
        }

        public static ConstantValue valueOf(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
        public final int getNumber() {
            return this.value;
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$Expression> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$Expression(dVar, fVar);
        }
    }

    public static final class b extends h.b<ProtoBuf$Expression, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31977d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31980g;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ConstantValue f31978e = ConstantValue.TRUE;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ProtoBuf$Type f31979f = ProtoBuf$Type.f32004t;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public List<ProtoBuf$Expression> f31981h = Collections.emptyList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List<ProtoBuf$Expression> f31982i = Collections.emptyList();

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
            ProtoBuf$Expression protoBuf$ExpressionN = n();
            if (protoBuf$ExpressionN.a()) {
                return protoBuf$ExpressionN;
            }
            throw new v(protoBuf$ExpressionN);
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
            o((ProtoBuf$Expression) hVar);
            return this;
        }

        public final ProtoBuf$Expression n() {
            ProtoBuf$Expression protoBuf$Expression = new ProtoBuf$Expression(this);
            int i10 = this.f31975b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            protoBuf$Expression.f31966c = this.f31976c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            protoBuf$Expression.f31967d = this.f31977d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            protoBuf$Expression.f31968e = this.f31978e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            protoBuf$Expression.f31969f = this.f31979f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            protoBuf$Expression.f31970g = this.f31980g;
            if ((i10 & 32) == 32) {
                this.f31981h = Collections.unmodifiableList(this.f31981h);
                this.f31975b &= -33;
            }
            protoBuf$Expression.f31971h = this.f31981h;
            if ((this.f31975b & 64) == 64) {
                this.f31982i = Collections.unmodifiableList(this.f31982i);
                this.f31975b &= -65;
            }
            protoBuf$Expression.f31972i = this.f31982i;
            protoBuf$Expression.f31965b = i11;
            return protoBuf$Expression;
        }

        public final void o(ProtoBuf$Expression protoBuf$Expression) {
            ProtoBuf$Type protoBuf$Type;
            if (protoBuf$Expression == ProtoBuf$Expression.f31962l) {
                return;
            }
            int i10 = protoBuf$Expression.f31965b;
            if ((i10 & 1) == 1) {
                int i11 = protoBuf$Expression.f31966c;
                this.f31975b = 1 | this.f31975b;
                this.f31976c = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = protoBuf$Expression.f31967d;
                this.f31975b = 2 | this.f31975b;
                this.f31977d = i12;
            }
            if ((i10 & 4) == 4) {
                ConstantValue constantValue = protoBuf$Expression.f31968e;
                constantValue.getClass();
                this.f31975b = 4 | this.f31975b;
                this.f31978e = constantValue;
            }
            if ((protoBuf$Expression.f31965b & 8) == 8) {
                ProtoBuf$Type protoBuf$Type2 = protoBuf$Expression.f31969f;
                if ((this.f31975b & 8) != 8 || (protoBuf$Type = this.f31979f) == ProtoBuf$Type.f32004t) {
                    this.f31979f = protoBuf$Type2;
                } else {
                    ProtoBuf$Type.b bVarT = ProtoBuf$Type.t(protoBuf$Type);
                    bVarT.q(protoBuf$Type2);
                    this.f31979f = bVarT.p();
                }
                this.f31975b |= 8;
            }
            if ((protoBuf$Expression.f31965b & 16) == 16) {
                int i13 = protoBuf$Expression.f31970g;
                this.f31975b = 16 | this.f31975b;
                this.f31980g = i13;
            }
            if (!protoBuf$Expression.f31971h.isEmpty()) {
                if (this.f31981h.isEmpty()) {
                    this.f31981h = protoBuf$Expression.f31971h;
                    this.f31975b &= -33;
                } else {
                    if ((this.f31975b & 32) != 32) {
                        this.f31981h = new ArrayList(this.f31981h);
                        this.f31975b |= 32;
                    }
                    this.f31981h.addAll(protoBuf$Expression.f31971h);
                }
            }
            if (!protoBuf$Expression.f31972i.isEmpty()) {
                if (this.f31982i.isEmpty()) {
                    this.f31982i = protoBuf$Expression.f31972i;
                    this.f31975b &= -65;
                } else {
                    if ((this.f31975b & 64) != 64) {
                        this.f31982i = new ArrayList(this.f31982i);
                        this.f31975b |= 64;
                    }
                    this.f31982i.addAll(protoBuf$Expression.f31972i);
                }
            }
            this.f32467a = this.f32467a.c(protoBuf$Expression.f31964a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            ProtoBuf$Expression protoBuf$Expression = null;
            try {
                try {
                    o((ProtoBuf$Expression) ProtoBuf$Expression.f31963m.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$Expression protoBuf$Expression2 = (ProtoBuf$Expression) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$Expression = protoBuf$Expression2;
                        if (protoBuf$Expression != null) {
                            o(protoBuf$Expression);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$Expression != null) {
                    o(protoBuf$Expression);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$Expression protoBuf$Expression = new ProtoBuf$Expression(true);
        f31962l = protoBuf$Expression;
        protoBuf$Expression.f31966c = 0;
        protoBuf$Expression.f31967d = 0;
        protoBuf$Expression.f31968e = ConstantValue.TRUE;
        protoBuf$Expression.f31969f = ProtoBuf$Type.f32004t;
        protoBuf$Expression.f31970g = 0;
        protoBuf$Expression.f31971h = Collections.emptyList();
        protoBuf$Expression.f31972i = Collections.emptyList();
    }

    private ProtoBuf$Expression(d dVar, f fVar) {
        ProtoBuf$Type.b bVarT;
        this.f31973j = (byte) -1;
        this.f31974k = -1;
        boolean z10 = false;
        this.f31966c = 0;
        this.f31967d = 0;
        this.f31968e = ConstantValue.TRUE;
        this.f31969f = ProtoBuf$Type.f32004t;
        this.f31970g = 0;
        this.f31971h = Collections.emptyList();
        this.f31972i = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 8) {
                            this.f31965b |= 1;
                            this.f31966c = dVar.l();
                        } else if (iO == 16) {
                            this.f31965b |= 2;
                            this.f31967d = dVar.l();
                        } else if (iO == 24) {
                            int iL = dVar.l();
                            ConstantValue constantValueValueOf = ConstantValue.valueOf(iL);
                            if (constantValueValueOf == null) {
                                eVarJ.v(iO);
                                eVarJ.v(iL);
                            } else {
                                this.f31965b |= 4;
                                this.f31968e = constantValueValueOf;
                            }
                        } else if (iO == 34) {
                            if ((this.f31965b & 8) == 8) {
                                ProtoBuf$Type protoBuf$Type = this.f31969f;
                                protoBuf$Type.getClass();
                                bVarT = ProtoBuf$Type.t(protoBuf$Type);
                            } else {
                                bVarT = null;
                            }
                            ProtoBuf$Type protoBuf$Type2 = (ProtoBuf$Type) dVar.h(ProtoBuf$Type.f32005u, fVar);
                            this.f31969f = protoBuf$Type2;
                            if (bVarT != null) {
                                bVarT.q(protoBuf$Type2);
                                this.f31969f = bVarT.p();
                            }
                            this.f31965b |= 8;
                        } else if (iO != 40) {
                            a aVar = f31963m;
                            if (iO == 50) {
                                if ((i10 & 32) != 32) {
                                    this.f31971h = new ArrayList();
                                    i10 |= 32;
                                }
                                this.f31971h.add((ProtoBuf$Expression) dVar.h(aVar, fVar));
                            } else if (iO == 58) {
                                if ((i10 & 64) != 64) {
                                    this.f31972i = new ArrayList();
                                    i10 |= 64;
                                }
                                this.f31972i.add((ProtoBuf$Expression) dVar.h(aVar, fVar));
                            } else if (!dVar.r(iO, eVarJ)) {
                            }
                        } else {
                            this.f31965b |= 16;
                            this.f31970g = dVar.l();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f31971h = Collections.unmodifiableList(this.f31971h);
                    }
                    if ((i10 & 64) == 64) {
                        this.f31972i = Collections.unmodifiableList(this.f31972i);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f31964a = bVarP.c();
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
        if ((i10 & 32) == 32) {
            this.f31971h = Collections.unmodifiableList(this.f31971h);
        }
        if ((i10 & 64) == 64) {
            this.f31972i = Collections.unmodifiableList(this.f31972i);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f31964a = bVarP.c();
        }
    }

    private ProtoBuf$Expression(h.b bVar) {
        super(bVar);
        this.f31973j = (byte) -1;
        this.f31974k = -1;
        this.f31964a = bVar.f32467a;
    }

    private ProtoBuf$Expression(boolean z10) {
        this.f31973j = (byte) -1;
        this.f31974k = -1;
        this.f31964a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f31973j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f31965b & 8) == 8 && !this.f31969f.a()) {
            this.f31973j = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f31971h.size(); i10++) {
            if (!this.f31971h.get(i10).a()) {
                this.f31973j = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f31972i.size(); i11++) {
            if (!this.f31972i.get(i11).a()) {
                this.f31973j = (byte) 0;
                return false;
            }
        }
        this.f31973j = (byte) 1;
        return true;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a c() {
        b bVarM = b.m();
        bVarM.o(this);
        return bVarM;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final int d() {
        int i10 = this.f31974k;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.f31965b & 1) == 1 ? e.b(1, this.f31966c) : 0;
        if ((this.f31965b & 2) == 2) {
            iB += e.b(2, this.f31967d);
        }
        if ((this.f31965b & 4) == 4) {
            iB += e.a(3, this.f31968e.getNumber());
        }
        if ((this.f31965b & 8) == 8) {
            iB += e.d(4, this.f31969f);
        }
        if ((this.f31965b & 16) == 16) {
            iB += e.b(5, this.f31970g);
        }
        for (int i11 = 0; i11 < this.f31971h.size(); i11++) {
            iB += e.d(6, this.f31971h.get(i11));
        }
        for (int i12 = 0; i12 < this.f31972i.size(); i12++) {
            iB += e.d(7, this.f31972i.get(i12));
        }
        int size = this.f31964a.size() + iB;
        this.f31974k = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        if ((this.f31965b & 1) == 1) {
            eVar.m(1, this.f31966c);
        }
        if ((this.f31965b & 2) == 2) {
            eVar.m(2, this.f31967d);
        }
        if ((this.f31965b & 4) == 4) {
            eVar.l(3, this.f31968e.getNumber());
        }
        if ((this.f31965b & 8) == 8) {
            eVar.o(4, this.f31969f);
        }
        if ((this.f31965b & 16) == 16) {
            eVar.m(5, this.f31970g);
        }
        for (int i10 = 0; i10 < this.f31971h.size(); i10++) {
            eVar.o(6, this.f31971h.get(i10));
        }
        for (int i11 = 0; i11 < this.f31972i.size(); i11++) {
            eVar.o(7, this.f31972i.get(i11));
        }
        eVar.r(this.f31964a);
    }
}
