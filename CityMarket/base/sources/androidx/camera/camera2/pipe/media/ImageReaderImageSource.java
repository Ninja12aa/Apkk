package androidx.camera.camera2.pipe.media;

import android.view.Surface;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageReaderImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/pipe/media/ImageReaderImageSource;", "Landroidx/camera/camera2/pipe/media/m;", "Landroidx/camera/camera2/pipe/media/l;", "imageReader", "", "maxImages", "<init>", "(Landroidx/camera/camera2/pipe/media/l;I)V", "b", "c", "State", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageReaderImageSource implements m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final b f13294h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f13295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p300se.e<State> f13297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p300se.c f13298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Surface f13299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p300se.e f13300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p300se.e f13301g;

    /* JADX INFO: compiled from: ImageReaderImageSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/media/ImageReaderImageSource$State;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVE", "CLOSING", "CLOSED", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        ACTIVE,
        CLOSING,
        CLOSED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ImageReaderImageSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements l.b {
        public a() {
        }

        @Override // androidx.camera.camera2.pipe.media.l.b
        public final void a(int i10, int i11, androidx.camera.camera2.pipe.media.a image) throws Exception {
            Intrinsics.checkNotNullParameter(image, "image");
            ImageReaderImageSource imageReaderImageSource = ImageReaderImageSource.this;
            int iB = imageReaderImageSource.f13298d.b();
            i iVar = (i) imageReaderImageSource.f13300f.value;
            if (iVar == null) {
                imageReaderImageSource.a(image);
                return;
            }
            if (iB <= imageReaderImageSource.f13296b && imageReaderImageSource.f13297c.value == State.ACTIVE) {
                iVar.a(i10, i11, image.f13312e, new _o(imageReaderImageSource, image, i10, i11, null));
                return;
            }
            long j10 = image.f13312e;
            imageReaderImageSource.a(image);
            iVar.a(i10, i11, j10, null);
        }
    }

    /* JADX INFO: compiled from: ImageReaderImageSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/media/ImageReaderImageSource$b;", "", "<init>", "()V", "", "IMAGE_SOURCE_CAPACITY_MARGIN", "I", "IMAGE_SOURCE_CAPACITY", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.pipe.media.ImageReaderImageSource$c, reason: from toString */
    /* JADX INFO: compiled from: ImageReaderImageSource.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/media/ImageReaderImageSource$c;", "Landroidx/camera/camera2/pipe/media/o;", "Landroidx/camera/camera2/pipe/media/r;", "image", "LE/Q;", "streamId", "LE/H;", "outputId", "<init>", "(Landroidx/camera/camera2/pipe/media/ImageReaderImageSource;Landroidx/camera/camera2/pipe/media/o;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class _o implements o, r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final o f13303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f13304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final p300se.a f13306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ImageReaderImageSource f13307e;

        private _o(ImageReaderImageSource imageReaderImageSource, o image, int i10, int i11) {
            Intrinsics.checkNotNullParameter(image, "image");
            this.f13307e = imageReaderImageSource;
            this.f13303a = image;
            this.f13304b = i10;
            this.f13305c = i11;
            this.f13306d = p300se.b.a(false);
        }

        public /* synthetic */ _o(ImageReaderImageSource imageReaderImageSource, o oVar, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(imageReaderImageSource, oVar, i10, i11);
        }

        @Override // androidx.camera.camera2.pipe.media.r
        /* JADX INFO: renamed from: F, reason: from getter */
        public final int getF13304b() {
            return this.f13304b;
        }

        @Override // androidx.camera.camera2.pipe.media.r
        /* JADX INFO: renamed from: K, reason: from getter */
        public final int getF13305c() {
            return this.f13305c;
        }

        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            if (this.f13306d.a()) {
                this.f13307e.a(this.f13303a);
            }
        }

        public final void finalize() throws Exception {
            close();
        }

        @Override // androidx.camera.camera2.pipe.media.o
        /* JADX INFO: renamed from: getTimestamp */
        public final long getF13312e() {
            return this.f13303a.getF13312e();
        }

        @Override // E.U
        @Nullable
        public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (T) this.f13303a.l(type);
        }

        @NotNull
        public final String toString() {
            return "OutputImage-s" + getF13304b() + "_o" + getF13305c() + "-t" + getF13312e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [androidx.camera.camera2.pipe.media.j] */
    public ImageReaderImageSource(@NotNull l imageReader, int i10) {
        Intrinsics.checkNotNullParameter(imageReader, "imageReader");
        this.f13295a = imageReader;
        this.f13296b = i10;
        this.f13297c = p300se.b.d(State.ACTIVE);
        this.f13298d = p300se.b.b(0);
        this.f13299e = imageReader.getSurface();
        this.f13300f = p300se.b.d(null);
        this.f13301g = p300se.b.d(null);
        imageReader.h0(new a());
        imageReader.N0(new l.a() { // from class: androidx.camera.camera2.pipe.media.j
            @Override // androidx.camera.camera2.pipe.media.l.a
            public final void a(long j10, Set outputIds) {
                ImageReaderImageSource imageReaderImageSource = this.f13338a;
                ImageReaderImageSource.b bVar = ImageReaderImageSource.f13294h;
                Intrinsics.checkNotNullParameter(outputIds, "outputIds");
                g gVar = (g) imageReaderImageSource.f13301g.value;
                if (gVar != null) {
                    gVar.a(j10, outputIds);
                }
            }
        });
    }

    @Override // androidx.camera.camera2.pipe.media.m
    public final void T0(@Nullable androidx.camera.camera2.pipe.internal.k.b bVar) {
        this.f13300f.c(bVar);
    }

    public final void a(@NotNull o image) throws Exception {
        Intrinsics.checkNotNullParameter(image, "image");
        image.close();
        this.f13298d.a();
        if (this.f13297c.value != State.ACTIVE) {
            e();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f13297c.a(State.ACTIVE, State.CLOSING)) {
            e();
        }
    }

    public final void e() throws Exception {
        State state = this.f13297c.value;
        State state2 = State.CLOSED;
        if (state == state2) {
            return;
        }
        if (this.f13298d.value != 0) {
            this.f13295a.flush();
        } else if (this.f13297c.a(State.CLOSING, state2)) {
            this.f13295a.close();
        }
    }

    @Override // androidx.camera.camera2.pipe.media.m
    @NotNull
    /* JADX INFO: renamed from: getSurface, reason: from getter */
    public final Surface getF13299e() {
        return this.f13299e;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) this.f13295a.l(type);
    }

    @Override // androidx.camera.camera2.pipe.media.m
    public final void r0(@Nullable androidx.camera.camera2.pipe.internal.i iVar) {
        this.f13301g.c(iVar);
    }

    @NotNull
    public final String toString() {
        return "ImageSource(" + this.f13295a + ')';
    }
}
