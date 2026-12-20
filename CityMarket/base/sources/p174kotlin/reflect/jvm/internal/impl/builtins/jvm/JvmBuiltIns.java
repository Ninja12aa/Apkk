package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Ad.c;
import Bd.I;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.storage.i;
import p174kotlin.reflect.jvm.internal.impl.storage.m;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p378xd.j;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: JvmBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltIns extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f31498h = {J.f31221a.f(new B(JvmBuiltIns.class, "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;", 0))};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public i f31499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final i f31500g;

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public enum Kind {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final InterfaceC3385x f31501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f31502b;

        public a(@NotNull InterfaceC3385x ownerModuleDescriptor, boolean z10) {
            Intrinsics.checkNotNullParameter(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f31501a = ownerModuleDescriptor;
            this.f31502b = z10;
        }
    }

    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31503a;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31503a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(@NotNull n storageManager, @NotNull Kind kind) {
        super(storageManager);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.f31500g = storageManager.e(new h(this, storageManager));
        int i10 = b.f31503a[kind.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                c(false);
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                c(true);
            }
        }
    }

    @NotNull
    public final JvmBuiltInsCustomizer K() {
        return (JvmBuiltInsCustomizer) m.a(this.f31500g, f31498h[0]);
    }

    @Override // p378xd.j
    @NotNull
    public final Ad.a d() {
        return K();
    }

    @Override // p378xd.j
    public final Iterable m() {
        Iterable<Ad.b> iterableM = super.m();
        Intrinsics.checkNotNullExpressionValue(iterableM, "getClassDescriptorFactories(...)");
        n nVar = this.f37427d;
        if (nVar == null) {
            j.a(6);
            throw null;
        }
        Intrinsics.checkNotNullExpressionValue(nVar, "getStorageManager(...)");
        I iL = l();
        Intrinsics.checkNotNullExpressionValue(iL, "getBuiltInsModule(...)");
        return CollectionsKt.U(iterableM, new g(nVar, iL, null, 4, null));
    }

    @Override // p378xd.j
    @NotNull
    public final c q() {
        return K();
    }
}
