package p078ee;

import Bd.AbstractC0555x;
import Bd.C0543k;
import Qd.c;
import Qd.g;
import Qd.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.a;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.T;

/* JADX INFO: renamed from: ee.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2691c extends C0543k implements InterfaceC2690b {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final a f27043F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @NotNull
    public final c f27044G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @NotNull
    public final g f27045H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @NotNull
    public final h f27046I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    public final u f27047J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2691c(@NotNull InterfaceC3364b containingDeclaration, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.c cVar, @NotNull p409zd.g annotations, boolean z10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull a proto, @NotNull c nameResolver, @NotNull g typeTable, @NotNull h versionRequirementTable, @Nullable u uVar, @Nullable T t10) {
        super(containingDeclaration, cVar, annotations, z10, kind, t10 == null ? T.f38018a : t10);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f27043F = proto;
        this.f27044G = nameResolver;
        this.f27045H = typeTable;
        this.f27046I = versionRequirementTable;
        this.f27047J = uVar;
    }

    public /* synthetic */ C2691c(InterfaceC3364b interfaceC3364b, p174kotlin.reflect.jvm.internal.impl.descriptors.c cVar, p409zd.g gVar, boolean z10, CallableMemberDescriptor.Kind kind, a aVar, c cVar2, g gVar2, h hVar, u uVar, T t10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3364b, cVar, gVar, z10, kind, aVar, cVar2, gVar2, hVar, uVar, (i10 & 1024) != 0 ? null : t10);
    }

    @Override // p078ee.v
    public final p E() {
        return this.f27043F;
    }

    @Override // Bd.C0543k, Bd.AbstractC0555x
    public final /* bridge */ /* synthetic */ AbstractC0555x K0(InterfaceC3369g interfaceC3369g, e eVar, p409zd.g gVar, f fVar, CallableMemberDescriptor.Kind kind, T t10) {
        return X0(interfaceC3369g, eVar, kind, gVar, t10);
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean P() {
        return false;
    }

    @Override // p078ee.v
    @NotNull
    public final g T() {
        return this.f27045H;
    }

    @Override // Bd.C0543k
    /* JADX INFO: renamed from: T0 */
    public final /* bridge */ /* synthetic */ C0543k K0(InterfaceC3369g interfaceC3369g, e eVar, p409zd.g gVar, f fVar, CallableMemberDescriptor.Kind kind, T t10) {
        return X0(interfaceC3369g, eVar, kind, gVar, t10);
    }

    @NotNull
    public final C2691c X0(@NotNull InterfaceC3369g newOwner, @Nullable e eVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull p409zd.g annotations, @NotNull T source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        C2691c c2691c = new C2691c((InterfaceC3364b) newOwner, (p174kotlin.reflect.jvm.internal.impl.descriptors.c) eVar, annotations, this.f768E, kind, this.f27043F, this.f27044G, this.f27045H, this.f27046I, this.f27047J, source);
        c2691c.f821w = this.f821w;
        return c2691c;
    }

    @Override // p078ee.v
    @NotNull
    public final c a0() {
        return this.f27044G;
    }

    @Override // p078ee.v
    @Nullable
    public final u d0() {
        return this.f27047J;
    }

    @Override // Bd.AbstractC0555x, p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return false;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isInline() {
        return false;
    }

    @Override // Bd.AbstractC0555x, p174kotlin.reflect.jvm.internal.impl.descriptors.e
    public final boolean isSuspend() {
        return false;
    }
}
