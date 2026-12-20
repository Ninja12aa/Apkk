package androidx.camera.camera2.pipe;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: compiled from: Streams.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/p$a;", "", "Landroidx/camera/camera2/pipe/k$a;", "stream", "", "maxImages", "LE/P;", "streamFormat", "<init>", "(Landroidx/camera/camera2/pipe/k$a;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final k.a f13356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13358c;

        private a(k.a stream, int i10, int i11) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            this.f13356a = stream;
            this.f13357b = i10;
            this.f13358c = i11;
        }

        public /* synthetic */ a(k.a aVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, i10, i11);
        }
    }

    int a();

    int b();

    int c();
}
