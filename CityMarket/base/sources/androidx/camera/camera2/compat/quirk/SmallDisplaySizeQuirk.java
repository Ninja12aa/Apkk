package androidx.camera.camera2.compat.quirk;

import O.e0;
import android.annotation.SuppressLint;
import android.util.Size;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SmallDisplaySizeQuirk.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/compat/quirk/SmallDisplaySizeQuirk;", "LO/e0;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CameraXQuirksClassDetector"})
public final class SmallDisplaySizeQuirk implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f11669b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Object f11670c = I.h(new Pair("REDMI NOTE 8", new Size(1080, 2340)), new Pair("REDMI NOTE 7", new Size(1080, 2340)), new Pair("SM-A207M", new Size(720, 1560)), new Pair("REDMI NOTE 7S", new Size(1080, 2340)), new Pair("SM-A127F", new Size(720, 1600)), new Pair("SM-A536E", new Size(1080, 2400)), new Pair("220233L2I", new Size(720, 1600)), new Pair("V2149", new Size(720, 1600)), new Pair("VIVO 1920", new Size(1080, 2340)), new Pair("CPH2223", new Size(1080, 2400)), new Pair("V2029", new Size(720, 1600)), new Pair("CPH1901", new Size(720, 1520)), new Pair("REDMI Y3", new Size(720, 1520)), new Pair("SM-A045M", new Size(720, 1600)), new Pair("SM-A146U", new Size(1080, 2408)), new Pair("CPH1909", new Size(720, 1520)), new Pair("NOKIA 4.2", new Size(720, 1520)), new Pair("SM-G960U1", new Size(1440, 2960)), new Pair("SM-A137F", new Size(1080, 2408)), new Pair("VIVO 1816", new Size(720, 1520)), new Pair("INFINIX X6817", new Size(720, 1612)), new Pair("SM-A037F", new Size(720, 1600)), new Pair("NOKIA 2.4", new Size(720, 1600)), new Pair("SM-A125M", new Size(720, 1600)), new Pair("INFINIX X670", new Size(1080, 2400)));

    /* JADX INFO: compiled from: SmallDisplaySizeQuirk.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/compat/quirk/SmallDisplaySizeQuirk$a;", "", "<init>", "()V", "", "", "Landroid/util/Size;", "MODEL_TO_DISPLAY_SIZE_MAP", "Ljava/util/Map;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
