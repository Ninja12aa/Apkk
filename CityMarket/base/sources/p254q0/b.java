package p254q0;

import Je.l;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KnownIssue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B?\b\u0000\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lq0/b;", "", "", "id", "", "alias", "", "", "manuallyTestedFingerprints", "Lkotlin/Function0;", "", "precondition", "<init>", "(JLjava/lang/Integer;Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", "core-backported-fixes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Integer f34867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<String> f34868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function0<Boolean> f34869d;

    public b(long j10, @Nullable Integer num, @NotNull Set<String> manuallyTestedFingerprints, @NotNull Function0<Boolean> precondition) {
        Intrinsics.checkNotNullParameter(manuallyTestedFingerprints, "manuallyTestedFingerprints");
        Intrinsics.checkNotNullParameter(precondition, "precondition");
        this.f34866a = j10;
        this.f34867b = num;
        this.f34868c = manuallyTestedFingerprints;
        this.f34869d = precondition;
    }

    public b(long j10, Integer num, Set set, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, num, (i10 & 4) != 0 ? EmptySet.f31178a : set, (i10 & 8) != 0 ? new l(14) : function0);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof b) {
            if (this.f34866a == ((b) obj).f34866a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f34866a);
    }

    @NotNull
    public final String toString() {
        long j10 = this.f34866a;
        Integer num = this.f34867b;
        if (num == null) {
            return j10 + " without alias";
        }
        return j10 + " with alias " + num.intValue();
    }
}
