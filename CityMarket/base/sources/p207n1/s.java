package p207n1;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p287s1.h;
import p303t1.b;

/* JADX INFO: compiled from: SQLiteCopyOpenHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ln1/s;", "Ls1/h$a;", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class s extends h.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33540b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i10, int i11) {
        super(i11);
        this.f33540b = i10;
    }

    @Override // s1.h.a
    public final void c(@NotNull b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
    }

    @Override // s1.h.a
    public final void e(@NotNull b db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        int i10 = this.f33540b;
        if (i10 < 1) {
            db2.f36027a.setVersion(i10);
        }
    }

    @Override // s1.h.a
    public final void f(@NotNull b db2, int i10, int i11) {
        Intrinsics.checkNotNullParameter(db2, "db");
    }
}
