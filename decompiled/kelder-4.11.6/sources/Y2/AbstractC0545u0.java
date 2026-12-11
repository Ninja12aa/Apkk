package Y2;

import D.C0073c;
import D.C0091l;
import D.C0111v0;
import D.InterfaceC0110v;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import y.C1887a;

/* renamed from: Y2.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0545u0 {
    public static void a(CaptureRequest.Builder builder, C0111v0 c0111v0) {
        J3.c c6 = A.g.d(c0111v0).c();
        for (C0073c c0073c : c6.c()) {
            CaptureRequest.Key key = c0073c.f1061c;
            try {
                builder.set(key, c6.f(c0073c));
            } catch (IllegalArgumentException unused) {
                B5.a.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void b(CaptureRequest.Builder builder, int i5, C1887a c1887a) {
        Map map;
        if (i5 == 3 && c1887a.f12633a) {
            HashMap hashMap = new HashMap();
            hashMap.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            map = Collections.unmodifiableMap(hashMap);
        } else {
            if (i5 != 4) {
                c1887a.getClass();
            } else if (c1887a.f12634b) {
                HashMap hashMap2 = new HashMap();
                hashMap2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                map = Collections.unmodifiableMap(hashMap2);
            }
            map = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : map.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static CaptureRequest c(D.O o6, CameraDevice cameraDevice, HashMap hashMap, boolean z2, C1887a c1887a) {
        CaptureRequest.Builder createCaptureRequest;
        InterfaceC0110v interfaceC0110v;
        if (cameraDevice == null) {
            return null;
        }
        List unmodifiableList = Collections.unmodifiableList(o6.f952a);
        ArrayList arrayList = new ArrayList();
        Iterator it = unmodifiableList.iterator();
        while (it.hasNext()) {
            Surface surface = (Surface) hashMap.get((D.X) it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int i5 = o6.f954c;
        if (i5 == 5 && (interfaceC0110v = o6.f959h) != null && (interfaceC0110v.o() instanceof TotalCaptureResult)) {
            B5.a.b("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
            createCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) interfaceC0110v.o());
        } else {
            B5.a.b("Camera2CaptureRequestBuilder", "createCaptureRequest");
            if (i5 == 5) {
                createCaptureRequest = cameraDevice.createCaptureRequest(z2 ? 1 : 2);
            } else {
                createCaptureRequest = cameraDevice.createCaptureRequest(i5);
            }
        }
        b(createCaptureRequest, i5, c1887a);
        C0073c c0073c = D.O.f951k;
        Object obj = C0091l.f1130f;
        C0111v0 c0111v0 = o6.f953b;
        try {
            obj = c0111v0.f(c0073c);
        } catch (IllegalArgumentException unused) {
        }
        Range range = (Range) obj;
        Objects.requireNonNull(range);
        Object obj2 = C0091l.f1130f;
        if (!range.equals(obj2)) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            try {
                obj2 = c0111v0.f(D.O.f951k);
            } catch (IllegalArgumentException unused2) {
            }
            Range range2 = (Range) obj2;
            Objects.requireNonNull(range2);
            createCaptureRequest.set(key, range2);
        }
        if (o6.b() == 1 || o6.c() == 1) {
            createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
        } else if (o6.b() == 2) {
            createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
        } else if (o6.c() == 2) {
            createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
        }
        C0073c c0073c2 = D.O.f950i;
        TreeMap treeMap = c0111v0.f1185S;
        if (treeMap.containsKey(c0073c2)) {
            createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) c0111v0.f(c0073c2));
        }
        C0073c c0073c3 = D.O.j;
        if (treeMap.containsKey(c0073c3)) {
            createCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c0111v0.f(c0073c3)).byteValue()));
        }
        a(createCaptureRequest, c0111v0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            createCaptureRequest.addTarget((Surface) it2.next());
        }
        createCaptureRequest.setTag(o6.f958g);
        return createCaptureRequest.build();
    }

    public static CaptureRequest d(D.O o6, CameraDevice cameraDevice, C1887a c1887a) {
        if (cameraDevice == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("template type = ");
        int i5 = o6.f954c;
        sb.append(i5);
        B5.a.b("Camera2CaptureRequestBuilder", sb.toString());
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(i5);
        b(createCaptureRequest, i5, c1887a);
        a(createCaptureRequest, o6.f953b);
        return createCaptureRequest.build();
    }
}
