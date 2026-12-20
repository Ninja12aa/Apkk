package F2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterByClientId.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/device/FilterByClientId;", "Lcom/emarsys/core/database/repository/AbstractSqlSpecification;", "arg", "", "selection", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSelection", "()Ljava/lang/String;", "selectionArgs", "", "getSelectionArgs", "()[Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class d extends C2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1988b;

    public d(@NotNull String arg, @NotNull String selection) {
        Intrinsics.checkNotNullParameter(arg, "arg");
        Intrinsics.checkNotNullParameter(selection, "selection");
        this.f1987a = arg;
        this.f1988b = selection;
    }

    public /* synthetic */ d(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? "hardware_id=?" : str2);
    }

    @Override // C2.a, C2.d
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF1988b() {
        return this.f1988b;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof d)) {
            return false;
        }
        d dVar = (d) other;
        return Intrinsics.a(this.f1987a, dVar.f1987a) && Intrinsics.a(this.f1988b, dVar.f1988b);
    }

    @Override // C2.a, C2.d
    @NotNull
    /* JADX INFO: renamed from: f */
    public final String[] getF9331a() {
        return new String[]{this.f1987a};
    }

    public final int hashCode() {
        return this.f1988b.hashCode() + (this.f1987a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FilterByClientId(arg=");
        sb2.append(this.f1987a);
        sb2.append(", selection=");
        return p246p8.a.h(this.f1988b, ")", sb2);
    }
}
