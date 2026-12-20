package p078ee;

import Bd.AbstractC0555x;
import Bd.S;
import Qd.c;
import Qd.g;
import Qd.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p394yd.InterfaceC3369g;
import p394yd.T;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G extends S implements InterfaceC2690b {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final d f27023E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final c f27024F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @NotNull
    public final g f27025G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @NotNull
    public final h f27026H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @Nullable
    public final u f27027I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(@NotNull InterfaceC3369g containingDeclaration, @Nullable p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, @NotNull p409zd.g annotations, @NotNull f name, @NotNull CallableMemberDescriptor.Kind kind, @NotNull d proto, @NotNull c nameResolver, @NotNull g typeTable, @NotNull h versionRequirementTable, @Nullable u uVar, @Nullable T t10) {
        super(containingDeclaration, gVar, annotations, name, kind, t10 == null ? T.f38018a : t10);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f27023E = proto;
        this.f27024F = nameResolver;
        this.f27025G = typeTable;
        this.f27026H = versionRequirementTable;
        this.f27027I = uVar;
    }

    public /* synthetic */ G(InterfaceC3369g interfaceC3369g, p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar, p409zd.g gVar2, f fVar, CallableMemberDescriptor.Kind kind, d dVar, c cVar, g gVar3, h hVar, u uVar, T t10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3369g, gVar, gVar2, fVar, kind, dVar, cVar, gVar3, hVar, uVar, (i10 & 1024) != 0 ? null : t10);
    }

    @Override // p078ee.v
    public final p E() {
        return this.f27023E;
    }

    @Override // Bd.S, Bd.AbstractC0555x
    @NotNull
    public final AbstractC0555x K0(@NotNull InterfaceC3369g newOwner, @Nullable e eVar, @NotNull p409zd.g annotations, @Nullable f fVar, @NotNull CallableMemberDescriptor.Kind kind, @NotNull T source) {
        f fVar2;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) eVar;
        if (fVar == null) {
            f name = getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            fVar2 = name;
        } else {
            fVar2 = fVar;
        }
        G g10 = new G(newOwner, gVar, annotations, fVar2, kind, this.f27023E, this.f27024F, this.f27025G, this.f27026H, this.f27027I, source);
        g10.f821w = this.f821w;
        return g10;
    }

    @Override // p078ee.v
    @NotNull
    public final g T() {
        return this.f27025G;
    }

    @Override // p078ee.v
    @NotNull
    public final c a0() {
        return this.f27024F;
    }

    @Override // p078ee.v
    @Nullable
    public final u d0() {
        return this.f27027I;
    }
}
