package p078ee;

import Bd.N;
import Qd.b;
import Qd.c;
import Qd.h;
import androidx.camera.camera2.pipe.internal.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p394yd.AbstractC3377o;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.T;

/* JADX INFO: compiled from: DeserializedMemberDescriptor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends N implements InterfaceC2690b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NotNull
    public final g f27018B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NotNull
    public final c f27019C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public final Qd.g f27020D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final h f27021E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @Nullable
    public final u f27022F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(@NotNull InterfaceC3369g containingDeclaration, @Nullable M m10, @NotNull p409zd.g annotations, @NotNull Modality modality, @NotNull AbstractC3377o visibility, boolean z10, @NotNull f name, @NotNull CallableMemberDescriptor.Kind kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, @NotNull g proto, @NotNull c nameResolver, @NotNull Qd.g typeTable, @NotNull h versionRequirementTable, @Nullable u uVar) {
        super(containingDeclaration, m10, annotations, modality, visibility, z10, name, kind, T.f38018a, z11, z12, z15, false, z13, z14);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f27018B = proto;
        this.f27019C = nameResolver;
        this.f27020D = typeTable;
        this.f27021E = versionRequirementTable;
        this.f27022F = uVar;
    }

    @Override // p078ee.v
    public final p E() {
        return this.f27018B;
    }

    @Override // Bd.N
    @NotNull
    public final N N0(@NotNull InterfaceC3369g newOwner, @NotNull Modality newModality, @NotNull AbstractC3377o newVisibility, @Nullable M m10, @NotNull CallableMemberDescriptor.Kind kind, @NotNull f newName, @NotNull T.a source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newModality, "newModality");
        Intrinsics.checkNotNullParameter(newVisibility, "newVisibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(source, "source");
        return new F(newOwner, m10, getAnnotations(), newModality, newVisibility, this.f742f, newName, kind, this.f680n, this.f681o, isExternal(), this.f685s, this.f682p, this.f27018B, this.f27019C, this.f27020D, this.f27021E, this.f27022F);
    }

    @Override // p078ee.v
    @NotNull
    public final Qd.g T() {
        return this.f27020D;
    }

    @Override // p078ee.v
    @NotNull
    public final c a0() {
        return this.f27019C;
    }

    @Override // p078ee.v
    @Nullable
    public final u d0() {
        return this.f27022F;
    }

    @Override // Bd.N, p394yd.InterfaceC3383v
    public final boolean isExternal() {
        return j.s(b.f6366E, this.f27018B.f32193d, "get(...)");
    }
}
