package androidx.camera.camera2.pipe;

import E.D;
import E.P;
import E.Q;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\tB\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/k;", "", "LE/Q;", "id", "", "Landroidx/camera/camera2/pipe/s;", "outputs", "<init>", "(ILjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<s> f13290b;

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\tB#\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/k$a;", "", "", "Landroidx/camera/camera2/pipe/s$a;", "outputs", "LE/D;", "imageSourceConfig", "<init>", "(Ljava/util/List;LE/D;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0174a f13291c = new C0174a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<s.a> f13292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final D f13293b;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Streams.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/k$a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0174a {
            private C0174a() {
            }

            public /* synthetic */ C0174a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull List<? extends s.a> outputs, @Nullable D d10) {
            Intrinsics.checkNotNullParameter(outputs, "outputs");
            this.f13292a = outputs;
            this.f13293b = d10;
            s.a aVar = (s.a) CollectionsKt.I(outputs);
            List<? extends s.a> list = outputs;
            if ((list instanceof Collection) && list.isEmpty()) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!P.b(((s.a) it.next()).f13368b, aVar.f13368b)) {
                    throw new IllegalStateException("All outputs must have the same format!");
                }
            }
        }

        public /* synthetic */ a(List list, D d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i10 & 2) != 0 ? null : d10);
        }

        @NotNull
        public final String toString() {
            return "CameraStream.Config(outputs=" + this.f13292a + ", imageSourceConfig=" + this.f13293b + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private k(int i10, List<? extends s> outputs) {
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        this.f13289a = i10;
        this.f13290b = outputs;
    }

    public /* synthetic */ k(int i10, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list);
    }

    @NotNull
    public final String toString() {
        return Q.b(this.f13289a);
    }
}
