package androidx.camera.camera2.pipe.internal;

import E.I;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutputResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0081@\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001\u0003\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/pipe/internal/u;", "T", "", "a", "result", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f13286b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f13287a;

    /* JADX INFO: compiled from: OutputResult.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/internal/u$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    private /* synthetic */ u(Object obj) {
        this.f13287a = obj;
    }

    public static final /* synthetic */ u a(Object obj) {
        return new u(obj);
    }

    public static final boolean b(Object obj) {
        return ((obj instanceof I) || obj == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return Intrinsics.a(this.f13287a, ((u) obj).f13287a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f13287a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "OutputResult(result=" + this.f13287a + ')';
    }
}
