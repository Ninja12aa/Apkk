package p046ce;

import Bd.AbstractC0548p;
import Qd.a;
import Qd.c;
import Qd.g;
import Qd.h;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: ce.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1516o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1514m f16823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f16824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC3369g f16825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final g f16826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h f16827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final a f16828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final u f16829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final W f16830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final J f16831i;

    public C1516o(@NotNull C1514m components, @NotNull c nameResolver, @NotNull InterfaceC3369g containingDeclaration, @NotNull g typeTable, @NotNull h versionRequirementTable, @NotNull a metadataVersion, @Nullable u uVar, @Nullable W w10, @NotNull List<ProtoBuf$TypeParameter> typeParameters) {
        String strC;
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        this.f16823a = components;
        this.f16824b = nameResolver;
        this.f16825c = containingDeclaration;
        this.f16826d = typeTable;
        this.f16827e = versionRequirementTable;
        this.f16828f = metadataVersion;
        this.f16829g = uVar;
        this.f16830h = new W(this, w10, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (uVar == null || (strC = uVar.c()) == null) ? "[container not found]" : strC);
        this.f16831i = new J(this);
    }

    public static /* synthetic */ C1516o b(C1516o c1516o, AbstractC0548p abstractC0548p, List list) {
        return c1516o.a(abstractC0548p, list, c1516o.f16824b, c1516o.f16826d, c1516o.f16827e, c1516o.f16828f);
    }

    @NotNull
    public final C1516o a(@NotNull InterfaceC3369g descriptor, @NotNull List<ProtoBuf$TypeParameter> typeParameterProtos, @NotNull c nameResolver, @NotNull g typeTable, @NotNull h versionRequirementTable, @NotNull a version) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(version, "metadataVersion");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(version, "version");
        int i10 = version.f6358b;
        return new C1516o(this.f16823a, nameResolver, descriptor, typeTable, ((i10 != 1 || version.f6359c < 4) && i10 <= 1) ? this.f16827e : versionRequirementTable, version, this.f16829g, this.f16830h, typeParameterProtos);
    }
}
