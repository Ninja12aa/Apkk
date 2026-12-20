package androidx.camera.core;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/core/g0;", "Landroidx/camera/core/s0;", "", "Landroidx/camera/core/UseCase;", "useCases", "Landroidx/camera/core/B0;", "viewPort", "Landroidx/camera/core/o;", "effects", "<init>", "(Ljava/util/List;Landroidx/camera/core/B0;Ljava/util/List;)V", "Landroidx/camera/core/A0;", "useCaseGroup", "(Landroidx/camera/core/A0;)V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g0 extends s0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f13618j;

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(@NotNull A0 useCaseGroup) {
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        List<UseCase> list = useCaseGroup.f13415b;
        Intrinsics.checkNotNullExpressionValue(list, "getUseCases(...)");
        List<AbstractC1428o> list2 = useCaseGroup.f13416c;
        Intrinsics.checkNotNullExpressionValue(list2, "getEffects(...)");
        this(list, useCaseGroup.f13414a, list2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(@NotNull List<? extends UseCase> useCases, @Nullable B0 b10, @NotNull List<? extends AbstractC1428o> effects) {
        super(useCases, b10, effects, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.f13618j = true;
    }

    public g0(List list, B0 b10, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : b10, (i10 & 4) != 0 ? EmptyList.f31207a : list2);
    }

    @Override // androidx.camera.core.s0
    /* JADX INFO: renamed from: a */
    public final boolean getF13954g() {
        return false;
    }
}
