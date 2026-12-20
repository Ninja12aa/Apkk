package p046ce;

import Qd.a;
import Qd.d;
import Zd.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.E;
import p078ee.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable;
import p174kotlin.reflect.jvm.internal.impl.metadata.e;
import p174kotlin.reflect.jvm.internal.impl.metadata.f;
import p174kotlin.reflect.jvm.internal.impl.metadata.h;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: ce.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1520t extends AbstractC1518q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final a f16835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final u f16836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final d f16837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final L f16838j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public f f16839k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public E f16840l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1520t(@NotNull c fqName, @NotNull n storageManager, @NotNull InterfaceC3385x module, @NotNull f proto, @NotNull a metadataVersion, @Nullable u uVar) {
        super(fqName, storageManager, module);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f16835g = metadataVersion;
        this.f16836h = uVar;
        h hVar = proto.f32178d;
        Intrinsics.checkNotNullExpressionValue(hVar, "getStrings(...)");
        ProtoBuf$QualifiedNameTable protoBuf$QualifiedNameTable = proto.f32179e;
        Intrinsics.checkNotNullExpressionValue(protoBuf$QualifiedNameTable, "getQualifiedNames(...)");
        d dVar = new d(hVar, protoBuf$QualifiedNameTable);
        this.f16837i = dVar;
        this.f16838j = new L(proto, dVar, metadataVersion, new r(this));
        this.f16839k = proto;
    }

    @Override // p046ce.AbstractC1518q
    public final L G0() {
        return this.f16838j;
    }

    public final void K0(@NotNull C1514m components) {
        Intrinsics.checkNotNullParameter(components, "components");
        f fVar = this.f16839k;
        if (fVar == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f16839k = null;
        e eVar = fVar.f32180f;
        Intrinsics.checkNotNullExpressionValue(eVar, "getPackage(...)");
        this.f16840l = new E(this, eVar, this.f16837i, this.f16835g, this.f16836h, components, "scope of " + this, new C1519s(this));
    }

    @Override // p394yd.C
    @NotNull
    public final l s() {
        E e10 = this.f16840l;
        if (e10 != null) {
            return e10;
        }
        Intrinsics.l("_memberScope");
        throw null;
    }
}
