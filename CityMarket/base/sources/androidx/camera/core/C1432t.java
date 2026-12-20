package androidx.camera.core;

import O.C0953d;
import O.C0958i;
import O.C0966q;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.core.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraIdentifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\tB!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/core/t;", "", "", "", "cameraIds", "LO/Q;", "compatibilityId", "<init>", "(Ljava/util/List;LO/Q;)V", "a", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1432t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<String> f13958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final O.Q f13959b;

    /* JADX INFO: renamed from: androidx.camera.core.t$a */
    /* JADX INFO: compiled from: CameraIdentifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/core/t$a;", "", "<init>", "()V", "camera-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f13960a = 0;

        static {
            new a();
        }

        private a() {
        }

        @NotNull
        public static final C1432t a(@NotNull String primaryCameraId, @Nullable String str, @Nullable O.Q q10) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            ArrayList cameraIds = p174kotlin.collections.p.i(primaryCameraId);
            if (str != null) {
                cameraIds.add(str);
            }
            Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
            return new C1432t(cameraIds, q10, null);
        }

        @NotNull
        public static final C1432t b(@NotNull C0953d primaryInfo, @Nullable C0953d c0953d) {
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            String strG = c0953d != null ? c0953d.f5308a.g() : null;
            C0958i c0958i = ((C0966q.a) primaryInfo.f5336d).f5403P;
            Intrinsics.checkNotNullExpressionValue(c0958i, "getCompatibilityId(...)");
            String strG2 = primaryInfo.f5308a.g();
            Intrinsics.checkNotNullExpressionValue(strG2, "getCameraId(...)");
            return a(strG2, strG, c0958i);
        }
    }

    private C1432t(List<String> list, O.Q q10) {
        this.f13958a = list;
        this.f13959b = q10;
        D0.f.a("Camera ID set cannot be empty.", !list.isEmpty());
    }

    public /* synthetic */ C1432t(List list, O.Q q10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, q10);
    }

    @NotNull
    public final String a() {
        List<String> list = this.f13958a;
        D0.f.g("getInternalId() is only available for single-camera identifiers.", list.size() == 1);
        return (String) CollectionsKt.I(list);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1432t)) {
            return false;
        }
        C1432t c1432t = (C1432t) obj;
        return Intrinsics.a(this.f13958a, c1432t.f13958a) && Intrinsics.a(this.f13959b, c1432t.f13959b);
    }

    public final int hashCode() {
        int iHashCode = this.f13958a.hashCode() * 31;
        O.Q q10 = this.f13959b;
        return iHashCode + (q10 != null ? q10.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002f  */
    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("CameraIdentifier{cameraIds=");
        sb2.append(CollectionsKt.N(this.f13958a, ",", null, null, 0, null, 62));
        O.Q q10 = this.f13959b;
        if (q10 != null) {
            str = ", compatId=" + q10;
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return p183l7.h.h(sb2, str, '}');
    }
}
