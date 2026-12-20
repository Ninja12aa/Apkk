package Ke;

import Ie.AbstractC0659b;
import Ie.O;
import Je.AbstractC0874a;
import Je.C0875b;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ke.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"LKe/c;", "LIe/O;", "LJe/g;", "LJe/a;", "json", "LJe/h;", "value", "", "polymorphicDiscriminator", "<init>", "(LJe/a;LJe/h;Ljava/lang/String;)V", "LKe/v;", "LKe/y;", "LKe/z;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0884c extends O implements Je.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AbstractC0874a f4466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Je.h f4467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f4468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Je.f f4469g;

    private AbstractC0884c(AbstractC0874a abstractC0874a, Je.h hVar, String str) {
        this.f4466d = abstractC0874a;
        this.f4467e = hVar;
        this.f4468f = str;
        this.f4469g = abstractC0874a.f4044a;
    }

    public /* synthetic */ AbstractC0884c(AbstractC0874a abstractC0874a, Je.h hVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0874a, hVar, (i10 & 4) != 0 ? null : str, null);
    }

    public /* synthetic */ AbstractC0884c(AbstractC0874a abstractC0874a, Je.h hVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0874a, hVar, str);
    }

    @Override // Ie.i0
    public final boolean D(String str) {
        Boolean bool;
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of boolean at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            Ie.A a10 = Je.i.f4086a;
            Intrinsics.checkNotNullParameter(d10, "<this>");
            String f4095c = d10.getF4095c();
            String[] strArr = K.f4460a;
            Intrinsics.checkNotNullParameter(f4095c, "<this>");
            if (p174kotlin.text.n.j(f4095c, "true", true)) {
                bool = Boolean.TRUE;
            } else {
                bool = p174kotlin.text.n.j(f4095c, "false", true) ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool.booleanValue();
            }
            Z(d10, "boolean", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(d10, "boolean", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final byte E(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of byte at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            long jB = Je.i.b(d10);
            Byte bValueOf = (-128 > jB || jB > 127) ? null : Byte.valueOf((byte) jB);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            Z(d10, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(d10, "byte", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final char F(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of char at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            String f4095c = d10.getF4095c();
            Intrinsics.checkNotNullParameter(f4095c, "<this>");
            int length = f4095c.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return f4095c.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            Z(d10, "char", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final double G(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of double at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            Ie.A a10 = Je.i.f4086a;
            Intrinsics.checkNotNullParameter(d10, "<this>");
            double d11 = Double.parseDouble(d10.getF4095c());
            if (this.f4466d.f4044a.f4080k || Math.abs(d11) <= Double.MAX_VALUE) {
                return d11;
            }
            throw s.a(Double.valueOf(d11), tag, W().toString());
        } catch (IllegalArgumentException unused) {
            Z(d10, "double", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final float H(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of float at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            Ie.A a10 = Je.i.f4086a;
            Intrinsics.checkNotNullParameter(d10, "<this>");
            float f10 = Float.parseFloat(d10.getF4095c());
            if (this.f4466d.f4044a.f4080k || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            throw s.a(Float.valueOf(f10), tag, W().toString());
        } catch (IllegalArgumentException unused) {
            Z(d10, "float", tag);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Ie.i0
    public final He.e I(String str, Ge.f inlineDescriptor) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        if (!H.a(inlineDescriptor)) {
            Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
            this.f3317b.add((Tag) tag);
            return this;
        }
        Je.h hVarV = V(tag);
        String f2487a = inlineDescriptor.getF2487a();
        if (hVarV instanceof Je.D) {
            String f4095c = ((Je.D) hVarV).getF4095c();
            AbstractC0874a abstractC0874a = this.f4466d;
            return new n(C0883b.a(abstractC0874a, f4095c), abstractC0874a);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        sb2.append(k10.b(Je.D.class).q());
        sb2.append(", but had ");
        sb2.append(k10.b(hVarV.getClass()).q());
        sb2.append(" as the serialized body of ");
        sb2.append(f2487a);
        sb2.append(" at element: ");
        sb2.append(Y(tag));
        throw s.e(-1, sb2.toString(), hVarV.toString());
    }

    @Override // Ie.i0
    public final int J(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of int at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            long jB = Je.i.b(d10);
            Integer numValueOf = (-2147483648L > jB || jB > 2147483647L) ? null : Integer.valueOf((int) jB);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            Z(d10, "int", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(d10, "int", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final long K(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (hVarV instanceof Je.D) {
            Je.D d10 = (Je.D) hVarV;
            try {
                return Je.i.b(d10);
            } catch (IllegalArgumentException unused) {
                Z(d10, "long", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        sb2.append(k10.b(Je.D.class).q());
        sb2.append(", but had ");
        sb2.append(k10.b(hVarV.getClass()).q());
        sb2.append(" as the serialized body of long at element: ");
        sb2.append(Y(tag));
        throw s.e(-1, sb2.toString(), hVarV.toString());
    }

    @Override // Ie.i0
    public final boolean L(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        return V(tag) != Je.x.INSTANCE;
    }

    @Override // Ie.i0
    public final short M(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of short at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        try {
            long jB = Je.i.b(d10);
            Short shValueOf = (-32768 > jB || jB > 32767) ? null : Short.valueOf((short) jB);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            Z(d10, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            Z(d10, "short", tag);
            throw null;
        }
    }

    @Override // Ie.i0
    public final String N(String str) {
        String tag = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Je.h hVarV = V(tag);
        if (!(hVarV instanceof Je.D)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(Je.D.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarV.getClass()).q());
            sb2.append(" as the serialized body of string at element: ");
            sb2.append(Y(tag));
            throw s.e(-1, sb2.toString(), hVarV.toString());
        }
        Je.D d10 = (Je.D) hVarV;
        if (!(d10 instanceof Je.t)) {
            StringBuilder sbQ = C1443e.q("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            sbQ.append(Y(tag));
            throw s.e(-1, sbQ.toString(), W().toString());
        }
        Je.t tVar = (Je.t) d10;
        if (tVar.f4093a || this.f4466d.f4044a.f4072c) {
            return tVar.f4095c;
        }
        StringBuilder sbQ2 = C1443e.q("String literal for key '", tag, "' should be quoted at element: ");
        sbQ2.append(Y(tag));
        sbQ2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw s.e(-1, sbQ2.toString(), W().toString());
    }

    @Override // Ie.O
    @NotNull
    public final String R(@NotNull String parentName, @NotNull String childName) {
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        Intrinsics.checkNotNullParameter(childName, "childName");
        return childName;
    }

    @NotNull
    public abstract Je.h V(@NotNull String str);

    @NotNull
    public final Je.h W() {
        Je.h hVarV;
        String str = (String) CollectionsKt.Q(this.f3317b);
        return (str == null || (hVarV = V(str)) == null) ? getF4467e() : hVarV;
    }

    @NotNull
    /* JADX INFO: renamed from: X, reason: from getter */
    public Je.h getF4467e() {
        return this.f4467e;
    }

    @NotNull
    public final String Y(@NotNull String currentTag) {
        Intrinsics.checkNotNullParameter(currentTag, "currentTag");
        return U() + '.' + currentTag;
    }

    public final void Z(Je.D d10, String str, String str2) {
        throw s.e(-1, "Failed to parse literal '" + d10 + "' as " + (p174kotlin.text.n.q(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + Y(str2), W().toString());
    }

    @Override // Ie.i0, He.e
    @NotNull
    public He.c a(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Je.h hVarW = W();
        Ge.k f2488b = descriptor.getF2488b();
        boolean zA = Intrinsics.a(f2488b, Ge.l.b.f2505a);
        AbstractC0874a abstractC0874a = this.f4466d;
        if (zA || (f2488b instanceof Ge.d)) {
            String f2487a = descriptor.getF2487a();
            if (hVarW instanceof C0875b) {
                return new z(abstractC0874a, (C0875b) hVarW);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
            sb2.append(k10.b(C0875b.class).q());
            sb2.append(", but had ");
            sb2.append(k10.b(hVarW.getClass()).q());
            sb2.append(" as the serialized body of ");
            sb2.append(f2487a);
            sb2.append(" at element: ");
            sb2.append(U());
            throw s.e(-1, sb2.toString(), hVarW.toString());
        }
        if (!Intrinsics.a(f2488b, Ge.l.c.f2506a)) {
            String f2487a2 = descriptor.getF2487a();
            if (hVarW instanceof Je.A) {
                return new y(this.f4466d, (Je.A) hVarW, this.f4468f, null, 8, null);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k11 = p174kotlin.jvm.internal.J.f31221a;
            sb3.append(k11.b(Je.A.class).q());
            sb3.append(", but had ");
            sb3.append(k11.b(hVarW.getClass()).q());
            sb3.append(" as the serialized body of ");
            sb3.append(f2487a2);
            sb3.append(" at element: ");
            sb3.append(U());
            throw s.e(-1, sb3.toString(), hVarW.toString());
        }
        Ge.f fVarA = L.a(descriptor.m(0), abstractC0874a.f4045b);
        Ge.k f2488b2 = fVarA.getF2488b();
        if ((f2488b2 instanceof Ge.e) || Intrinsics.a(f2488b2, Ge.k.b.f2503a)) {
            String f2487a3 = descriptor.getF2487a();
            if (hVarW instanceof Je.A) {
                return new A(abstractC0874a, (Je.A) hVarW);
            }
            StringBuilder sb4 = new StringBuilder("Expected ");
            p174kotlin.jvm.internal.K k12 = p174kotlin.jvm.internal.J.f31221a;
            sb4.append(k12.b(Je.A.class).q());
            sb4.append(", but had ");
            sb4.append(k12.b(hVarW.getClass()).q());
            sb4.append(" as the serialized body of ");
            sb4.append(f2487a3);
            sb4.append(" at element: ");
            sb4.append(U());
            throw s.e(-1, sb4.toString(), hVarW.toString());
        }
        if (!abstractC0874a.f4044a.f4073d) {
            throw s.c(fVarA);
        }
        String f2487a4 = descriptor.getF2487a();
        if (hVarW instanceof C0875b) {
            return new z(abstractC0874a, (C0875b) hVarW);
        }
        StringBuilder sb5 = new StringBuilder("Expected ");
        p174kotlin.jvm.internal.K k13 = p174kotlin.jvm.internal.J.f31221a;
        sb5.append(k13.b(C0875b.class).q());
        sb5.append(", but had ");
        sb5.append(k13.b(hVarW.getClass()).q());
        sb5.append(" as the serialized body of ");
        sb5.append(f2487a4);
        sb5.append(" at element: ");
        sb5.append(U());
        throw s.e(-1, sb5.toString(), hVarW.toString());
    }

    @Override // Ie.i0, He.c
    @NotNull
    /* JADX INFO: renamed from: b */
    public final Le.c getF4485c() {
        return this.f4466d.f4045b;
    }

    @Override // Ie.i0, He.c
    public void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // Je.g
    @NotNull
    public final Je.h n() {
        return W();
    }

    @Override // He.e
    public final <T> T p(@NotNull Ee.a<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (deserializer instanceof AbstractC0659b) {
            AbstractC0874a abstractC0874a = this.f4466d;
            if (!abstractC0874a.f4044a.f4078i) {
                Ee.f fVar = (Ee.f) ((AbstractC0659b) deserializer);
                String strA = E.a(fVar.a(), abstractC0874a);
                Je.h hVarW = W();
                String f2487a = fVar.a().getF2487a();
                if (!(hVarW instanceof Je.A)) {
                    StringBuilder sb2 = new StringBuilder("Expected ");
                    p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                    sb2.append(k10.b(Je.A.class).q());
                    sb2.append(", but had ");
                    sb2.append(k10.b(hVarW.getClass()).q());
                    sb2.append(" as the serialized body of ");
                    sb2.append(f2487a);
                    sb2.append(" at element: ");
                    sb2.append(U());
                    throw s.e(-1, sb2.toString(), hVarW.toString());
                }
                Je.A a10 = (Je.A) hVarW;
                Je.h hVar = (Je.h) a10.get(strA);
                String f4095c = null;
                if (hVar != null) {
                    Je.D dA = Je.i.a(hVar);
                    Intrinsics.checkNotNullParameter(dA, "<this>");
                    if (!(dA instanceof Je.x)) {
                        f4095c = dA.getF4095c();
                    }
                }
                try {
                    return (T) s.h(abstractC0874a, strA, a10, Ee.d.a((AbstractC0659b) deserializer, this, f4095c));
                } catch (Ee.g e10) {
                    String message = e10.getMessage();
                    Intrinsics.c(message);
                    throw s.e(-1, message, a10.toString());
                }
            }
        }
        return deserializer.b(this);
    }

    @Override // Ie.i0, He.e
    public boolean v() {
        return !(W() instanceof Je.x);
    }

    @Override // Ie.i0, He.e
    @NotNull
    public final He.e w(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (CollectionsKt.Q(this.f3317b) != null) {
            return super.w(descriptor);
        }
        return new v(this.f4466d, getF4467e(), this.f4468f).w(descriptor);
    }
}
