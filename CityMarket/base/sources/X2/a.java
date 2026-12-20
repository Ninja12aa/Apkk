package X2;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FilterByRequestIds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/emarsys/core/request/model/specification/FilterByRequestIds;", "Lcom/emarsys/core/database/repository/AbstractSqlSpecification;", "args", "", "", "<init>", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "selection", "getSelection", "()Ljava/lang/String;", "selectionArgs", "getSelectionArgs", "()[Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends C2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String[] f9331a;

    public a(@NotNull String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.f9331a = args;
    }

    @Override // C2.a, C2.d
    @NotNull
    public final String c() {
        String strA = p051d3.c.a("request_id", this.f9331a);
        Intrinsics.checkNotNullExpressionValue(strA, "generateInStatement(...)");
        return strA;
    }

    @Override // C2.a, C2.d
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String[] getF9331a() {
        return this.f9331a;
    }
}
