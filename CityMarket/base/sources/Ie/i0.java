package Ie;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIe/i0;", "", "Tag", "LHe/e;", "LHe/c;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class i0<Tag> implements He.e, He.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayList<Tag> f3317b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3318c;

    @Override // He.e
    public final short A() {
        return M(Q());
    }

    @Override // He.e
    public final float B() {
        return H(Q());
    }

    @Override // He.e
    public final double C() {
        return G(Q());
    }

    public boolean D(Tag tag) {
        O();
        throw null;
    }

    public byte E(Tag tag) {
        O();
        throw null;
    }

    public char F(Tag tag) {
        O();
        throw null;
    }

    public double G(Tag tag) {
        O();
        throw null;
    }

    public float H(Tag tag) {
        O();
        throw null;
    }

    @NotNull
    public He.e I(Tag tag, @NotNull Ge.f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        this.f3317b.add(tag);
        return this;
    }

    public int J(Tag tag) {
        O();
        throw null;
    }

    public long K(Tag tag) {
        O();
        throw null;
    }

    public boolean L(Tag tag) {
        return true;
    }

    public short M(Tag tag) {
        O();
        throw null;
    }

    @NotNull
    public String N(Tag tag) {
        O();
        throw null;
    }

    @NotNull
    public final void O() {
        throw new Ee.g(p174kotlin.jvm.internal.J.f31221a.b(getClass()) + " can't retrieve untyped values");
    }

    public abstract String P(@NotNull Ge.f fVar, int i10);

    public final Tag Q() {
        ArrayList<Tag> arrayList = this.f3317b;
        Tag tagRemove = arrayList.remove(p174kotlin.collections.p.f(arrayList));
        this.f3318c = true;
        return tagRemove;
    }

    @Override // He.e
    @NotNull
    public He.c a(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.c
    @NotNull
    /* JADX INFO: renamed from: b */
    public Le.c getF4441e() {
        return Le.d.f4638a;
    }

    @Override // He.c
    public void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // He.c
    public final <T> T d(@NotNull Ge.f descriptor, int i10, @NotNull Ee.a<? extends T> deserializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        this.f3317b.add(P(descriptor, i10));
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        T t11 = (T) p(deserializer);
        if (!this.f3318c) {
            Q();
        }
        this.f3318c = false;
        return t11;
    }

    @Override // He.c
    public final char e(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return F(P(descriptor, i10));
    }

    @Override // He.e
    public final boolean f() {
        return D(Q());
    }

    @Override // He.c
    @Nullable
    public final <T> T g(@NotNull Ge.f descriptor, int i10, @NotNull Ee.a<? extends T> deserializer, @Nullable T t10) {
        T t11;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        this.f3317b.add(P(descriptor, i10));
        if (deserializer.a().h() || v()) {
            Intrinsics.checkNotNullParameter(deserializer, "deserializer");
            t11 = (T) p(deserializer);
        } else {
            t11 = null;
        }
        if (!this.f3318c) {
            Q();
        }
        this.f3318c = false;
        return t11;
    }

    @Override // He.e
    public final char h() {
        return F(Q());
    }

    @Override // He.c
    public final byte i(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return E(P(descriptor, i10));
    }

    @Override // He.c
    public final boolean j(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return D(P(descriptor, i10));
    }

    @Override // He.c
    @NotNull
    public final He.e k(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return I(P(descriptor, i10), descriptor.m(i10));
    }

    @Override // He.c
    public final double m(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return G(P(descriptor, i10));
    }

    @Override // He.e
    public final int o() {
        return J(Q());
    }

    @Override // He.c
    public final long q(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return K(P(descriptor, i10));
    }

    @Override // He.e
    @NotNull
    public final String r() {
        return N(Q());
    }

    @Override // He.c
    public final short s(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return M(P(descriptor, i10));
    }

    @Override // He.c
    public final float t(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return H(P(descriptor, i10));
    }

    @Override // He.e
    public final long u() {
        return K(Q());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // He.e
    public boolean v() {
        Object objQ = CollectionsKt.Q(this.f3317b);
        if (objQ == null) {
            return false;
        }
        return L(objQ);
    }

    @Override // He.e
    @NotNull
    public He.e w(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return I(Q(), descriptor);
    }

    @Override // He.c
    @NotNull
    public final String x(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return N(P(descriptor, i10));
    }

    @Override // He.e
    public final byte y() {
        return E(Q());
    }

    @Override // He.c
    public final int z(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return J(P(descriptor, i10));
    }
}
