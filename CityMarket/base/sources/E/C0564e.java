package E;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraBackend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0004"}, d2 = {"LE/e;", "", "value", "", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0564e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1398a;

    private /* synthetic */ C0564e(String str) {
        this.f1398a = str;
    }

    public static final /* synthetic */ C0564e a(String str) {
        return new C0564e(str);
    }

    public static String b(String str) {
        return Dc.a.j(')', "CameraBackendId(value=", str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0564e) {
            return Intrinsics.a(this.f1398a, ((C0564e) obj).f1398a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1398a.hashCode();
    }

    public final String toString() {
        return b(this.f1398a);
    }
}
