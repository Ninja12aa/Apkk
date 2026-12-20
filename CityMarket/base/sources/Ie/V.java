package Ie;

import A.C0528m;
import Y7.C1301x;
import Y7.InterfaceC1291m;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.CamcorderProfileResolutionQuirk;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.impl.T0;
import androidx.camera.camera2.impl.W0;
import androidx.camera.camera2.impl.o1;
import androidx.camera.camera2.pipe.compat.C1389o0;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.time.AbstractLongTimeSource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3282b;

    public /* synthetic */ V(Object obj, int i10) {
        this.f3281a = i10;
        this.f3282b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws InterruptedException {
        Object objB;
        List list = null;
        Object[] objArr = 0;
        Object obj = this.f3282b;
        switch (this.f3281a) {
            case 0:
                W w10 = (W) obj;
                return Integer.valueOf(C.d(w10, (Ge.f[]) w10.f3292j.getValue()));
            case 1:
                InterfaceC1291m.a.C0139a c0139a = InterfaceC1291m.a.C0139a.f10062a;
                File fileA = O0.a.a((Context) obj, "firebaseSessions/sessionDataStore.data");
                InterfaceC1291m.a.C0139a.f10062a.getClass();
                InterfaceC1291m.a.C0139a.b(fileA);
                return fileA;
            case 2:
                return ((Y7.z) ((C1301x) obj).f10089e.getValue()).f10093a;
            case 3:
                com.google.firebase.sessions.api.a aVar = com.google.firebase.sessions.api.a.f22443a;
                ((com.google.firebase.sessions.api.a.C0277a) obj).f22445a.await();
                return Unit.f31176a;
            case 4:
                return Boolean.valueOf(C0528m.a((InterfaceC1334q) obj));
            case 5:
                return ((T0) obj).f11899f.get();
            case 6:
                return ((W0) obj).f11933d.get();
            case 7:
                return new androidx.lifecycle.z((p364x.E) ((o1) obj).f12295d.getValue());
            case 8:
                return ((C1389o0) obj).f13017d.get();
            case 9:
                return ((p060dc.c) obj).f26596b.getDefaultSensor(4);
            case 10:
                return C2981c.a((Object[]) obj);
            case 11:
                return ((p218nc.b) obj).a().getPackageName() + ".flutter.share_provider";
            case 12:
                return obj;
            case 13:
                return Long.valueOf(((AbstractLongTimeSource) obj).a());
            case 14:
                x.i.a aVar2 = p364x.i.f37214k;
                D.b.a aVar3 = D.b.f1116d;
                InterfaceC1334q cameraProperties = ((p364x.i) obj).f37215a;
                aVar3.getClass();
                Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
                return new D.b(cameraProperties, list, 2, objArr == true ? 1 : 0);
            case 15:
                Size[] sizeArrB = ((CamcorderProfileResolutionQuirk) obj).f11594b.b(34);
                if (sizeArrB == null || (objB = p174kotlin.collections.l.b(sizeArrB)) == null) {
                    objB = EmptyList.f31207a;
                }
                String str = C1306c.f12063a;
                if (androidx.camera.core.h0.e(3, "CXCP")) {
                    Log.d(C1306c.f12063a, "supportedResolutions = " + objB);
                }
                return objB;
            default:
                p400z3.b bVar = (p400z3.b) obj;
                SharedPreferences dest = bVar.f38224b.getSharedPreferences("emarsys_setup_cache", 0);
                if (dest.getString("MOBILE_ENGAGE_APPLICATION_CODE", null) == null && dest.getString("PREDICT_MERCHANT_ID", null) == null && dest.getString("ANDROID_SHARED_PACKAGE_NAMES", null) == null && dest.getString("ANDROID_SHARED_SECRET", null) == null && dest.getBoolean("ANDROID_VERBOSE_CONSOLE_LOGGING_ENABLED", false)) {
                    SharedPreferences sharedPreferencesC = bVar.c();
                    Intrinsics.checkNotNullParameter(sharedPreferencesC, "<this>");
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    SharedPreferences.Editor editorEdit = dest.edit();
                    for (Map.Entry<String, ?> entry : sharedPreferencesC.getAll().entrySet()) {
                        Object value = entry.getValue();
                        if (value != null) {
                            String key = entry.getKey();
                            if (value instanceof String) {
                                editorEdit.putString(key, (String) value);
                            } else if (value instanceof Set) {
                                editorEdit.putStringSet(key, (Set) value);
                            } else if (value instanceof Integer) {
                                editorEdit.putInt(key, ((Number) value).intValue());
                            } else if (value instanceof Long) {
                                editorEdit.putLong(key, ((Number) value).longValue());
                            } else if (value instanceof Float) {
                                editorEdit.putFloat(key, ((Number) value).floatValue());
                            } else {
                                if (!(value instanceof Boolean)) {
                                    throw new IllegalStateException(("Unknown value type: " + value).toString());
                                }
                                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                            }
                        }
                    }
                    editorEdit.apply();
                }
                return dest;
        }
    }
}
