package Qd;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$MemberKind;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Modality;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Visibility;
import p174kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: Flags.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C0101b f6362A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C0101b f6363B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C0101b f6364C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C0101b f6365D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C0101b f6366E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C0101b f6367F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C0101b f6368G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C0101b f6369H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0101b f6370I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C0101b f6371J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C0101b f6372K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0101b f6373L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C0101b f6374M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0101b f6375N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0101b f6376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0101b f6377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0101b f6378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f6379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f6380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f6381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0101b f6382g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0101b f6383h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0101b f6384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0101b f6385j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0101b f6386k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0101b f6387l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0101b f6388m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C0101b f6389n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0101b f6390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f6391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0101b f6392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C0101b f6393r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C0101b f6394s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C0101b f6395t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C0101b f6396u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C0101b f6397v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0101b f6398w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0101b f6399x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C0101b f6400y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0101b f6401z;

    /* JADX INFO: renamed from: Qd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flags.java */
    public static class C0101b extends d<Boolean> {
        public C0101b(int i10) {
            super(i10, 1);
        }

        @NotNull
        public final Boolean c(int i10) {
            return Boolean.valueOf((i10 & (1 << this.f6403a)) != 0);
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    public static class c<E extends i.a> extends d<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f6402c;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(int i10, E[] eArr) {
            if (eArr == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            }
            int i11 = 1;
            int length = eArr.length - 1;
            if (length != 0) {
                for (int i12 = 31; i12 >= 0; i12--) {
                    if (((1 << i12) & length) != 0) {
                        i11 = 1 + i12;
                    }
                }
                throw new IllegalStateException("Empty enum: " + eArr.getClass());
            }
            super(i10, i11);
            this.f6402c = eArr;
        }

        @Nullable
        public final Object c(int i10) {
            int i11 = (1 << this.f6404b) - 1;
            int i12 = this.f6403a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e10 : this.f6402c) {
                if (e10.getNumber() == i13) {
                    return e10;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Flags.java */
    public static abstract class d<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6404b;

        private d(int i10, int i11) {
            this.f6403a = i10;
            this.f6404b = i11;
        }

        public static C0101b a(d<?> dVar) {
            return new C0101b(dVar.f6403a + dVar.f6404b);
        }

        public static C0101b b() {
            return new C0101b(0);
        }
    }

    static {
        C0101b c0101bB = d.b();
        f6376a = c0101bB;
        f6377b = d.a(c0101bB);
        C0101b c0101bB2 = d.b();
        f6378c = c0101bB2;
        c cVar = new c(c0101bB2.f6403a + c0101bB2.f6404b, ProtoBuf$Visibility.values());
        f6379d = cVar;
        c cVar2 = new c(cVar.f6403a + cVar.f6404b, ProtoBuf$Modality.values());
        f6380e = cVar2;
        ProtoBuf$Class.Kind[] kindArrValues = ProtoBuf$Class.Kind.values();
        int i10 = cVar2.f6403a;
        int i11 = cVar2.f6404b;
        c cVar3 = new c(i10 + i11, kindArrValues);
        f6381f = cVar3;
        C0101b c0101bA = d.a(cVar3);
        f6382g = c0101bA;
        C0101b c0101bA2 = d.a(c0101bA);
        f6383h = c0101bA2;
        C0101b c0101bA3 = d.a(c0101bA2);
        f6384i = c0101bA3;
        C0101b c0101bA4 = d.a(c0101bA3);
        f6385j = c0101bA4;
        C0101b c0101bA5 = d.a(c0101bA4);
        f6386k = c0101bA5;
        C0101b c0101bA6 = d.a(c0101bA5);
        f6387l = c0101bA6;
        f6388m = d.a(c0101bA6);
        C0101b c0101bA7 = d.a(cVar);
        f6389n = c0101bA7;
        f6390o = d.a(c0101bA7);
        c cVar4 = new c(i10 + i11, ProtoBuf$MemberKind.values());
        f6391p = cVar4;
        C0101b c0101bA8 = d.a(cVar4);
        f6392q = c0101bA8;
        C0101b c0101bA9 = d.a(c0101bA8);
        f6393r = c0101bA9;
        C0101b c0101bA10 = d.a(c0101bA9);
        f6394s = c0101bA10;
        C0101b c0101bA11 = d.a(c0101bA10);
        f6395t = c0101bA11;
        C0101b c0101bA12 = d.a(c0101bA11);
        f6396u = c0101bA12;
        C0101b c0101bA13 = d.a(c0101bA12);
        f6397v = c0101bA13;
        C0101b c0101bA14 = d.a(c0101bA13);
        f6398w = c0101bA14;
        f6399x = d.a(c0101bA14);
        C0101b c0101bA15 = d.a(cVar4);
        f6400y = c0101bA15;
        C0101b c0101bA16 = d.a(c0101bA15);
        f6401z = c0101bA16;
        C0101b c0101bA17 = d.a(c0101bA16);
        f6362A = c0101bA17;
        C0101b c0101bA18 = d.a(c0101bA17);
        f6363B = c0101bA18;
        C0101b c0101bA19 = d.a(c0101bA18);
        f6364C = c0101bA19;
        C0101b c0101bA20 = d.a(c0101bA19);
        f6365D = c0101bA20;
        C0101b c0101bA21 = d.a(c0101bA20);
        f6366E = c0101bA21;
        C0101b c0101bA22 = d.a(c0101bA21);
        f6367F = c0101bA22;
        f6368G = d.a(c0101bA22);
        C0101b c0101bA23 = d.a(c0101bB2);
        f6369H = c0101bA23;
        C0101b c0101bA24 = d.a(c0101bA23);
        f6370I = c0101bA24;
        f6371J = d.a(c0101bA24);
        C0101b c0101bA25 = d.a(cVar2);
        f6372K = c0101bA25;
        C0101b c0101bA26 = d.a(c0101bA25);
        f6373L = c0101bA26;
        f6374M = d.a(c0101bA26);
        d.a(d.b());
        f6375N = d.b();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 == 5) {
            objArr[0] = "modality";
        } else if (i10 == 6) {
            objArr[0] = "memberKind";
        } else if (i10 == 8) {
            objArr[0] = "modality";
        } else if (i10 == 9) {
            objArr[0] = "memberKind";
        } else if (i10 != 11) {
            objArr[0] = "visibility";
        } else {
            objArr[0] = "modality";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
