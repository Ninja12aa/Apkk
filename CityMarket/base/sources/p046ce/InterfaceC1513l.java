package p046ce;

import Qd.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.G;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;

/* JADX INFO: renamed from: ce.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ContractDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1513l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f16799a = a.f16800a;

    /* JADX INFO: renamed from: ce.l$a */
    /* JADX INFO: compiled from: ContractDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f16800a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final C0219a f16801b = new C0219a();

        /* JADX INFO: renamed from: ce.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContractDeserializer.kt */
        public static final class C0219a implements InterfaceC1513l {
            @Override // p046ce.InterfaceC1513l
            public final void a(d proto, G ownerFunction, g typeTable, W typeDeserializer) {
                Intrinsics.checkNotNullParameter(proto, "proto");
                Intrinsics.checkNotNullParameter(ownerFunction, "ownerFunction");
                Intrinsics.checkNotNullParameter(typeTable, "typeTable");
                Intrinsics.checkNotNullParameter(typeDeserializer, "typeDeserializer");
            }
        }

        private a() {
        }
    }

    @Nullable
    void a(@NotNull d dVar, @NotNull G g10, @NotNull g gVar, @NotNull W w10);
}
