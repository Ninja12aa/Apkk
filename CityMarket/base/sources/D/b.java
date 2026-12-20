package D;

import O.C0953d;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.core.InterfaceC1433u;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p364x.i;

/* JADX INFO: compiled from: Camera2CameraInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB3\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u00010\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LD/b;", "", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "", "Landroid/util/Pair;", "Landroid/hardware/camera2/CameraCharacteristics$Key;", "extensionsSpecificChars", "<init>", "(Landroidx/camera/camera2/impl/q;Ljava/util/List;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f1116d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f1117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final List<Pair<CameraCharacteristics.Key<?>, Object>> f1118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1119c;

    /* JADX INFO: compiled from: Camera2CameraInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LD/b$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static b a(@NotNull InterfaceC1433u cameraInfo) {
            Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
            i.a aVar = i.f37214k;
            p174kotlin.reflect.c cVarB = J.f31221a.b(b.class);
            aVar.getClass();
            b bVar = (b) i.a.a(cameraInfo, cVarB);
            if (bVar == null) {
                throw new IllegalArgumentException(("Could not unwrap " + cameraInfo + " as Camera2CameraInfo!").toString());
            }
            if (!(cameraInfo instanceof C0953d) || ((C0953d) cameraInfo).f5335c == null) {
                return bVar;
            }
            return new b(bVar.f1117a, Collections.emptyList(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b(InterfaceC1334q interfaceC1334q, List<? extends Pair<CameraCharacteristics.Key<?>, Object>> list) {
        this.f1117a = interfaceC1334q;
        this.f1118b = list;
        this.f1119c = interfaceC1334q.b();
    }

    public /* synthetic */ b(InterfaceC1334q interfaceC1334q, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1334q, (i10 & 2) != 0 ? null : list);
    }

    public /* synthetic */ b(InterfaceC1334q interfaceC1334q, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1334q, list);
    }
}
