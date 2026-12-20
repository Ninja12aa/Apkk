package P0;

import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Actual.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LP0/b;", "", "", "initialValue", "<init>", "(I)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0981b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicInteger f5678a;

    public C0981b(int i10) {
        this.f5678a = new AtomicInteger(i10);
    }

    public /* synthetic */ C0981b(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
