package androidx.camera.camera2.compat.quirk;

import O.e0;
import android.annotation.SuppressLint;
import java.util.Locale;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: FlashAvailabilityBufferUnderflowQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/compat/quirk/FlashAvailabilityBufferUnderflowQuirk;", "LO/e0;", "<init>", "()V", "a", "b", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class FlashAvailabilityBufferUnderflowQuirk implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f11628b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Set<b> f11629c;

    /* JADX INFO: compiled from: FlashAvailabilityBufferUnderflowQuirk.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/compat/quirk/FlashAvailabilityBufferUnderflowQuirk$a;", "", "<init>", "()V", "", "Landroidx/camera/camera2/compat/quirk/FlashAvailabilityBufferUnderflowQuirk$b;", "KNOWN_AFFECTED_MODELS", "Ljava/util/Set;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: FlashAvailabilityBufferUnderflowQuirk.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/compat/quirk/FlashAvailabilityBufferUnderflowQuirk$b;", "", "", "manufacturer", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final a f11630c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f11631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f11632b;

        /* JADX INFO: compiled from: FlashAvailabilityBufferUnderflowQuirk.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/compat/quirk/FlashAvailabilityBufferUnderflowQuirk$b$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public static b a(@NotNull String manufacturer, @NotNull String model) {
                Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
                Intrinsics.checkNotNullParameter(model, "model");
                Locale locale = Locale.US;
                return new b(p246p8.a.i(locale, "US", manufacturer, locale, "toLowerCase(...)"), p246p8.a.i(locale, "US", model, locale, "toLowerCase(...)"), null);
            }
        }

        private b(String str, String str2) {
            this.f11631a = str;
            this.f11632b = str2;
        }

        public /* synthetic */ b(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f11631a, bVar.f11631a) && Intrinsics.a(this.f11632b, bVar.f11632b);
        }

        public final int hashCode() {
            return this.f11632b.hashCode() + (this.f11631a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DeviceInfo(manufacturer=");
            sb2.append(this.f11631a);
            sb2.append(", model=");
            return h.h(sb2, this.f11632b, ')');
        }
    }

    static {
        b.f11630c.getClass();
        b[] elements = {b.a.a("sprd", "lemp"), b.a.a("sprd", "DM20C")};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f11629c = C2978n.I(elements);
    }
}
