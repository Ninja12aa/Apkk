package Je;

import Ke.K;
import android.app.Activity;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.h0;
import com.emarsys.core.activity.ActivityLifecycleAction;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.AbstractC3282h0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4101a;

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f4101a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                A.a aVar = A.Companion;
                Intrinsics.checkNotNullParameter(entry, "<destruct>");
                String str = (String) entry.getKey();
                h hVar = (h) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                K.a(sb2, str);
                sb2.append(':');
                sb2.append(hVar);
                return sb2.toString();
            case 1:
                T0.b bVar = (T0.b) obj;
                T0.f.a<Long> aVar2 = L7.k.f4566b;
                long j10 = 0;
                for (Map.Entry<T0.f.a<?>, Object> entry2 : bVar.a().entrySet()) {
                    if (entry2.getValue() instanceof Set) {
                        T0.f.a<?> key = entry2.getKey();
                        Set set = (Set) entry2.getValue();
                        String strB = L7.k.b(System.currentTimeMillis());
                        if (set.contains(strB)) {
                            Object[] objArr = {strB};
                            HashSet hashSet = new HashSet(1);
                            Object obj2 = objArr[0];
                            Objects.requireNonNull(obj2);
                            if (!hashSet.add(obj2)) {
                                throw new IllegalArgumentException("duplicate element: " + obj2);
                            }
                            bVar.e(key, Collections.unmodifiableSet(hashSet));
                            j10++;
                        } else {
                            bVar.d(key);
                        }
                    }
                }
                T0.f.a<Long> aVar3 = L7.k.f4567c;
                if (j10 == 0) {
                    bVar.d(aVar3);
                } else {
                    bVar.e(aVar3, Long.valueOf(j10));
                }
                return null;
            case 2:
                String str2 = C1306c.f12063a;
                if (h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "setExternalFlashAeModeAsync: state3AControl.updateSignal completed");
                }
                return Unit.f31176a;
            case 3:
                Intrinsics.checkNotNullParameter((Unit) obj, "<unused var>");
                return Boolean.TRUE;
            case 4:
                return p032c0.h.f16445c;
            case 5:
                return Boolean.valueOf(obj == null);
            case 6:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof AbstractC3282h0) {
                    return (AbstractC3282h0) element;
                }
                return null;
            default:
                WeakReference weakReference = (WeakReference) obj;
                N2.a aVarH = ((p193m3.j) p193m3.m.a()).h();
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                aVarH.getClass();
                aVarH.f4976a = new WeakReference<>(activity);
                ((p193m3.j) p193m3.m.a()).a().a(weakReference != null ? (Activity) weakReference.get() : null, p174kotlin.collections.p.g(ActivityLifecycleAction.ActivityLifecycle.CREATE, ActivityLifecycleAction.ActivityLifecycle.RESUME));
                return Unit.f31176a;
        }
    }
}
