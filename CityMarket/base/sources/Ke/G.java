package Ke;

import Ie.AbstractC0659b;
import Je.AbstractC0874a;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.internal.WriteMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\u000f¨\u0006\u0010"}, d2 = {"LKe/G;", "LJe/p;", "LHe/b;", "LKe/h;", "composer", "LJe/a;", "json", "Lkotlinx/serialization/json/internal/WriteMode;", "mode", "", "modeReuseCache", "<init>", "(LKe/h;LJe/a;Lkotlinx/serialization/json/internal/WriteMode;[LJe/p;)V", "LKe/m;", "output", "(LKe/m;LJe/a;Lkotlinx/serialization/json/internal/WriteMode;[LJe/p;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class G extends He.b implements Je.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0889h f4448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AbstractC0874a f4449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final WriteMode f4450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Je.p[] f4451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Le.c f4452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Je.f f4453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f4455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f4456i;

    /* JADX INFO: compiled from: StreamingJsonEncoder.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4457a;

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
            f4457a = iArr;
        }
    }

    public G(@NotNull C0889h composer, @NotNull AbstractC0874a json, @NotNull WriteMode mode, @Nullable Je.p[] pVarArr) {
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.f4448a = composer;
        this.f4449b = json;
        this.f4450c = mode;
        this.f4451d = pVarArr;
        this.f4452e = json.f4045b;
        this.f4453f = json.f4044a;
        int iOrdinal = mode.ordinal();
        if (pVarArr != null) {
            Je.p pVar = pVarArr[iOrdinal];
            if (pVar == null && pVar == this) {
                return;
            }
            pVarArr[iOrdinal] = this;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G(@NotNull m sb2, @NotNull AbstractC0874a json, @NotNull WriteMode mode, @NotNull Je.p[] modeReuseCache) {
        this(json.f4044a.f4074e ? new C0892k(sb2, json) : new C0889h(sb2), json, mode, modeReuseCache);
        Intrinsics.checkNotNullParameter(sb2, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
        Intrinsics.checkNotNullParameter(sb2, "sb");
        Intrinsics.checkNotNullParameter(json, "json");
    }

    @Override // He.b, He.f
    @NotNull
    public final He.f A(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        boolean zA = H.a(descriptor);
        WriteMode writeMode = this.f4450c;
        AbstractC0874a abstractC0874a = this.f4449b;
        C0889h c0890i = this.f4448a;
        if (zA) {
            if (!(c0890i instanceof C0891j)) {
                c0890i = new C0891j(c0890i.f4477a, this.f4454g);
            }
            return new G(c0890i, abstractC0874a, writeMode, (Je.p[]) null);
        }
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        if (descriptor.getF3248l() && descriptor.equals(Je.i.f4086a)) {
            if (!(c0890i instanceof C0890i)) {
                c0890i = new C0890i(c0890i.f4477a, this.f4454g);
            }
            return new G(c0890i, abstractC0874a, writeMode, (Je.p[]) null);
        }
        if (this.f4455h != null) {
            this.f4456i = descriptor.getF2487a();
        } else {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        }
        return this;
    }

    @Override // He.b, He.f
    public final void C(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f4448a.j(value);
    }

    @Override // He.b
    public final void D(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        int i11 = a.f4457a[this.f4450c.ordinal()];
        boolean z10 = true;
        C0889h c0889h = this.f4448a;
        if (i11 == 1) {
            if (!c0889h.f4478b) {
                c0889h.e(',');
            }
            c0889h.b();
            return;
        }
        if (i11 == 2) {
            if (c0889h.f4478b) {
                this.f4454g = true;
                c0889h.b();
                return;
            }
            if (i10 % 2 == 0) {
                c0889h.e(',');
                c0889h.b();
            } else {
                c0889h.e(':');
                c0889h.k();
                z10 = false;
            }
            this.f4454g = z10;
            return;
        }
        if (i11 == 3) {
            if (i10 == 0) {
                this.f4454g = true;
            }
            if (i10 == 1) {
                c0889h.e(',');
                c0889h.k();
                this.f4454g = false;
                return;
            }
            return;
        }
        if (!c0889h.f4478b) {
            c0889h.e(',');
        }
        c0889h.b();
        C0893l.a<Map<String, Integer>> aVar = t.f4488a;
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        AbstractC0874a json = this.f4449b;
        Intrinsics.checkNotNullParameter(json, "json");
        t.d(descriptor, json);
        C(descriptor.k(i10));
        c0889h.e(':');
        c0889h.k();
    }

    @Override // He.b, He.f
    @NotNull
    public final He.d a(@NotNull Ge.f descriptor) {
        Je.p pVar;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        AbstractC0874a abstractC0874a = this.f4449b;
        WriteMode writeModeB = L.b(descriptor, abstractC0874a);
        char c10 = writeModeB.begin;
        C0889h c0889h = this.f4448a;
        if (c10 != 0) {
            c0889h.e(c10);
            c0889h.a();
        }
        String str = this.f4455h;
        if (str != null) {
            String f3296a = this.f4456i;
            if (f3296a == null) {
                f3296a = descriptor.getF2487a();
            }
            c0889h.b();
            C(str);
            c0889h.e(':');
            c0889h.k();
            C(f3296a);
            this.f4455h = null;
            this.f4456i = null;
        }
        if (this.f4450c == writeModeB) {
            return this;
        }
        Je.p[] pVarArr = this.f4451d;
        return (pVarArr == null || (pVar = pVarArr[writeModeB.ordinal()]) == null) ? new G(c0889h, abstractC0874a, writeModeB, pVarArr) : pVar;
    }

    @Override // He.f
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Le.c getF4452e() {
        return this.f4452e;
    }

    @Override // He.b, He.d
    public final void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        WriteMode writeMode = this.f4450c;
        if (writeMode.end != 0) {
            C0889h c0889h = this.f4448a;
            c0889h.l();
            c0889h.c();
            c0889h.e(writeMode.end);
        }
    }

    @Override // He.b, He.f
    public final void d() {
        this.f4448a.h("null");
    }

    @Override // He.b, He.f
    public final void g(double d10) {
        boolean z10 = this.f4454g;
        C0889h c0889h = this.f4448a;
        if (z10) {
            C(String.valueOf(d10));
        } else {
            c0889h.f4477a.c(String.valueOf(d10));
        }
        if (this.f4453f.f4080k || Math.abs(d10) <= Double.MAX_VALUE) {
            return;
        }
        throw s.b(c0889h.f4477a.toString(), Double.valueOf(d10));
    }

    @Override // He.b, He.f
    public final void h(short s10) {
        if (this.f4454g) {
            C(String.valueOf((int) s10));
        } else {
            this.f4448a.i(s10);
        }
    }

    @Override // He.b, He.f
    public final void i(byte b10) {
        if (this.f4454g) {
            C(String.valueOf((int) b10));
        } else {
            this.f4448a.d(b10);
        }
    }

    @Override // He.b, He.f
    public final void j(boolean z10) {
        if (this.f4454g) {
            C(String.valueOf(z10));
        } else {
            this.f4448a.f4477a.c(String.valueOf(z10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // He.f
    public final <T> void k(@NotNull Ee.h<? super T> serializer, T t10) {
        String strA;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        AbstractC0874a abstractC0874a = this.f4449b;
        Je.f fVar = abstractC0874a.f4044a;
        if (fVar.f4078i) {
            serializer.d(this, t10);
            return;
        }
        boolean z10 = serializer instanceof AbstractC0659b;
        if (!z10) {
            int i10 = E.a.f4437a[fVar.f4085p.ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Ge.k f2488b = serializer.a().getF2488b();
                strA = (Intrinsics.a(f2488b, Ge.l.a.f2504a) || Intrinsics.a(f2488b, Ge.l.d.f2507a)) ? E.a(serializer.a(), abstractC0874a) : null;
            }
        } else if (fVar.f4085p != ClassDiscriminatorMode.NONE) {
        }
        if (z10) {
            AbstractC0659b abstractC0659b = (AbstractC0659b) serializer;
            if (t10 == 0) {
                throw new IllegalArgumentException(("Value for serializer " + ((Ee.f) abstractC0659b).a() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            Ee.h<? super T> hVarB = Ee.d.b(abstractC0659b, this, t10);
            if (strA != null) {
                if (serializer instanceof Ee.f) {
                    Ge.f fVarA = hVarB.a();
                    Intrinsics.checkNotNullParameter(fVarA, "<this>");
                    if (Ie.C.b(fVarA).contains(strA)) {
                        StringBuilder sbM = B.l.m("Sealed class '", hVarB.a().getF2487a(), "' cannot be serialized as base class '", ((Ee.f) serializer).a().getF2487a(), "' because it has property name that conflicts with JSON class discriminator '");
                        sbM.append(strA);
                        sbM.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                        throw new IllegalStateException(sbM.toString().toString());
                    }
                }
                Ge.k kind = hVarB.a().getF2488b();
                Intrinsics.checkNotNullParameter(kind, "kind");
                if (kind instanceof Ge.k.b) {
                    throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                }
                if (kind instanceof Ge.e) {
                    throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                }
                if (kind instanceof Ge.d) {
                    throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
                }
            }
            serializer = hVarB;
        }
        if (strA != null) {
            String f3296a = serializer.a().getF2487a();
            this.f4455h = strA;
            this.f4456i = f3296a;
        }
        serializer.d(this, t10);
    }

    @Override // He.b, He.d
    public final <T> void l(@NotNull Ge.f descriptor, int i10, @NotNull Ee.h<? super T> serializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (t10 != null || this.f4453f.f4075f) {
            super.l(descriptor, i10, serializer, t10);
        }
    }

    @Override // He.b, He.f
    public final void n(float f10) {
        boolean z10 = this.f4454g;
        C0889h c0889h = this.f4448a;
        if (z10) {
            C(String.valueOf(f10));
        } else {
            c0889h.f4477a.c(String.valueOf(f10));
        }
        if (this.f4453f.f4080k || Math.abs(f10) <= Float.MAX_VALUE) {
            return;
        }
        throw s.b(c0889h.f4477a.toString(), Float.valueOf(f10));
    }

    @Override // He.b, He.f
    public final void p(char c10) {
        C(String.valueOf(c10));
    }

    @Override // He.b, He.f
    public final void x(int i10) {
        if (this.f4454g) {
            C(String.valueOf(i10));
        } else {
            this.f4448a.f(i10);
        }
    }

    @Override // He.d
    public final boolean y(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.f4453f.f4070a;
    }

    @Override // He.b, He.f
    public final void z(long j10) {
        if (this.f4454g) {
            C(String.valueOf(j10));
        } else {
            this.f4448a.g(j10);
        }
    }
}
