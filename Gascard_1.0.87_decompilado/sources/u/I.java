package u;

import H.C0075g;
import H.C0090n0;
import H.C0094p0;
import H.C0099s0;
import H.G0;
import H.InterfaceC0076g0;
import H.R0;
import H.W0;
import H.Y0;
import H.Z0;
import O2.AbstractC0193d8;
import android.content.Context;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I implements Z0 {

    /* renamed from: b, reason: collision with root package name */
    public final V f13139b;

    public I(Context context) {
        this.f13139b = V.b(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0115 A[LOOP:1: B:11:0x010f->B:13:0x0115, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e  */
    @Override // H.Z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final H.U a(Y0 y02, int i6) {
        int i7;
        Object obj;
        C0090n0 k6 = C0090n0.k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        C0090n0 k7 = C0090n0.k();
        ArrayList arrayList = new ArrayList();
        C0094p0 a6 = C0094p0.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int a7 = AbstractC0193d8.a(y02, i6);
        C0075g c0075g = W0.f1245t;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        C0099s0 c6 = C0099s0.c(k7);
        ArrayList arrayList10 = new ArrayList(arrayList);
        R0 r02 = R0.f1215b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : a6.f1216a.keySet()) {
            arrayMap.put(str, a6.f1216a.get(str));
        }
        k6.r(c0075g, new G0(arrayList5, arrayList6, arrayList7, arrayList8, new H.S(arrayList9, c6, a7, arrayList10, false, new R0(arrayMap), null), null, null, 0, null));
        k6.r(W0.f1247v, H.f13138a);
        HashSet hashSet2 = new HashSet();
        C0090n0 k8 = C0090n0.k();
        ArrayList arrayList11 = new ArrayList();
        C0094p0 a8 = C0094p0.a();
        int i8 = p0.f13365a[y02.ordinal()];
        int i9 = 2;
        if (i8 != 1) {
            if (i8 != 2 || AbstractC1880a.f13997a.b(PreviewUnderExposureQuirk.class) != null) {
                i7 = 1;
                C0075g c0075g2 = W0.f1246u;
                ArrayList arrayList12 = new ArrayList(hashSet2);
                C0099s0 c7 = C0099s0.c(k8);
                ArrayList arrayList13 = new ArrayList(arrayList11);
                R0 r03 = R0.f1215b;
                ArrayMap arrayMap2 = new ArrayMap();
                for (String str2 : a8.f1216a.keySet()) {
                    arrayMap2.put(str2, a8.f1216a.get(str2));
                }
                k6.r(c0075g2, new H.S(arrayList12, c7, i7, arrayList13, false, new R0(arrayMap2), null));
                C0075g c0075g3 = W0.f1248w;
                if (y02 != Y0.IMAGE_CAPTURE) {
                    obj = c0.f13226b;
                } else {
                    obj = E.f13131a;
                }
                k6.r(c0075g3, obj);
                if (y02 == Y0.PREVIEW) {
                    k6.r(InterfaceC0076g0.f1321p, this.f13139b.e());
                }
                k6.r(InterfaceC0076g0.f1316k, Integer.valueOf(this.f13139b.c(true).getRotation()));
                if (y02 != Y0.VIDEO_CAPTURE || y02 == Y0.STREAM_SHARING) {
                    k6.r(W0.f1238B, Boolean.TRUE);
                }
                return C0099s0.c(k6);
            }
            i9 = 3;
        } else if (i6 == 2) {
            i9 = 5;
        }
        i7 = i9;
        C0075g c0075g22 = W0.f1246u;
        ArrayList arrayList122 = new ArrayList(hashSet2);
        C0099s0 c72 = C0099s0.c(k8);
        ArrayList arrayList132 = new ArrayList(arrayList11);
        R0 r032 = R0.f1215b;
        ArrayMap arrayMap22 = new ArrayMap();
        while (r4.hasNext()) {
        }
        k6.r(c0075g22, new H.S(arrayList122, c72, i7, arrayList132, false, new R0(arrayMap22), null));
        C0075g c0075g32 = W0.f1248w;
        if (y02 != Y0.IMAGE_CAPTURE) {
        }
        k6.r(c0075g32, obj);
        if (y02 == Y0.PREVIEW) {
        }
        k6.r(InterfaceC0076g0.f1316k, Integer.valueOf(this.f13139b.c(true).getRotation()));
        if (y02 != Y0.VIDEO_CAPTURE) {
        }
        k6.r(W0.f1238B, Boolean.TRUE);
        return C0099s0.c(k6);
    }
}
