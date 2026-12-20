package Ke;

import Ie.AbstractC0659b;
import Ie.C0678v;
import Je.AbstractC0874a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.WriteMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0010B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LKe/F;", "LJe/g;", "", "LHe/a;", "LJe/a;", "json", "Lkotlinx/serialization/json/internal/WriteMode;", "mode", "LKe/a;", "lexer", "LGe/f;", "descriptor", "LKe/F$a;", "discriminatorHolder", "<init>", "(LJe/a;Lkotlinx/serialization/json/internal/WriteMode;LKe/a;LGe/f;LKe/F$a;)V", "a", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class F extends He.a implements Je.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AbstractC0874a f4438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final WriteMode f4439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AbstractC0882a f4440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Le.c f4441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public a f4443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Je.f f4444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final p f4445i;

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/F$a;", "", "", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public String f4446a;

        public a(@Nullable String str) {
            this.f4446a = str;
        }
    }

    /* JADX INFO: compiled from: StreamingJsonDecoder.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4447a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4447a = iArr;
        }
    }

    public F(@NotNull AbstractC0874a json, @NotNull WriteMode mode, @NotNull AbstractC0882a lexer, @NotNull Ge.f descriptor, @Nullable a aVar) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f4438b = json;
        this.f4439c = mode;
        this.f4440d = lexer;
        this.f4441e = json.f4045b;
        this.f4442f = -1;
        this.f4443g = aVar;
        Je.f fVar = json.f4044a;
        this.f4444h = fVar;
        this.f4445i = fVar.f4075f ? null : new p(descriptor);
    }

    @Override // He.a, He.e
    public final short A() {
        AbstractC0882a abstractC0882a = this.f4440d;
        long jH = abstractC0882a.h();
        short s10 = (short) jH;
        if (jH == s10) {
            return s10;
        }
        AbstractC0882a.n(abstractC0882a, "Failed to parse short for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // He.a, He.e
    public final float B() {
        AbstractC0882a abstractC0882a = this.f4440d;
        String strJ = abstractC0882a.j();
        try {
            float f10 = Float.parseFloat(strJ);
            if (this.f4438b.f4044a.f4080k || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            s.i(abstractC0882a, Float.valueOf(f10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'float' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // He.a, He.e
    public final double C() {
        AbstractC0882a abstractC0882a = this.f4440d;
        String strJ = abstractC0882a.j();
        try {
            double d10 = Double.parseDouble(strJ);
            if (this.f4438b.f4044a.f4080k || Math.abs(d10) <= Double.MAX_VALUE) {
                return d10;
            }
            s.i(abstractC0882a, Double.valueOf(d10));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'double' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // He.a, He.e
    @NotNull
    public final He.c a(@NotNull Ge.f sd2) {
        Intrinsics.checkNotNullParameter(sd2, "descriptor");
        AbstractC0874a abstractC0874a = this.f4438b;
        WriteMode writeModeB = L.b(sd2, abstractC0874a);
        AbstractC0882a abstractC0882a = this.f4440d;
        u uVar = abstractC0882a.f4463b;
        uVar.getClass();
        Intrinsics.checkNotNullParameter(sd2, "sd");
        int i10 = uVar.f4491c + 1;
        uVar.f4491c = i10;
        Object[] objArr = uVar.f4489a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            uVar.f4489a = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(uVar.f4490b, i11);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            uVar.f4490b = iArrCopyOf;
        }
        uVar.f4489a[i10] = sd2;
        abstractC0882a.g(writeModeB.begin);
        if (abstractC0882a.r() == 4) {
            AbstractC0882a.n(abstractC0882a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i12 = b.f4447a[writeModeB.ordinal()];
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return new F(this.f4438b, writeModeB, this.f4440d, sd2, this.f4443g);
        }
        if (this.f4439c == writeModeB && abstractC0874a.f4044a.f4075f) {
            return this;
        }
        return new F(this.f4438b, writeModeB, this.f4440d, sd2, this.f4443g);
    }

    @Override // He.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Le.c getF4485c() {
        return this.f4441e;
    }

    @Override // He.a, He.c
    public final void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int f2489c = descriptor.getF2489c();
        AbstractC0874a abstractC0874a = this.f4438b;
        if (f2489c == 0 && t.c(descriptor, abstractC0874a)) {
            while (l(descriptor) != -1) {
            }
        }
        AbstractC0882a abstractC0882a = this.f4440d;
        if (abstractC0882a.v() && !abstractC0874a.f4044a.f4083n) {
            s.f(abstractC0882a, "");
            throw null;
        }
        abstractC0882a.g(this.f4439c.end);
        u uVar = abstractC0882a.f4463b;
        int i10 = uVar.f4491c;
        int[] iArr = uVar.f4490b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            uVar.f4491c = i10 - 1;
        }
        int i11 = uVar.f4491c;
        if (i11 != -1) {
            uVar.f4491c = i11 - 1;
        }
    }

    @Override // He.a, He.c
    public final <T> T d(@NotNull Ge.f descriptor, int i10, @NotNull Ee.a<? extends T> deserializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        boolean z10 = this.f4439c == WriteMode.MAP && (i10 & 1) == 0;
        AbstractC0882a abstractC0882a = this.f4440d;
        if (z10) {
            u uVar = abstractC0882a.f4463b;
            int[] iArr = uVar.f4490b;
            int i11 = uVar.f4491c;
            if (iArr[i11] == -2) {
                uVar.f4489a[i11] = u.a.f4492a;
            }
        }
        T t11 = (T) super.d(descriptor, i10, deserializer, t10);
        if (z10) {
            u uVar2 = abstractC0882a.f4463b;
            int[] iArr2 = uVar2.f4490b;
            int i12 = uVar2.f4491c;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                uVar2.f4491c = i13;
                Object[] objArr = uVar2.f4489a;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    uVar2.f4489a = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf(uVar2.f4490b, i14);
                    Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
                    uVar2.f4490b = iArrCopyOf;
                }
            }
            Object[] objArr2 = uVar2.f4489a;
            int i15 = uVar2.f4491c;
            objArr2[i15] = t11;
            uVar2.f4490b[i15] = -2;
        }
        return t11;
    }

    @Override // He.a, He.e
    public final boolean f() {
        boolean z10;
        boolean z11;
        AbstractC0882a abstractC0882a = this.f4440d;
        int iU = abstractC0882a.u();
        if (iU == abstractC0882a.getF4459e().length()) {
            AbstractC0882a.n(abstractC0882a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC0882a.getF4459e().charAt(iU) == '\"') {
            iU++;
            z10 = true;
        } else {
            z10 = false;
        }
        int iT = abstractC0882a.t(iU);
        if (iT >= abstractC0882a.getF4459e().length() || iT == -1) {
            AbstractC0882a.n(abstractC0882a, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = iT + 1;
        int iCharAt = abstractC0882a.getF4459e().charAt(iT) | ' ';
        if (iCharAt == 102) {
            abstractC0882a.c(i10, "alse");
            z11 = false;
        } else {
            if (iCharAt != 116) {
                AbstractC0882a.n(abstractC0882a, "Expected valid boolean literal prefix, but had '" + abstractC0882a.j() + '\'', 0, null, 6);
                throw null;
            }
            abstractC0882a.c(i10, "rue");
            z11 = true;
        }
        if (z10) {
            if (abstractC0882a.f4462a == abstractC0882a.getF4459e().length()) {
                AbstractC0882a.n(abstractC0882a, "EOF", 0, null, 6);
                throw null;
            }
            if (abstractC0882a.getF4459e().charAt(abstractC0882a.f4462a) != '\"') {
                AbstractC0882a.n(abstractC0882a, "Expected closing quotation mark", 0, null, 6);
                throw null;
            }
            abstractC0882a.f4462a++;
        }
        return z11;
    }

    @Override // He.a, He.e
    public final char h() {
        AbstractC0882a abstractC0882a = this.f4440d;
        String strJ = abstractC0882a.j();
        if (strJ.length() == 1) {
            return strJ.charAt(0);
        }
        AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Expected single char, but got '", strJ), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02e1 A[EDGE_INSN: B:157:0x02e1->B:189:0x0337 BREAK  A[LOOP:2: B:140:0x0277->B:221:?]] */
    @Override // He.c
    public final int l(@NotNull Ge.f descriptor) {
        int iNumberOfTrailingZeros;
        boolean z10;
        char c10;
        int i10;
        String strS;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int[] iArr = b.f4447a;
        WriteMode writeMode = this.f4439c;
        int i11 = iArr[writeMode.ordinal()];
        AbstractC0882a abstractC0882a = this.f4440d;
        boolean z11 = true;
        int i12 = -1;
        boolean zV = false;
        int i13 = 0;
        zV = false;
        char c11 = ':';
        AbstractC0874a abstractC0874a = this.f4438b;
        if (i11 == 2) {
            int i14 = this.f4442f;
            boolean z12 = i14 % 2 != 0;
            if (z12) {
                iNumberOfTrailingZeros = -1;
                if (i14 != -1) {
                    zV = abstractC0882a.v();
                }
            } else {
                iNumberOfTrailingZeros = -1;
                abstractC0882a.g(':');
            }
            if (!abstractC0882a.b()) {
                if (zV && !abstractC0874a.f4044a.f4083n) {
                    s.f(abstractC0882a, "object");
                    throw null;
                }
                i12 = iNumberOfTrailingZeros;
                break;
            }
            if (z12) {
                if (this.f4442f == iNumberOfTrailingZeros) {
                    int i15 = abstractC0882a.f4462a;
                    if (zV) {
                        AbstractC0882a.n(abstractC0882a, "Unexpected leading comma", i15, null, 4);
                        throw null;
                    }
                } else {
                    int i16 = abstractC0882a.f4462a;
                    if (!zV) {
                        AbstractC0882a.n(abstractC0882a, "Expected comma after the key-value pair", i16, null, 4);
                        throw null;
                    }
                }
            }
            i12 = this.f4442f + 1;
            this.f4442f = i12;
        } else if (i11 != 4) {
            boolean zV2 = abstractC0882a.v();
            if (abstractC0882a.b()) {
                int i17 = this.f4442f;
                if (i17 != -1 && !zV2) {
                    AbstractC0882a.n(abstractC0882a, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i12 = i17 + 1;
                this.f4442f = i12;
            } else if (zV2 && !abstractC0874a.f4044a.f4083n) {
                s.f(abstractC0882a, "array");
                throw null;
            }
        } else {
            boolean zV3 = abstractC0882a.v();
            while (true) {
                boolean zB = abstractC0882a.b();
                p pVar = this.f4445i;
                if (zB) {
                    Je.f fVar = this.f4444h;
                    String key = fVar.f4072c ? abstractC0882a.k() : abstractC0882a.d();
                    abstractC0882a.g(c11);
                    int iB = t.b(descriptor, abstractC0874a, key);
                    boolean z13 = fVar.f4072c;
                    if (iB != -3) {
                        if (fVar.f4077h) {
                            boolean zN = descriptor.n(iB);
                            Ge.f fVarM = descriptor.m(iB);
                            if (!zN || fVarM.h() || !abstractC0882a.w(z11)) {
                                if (Intrinsics.a(fVarM.getF2488b(), Ge.k.b.f2503a) && ((!fVarM.h() || !abstractC0882a.w(false)) && (strS = abstractC0882a.s(z13)) != null)) {
                                    int iB2 = t.b(fVarM, abstractC0874a, strS);
                                    boolean z14 = !abstractC0874a.f4044a.f4075f && fVarM.h();
                                    if (iB2 == -3 && (zN || z14)) {
                                        abstractC0882a.i();
                                    }
                                }
                            }
                            zV3 = abstractC0882a.v();
                            z10 = false;
                        }
                        if (pVar != null) {
                            C0678v c0678v = pVar.f4486a;
                            if (iB < 64) {
                                c0678v.f3358c |= 1 << iB;
                            } else {
                                int i18 = (iB >>> 6) - 1;
                                long[] jArr = c0678v.f3359d;
                                jArr[i18] = jArr[i18] | (1 << (iB & 63));
                            }
                        }
                        i12 = iB;
                    } else {
                        zV3 = false;
                        z10 = true;
                    }
                    if (z10) {
                        boolean zC = t.c(descriptor, abstractC0874a);
                        u uVar = abstractC0882a.f4463b;
                        if (!zC) {
                            a aVar = this.f4443g;
                            if (aVar == null || !Intrinsics.a(aVar.f4446a, key)) {
                                int i19 = uVar.f4491c;
                                int[] iArr2 = uVar.f4490b;
                                if (iArr2[i19] == -2) {
                                    i10 = -1;
                                    iArr2[i19] = -1;
                                    uVar.f4491c = i19 - 1;
                                } else {
                                    i10 = -1;
                                }
                                int i20 = uVar.f4491c;
                                if (i20 != i10) {
                                    uVar.f4491c = i20 + i10;
                                }
                                Intrinsics.checkNotNullParameter(key, "key");
                                int iH = StringsKt.H(0, 6, abstractC0882a.getF4459e().subSequence(0, abstractC0882a.f4462a).toString(), key);
                                throw new o("Encountered an unknown key '" + key + "' at offset " + iH + " at path: " + uVar.a() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) s.g(iH, abstractC0882a.getF4459e())));
                            }
                            aVar.f4446a = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bR = abstractC0882a.r();
                        if (bR == 8 || bR == 6) {
                            while (true) {
                                byte bR2 = abstractC0882a.r();
                                if (bR2 != 1) {
                                    c10 = 6;
                                    if (bR2 == 8 || bR2 == 6) {
                                        arrayList.add(Byte.valueOf(bR2));
                                    } else {
                                        if (bR2 == 9) {
                                            if (((Number) CollectionsKt.P(arrayList)).byteValue() != 8) {
                                                throw s.e(abstractC0882a.f4462a, "found ] instead of } at path: " + uVar, abstractC0882a.getF4459e());
                                            }
                                            Intrinsics.checkNotNullParameter(arrayList, "<this>");
                                            if (arrayList.isEmpty()) {
                                                throw new NoSuchElementException("List is empty.");
                                            }
                                            arrayList.remove(p174kotlin.collections.p.f(arrayList));
                                        } else if (bR2 == 7) {
                                            if (((Number) CollectionsKt.P(arrayList)).byteValue() != 6) {
                                                throw s.e(abstractC0882a.f4462a, "found } instead of ] at path: " + uVar, abstractC0882a.getF4459e());
                                            }
                                            Intrinsics.checkNotNullParameter(arrayList, "<this>");
                                            if (arrayList.isEmpty()) {
                                                throw new NoSuchElementException("List is empty.");
                                            }
                                            arrayList.remove(p174kotlin.collections.p.f(arrayList));
                                        } else if (bR2 == 10) {
                                            AbstractC0882a.n(abstractC0882a, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                            throw null;
                                        }
                                        c10 = 6;
                                    }
                                    abstractC0882a.e();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                } else if (z13) {
                                    abstractC0882a.j();
                                } else {
                                    abstractC0882a.d();
                                }
                            }
                        } else {
                            abstractC0882a.j();
                            c10 = 6;
                        }
                        zV3 = abstractC0882a.v();
                        z11 = true;
                    } else {
                        z11 = true;
                    }
                    c11 = ':';
                } else {
                    if (zV3 && !abstractC0874a.f4044a.f4083n) {
                        s.f(abstractC0882a, "object");
                        throw null;
                    }
                    if (pVar == null) {
                        i12 = -1;
                        break;
                    }
                    C0678v c0678v2 = pVar.f4486a;
                    Ge.f fVar2 = c0678v2.f3356a;
                    int f2489c = fVar2.getF2489c();
                    while (true) {
                        long j10 = c0678v2.f3358c;
                        long j11 = -1;
                        Function2<Ge.f, Integer, Boolean> function2 = c0678v2.f3357b;
                        if (j10 == -1) {
                            if (f2489c <= 64) {
                                i12 = -1;
                                break;
                            }
                            long[] jArr2 = c0678v2.f3359d;
                            int length = jArr2.length;
                            loop3: while (true) {
                                if (i13 >= length) {
                                    i12 = -1;
                                    break;
                                }
                                int i21 = i13 + 1;
                                int i22 = i21 * 64;
                                long j12 = jArr2[i13];
                                while (true) {
                                    if (j12 != j11) {
                                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j12);
                                        j12 |= 1 << iNumberOfTrailingZeros2;
                                        int i23 = iNumberOfTrailingZeros2 + i22;
                                        if (function2.invoke(fVar2, Integer.valueOf(i23)).booleanValue()) {
                                            jArr2[i13] = j12;
                                            i12 = i23;
                                            break;
                                        }
                                        j11 = -1;
                                    } else {
                                        jArr2[i13] = j12;
                                        i13 = i21;
                                        j11 = -1;
                                    }
                                }
                            }
                        } else {
                            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                            c0678v2.f3358c |= 1 << iNumberOfTrailingZeros;
                            if (function2.invoke(fVar2, Integer.valueOf(iNumberOfTrailingZeros)).booleanValue()) {
                                i12 = iNumberOfTrailingZeros;
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (writeMode != WriteMode.MAP) {
            u uVar2 = abstractC0882a.f4463b;
            uVar2.f4490b[uVar2.f4491c] = i12;
        }
        return i12;
    }

    @Override // Je.g
    @NotNull
    public final Je.h n() {
        return new D(this.f4438b.f4044a, this.f4440d).b();
    }

    @Override // He.a, He.e
    public final int o() {
        AbstractC0882a abstractC0882a = this.f4440d;
        long jH = abstractC0882a.h();
        int i10 = (int) jH;
        if (jH == i10) {
            return i10;
        }
        AbstractC0882a.n(abstractC0882a, "Failed to parse int for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x013a, please report this as an issue */
    @Override // He.e
    public final <T> T p(@NotNull Ee.a<? extends T> deserializer) {
        String message;
        AbstractC0874a abstractC0874a = this.f4438b;
        AbstractC0882a abstractC0882a = this.f4440d;
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        try {
            if ((deserializer instanceof AbstractC0659b) && !abstractC0874a.f4044a.f4078i) {
                String strA = E.a(((Ee.f) ((AbstractC0659b) deserializer)).a(), abstractC0874a);
                String strQ = abstractC0882a.q(strA, this.f4444h.f4072c);
                String f4095c = null;
                if (strQ != null) {
                    try {
                        Ee.a aVarA = Ee.d.a((AbstractC0659b) deserializer, this, strQ);
                        this.f4443g = new a(strA);
                        return (T) aVarA.b(this);
                    } catch (Ee.g e10) {
                        String message2 = e10.getMessage();
                        Intrinsics.c(message2);
                        String strM = StringsKt.M(StringsKt.T(message2, '\n'), ".");
                        String message3 = e10.getMessage();
                        Intrinsics.c(message3);
                        AbstractC0882a.n(abstractC0882a, strM, 0, StringsKt.Q('\n', message3, ""), 2);
                        throw null;
                    }
                }
                if ((deserializer instanceof AbstractC0659b) && !abstractC0874a.f4044a.f4078i) {
                    String strA2 = E.a(((Ee.f) ((AbstractC0659b) deserializer)).a(), abstractC0874a);
                    Je.h hVarN = n();
                    String f3296a = ((Ee.f) ((AbstractC0659b) deserializer)).a().getF2487a();
                    if (!(hVarN instanceof Je.A)) {
                        StringBuilder sb2 = new StringBuilder("Expected ");
                        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                        sb2.append(k10.b(Je.A.class).q());
                        sb2.append(", but had ");
                        sb2.append(k10.b(hVarN.getClass()).q());
                        sb2.append(" as the serialized body of ");
                        sb2.append(f3296a);
                        sb2.append(" at element: ");
                        sb2.append(abstractC0882a.f4463b.a());
                        throw s.e(-1, sb2.toString(), hVarN.toString());
                    }
                    Je.A a10 = (Je.A) hVarN;
                    Je.h hVar = (Je.h) a10.get(strA2);
                    if (hVar != null) {
                        Je.D dA = Je.i.a(hVar);
                        Intrinsics.checkNotNullParameter(dA, "<this>");
                        if (!(dA instanceof Je.x)) {
                            f4095c = dA.getF4095c();
                        }
                    }
                    try {
                        return (T) s.h(abstractC0874a, strA2, a10, Ee.d.a((AbstractC0659b) deserializer, this, f4095c));
                    } catch (Ee.g e11) {
                        String message4 = e11.getMessage();
                        Intrinsics.c(message4);
                        throw s.e(-1, message4, a10.toString());
                    }
                }
                return (T) ((AbstractC0659b) deserializer).b(this);
                message = e.getMessage();
                Intrinsics.c(message);
                if (StringsKt.B(message, "at path", false)) {
                    throw e;
                }
                throw new Ee.c(e.f1799a, e.getMessage() + " at path: " + abstractC0882a.f4463b.a(), e);
            }
            return deserializer.b(this);
        } catch (Ee.c e12) {
            message = e12.getMessage();
            Intrinsics.c(message);
            if (StringsKt.B(message, "at path", false)) {
                throw e12;
            }
            throw new Ee.c(e12.f1799a, e12.getMessage() + " at path: " + abstractC0882a.f4463b.a(), e12);
        }
    }

    @Override // He.a, He.e
    @NotNull
    public final String r() {
        boolean z10 = this.f4444h.f4072c;
        AbstractC0882a abstractC0882a = this.f4440d;
        return z10 ? abstractC0882a.k() : abstractC0882a.i();
    }

    @Override // He.a, He.e
    public final long u() {
        return this.f4440d.h();
    }

    @Override // He.a, He.e
    public final boolean v() {
        p pVar = this.f4445i;
        return ((pVar != null ? pVar.f4487b : false) || this.f4440d.w(true)) ? false : true;
    }

    @Override // He.a, He.e
    @NotNull
    public final He.e w(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (H.a(descriptor)) {
            return new n(this.f4440d, this.f4438b);
        }
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.a, He.e
    public final byte y() {
        AbstractC0882a abstractC0882a = this.f4440d;
        long jH = abstractC0882a.h();
        byte b10 = (byte) jH;
        if (jH == b10) {
            return b10;
        }
        AbstractC0882a.n(abstractC0882a, "Failed to parse byte for input '" + jH + '\'', 0, null, 6);
        throw null;
    }
}
