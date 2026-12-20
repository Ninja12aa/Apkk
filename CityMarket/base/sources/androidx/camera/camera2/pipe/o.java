package androidx.camera.camera2.pipe;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConfigQueryResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0002\u0088\u0001\u0003\u0092\u0001\u00020\u0004¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/o;", "", "a", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f13352b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13353c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13354d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13355a;

    /* JADX INFO: compiled from: ConfigQueryResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/o$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ o(int i10) {
        this.f13355a = i10;
    }

    public static final /* synthetic */ o a(int i10) {
        return new o(i10);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            return this.f13355a == ((o) obj).f13355a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13355a);
    }

    @NotNull
    public final String toString() {
        int i10 = f13353c;
        int i11 = this.f13355a;
        if (i11 == i10) {
            return "SUPPORTED";
        }
        return i11 == f13354d ? "UNSUPPORTED" : GrsBaseInfo.CountryCodeSource.UNKNOWN;
    }
}
