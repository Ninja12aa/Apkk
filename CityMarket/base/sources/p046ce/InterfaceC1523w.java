package p046ce;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: renamed from: ce.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1523w {

    /* JADX INFO: renamed from: ce.w$a */
    /* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
    public static final class a implements InterfaceC1523w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f16843a = new a();

        private a() {
        }

        @Override // p046ce.InterfaceC1523w
        @NotNull
        public final P a(@NotNull ProtoBuf$Type proto, @NotNull String flexibleId, @NotNull Y lowerBound, @NotNull Y upperBound) {
            Intrinsics.checkNotNullParameter(proto, "proto");
            Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    @NotNull
    P a(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull String str, @NotNull Y y10, @NotNull Y y11);
}
