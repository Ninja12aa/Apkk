package E;

import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LE/D;", "", "", "capacity", "", "usageFlags", "defaultDataSpace", "defaultHardwareBufferFormat", "<init>", "(ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Long f1327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Integer f1328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f1329d;

    public D(int i10, @Nullable Long l9, @Nullable Integer num, @Nullable Integer num2) {
        this.f1326a = i10;
        this.f1327b = l9;
        this.f1328c = num;
        this.f1329d = num2;
    }

    public /* synthetic */ D(int i10, Long l9, Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : l9, (i11 & 4) != 0 ? null : num, (i11 & 8) != 0 ? null : num2);
    }
}
