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
public final class ProtoBuf$QualifiedNameTable extends h implements q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ProtoBuf$QualifiedNameTable f31983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f31984f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<QualifiedName> f31986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f31987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31988d;

    public static final class QualifiedName extends h implements q {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final QualifiedName f31989h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f31990i = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f31991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31993c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31994d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Kind f31995e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public byte f31996f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31997g;

        public enum Kind implements i.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);

            private static i.b<Kind> internalValueMap = new a();
            private final int value;

            public static class a implements i.b<Kind> {
                @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
                public final i.a a(int i10) {
                    return Kind.valueOf(i10);
                }
            }

            Kind(int i10, int i11) {
                this.value = i11;
            }

            public static Kind valueOf(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
            public final int getNumber() {
                return this.value;
            }
        }

        public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<QualifiedName> {
            @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
            public final Object a(d dVar, f fVar) {
                return new QualifiedName(dVar, fVar);
            }
        }

        public static final class b extends h.b<QualifiedName, b> implements q {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f31998b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f32000d;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f31999c = -1;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Kind f32001e = Kind.PACKAGE;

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
                QualifiedName qualifiedNameN = n();
                if (qualifiedNameN.a()) {
                    return qualifiedNameN;
                }
                throw new v(qualifiedNameN);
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
                o((QualifiedName) hVar);
                return this;
            }

            public final QualifiedName n() {
                QualifiedName qualifiedName = new QualifiedName(this);
                int i10 = this.f31998b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                qualifiedName.f31993c = this.f31999c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                qualifiedName.f31994d = this.f32000d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                qualifiedName.f31995e = this.f32001e;
                qualifiedName.f31992b = i11;
                return qualifiedName;
            }

            public final void o(QualifiedName qualifiedName) {
                if (qualifiedName == QualifiedName.f31989h) {
                    return;
                }
                int i10 = qualifiedName.f31992b;
                if ((i10 & 1) == 1) {
                    int i11 = qualifiedName.f31993c;
                    this.f31998b = 1 | this.f31998b;
                    this.f31999c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = qualifiedName.f31994d;
                    this.f31998b = 2 | this.f31998b;
                    this.f32000d = i12;
                }
                if ((i10 & 4) == 4) {
                    Kind kind = qualifiedName.f31995e;
                    kind.getClass();
                    this.f31998b = 4 | this.f31998b;
                    this.f32001e = kind;
                }
                this.f32467a = this.f32467a.c(qualifiedName.f31991a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x0019  */
            public final void p(d dVar, f fVar) throws Throwable {
                QualifiedName qualifiedName = null;
                try {
                    try {
                        o((QualifiedName) QualifiedName.f31990i.a(dVar, fVar));
                    } catch (j e10) {
                        QualifiedName qualifiedName2 = (QualifiedName) e10.f32485a;
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            qualifiedName = qualifiedName2;
                            if (qualifiedName != null) {
                                o(qualifiedName);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (qualifiedName != null) {
                        o(qualifiedName);
                    }
                    throw th;
                }
            }
        }

        static {
            QualifiedName qualifiedName = new QualifiedName(true);
            f31989h = qualifiedName;
            qualifiedName.f31993c = -1;
            qualifiedName.f31994d = 0;
            qualifiedName.f31995e = Kind.PACKAGE;
        }

        private QualifiedName(d dVar, f fVar) {
            this.f31996f = (byte) -1;
            this.f31997g = -1;
            this.f31993c = -1;
            boolean z10 = false;
            this.f31994d = 0;
            this.f31995e = Kind.PACKAGE;
            c.b bVarP = c.p();
            e eVarJ = e.j(bVarP, 1);
            while (!z10) {
                try {
                    try {
                        int iO = dVar.o();
                        if (iO != 0) {
                            if (iO == 8) {
                                this.f31992b |= 1;
                                this.f31993c = dVar.l();
                            } else if (iO == 16) {
                                this.f31992b |= 2;
                                this.f31994d = dVar.l();
                            } else if (iO == 24) {
                                int iL = dVar.l();
                                Kind kindValueOf = Kind.valueOf(iL);
                                if (kindValueOf == null) {
                                    eVarJ.v(iO);
                                    eVarJ.v(iL);
                                } else {
                                    this.f31992b |= 4;
                                    this.f31995e = kindValueOf;
                                }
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
                        this.f31991a = bVarP.c();
                    }
                    throw th;
                }
            }
            try {
                eVarJ.i();
            } catch (IOException unused2) {
            } finally {
                this.f31991a = bVarP.c();
            }
        }

        private QualifiedName(h.b bVar) {
            super(bVar);
            this.f31996f = (byte) -1;
            this.f31997g = -1;
            this.f31991a = bVar.f32467a;
        }

        private QualifiedName(boolean z10) {
            this.f31996f = (byte) -1;
            this.f31997g = -1;
            this.f31991a = c.f32436a;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
        public final boolean a() {
            byte b10 = this.f31996f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f31992b & 2) == 2) {
                this.f31996f = (byte) 1;
                return true;
            }
            this.f31996f = (byte) 0;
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
            int i10 = this.f31997g;
            if (i10 != -1) {
                return i10;
            }
            int iB = (this.f31992b & 1) == 1 ? e.b(1, this.f31993c) : 0;
            if ((this.f31992b & 2) == 2) {
                iB += e.b(2, this.f31994d);
            }
            if ((this.f31992b & 4) == 4) {
                iB += e.a(3, this.f31995e.getNumber());
            }
            int size = this.f31991a.size() + iB;
            this.f31997g = size;
            return size;
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final p.a f() {
            return b.m();
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
        public final void h(e eVar) {
            d();
            if ((this.f31992b & 1) == 1) {
                eVar.m(1, this.f31993c);
            }
            if ((this.f31992b & 2) == 2) {
                eVar.m(2, this.f31994d);
            }
            if ((this.f31992b & 4) == 4) {
                eVar.l(3, this.f31995e.getNumber());
            }
            eVar.r(this.f31991a);
        }
    }

    public static class a extends p174kotlin.reflect.jvm.internal.impl.protobuf.b<ProtoBuf$QualifiedNameTable> {
        @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.r
        public final Object a(d dVar, f fVar) {
            return new ProtoBuf$QualifiedNameTable(dVar, fVar);
        }
    }

    public static final class b extends h.b<ProtoBuf$QualifiedNameTable, b> implements q {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<QualifiedName> f32003c = Collections.emptyList();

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
            ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTableN = n();
            if (protoBuf$QualifiedNameTableN.a()) {
                return protoBuf$QualifiedNameTableN;
            }
            throw new v(protoBuf$QualifiedNameTableN);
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
            o((ProtoBuf$QualifiedNameTable) hVar);
            return this;
        }

        public final ProtoBuf$QualifiedNameTable n() {
            ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = new ProtoBuf$QualifiedNameTable(this);
            if ((this.f32002b & 1) == 1) {
                this.f32003c = Collections.unmodifiableList(this.f32003c);
                this.f32002b &= -2;
            }
            protoBuf$QualifiedNameTable.f31986b = this.f32003c;
            return protoBuf$QualifiedNameTable;
        }

        public final void o(ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable) {
            if (protoBuf$QualifiedNameTable == ProtoBuf$QualifiedNameTable.f31983e) {
                return;
            }
            if (!protoBuf$QualifiedNameTable.f31986b.isEmpty()) {
                if (this.f32003c.isEmpty()) {
                    this.f32003c = protoBuf$QualifiedNameTable.f31986b;
                    this.f32002b &= -2;
                } else {
                    if ((this.f32002b & 1) != 1) {
                        this.f32003c = new ArrayList(this.f32003c);
                        this.f32002b |= 1;
                    }
                    this.f32003c.addAll(protoBuf$QualifiedNameTable.f31986b);
                }
            }
            this.f32467a = this.f32467a.c(protoBuf$QualifiedNameTable.f31985a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0019  */
        public final void p(d dVar, f fVar) throws Throwable {
            ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = null;
            try {
                try {
                    o((ProtoBuf$QualifiedNameTable) ProtoBuf$QualifiedNameTable.f31984f.a(dVar, fVar));
                } catch (j e10) {
                    ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable2 = (ProtoBuf$QualifiedNameTable) e10.f32485a;
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        protoBuf$QualifiedNameTable = protoBuf$QualifiedNameTable2;
                        if (protoBuf$QualifiedNameTable != null) {
                            o(protoBuf$QualifiedNameTable);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (protoBuf$QualifiedNameTable != null) {
                    o(protoBuf$QualifiedNameTable);
                }
                throw th;
            }
        }
    }

    static {
        ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = new ProtoBuf$QualifiedNameTable(true);
        f31983e = protoBuf$QualifiedNameTable;
        protoBuf$QualifiedNameTable.f31986b = Collections.emptyList();
    }

    private ProtoBuf$QualifiedNameTable(d dVar, f fVar) {
        this.f31987c = (byte) -1;
        this.f31988d = -1;
        this.f31986b = Collections.emptyList();
        c.b bVarP = c.p();
        e eVarJ = e.j(bVarP, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iO = dVar.o();
                    if (iO != 0) {
                        if (iO == 10) {
                            if (!z11) {
                                this.f31986b = new ArrayList();
                                z11 = true;
                            }
                            this.f31986b.add((QualifiedName) dVar.h(QualifiedName.f31990i, fVar));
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
                if (z11) {
                    this.f31986b = Collections.unmodifiableList(this.f31986b);
                }
                try {
                    eVarJ.i();
                } catch (IOException unused) {
                } finally {
                    this.f31985a = bVarP.c();
                }
                throw th;
            }
        }
        if (z11) {
            this.f31986b = Collections.unmodifiableList(this.f31986b);
        }
        try {
            eVarJ.i();
        } catch (IOException unused2) {
        } finally {
            this.f31985a = bVarP.c();
        }
    }

    private ProtoBuf$QualifiedNameTable(h.b bVar) {
        super(bVar);
        this.f31987c = (byte) -1;
        this.f31988d = -1;
        this.f31985a = bVar.f32467a;
    }

    private ProtoBuf$QualifiedNameTable(boolean z10) {
        this.f31987c = (byte) -1;
        this.f31988d = -1;
        this.f31985a = c.f32436a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.q
    public final boolean a() {
        byte b10 = this.f31987c;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f31986b.size(); i10++) {
            if (!this.f31986b.get(i10).a()) {
                this.f31987c = (byte) 0;
                return false;
            }
        }
        this.f31987c = (byte) 1;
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
        int i10 = this.f31988d;
        if (i10 != -1) {
            return i10;
        }
        int iD = 0;
        for (int i11 = 0; i11 < this.f31986b.size(); i11++) {
            iD += e.d(1, this.f31986b.get(i11));
        }
        int size = this.f31985a.size() + iD;
        this.f31988d = size;
        return size;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final p.a f() {
        return b.m();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.p
    public final void h(e eVar) {
        d();
        for (int i10 = 0; i10 < this.f31986b.size(); i10++) {
            eVar.o(1, this.f31986b.get(i10));
        }
        eVar.r(this.f31985a);
    }
}
