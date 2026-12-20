package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Bd.S;
import Zd.g;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.C3376n;
import p394yd.InterfaceC3364b;
import p394yd.P;
import p394yd.T;

/* JADX INFO: compiled from: CloneableClassScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C0392a f31514e = new C0392a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final f f31515f;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloneableClassScope.kt */
    public static final class C0392a {
        private C0392a() {
        }

        public /* synthetic */ C0392a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f fVarJ = f.j("clone");
        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
        f31515f = fVarJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull n storageManager, @NotNull InterfaceC3364b containingClass) {
        super(storageManager, containingClass);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
    }

    @Override // Zd.g
    @NotNull
    public final List<e> h() {
        p409zd.g.f38359k3.getClass();
        zd.g.a.C0515a c0515a = zd.g.a.f38361b;
        CallableMemberDescriptor.Kind kind = CallableMemberDescriptor.Kind.DECLARATION;
        T.a aVar = T.f38018a;
        f fVar = f31515f;
        InterfaceC3364b interfaceC3364b = this.f10405b;
        S sU0 = S.U0(interfaceC3364b, c0515a, fVar, kind, aVar);
        P pJ0 = interfaceC3364b.J0();
        EmptyList emptyList = EmptyList.f31207a;
        sU0.N0(null, pJ0, emptyList, emptyList, emptyList, Wd.e.e(interfaceC3364b).e(), Modality.OPEN, C3376n.f38044c);
        return C2979o.c(sU0);
    }
}
