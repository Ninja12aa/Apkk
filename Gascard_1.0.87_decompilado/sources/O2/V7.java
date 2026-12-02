package O2;

import H.C0075g;
import H.C0085l;
import H.C0099s0;
import H.InterfaceC0104v;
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
import java.util.TreeMap;
import y.C1908a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class V7 {
    public static void a(H.S s6, CaptureRequest.Builder builder) {
        Range a6 = s6.a();
        if (!a6.equals(C0085l.f1337h)) {
            builder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, a6);
        }
        E1.x.a("Camera2CaptureRequestBuilder", "applyAeFpsRange: expectedFrameRateRange = " + a6);
    }

    public static void b(CaptureRequest.Builder builder, C0099s0 c0099s0) {
        A.j c6 = A.i.d(c0099s0).c();
        for (C0075g c0075g : c6.e()) {
            CaptureRequest.Key key = (CaptureRequest.Key) c0075g.f1315c;
            try {
                builder.set(key, c6.b(c0075g));
            } catch (IllegalArgumentException unused) {
                E1.x.c("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void c(CaptureRequest.Builder builder, int i6, C1908a c1908a) {
        Map map;
        if (i6 == 3 && c1908a.f14087a) {
            HashMap hashMap = new HashMap();
            hashMap.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            map = Collections.unmodifiableMap(hashMap);
        } else {
            if (i6 == 4) {
                if (c1908a.f14088b) {
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                    map = Collections.unmodifiableMap(hashMap2);
                }
            } else {
                c1908a.getClass();
            }
            map = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : map.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static CaptureRequest d(H.S s6, CameraDevice cameraDevice, HashMap hashMap, boolean z3, C1908a c1908a) {
        CaptureRequest.Builder createCaptureRequest;
        int i6;
        Integer num = null;
        if (cameraDevice != null) {
            ArrayList arrayList = s6.f1219a;
            int i7 = s6.f1221c;
            C0099s0 c0099s0 = s6.f1220b;
            TreeMap treeMap = c0099s0.f1367H;
            List unmodifiableList = Collections.unmodifiableList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = unmodifiableList.iterator();
            while (it.hasNext()) {
                Surface surface = (Surface) hashMap.get((H.Y) it.next());
                if (surface != null) {
                    arrayList2.add(surface);
                } else {
                    throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC0104v interfaceC0104v = s6.f1225g;
                if (i7 == 5 && interfaceC0104v != null && (interfaceC0104v.l() instanceof TotalCaptureResult)) {
                    E1.x.a("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
                    createCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) interfaceC0104v.l());
                } else {
                    E1.x.a("Camera2CaptureRequestBuilder", "createCaptureRequest");
                    if (i7 == 5) {
                        if (z3) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                        createCaptureRequest = cameraDevice.createCaptureRequest(i6);
                    } else {
                        createCaptureRequest = cameraDevice.createCaptureRequest(i7);
                    }
                }
                c(createCaptureRequest, i7, c1908a);
                a(s6, createCaptureRequest);
                if (s6.b() != 1 && s6.c() != 1) {
                    if (s6.b() == 2) {
                        num = 2;
                    } else if (s6.c() == 2) {
                        num = 1;
                    }
                } else {
                    num = 0;
                }
                if (num != null) {
                    createCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, num);
                }
                E1.x.a("Camera2CaptureRequestBuilder", "applyVideoStabilization: mode = " + num);
                C0075g c0075g = H.S.f1217h;
                if (treeMap.containsKey(c0075g)) {
                    createCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) c0099s0.b(c0075g));
                }
                C0075g c0075g2 = H.S.f1218i;
                if (treeMap.containsKey(c0075g2)) {
                    createCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) c0099s0.b(c0075g2)).byteValue()));
                }
                b(createCaptureRequest, c0099s0);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    createCaptureRequest.addTarget((Surface) it2.next());
                }
                createCaptureRequest.setTag(s6.f1224f);
                return createCaptureRequest.build();
            }
        }
        return null;
    }

    public static CaptureRequest e(H.S s6, CameraDevice cameraDevice, C1908a c1908a) {
        if (cameraDevice == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("template type = ");
        int i6 = s6.f1221c;
        sb.append(i6);
        E1.x.a("Camera2CaptureRequestBuilder", sb.toString());
        CaptureRequest.Builder createCaptureRequest = cameraDevice.createCaptureRequest(i6);
        c(createCaptureRequest, i6, c1908a);
        a(s6, createCaptureRequest);
        b(createCaptureRequest, s6.f1220b);
        return createCaptureRequest.build();
    }
}
