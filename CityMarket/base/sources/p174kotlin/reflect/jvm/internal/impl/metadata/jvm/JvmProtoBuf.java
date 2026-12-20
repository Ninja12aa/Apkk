package p174kotlin.reflect.jvm.internal.impl.metadata.jvm;

import com.google.mlkit.common.MlKitException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType;
import p174kotlin.reflect.jvm.internal.impl.protobuf.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.i;
import p174kotlin.reflect.jvm.internal.impl.protobuf.j;
import p174kotlin.reflect.jvm.internal.impl.protobuf.o;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.protobuf.q;
import p174kotlin.reflect.jvm.internal.impl.protobuf.v;

/* JADX INFO: loaded from: classes3.dex */
public final class JvmProtoBuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h.f<p174kotlin.reflect.jvm.internal.impl.metadata.a, c> f32269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h.f<p174kotlin.reflect.jvm.internal.impl.metadata.d, c> f32270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h.f<p174kotlin.reflect.jvm.internal.impl.metadata.d, Integer> f32271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h.f<g, d> f32272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h.f<g, Integer> f32273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h.f<ProtoBuf$Type, List<ProtoBuf$Annotation>> f32274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h.f<ProtoBuf$Type, Boolean> f32275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h.f<ProtoBuf$TypeParameter, List<ProtoBuf$Annotation>> f32276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h.f<ProtoBuf$Class, Integer> f32277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h.f<ProtoBuf$Class, List<g>> f32278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h.f<ProtoBuf$Class, Integer> f32279k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h.f<ProtoBuf$Class, Integer> f32280l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h.f<e, Integer> f32281m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h.f<e, List<g>> f32282n;

    public static final class StringTableTypes extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final StringTableTypes f32283g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f32284h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Record> f32286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Integer> f32287c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32288d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f32289e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32290f;

        public static final class Record extends h implements q {

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public static final Record f32291m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public static final a f32292n = new a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32293a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32294b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f32295c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f32296d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Object f32297e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public Operation f32298f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public List<Integer> f32299g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int f32300h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public List<Integer> f32301i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f32302j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public byte f32303k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f32304l;

            public enum Operation implements i.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);

                private static i.b<Operation> internalValueMap = new a();
                private final int value;

                public static class a implements i.b<Operation> {
                    @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                    public final i.a a(int i10) {
                        return Operation.valueOf(i10);
                    }
                }

                Operation(int i10, int i11) {
                    this.value = i11;
                }

                public static Operation valueOf(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<Record> {
                @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
                public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                    return new Record(dVar, fVar);
                }
            }

            public static final class b extends h.b<Record, b> implements q {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f32305b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f32307d;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f32306c = 1;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public Object f32308e = "";

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public Operation f32309f = Operation.NONE;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public List<Integer> f32310g = Collections.emptyList();

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public List<Integer> f32311h = Collections.emptyList();

                private b() {
                }

                public static b m() {
                    return new b();
                }

                @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
                public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                    p(dVar, fVar);
                    return this;
                }

                @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
                public final p b() {
                    Record recordN = n();
                    if (recordN.a()) {
                        return recordN;
                    }
                    throw new v(recordN);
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
                public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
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
                    o((Record) hVar);
                    return this;
                }

                public final Record n() {
                    Record record = new Record(this);
                    int i10 = this.f32305b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    record.f32295c = this.f32306c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    record.f32296d = this.f32307d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    record.f32297e = this.f32308e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    record.f32298f = this.f32309f;
                    if ((i10 & 16) == 16) {
                        this.f32310g = Collections.unmodifiableList(this.f32310g);
                        this.f32305b &= -17;
                    }
                    record.f32299g = this.f32310g;
                    if ((this.f32305b & 32) == 32) {
                        this.f32311h = Collections.unmodifiableList(this.f32311h);
                        this.f32305b &= -33;
                    }
                    record.f32301i = this.f32311h;
                    record.f32294b = i11;
                    return record;
                }

                public final void o(Record record) {
                    if (record == Record.f32291m) {
                        return;
                    }
                    int i10 = record.f32294b;
                    if ((i10 & 1) == 1) {
                        int i11 = record.f32295c;
                        this.f32305b = 1 | this.f32305b;
                        this.f32306c = i11;
                    }
                    if ((i10 & 2) == 2) {
                        int i12 = record.f32296d;
                        this.f32305b = 2 | this.f32305b;
                        this.f32307d = i12;
                    }
                    if ((i10 & 4) == 4) {
                        this.f32305b |= 4;
                        this.f32308e = record.f32297e;
                    }
                    if ((i10 & 8) == 8) {
                        Operation operation = record.f32298f;
                        operation.getClass();
                        this.f32305b = 8 | this.f32305b;
                        this.f32309f = operation;
                    }
                    if (!record.f32299g.isEmpty()) {
                        if (this.f32310g.isEmpty()) {
                            this.f32310g = record.f32299g;
                            this.f32305b &= -17;
                        } else {
                            if ((this.f32305b & 16) != 16) {
                                this.f32310g = new ArrayList(this.f32310g);
                                this.f32305b |= 16;
                            }
                            this.f32310g.addAll(record.f32299g);
                        }
                    }
                    if (!record.f32301i.isEmpty()) {
                        if (this.f32311h.isEmpty()) {
                            this.f32311h = record.f32301i;
                            this.f32305b &= -33;
                        } else {
                            if ((this.f32305b & 32) != 32) {
                                this.f32311h = new ArrayList(this.f32311h);
                                this.f32305b |= 32;
                            }
                            this.f32311h.addAll(record.f32301i);
                        }
                    }
                    this.f32467a = this.f32467a.c(record.f32293a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x0019  */
                public final void p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                    Record record = null;
                    try {
                        try {
                            o((Record) Record.f32292n.a(dVar, fVar));
                        } catch (j e10) {
                            Record record2 = (Record) e10.f32485a;
                            try {
                                throw e10;
                            } catch (Throwable th) {
                                th = th;
                                record = record2;
                                if (record != null) {
                                    o(record);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (record != null) {
                            o(record);
                        }
                        throw th;
                    }
                }
            }

            static {
                Record record = new Record(true);
                f32291m = record;
                record.f32295c = 1;
                record.f32296d = 0;
                record.f32297e = "";
                record.f32298f = Operation.NONE;
                record.f32299g = Collections.emptyList();
                record.f32301i = Collections.emptyList();
            }

            private Record(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                this.f32300h = -1;
                this.f32302j = -1;
                this.f32303k = (byte) -1;
                this.f32304l = -1;
                this.f32295c = 1;
                boolean z10 = false;
                this.f32296d = 0;
                this.f32297e = "";
                this.f32298f = Operation.NONE;
                this.f32299g = Collections.emptyList();
                this.f32301i = Collections.emptyList();
                kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
                p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
                int i10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iO = dVar.o();
                            if (iO != 0) {
                                if (iO == 8) {
                                    this.f32294b |= 1;
                                    this.f32295c = dVar.l();
                                } else if (iO == 16) {
                                    this.f32294b |= 2;
                                    this.f32296d = dVar.l();
                                } else if (iO == 24) {
                                    int iL = dVar.l();
                                    Operation operationValueOf = Operation.valueOf(iL);
                                    if (operationValueOf == null) {
                                        eVarJ.v(iO);
                                        eVarJ.v(iL);
                                    } else {
                                        this.f32294b |= 8;
                                        this.f32298f = operationValueOf;
                                    }
                                } else if (iO == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f32299g = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f32299g.add(Integer.valueOf(dVar.l()));
                                } else if (iO == 34) {
                                    int iE = dVar.e(dVar.l());
                                    if ((i10 & 16) != 16 && dVar.b() > 0) {
                                        this.f32299g = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (dVar.b() > 0) {
                                        this.f32299g.add(Integer.valueOf(dVar.l()));
                                    }
                                    dVar.d(iE);
                                } else if (iO == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f32301i = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f32301i.add(Integer.valueOf(dVar.l()));
                                } else if (iO == 42) {
                                    int iE2 = dVar.e(dVar.l());
                                    if ((i10 & 32) != 32 && dVar.b() > 0) {
                                        this.f32301i = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (dVar.b() > 0) {
                                        this.f32301i.add(Integer.valueOf(dVar.l()));
                                    }
                                    dVar.d(iE2);
                                } else if (iO == 50) {
                                    o oVarF = dVar.f();
                                    this.f32294b |= 4;
                                    this.f32297e = oVarF;
                                } else if (!dVar.r(iO, eVarJ)) {
                                }
                            }
                            z10 = true;
                        } catch (Throwable th) {
                            if ((i10 & 16) == 16) {
                                this.f32299g = Collections.unmodifiableList(this.f32299g);
                            }
                            if ((i10 & 32) == 32) {
                                this.f32301i = Collections.unmodifiableList(this.f32301i);
                            }
                            try {
                                eVarJ.i();
                            } catch (IOException unused) {
                            } finally {
                                this.f32293a = bVarP.c();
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
                if ((i10 & 16) == 16) {
                    this.f32299g = Collections.unmodifiableList(this.f32299g);
                }
                if ((i10 & 32) == 32) {
                    this.f32301i = Collections.unmodifiableList(this.f32301i);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused2) {
                } finally {
                    this.f32293a = bVarP.c();
                }
            }

            private Record(h.b bVar) {
                super(bVar);
                this.f32300h = -1;
                this.f32302j = -1;
                this.f32303k = (byte) -1;
                this.f32304l = -1;
                this.f32293a = bVar.f32467a;
            }

            private Record(boolean z10) {
                this.f32300h = -1;
                this.f32302j = -1;
                this.f32303k = (byte) -1;
                this.f32304l = -1;
                this.f32293a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
            public final boolean a() {
                byte b10 = this.f32303k;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f32303k = (byte) 1;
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
                p174kotlin.reflect.jvm.internal.impl.protobuf.c oVar;
                int i10 = this.f32304l;
                if (i10 != -1) {
                    return i10;
                }
                int iB = (this.f32294b & 1) == 1 ? p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(1, this.f32295c) : 0;
                if ((this.f32294b & 2) == 2) {
                    iB += p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(2, this.f32296d);
                }
                if ((this.f32294b & 8) == 8) {
                    iB += p174kotlin.reflect.jvm.internal.impl.protobuf.e.a(3, this.f32298f.getNumber());
                }
                int iC = 0;
                for (int i11 = 0; i11 < this.f32299g.size(); i11++) {
                    iC += p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(this.f32299g.get(i11).intValue());
                }
                int iC2 = iB + iC;
                if (!this.f32299g.isEmpty()) {
                    iC2 = iC2 + 1 + p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(iC);
                }
                this.f32300h = iC;
                int iC3 = 0;
                for (int i12 = 0; i12 < this.f32301i.size(); i12++) {
                    iC3 += p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(this.f32301i.get(i12).intValue());
                }
                int size = iC2 + iC3;
                if (!this.f32301i.isEmpty()) {
                    size = size + 1 + p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(iC3);
                }
                this.f32302j = iC3;
                if ((this.f32294b & 4) == 4) {
                    Object obj = this.f32297e;
                    if (obj instanceof String) {
                        String str = (String) obj;
                        o oVar2 = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
                        try {
                            oVar = new o(str.getBytes("UTF-8"));
                            this.f32297e = oVar;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        oVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
                    }
                    size += oVar.size() + p174kotlin.reflect.jvm.internal.impl.protobuf.e.f(oVar.size()) + p174kotlin.reflect.jvm.internal.impl.protobuf.e.h(6);
                }
                int size2 = this.f32293a.size() + size;
                this.f32304l = size2;
                return size2;
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
            public final p.a f() {
                return b.m();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
            public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
                p174kotlin.reflect.jvm.internal.impl.protobuf.c oVar;
                d();
                if ((this.f32294b & 1) == 1) {
                    eVar.m(1, this.f32295c);
                }
                if ((this.f32294b & 2) == 2) {
                    eVar.m(2, this.f32296d);
                }
                if ((this.f32294b & 8) == 8) {
                    eVar.l(3, this.f32298f.getNumber());
                }
                if (this.f32299g.size() > 0) {
                    eVar.v(34);
                    eVar.v(this.f32300h);
                }
                for (int i10 = 0; i10 < this.f32299g.size(); i10++) {
                    eVar.n(this.f32299g.get(i10).intValue());
                }
                if (this.f32301i.size() > 0) {
                    eVar.v(42);
                    eVar.v(this.f32302j);
                }
                for (int i11 = 0; i11 < this.f32301i.size(); i11++) {
                    eVar.n(this.f32301i.get(i11).intValue());
                }
                if ((this.f32294b & 4) == 4) {
                    Object obj = this.f32297e;
                    if (obj instanceof String) {
                        String str = (String) obj;
                        o oVar2 = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
                        try {
                            oVar = new o(str.getBytes("UTF-8"));
                            this.f32297e = oVar;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        oVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
                    }
                    eVar.x(6, 2);
                    eVar.v(oVar.size());
                    eVar.r(oVar);
                }
                eVar.r(this.f32293a);
            }
        }

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<StringTableTypes> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                return new StringTableTypes(dVar, fVar);
            }
        }

        public static final class b extends h.b<StringTableTypes, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32312b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public List<Record> f32313c = Collections.emptyList();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public List<Integer> f32314d = Collections.emptyList();

            private b() {
            }

            public static b m() {
                return new b();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                p(dVar, fVar);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final p b() {
                StringTableTypes stringTableTypesN = n();
                if (stringTableTypesN.a()) {
                    return stringTableTypesN;
                }
                throw new v(stringTableTypesN);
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
            public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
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
                o((StringTableTypes) hVar);
                return this;
            }

            public final StringTableTypes n() {
                StringTableTypes stringTableTypes = new StringTableTypes(this);
                if ((this.f32312b & 1) == 1) {
                    this.f32313c = Collections.unmodifiableList(this.f32313c);
                    this.f32312b &= -2;
                }
                stringTableTypes.f32286b = this.f32313c;
                if ((this.f32312b & 2) == 2) {
                    this.f32314d = Collections.unmodifiableList(this.f32314d);
                    this.f32312b &= -3;
                }
                stringTableTypes.f32287c = this.f32314d;
                return stringTableTypes;
            }

            public final void o(StringTableTypes stringTableTypes) {
                if (stringTableTypes == StringTableTypes.f32283g) {
                    return;
                }
                if (!stringTableTypes.f32286b.isEmpty()) {
                    if (this.f32313c.isEmpty()) {
                        this.f32313c = stringTableTypes.f32286b;
                        this.f32312b &= -2;
                    } else {
                        if ((this.f32312b & 1) != 1) {
                            this.f32313c = new ArrayList(this.f32313c);
                            this.f32312b |= 1;
                        }
                        this.f32313c.addAll(stringTableTypes.f32286b);
                    }
                }
                if (!stringTableTypes.f32287c.isEmpty()) {
                    if (this.f32314d.isEmpty()) {
                        this.f32314d = stringTableTypes.f32287c;
                        this.f32312b &= -3;
                    } else {
                        if ((this.f32312b & 2) != 2) {
                            this.f32314d = new ArrayList(this.f32314d);
                            this.f32312b |= 2;
                        }
                        this.f32314d.addAll(stringTableTypes.f32287c);
                    }
                }
                this.f32467a = this.f32467a.c(stringTableTypes.f32285a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                StringTableTypes stringTableTypes = null;
                try {
                    try {
                        o((StringTableTypes) StringTableTypes.f32284h.a(dVar, fVar));
                    } catch (j e10) {
                        StringTableTypes stringTableTypes2 = (StringTableTypes) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            stringTableTypes = stringTableTypes2;
                            if (stringTableTypes != null) {
                                o(stringTableTypes);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (stringTableTypes != null) {
                        o(stringTableTypes);
                    }
                    throw th;
                }
            }
        }

        static {
            StringTableTypes stringTableTypes = new StringTableTypes(true);
            f32283g = stringTableTypes;
            stringTableTypes.f32286b = Collections.emptyList();
            stringTableTypes.f32287c = Collections.emptyList();
        }

        private StringTableTypes(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
            this.f32288d = -1;
            this.f32289e = (byte) -1;
            this.f32290f = -1;
            this.f32286b = Collections.emptyList();
            this.f32287c = Collections.emptyList();
            kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
            p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        try {
                            int iO = dVar.o();
                            if (iO != 0) {
                                if (iO == 10) {
                                    if ((i10 & 1) != 1) {
                                        this.f32286b = new ArrayList();
                                        i10 |= 1;
                                    }
                                    this.f32286b.add((Record) dVar.h(Record.f32292n, fVar));
                                } else if (iO == 40) {
                                    if ((i10 & 2) != 2) {
                                        this.f32287c = new ArrayList();
                                        i10 |= 2;
                                    }
                                    this.f32287c.add(Integer.valueOf(dVar.l()));
                                } else if (iO == 42) {
                                    int iE = dVar.e(dVar.l());
                                    if ((i10 & 2) != 2 && dVar.b() > 0) {
                                        this.f32287c = new ArrayList();
                                        i10 |= 2;
                                    }
                                    while (dVar.b() > 0) {
                                        this.f32287c.add(Integer.valueOf(dVar.l()));
                                    }
                                    dVar.d(iE);
                                } else if (!dVar.r(iO, eVarJ)) {
                                }
                            }
                            z10 = true;
                        } catch (j e10) {
                            e10.f32485a = this;
                            throw e10;
                        }
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f32485a = this;
                        throw jVar;
                    }
                } catch (Throwable th) {
                    if ((i10 & 1) == 1) {
                        this.f32286b = Collections.unmodifiableList(this.f32286b);
                    }
                    if ((i10 & 2) == 2) {
                        this.f32287c = Collections.unmodifiableList(this.f32287c);
                    }
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32285a = bVarP.c();
                    }
                    throw th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f32286b = Collections.unmodifiableList(this.f32286b);
            }
            if ((i10 & 2) == 2) {
                this.f32287c = Collections.unmodifiableList(this.f32287c);
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f32285a = bVarP.c();
            }
        }

        private StringTableTypes(h.b bVar) {
            super(bVar);
            this.f32288d = -1;
            this.f32289e = (byte) -1;
            this.f32290f = -1;
            this.f32285a = bVar.f32467a;
        }

        private StringTableTypes(boolean z10) {
            this.f32288d = -1;
            this.f32289e = (byte) -1;
            this.f32290f = -1;
            this.f32285a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f32289e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32289e = (byte) 1;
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
            int i10 = this.f32290f;
            if (i10 != -1) {
                return i10;
            }
            int iD = 0;
            for (int i11 = 0; i11 < this.f32286b.size(); i11++) {
                iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(1, this.f32286b.get(i11));
            }
            int iC = 0;
            for (int i12 = 0; i12 < this.f32287c.size(); i12++) {
                iC += p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(this.f32287c.get(i12).intValue());
            }
            int iC2 = iD + iC;
            if (!this.f32287c.isEmpty()) {
                iC2 = iC2 + 1 + p174kotlin.reflect.jvm.internal.impl.protobuf.e.c(iC);
            }
            this.f32288d = iC;
            int size = this.f32285a.size() + iC2;
            this.f32290f = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
            d();
            for (int i10 = 0; i10 < this.f32286b.size(); i10++) {
                eVar.o(1, this.f32286b.get(i10));
            }
            if (this.f32287c.size() > 0) {
                eVar.v(42);
                eVar.v(this.f32288d);
            }
            for (int i11 = 0; i11 < this.f32287c.size(); i11++) {
                eVar.n(this.f32287c.get(i11).intValue());
            }
            eVar.r(this.f32285a);
        }
    }

    public static final class b extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f32315g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f32316h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f32321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32322f;

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                return new b(dVar, fVar);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf$b$b, reason: collision with other inner class name */
        public static final class C0402b extends h.b<b, C0402b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32323b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f32324c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f32325d;

            private C0402b() {
            }

            public static C0402b m() {
                return new C0402b();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                p(dVar, fVar);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final p b() {
                b bVarN = n();
                if (bVarN.a()) {
                    return bVarN;
                }
                throw new v(bVarN);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
            /* JADX INFO: renamed from: clone */
            public final Object i() {
                C0402b c0402b = new C0402b();
                c0402b.o(n());
                return c0402b;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b, p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
            /* JADX INFO: renamed from: i */
            public final p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a clone() {
                C0402b c0402b = new C0402b();
                c0402b.o(n());
                return c0402b;
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a
            /* JADX INFO: renamed from: j */
            public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                p(dVar, fVar);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            /* JADX INFO: renamed from: k */
            public final h.b clone() {
                C0402b c0402b = new C0402b();
                c0402b.o(n());
                return c0402b;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.h.b
            public final /* bridge */ /* synthetic */ h.b l(h hVar) {
                o((b) hVar);
                return this;
            }

            public final b n() {
                b bVar = new b(this);
                int i10 = this.f32323b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f32319c = this.f32324c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f32320d = this.f32325d;
                bVar.f32318b = i11;
                return bVar;
            }

            public final void o(b bVar) {
                if (bVar == b.f32315g) {
                    return;
                }
                int i10 = bVar.f32318b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f32319c;
                    this.f32323b = 1 | this.f32323b;
                    this.f32324c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = bVar.f32320d;
                    this.f32323b = 2 | this.f32323b;
                    this.f32325d = i12;
                }
                this.f32467a = this.f32467a.c(bVar.f32317a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                b bVar = null;
                try {
                    try {
                        o((b) b.f32316h.a(dVar, fVar));
                    } catch (j e10) {
                        b bVar2 = (b) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar2;
                            if (bVar != null) {
                                o(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        o(bVar);
                    }
                    throw th;
                }
            }
        }

        static {
            b bVar = new b(true);
            f32315g = bVar;
            bVar.f32319c = 0;
            bVar.f32320d = 0;
        }

        private b(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
            this.f32321e = (byte) -1;
            this.f32322f = -1;
            boolean z10 = false;
            this.f32319c = 0;
            this.f32320d = 0;
            kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
            p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
            while (!z10) {
                try {
                    try {
                        try {
                            int iO = dVar.o();
                            if (iO != 0) {
                                if (iO == 8) {
                                    this.f32318b |= 1;
                                    this.f32319c = dVar.l();
                                } else if (iO == 16) {
                                    this.f32318b |= 2;
                                    this.f32320d = dVar.l();
                                } else if (!dVar.r(iO, eVarJ)) {
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            j jVar = new j(e10.getMessage());
                            jVar.f32485a = this;
                            throw jVar;
                        }
                    } catch (j e11) {
                        e11.f32485a = this;
                        throw e11;
                    }
                } catch (Throwable th) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32317a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f32317a = bVarP.c();
            }
        }

        private b(h.b bVar) {
            super(bVar);
            this.f32321e = (byte) -1;
            this.f32322f = -1;
            this.f32317a = bVar.f32467a;
        }

        private b(boolean z10) {
            this.f32321e = (byte) -1;
            this.f32322f = -1;
            this.f32317a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f32321e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32321e = (byte) 1;
            return true;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a c() {
            C0402b c0402bM = C0402b.m();
            c0402bM.o(this);
            return c0402bM;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final int d() {
            int i10 = this.f32322f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f32318b & 1) == 1 ? p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(1, this.f32319c) : 0;
            if ((this.f32318b & 2) == 2) {
                iB += p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(2, this.f32320d);
            }
            int size = this.f32317a.size() + iB;
            this.f32322f = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return C0402b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
            d();
            if ((this.f32318b & 1) == 1) {
                eVar.m(1, this.f32319c);
            }
            if ((this.f32318b & 2) == 2) {
                eVar.m(2, this.f32320d);
            }
            eVar.r(this.f32317a);
        }
    }

    public static final class c extends h implements q {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f32326g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f32327h = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f32331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte f32332e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f32333f;

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                return new c(dVar, fVar);
            }
        }

        public static final class b extends h.b<c, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32334b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f32335c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f32336d;

            private b() {
            }

            public static b m() {
                return new b();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                p(dVar, fVar);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final p b() {
                c cVarN = n();
                if (cVarN.a()) {
                    return cVarN;
                }
                throw new v(cVarN);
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
            public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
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
                o((c) hVar);
                return this;
            }

            public final c n() {
                c cVar = new c(this);
                int i10 = this.f32334b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f32330c = this.f32335c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f32331d = this.f32336d;
                cVar.f32329b = i11;
                return cVar;
            }

            public final void o(c cVar) {
                if (cVar == c.f32326g) {
                    return;
                }
                int i10 = cVar.f32329b;
                if ((i10 & 1) == 1) {
                    int i11 = cVar.f32330c;
                    this.f32334b = 1 | this.f32334b;
                    this.f32335c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = cVar.f32331d;
                    this.f32334b = 2 | this.f32334b;
                    this.f32336d = i12;
                }
                this.f32467a = this.f32467a.c(cVar.f32328a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                c cVar = null;
                try {
                    try {
                        o((c) c.f32327h.a(dVar, fVar));
                    } catch (j e10) {
                        c cVar2 = (c) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar2;
                            if (cVar != null) {
                                o(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        o(cVar);
                    }
                    throw th;
                }
            }
        }

        static {
            c cVar = new c(true);
            f32326g = cVar;
            cVar.f32330c = 0;
            cVar.f32331d = 0;
        }

        private c(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
            this.f32332e = (byte) -1;
            this.f32333f = -1;
            boolean z10 = false;
            this.f32330c = 0;
            this.f32331d = 0;
            kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
            p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
            while (!z10) {
                try {
                    try {
                        try {
                            int iO = dVar.o();
                            if (iO != 0) {
                                if (iO == 8) {
                                    this.f32329b |= 1;
                                    this.f32330c = dVar.l();
                                } else if (iO == 16) {
                                    this.f32329b |= 2;
                                    this.f32331d = dVar.l();
                                } else if (!dVar.r(iO, eVarJ)) {
                                }
                            }
                            z10 = true;
                        } catch (IOException e10) {
                            j jVar = new j(e10.getMessage());
                            jVar.f32485a = this;
                            throw jVar;
                        }
                    } catch (j e11) {
                        e11.f32485a = this;
                        throw e11;
                    }
                } catch (Throwable th) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32328a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f32328a = bVarP.c();
            }
        }

        private c(h.b bVar) {
            super(bVar);
            this.f32332e = (byte) -1;
            this.f32333f = -1;
            this.f32328a = bVar.f32467a;
        }

        private c(boolean z10) {
            this.f32332e = (byte) -1;
            this.f32333f = -1;
            this.f32328a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
        }

        public static b j(c cVar) {
            b bVarM = b.m();
            bVarM.o(cVar);
            return bVarM;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f32332e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32332e = (byte) 1;
            return true;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a c() {
            return j(this);
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final int d() {
            int i10 = this.f32333f;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f32329b & 1) == 1 ? p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(1, this.f32330c) : 0;
            if ((this.f32329b & 2) == 2) {
                iB += p174kotlin.reflect.jvm.internal.impl.protobuf.e.b(2, this.f32331d);
            }
            int size = this.f32328a.size() + iB;
            this.f32333f = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
            d();
            if ((this.f32329b & 1) == 1) {
                eVar.m(1, this.f32330c);
            }
            if ((this.f32329b & 2) == 2) {
                eVar.m(2, this.f32331d);
            }
            eVar.r(this.f32328a);
        }
    }

    public static final class d extends h implements q {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final d f32337j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f32338k = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f32341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f32342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f32343e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f32344f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c f32345g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte f32346h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f32347i;

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
                return new d(dVar, fVar);
            }
        }

        public static final class b extends h.b<d, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f32348b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public b f32349c = b.f32315g;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public c f32350d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public c f32351e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public c f32352f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public c f32353g;

            private b() {
                c cVar = c.f32326g;
                this.f32350d = cVar;
                this.f32351e = cVar;
                this.f32352f = cVar;
                this.f32353g = cVar;
            }

            public static b m() {
                return new b();
            }

            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a, kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final /* bridge */ /* synthetic */ p.a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                p(dVar, fVar);
                return this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.p.a
            public final p b() {
                d dVarN = n();
                if (dVarN.a()) {
                    return dVarN;
                }
                throw new v(dVarN);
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
            public final /* bridge */ /* synthetic */ p174kotlin.reflect.jvm.internal.impl.protobuf.a.AbstractC0404a S(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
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
                o((d) hVar);
                return this;
            }

            public final d n() {
                d dVar = new d(this);
                int i10 = this.f32348b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f32341c = this.f32349c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f32342d = this.f32350d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f32343e = this.f32351e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f32344f = this.f32352f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f32345g = this.f32353g;
                dVar.f32340b = i11;
                return dVar;
            }

            public final void o(d dVar) {
                c cVar;
                c cVar2;
                c cVar3;
                c cVar4;
                b bVar;
                if (dVar == d.f32337j) {
                    return;
                }
                if ((dVar.f32340b & 1) == 1) {
                    b bVar2 = dVar.f32341c;
                    if ((this.f32348b & 1) != 1 || (bVar = this.f32349c) == b.f32315g) {
                        this.f32349c = bVar2;
                    } else {
                        b.C0402b c0402bM = b.C0402b.m();
                        c0402bM.o(bVar);
                        c0402bM.o(bVar2);
                        this.f32349c = c0402bM.n();
                    }
                    this.f32348b |= 1;
                }
                if ((dVar.f32340b & 2) == 2) {
                    c cVar5 = dVar.f32342d;
                    if ((this.f32348b & 2) != 2 || (cVar4 = this.f32350d) == c.f32326g) {
                        this.f32350d = cVar5;
                    } else {
                        c.b bVarJ = c.j(cVar4);
                        bVarJ.o(cVar5);
                        this.f32350d = bVarJ.n();
                    }
                    this.f32348b |= 2;
                }
                if ((dVar.f32340b & 4) == 4) {
                    c cVar6 = dVar.f32343e;
                    if ((this.f32348b & 4) != 4 || (cVar3 = this.f32351e) == c.f32326g) {
                        this.f32351e = cVar6;
                    } else {
                        c.b bVarJ2 = c.j(cVar3);
                        bVarJ2.o(cVar6);
                        this.f32351e = bVarJ2.n();
                    }
                    this.f32348b |= 4;
                }
                if ((dVar.f32340b & 8) == 8) {
                    c cVar7 = dVar.f32344f;
                    if ((this.f32348b & 8) != 8 || (cVar2 = this.f32352f) == c.f32326g) {
                        this.f32352f = cVar7;
                    } else {
                        c.b bVarJ3 = c.j(cVar2);
                        bVarJ3.o(cVar7);
                        this.f32352f = bVarJ3.n();
                    }
                    this.f32348b |= 8;
                }
                if ((dVar.f32340b & 16) == 16) {
                    c cVar8 = dVar.f32345g;
                    if ((this.f32348b & 16) != 16 || (cVar = this.f32353g) == c.f32326g) {
                        this.f32353g = cVar8;
                    } else {
                        c.b bVarJ4 = c.j(cVar);
                        bVarJ4.o(cVar8);
                        this.f32353g = bVarJ4.n();
                    }
                    this.f32348b |= 16;
                }
                this.f32467a = this.f32467a.c(dVar.f32339a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) throws Throwable {
                d dVar2 = null;
                try {
                    try {
                        o((d) d.f32338k.a(dVar, fVar));
                    } catch (j e10) {
                        d dVar3 = (d) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            dVar2 = dVar3;
                            if (dVar2 != null) {
                                o(dVar2);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dVar2 != null) {
                        o(dVar2);
                    }
                    throw th;
                }
            }
        }

        static {
            d dVar = new d(true);
            f32337j = dVar;
            dVar.f32341c = b.f32315g;
            c cVar = c.f32326g;
            dVar.f32342d = cVar;
            dVar.f32343e = cVar;
            dVar.f32344f = cVar;
            dVar.f32345g = cVar;
        }

        private d(p174kotlin.reflect.jvm.internal.impl.protobuf.d dVar, f fVar) {
            this.f32346h = (byte) -1;
            this.f32347i = -1;
            this.f32341c = b.f32315g;
            c cVar = c.f32326g;
            this.f32342d = cVar;
            this.f32343e = cVar;
            this.f32344f = cVar;
            this.f32345g = cVar;
            kotlin.reflect.jvm.internal.impl.protobuf.c.b bVarP = p174kotlin.reflect.jvm.internal.impl.protobuf.c.p();
            p174kotlin.reflect.jvm.internal.impl.protobuf.e eVarJ = p174kotlin.reflect.jvm.internal.impl.protobuf.e.j(bVarP, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            c.b bVarJ = null;
                            b.C0402b c0402bM = null;
                            c.b bVarJ2 = null;
                            c.b bVarJ3 = null;
                            c.b bVarJ4 = null;
                            if (iO == 10) {
                                if ((this.f32340b & 1) == 1) {
                                    b bVar = this.f32341c;
                                    bVar.getClass();
                                    c0402bM = b.C0402b.m();
                                    c0402bM.o(bVar);
                                }
                                b bVar2 = (b) dVar.h(b.f32316h, fVar);
                                this.f32341c = bVar2;
                                if (c0402bM != null) {
                                    c0402bM.o(bVar2);
                                    this.f32341c = c0402bM.n();
                                }
                                this.f32340b |= 1;
                            } else if (iO == 18) {
                                if ((this.f32340b & 2) == 2) {
                                    c cVar2 = this.f32342d;
                                    cVar2.getClass();
                                    bVarJ2 = c.j(cVar2);
                                }
                                c cVar3 = (c) dVar.h(c.f32327h, fVar);
                                this.f32342d = cVar3;
                                if (bVarJ2 != null) {
                                    bVarJ2.o(cVar3);
                                    this.f32342d = bVarJ2.n();
                                }
                                this.f32340b |= 2;
                            } else if (iO == 26) {
                                if ((this.f32340b & 4) == 4) {
                                    c cVar4 = this.f32343e;
                                    cVar4.getClass();
                                    bVarJ3 = c.j(cVar4);
                                }
                                c cVar5 = (c) dVar.h(c.f32327h, fVar);
                                this.f32343e = cVar5;
                                if (bVarJ3 != null) {
                                    bVarJ3.o(cVar5);
                                    this.f32343e = bVarJ3.n();
                                }
                                this.f32340b |= 4;
                            } else if (iO == 34) {
                                if ((this.f32340b & 8) == 8) {
                                    c cVar6 = this.f32344f;
                                    cVar6.getClass();
                                    bVarJ4 = c.j(cVar6);
                                }
                                c cVar7 = (c) dVar.h(c.f32327h, fVar);
                                this.f32344f = cVar7;
                                if (bVarJ4 != null) {
                                    bVarJ4.o(cVar7);
                                    this.f32344f = bVarJ4.n();
                                }
                                this.f32340b |= 8;
                            } else if (iO == 42) {
                                if ((this.f32340b & 16) == 16) {
                                    c cVar8 = this.f32345g;
                                    cVar8.getClass();
                                    bVarJ = c.j(cVar8);
                                }
                                c cVar9 = (c) dVar.h(c.f32327h, fVar);
                                this.f32345g = cVar9;
                                if (bVarJ != null) {
                                    bVarJ.o(cVar9);
                                    this.f32345g = bVarJ.n();
                                }
                                this.f32340b |= 16;
                            } else if (!dVar.r(iO, eVarJ)) {
                            }
                        }
                        z10 = true;
                    } catch (j e10) {
                        e10.f32485a = this;
                        throw e10;
                    } catch (IOException e11) {
                        j jVar = new j(e11.getMessage());
                        jVar.f32485a = this;
                        throw jVar;
                    }
                } catch (Throwable th) {
                    try {
                        eVarJ.i();
                    } catch (IOException unused) {
                    } finally {
                        this.f32339a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f32339a = bVarP.c();
            }
        }

        private d(h.b bVar) {
            super(bVar);
            this.f32346h = (byte) -1;
            this.f32347i = -1;
            this.f32339a = bVar.f32467a;
        }

        private d(boolean z10) {
            this.f32346h = (byte) -1;
            this.f32347i = -1;
            this.f32339a = p174kotlin.reflect.jvm.internal.impl.protobuf.c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f32346h;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f32346h = (byte) 1;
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
            int i10 = this.f32347i;
            if (i10 != -1) {
                return i10;
            }
            int iD = (this.f32340b & 1) == 1 ? p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(1, this.f32341c) : 0;
            if ((this.f32340b & 2) == 2) {
                iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(2, this.f32342d);
            }
            if ((this.f32340b & 4) == 4) {
                iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(3, this.f32343e);
            }
            if ((this.f32340b & 8) == 8) {
                iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(4, this.f32344f);
            }
            if ((this.f32340b & 16) == 16) {
                iD += p174kotlin.reflect.jvm.internal.impl.protobuf.e.d(5, this.f32345g);
            }
            int size = this.f32339a.size() + iD;
            this.f32347i = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(p174kotlin.reflect.jvm.internal.impl.protobuf.e eVar) {
            d();
            if ((this.f32340b & 1) == 1) {
                eVar.o(1, this.f32341c);
            }
            if ((this.f32340b & 2) == 2) {
                eVar.o(2, this.f32342d);
            }
            if ((this.f32340b & 4) == 4) {
                eVar.o(3, this.f32343e);
            }
            if ((this.f32340b & 8) == 8) {
                eVar.o(4, this.f32344f);
            }
            if ((this.f32340b & 16) == 16) {
                eVar.o(5, this.f32345g);
            }
            eVar.r(this.f32339a);
        }
    }

    static {
        p174kotlin.reflect.jvm.internal.impl.metadata.a aVar = p174kotlin.reflect.jvm.internal.impl.metadata.a.f32091i;
        c cVar = c.f32326g;
        WireFormat$FieldType wireFormat$FieldType = WireFormat$FieldType.MESSAGE;
        f32269a = h.i(aVar, cVar, cVar, 100, wireFormat$FieldType, c.class);
        p174kotlin.reflect.jvm.internal.impl.metadata.d dVar = p174kotlin.reflect.jvm.internal.impl.metadata.d.f32121u;
        f32270b = h.i(dVar, cVar, cVar, 100, wireFormat$FieldType, c.class);
        WireFormat$FieldType wireFormat$FieldType2 = WireFormat$FieldType.INT32;
        f32271c = h.i(dVar, 0, null, 101, wireFormat$FieldType2, Integer.class);
        g gVar = g.f32189u;
        d dVar2 = d.f32337j;
        f32272d = h.i(gVar, dVar2, dVar2, 100, wireFormat$FieldType, d.class);
        f32273e = h.i(gVar, 0, null, 101, wireFormat$FieldType2, Integer.class);
        ProtoBuf$Type protoBuf$Type = ProtoBuf$Type.f32004t;
        ProtoBuf$Annotation protoBuf$Annotation = ProtoBuf$Annotation.f31835g;
        f32274f = h.e(protoBuf$Type, protoBuf$Annotation, 100, wireFormat$FieldType, ProtoBuf$Annotation.class);
        f32275g = h.i(protoBuf$Type, Boolean.FALSE, null, 101, WireFormat$FieldType.BOOL, Boolean.class);
        f32276h = h.e(ProtoBuf$TypeParameter.f32052m, protoBuf$Annotation, 100, wireFormat$FieldType, ProtoBuf$Annotation.class);
        ProtoBuf$Class protoBuf$Class = ProtoBuf$Class.f31886J;
        f32277i = h.i(protoBuf$Class, 0, null, 101, wireFormat$FieldType2, Integer.class);
        f32278j = h.e(protoBuf$Class, gVar, MlKitException.MODEL_HASH_MISMATCH, wireFormat$FieldType, g.class);
        f32279k = h.i(protoBuf$Class, 0, null, 103, wireFormat$FieldType2, Integer.class);
        f32280l = h.i(protoBuf$Class, 0, null, 104, wireFormat$FieldType2, Integer.class);
        e eVar = e.f32157k;
        f32281m = h.i(eVar, 0, null, 101, wireFormat$FieldType2, Integer.class);
        f32282n = h.e(eVar, gVar, MlKitException.MODEL_HASH_MISMATCH, wireFormat$FieldType, g.class);
    }
}
