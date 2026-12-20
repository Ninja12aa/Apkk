package K;

import M.b;
import O.InterfaceC0969u;
import androidx.camera.core.UseCase;
import androidx.camera.core.featuregroup.impl.UseCaseType;
import androidx.camera.core.g0;
import androidx.camera.core.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResolvedFeatureGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0007B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"LK/a;", "", "", "LJ/a;", "features", "<init>", "(Ljava/util/Set;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C0049a f4102b = new C0049a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Set<J.a> f4103a;

    /* JADX INFO: renamed from: K.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResolvedFeatureGroup.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LK/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0049a {
        private C0049a() {
        }

        public /* synthetic */ C0049a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static a a(C0049a c0049a, g0 sessionConfig, InterfaceC0969u cameraInfoInternal) {
            b bVarA;
            M.a resolver = new M.a(cameraInfoInternal);
            c0049a.getClass();
            Intrinsics.checkNotNullParameter(sessionConfig, "<this>");
            Intrinsics.checkNotNullParameter(cameraInfoInternal, "cameraInfoInternal");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            h0.a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + sessionConfig + ", lensFacing = " + cameraInfoInternal.s());
            Set<J.a> set = sessionConfig.requiredFeatureGroup;
            boolean zIsEmpty = set.isEmpty();
            List<J.a> list = sessionConfig.preferredFeatureGroup;
            if (zIsEmpty && list.isEmpty()) {
                return null;
            }
            Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
            if (set.isEmpty() && list.isEmpty()) {
                throw new IllegalArgumentException("Must have at least one required or preferred feature");
            }
            List<UseCase> list2 = sessionConfig.f13953f;
            Iterator<T> it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    UseCase useCase = (UseCase) it.next();
                    UseCaseType.INSTANCE.getClass();
                    if (UseCaseType.Companion.a(useCase) == UseCaseType.UNDEFINED) {
                        bVarA = new b.c(useCase);
                        break;
                    }
                } else {
                    Iterator<T> it2 = set.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                b.d dVarB = M.a.b((J.a) obj, list2);
                                if (dVarB != null) {
                                    h0.a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + dVarB);
                                } else {
                                    dVarB = null;
                                }
                                if (dVarB == null) {
                                    arrayList.add(obj);
                                }
                            }
                            h0.a("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
                            bVarA = resolver.a(sessionConfig, arrayList, 0, EmptyList.f31207a);
                            break;
                        }
                        b.d dVarB2 = M.a.b((J.a) it2.next(), list2);
                        if (dVarB2 != null) {
                            bVarA = dVarB2;
                            break;
                        }
                    }
                }
            }
            if (bVarA instanceof b.a) {
                a aVar = ((b.a) bVarA).f4642a;
                h0.a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + aVar);
                return aVar;
            }
            if (bVarA instanceof b.C0061b) {
                throw new IllegalArgumentException("Feature group is not supported");
            }
            if (bVarA instanceof b.c) {
                throw new IllegalArgumentException(((b.c) bVarA).f4644a + " is not supported");
            }
            if (!(bVarA instanceof b.d)) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb2 = new StringBuilder();
            b.d dVar = (b.d) bVarA;
            sb2.append(dVar.f4645a);
            sb2.append(" must be added for ");
            sb2.append(dVar.f4646b);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Set<? extends J.a> features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.f4103a = features;
    }

    @NotNull
    public final String toString() {
        return "ResolvedFeatureGroup(features=" + this.f4103a + ')';
    }
}
