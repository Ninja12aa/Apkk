package p331ud;

import p046ce.J;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;

/* JADX INFO: compiled from: reflectLambda.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final /* synthetic */ class d extends C2986p implements Function2<J, p174kotlin.reflect.jvm.internal.impl.metadata.d, g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f36574a = new d();

    public d() {
        super(2, J.class, "loadFunction", "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final g invoke(J j10, p174kotlin.reflect.jvm.internal.impl.metadata.d dVar) {
        J p10 = j10;
        p174kotlin.reflect.jvm.internal.impl.metadata.d p11 = dVar;
        Intrinsics.checkNotNullParameter(p10, "p0");
        Intrinsics.checkNotNullParameter(p11, "p1");
        return p10.e(p11);
    }
}
