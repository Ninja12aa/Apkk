package p380y;

import C.d;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.F;
import androidx.camera.core.h0;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRangeProfilesCompatApi33Impl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Ly/i;", "Ly/h$b;", "Landroid/hardware/camera2/params/DynamicRangeProfiles;", "dynamicRangeProfiles", "<init>", "(Landroid/hardware/camera2/params/DynamicRangeProfiles;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final DynamicRangeProfiles f37607a;

    public i(@NotNull DynamicRangeProfiles dynamicRangeProfiles) {
        Intrinsics.checkNotNullParameter(dynamicRangeProfiles, "dynamicRangeProfiles");
        this.f37607a = dynamicRangeProfiles;
    }

    public static Set d(Set set) {
        if (set.isEmpty()) {
            return EmptySet.f31178a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            d.f887a.getClass();
            F f10 = (F) d.f888b.get(Long.valueOf(jLongValue));
            if (f10 == null) {
                String str = C1306c.f12063a;
                if (h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "Dynamic range profile cannot be converted to a DynamicRange object: " + jLongValue);
                }
            }
            if (f10 != null) {
                linkedHashSet.add(f10);
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(...)");
        return setUnmodifiableSet;
    }

    @Override // y.h.b
    @NotNull
    public final Set<F> a() {
        Set<Long> supportedProfiles = this.f37607a.getSupportedProfiles();
        Intrinsics.checkNotNullExpressionValue(supportedProfiles, "getSupportedProfiles(...)");
        return d(supportedProfiles);
    }

    @Override // y.h.b
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final DynamicRangeProfiles getF37607a() {
        return this.f37607a;
    }

    @Override // y.h.b
    @NotNull
    public final Set<F> c(@NotNull F dynamicRange) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        d dVar = d.f887a;
        DynamicRangeProfiles dynamicRangeProfiles = this.f37607a;
        dVar.getClass();
        Long lA = d.a(dynamicRange, dynamicRangeProfiles);
        if (lA != null) {
            Set<Long> profileCaptureRequestConstraints = this.f37607a.getProfileCaptureRequestConstraints(lA.longValue());
            Intrinsics.checkNotNullExpressionValue(profileCaptureRequestConstraints, "getProfileCaptureRequestConstraints(...)");
            return d(profileCaptureRequestConstraints);
        }
        throw new IllegalArgumentException(("DynamicRange is not supported: " + dynamicRange).toString());
    }
}
