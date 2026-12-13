package io.flutter.view;

import android.opengl.Matrix;
import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class b implements P6.h, P6.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12880a;

    public /* synthetic */ b(Object obj) {
        this.f12880a = obj;
    }

    public void a(ByteBuffer byteBuffer, String[] strArr, ByteBuffer[] byteBufferArr) {
        int i9;
        int i10;
        io.flutter.plugin.platform.i iVar;
        ArrayList arrayList;
        int i11;
        int i12;
        g gVar;
        int i13;
        int i14;
        g gVar2;
        String str;
        float f9;
        float f10;
        View k2;
        Integer num;
        h hVar;
        View k8;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        for (ByteBuffer byteBuffer2 : byteBufferArr) {
            byteBuffer2.order(ByteOrder.LITTLE_ENDIAN);
        }
        h hVar2 = (h) this.f12880a;
        hVar2.getClass();
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            boolean hasRemaining = byteBuffer.hasRemaining();
            i9 = 1;
            i10 = 14;
            iVar = hVar2.f12972e;
            if (!hasRemaining) {
                break;
            }
            g c3 = hVar2.c(byteBuffer.getInt());
            c3.f12919E = true;
            c3.f12925K = c3.f12958r;
            c3.f12926L = c3.f12956p;
            c3.f12920F = c3.f12944c;
            c3.f12921G = c3.f12946d;
            c3.f12922H = c3.f12949g;
            c3.f12923I = c3.f12950h;
            c3.f12924J = c3.l;
            c3.f12944c = byteBuffer.getLong();
            c3.f12946d = byteBuffer.getInt();
            c3.f12947e = byteBuffer.getInt();
            c3.f12948f = byteBuffer.getInt();
            c3.f12949g = byteBuffer.getInt();
            c3.f12950h = byteBuffer.getInt();
            c3.f12951i = byteBuffer.getInt();
            c3.f12952j = byteBuffer.getInt();
            c3.f12953k = byteBuffer.getInt();
            byteBuffer.getInt();
            c3.l = byteBuffer.getFloat();
            c3.m = byteBuffer.getFloat();
            c3.f12954n = byteBuffer.getFloat();
            c3.f12955o = h.d(byteBuffer, strArr);
            c3.f12956p = h.d(byteBuffer, strArr);
            c3.f12957q = g.f(byteBuffer, byteBufferArr);
            c3.f12958r = h.d(byteBuffer, strArr);
            c3.f12959s = g.f(byteBuffer, byteBufferArr);
            c3.f12960t = h.d(byteBuffer, strArr);
            c3.f12961u = g.f(byteBuffer, byteBufferArr);
            c3.f12962v = h.d(byteBuffer, strArr);
            c3.f12963w = g.f(byteBuffer, byteBufferArr);
            c3.f12964x = h.d(byteBuffer, strArr);
            c3.f12965y = g.f(byteBuffer, byteBufferArr);
            c3.f12966z = h.d(byteBuffer, strArr);
            c3.f12915A = h.d(byteBuffer, strArr);
            c3.f12916B = h.d(byteBuffer, strArr);
            c3.f12917C = byteBuffer.getInt();
            byteBuffer.getInt();
            c3.f12927M = byteBuffer.getFloat();
            c3.f12928N = byteBuffer.getFloat();
            c3.f12929O = byteBuffer.getFloat();
            c3.P = byteBuffer.getFloat();
            float[] fArr = c3.f12930Q;
            if (fArr == null) {
                fArr = new float[16];
            }
            for (int i15 = 0; i15 < 16; i15++) {
                fArr[i15] = byteBuffer.getFloat();
            }
            c3.f12930Q = fArr;
            float[] fArr2 = c3.f12931R;
            if (fArr2 == null) {
                fArr2 = new float[16];
            }
            for (int i16 = 0; i16 < 16; i16++) {
                fArr2[i16] = byteBuffer.getFloat();
            }
            c3.f12931R = fArr2;
            c3.f12938Y = true;
            c3.f12941a0 = true;
            int i17 = byteBuffer.getInt();
            ArrayList arrayList3 = c3.f12933T;
            arrayList3.clear();
            int i18 = 0;
            while (true) {
                hVar = c3.f12940a;
                if (i18 >= i17) {
                    break;
                }
                g c9 = hVar.c(byteBuffer.getInt());
                c9.f12932S = c3;
                arrayList3.add(c9);
                i18++;
            }
            int i19 = byteBuffer.getInt();
            ArrayList arrayList4 = c3.f12934U;
            arrayList4.clear();
            for (int i20 = 0; i20 < i19; i20++) {
                g c10 = hVar.c(byteBuffer.getInt());
                c10.f12932S = c3;
                arrayList4.add(c10);
            }
            int i21 = byteBuffer.getInt();
            if (i21 == 0) {
                c3.f12935V = null;
            } else {
                ArrayList arrayList5 = c3.f12935V;
                if (arrayList5 == null) {
                    c3.f12935V = new ArrayList(i21);
                } else {
                    arrayList5.clear();
                }
                for (int i22 = 0; i22 < i21; i22++) {
                    f b9 = hVar.b(byteBuffer.getInt());
                    int i23 = b9.f12912c;
                    if (i23 == 1) {
                        c3.f12936W = b9;
                    } else if (i23 == 2) {
                        c3.f12937X = b9;
                    } else {
                        c3.f12935V.add(b9);
                    }
                    c3.f12935V.add(b9);
                }
            }
            if (!c3.g(14)) {
                if (c3.g(6)) {
                    hVar2.f12979n = c3;
                }
                if (c3.f12919E) {
                    arrayList2.add(c3);
                }
                int i24 = c3.f12951i;
                if (i24 != -1 && !iVar.h(i24) && (k8 = iVar.k(c3.f12951i)) != null) {
                    k8.setImportantForAccessibility(0);
                }
            }
        }
        HashSet hashSet = new HashSet();
        HashMap hashMap = hVar2.f12974g;
        g gVar3 = (g) hashMap.get(0);
        ArrayList arrayList6 = new ArrayList();
        if (gVar3 != null) {
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            gVar3.k(fArr3, hashSet, false);
            gVar3.c(arrayList6);
        }
        Iterator it = arrayList6.iterator();
        g gVar4 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = hVar2.f12982q;
            if (!hasNext) {
                break;
            }
            g gVar5 = (g) it.next();
            if (!arrayList.contains(Integer.valueOf(gVar5.f12942b))) {
                gVar4 = gVar5;
            }
        }
        if (gVar4 == null && !arrayList6.isEmpty()) {
            gVar4 = (g) arrayList6.get(arrayList6.size() - 1);
        }
        if (gVar4 != null && (gVar4.f12942b != hVar2.f12983r || arrayList6.size() != arrayList.size())) {
            hVar2.f12983r = gVar4.f12942b;
            String e9 = gVar4.e();
            if (e9 == null) {
                e9 = StringUtils.SPACE;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                hVar2.f12968a.setAccessibilityPaneTitle(e9);
            } else {
                AccessibilityEvent e10 = hVar2.e(gVar4.f12942b, 32);
                e10.getText().add(e9);
                hVar2.i(e10);
            }
        }
        arrayList.clear();
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((g) it2.next()).f12942b));
        }
        Iterator it3 = hashMap.entrySet().iterator();
        while (true) {
            i11 = 4;
            if (!it3.hasNext()) {
                break;
            }
            g gVar6 = (g) ((Map.Entry) it3.next()).getValue();
            if (!hashSet.contains(gVar6)) {
                gVar6.f12932S = null;
                if (gVar6.f12951i != -1 && (num = hVar2.f12977j) != null && hVar2.f12971d.platformViewOfNode(num.intValue()) == iVar.k(gVar6.f12951i)) {
                    hVar2.h(hVar2.f12977j.intValue(), 65536);
                    hVar2.f12977j = null;
                }
                int i25 = gVar6.f12951i;
                if (i25 != -1 && (k2 = iVar.k(i25)) != null) {
                    k2.setImportantForAccessibility(4);
                }
                g gVar7 = hVar2.f12976i;
                if (gVar7 == gVar6) {
                    hVar2.h(gVar7.f12942b, 65536);
                    hVar2.f12976i = null;
                }
                if (hVar2.f12979n == gVar6) {
                    hVar2.f12979n = null;
                }
                if (hVar2.f12981p == gVar6) {
                    hVar2.f12981p = null;
                }
                it3.remove();
            }
        }
        int i26 = 2048;
        int i27 = 0;
        AccessibilityEvent e11 = hVar2.e(0, 2048);
        e11.setContentChangeTypes(1);
        hVar2.i(e11);
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            g gVar8 = (g) it4.next();
            if (!Float.isNaN(gVar8.l) && !Float.isNaN(gVar8.f12924J) && gVar8.f12924J != gVar8.l) {
                AccessibilityEvent e12 = hVar2.e(gVar8.f12942b, 4096);
                float f11 = gVar8.l;
                float f12 = gVar8.m;
                if (Float.isInfinite(f12)) {
                    if (f11 > 70000.0f) {
                        f11 = 70000.0f;
                    }
                    f12 = 100000.0f;
                }
                if (Float.isInfinite(gVar8.f12954n)) {
                    f9 = f12 + 100000.0f;
                    if (f11 < -70000.0f) {
                        f11 = -70000.0f;
                    }
                    f10 = f11 + 100000.0f;
                } else {
                    float f13 = gVar8.f12954n;
                    f9 = f12 - f13;
                    f10 = f11 - f13;
                }
                int i28 = gVar8.f12921G;
                if ((i28 & 16) != 0 || (i28 & 32) != 0) {
                    e12.setScrollY((int) f10);
                    e12.setMaxScrollY((int) f9);
                } else if ((i28 & 4) != 0 || (i28 & 8) != 0) {
                    e12.setScrollX((int) f10);
                    e12.setMaxScrollX((int) f9);
                }
                int i29 = gVar8.f12952j;
                if (i29 > 0) {
                    e12.setItemCount(i29);
                    e12.setFromIndex(gVar8.f12953k);
                    Iterator it5 = gVar8.f12934U.iterator();
                    int i30 = i27;
                    while (it5.hasNext()) {
                        if (!((g) it5.next()).g(i10)) {
                            i30++;
                        }
                    }
                    e12.setToIndex((gVar8.f12953k + i30) - i9);
                }
                hVar2.i(e12);
            }
            if (gVar8.g(16) && (((str = gVar8.f12956p) != null || gVar8.f12926L != null) && (str == null || !str.equals(gVar8.f12926L)))) {
                AccessibilityEvent e13 = hVar2.e(gVar8.f12942b, i26);
                e13.setContentChangeTypes(i9);
                hVar2.i(e13);
            }
            g gVar9 = hVar2.f12976i;
            if (gVar9 != null && gVar9.f12942b == gVar8.f12942b) {
                if ((h.e.f(3) & gVar8.f12920F) == 0 && gVar8.g(3)) {
                    AccessibilityEvent e14 = hVar2.e(gVar8.f12942b, i11);
                    e14.getText().add(gVar8.f12956p);
                    hVar2.i(e14);
                }
            }
            g gVar10 = hVar2.f12979n;
            if (gVar10 != null && (i13 = gVar10.f12942b) == (i14 = gVar8.f12942b) && ((gVar2 = hVar2.f12980o) == null || gVar2.f12942b != i13)) {
                hVar2.f12980o = gVar10;
                hVar2.i(hVar2.e(i14, 8));
            } else if (gVar10 == null) {
                hVar2.f12980o = null;
            }
            g gVar11 = hVar2.f12979n;
            if (gVar11 == null || gVar11.f12942b != gVar8.f12942b) {
                i12 = i9;
            } else {
                i12 = i9;
                if ((gVar8.f12920F & h.e.f(5)) != 0 && gVar8.g(5) && ((gVar = hVar2.f12976i) == null || gVar.f12942b == hVar2.f12979n.f12942b)) {
                    String str2 = gVar8.f12925K;
                    String str3 = StringUtils.EMPTY;
                    if (str2 == null) {
                        str2 = StringUtils.EMPTY;
                    }
                    String str4 = gVar8.f12958r;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    AccessibilityEvent e15 = hVar2.e(gVar8.f12942b, 16);
                    e15.setBeforeText(str2);
                    e15.getText().add(str3);
                    int i31 = 0;
                    while (i31 < str2.length() && i31 < str3.length() && str2.charAt(i31) == str3.charAt(i31)) {
                        i31++;
                    }
                    if (i31 < str2.length() || i31 < str3.length()) {
                        e15.setFromIndex(i31);
                        int length = str2.length() - i12;
                        int length2 = str3.length() - i12;
                        while (length >= i31 && length2 >= i31 && str2.charAt(length) == str3.charAt(length2)) {
                            length--;
                            length2--;
                        }
                        e15.setRemovedCount((length - i31) + i12);
                        e15.setAddedCount((length2 - i31) + i12);
                    } else {
                        e15 = null;
                    }
                    if (e15 != null) {
                        hVar2.i(e15);
                    }
                    if (gVar8.f12922H != gVar8.f12949g || gVar8.f12923I != gVar8.f12950h) {
                        AccessibilityEvent e16 = hVar2.e(gVar8.f12942b, 8192);
                        e16.getText().add(str3);
                        e16.setFromIndex(gVar8.f12949g);
                        e16.setToIndex(gVar8.f12950h);
                        e16.setItemCount(str3.length());
                        hVar2.i(e16);
                    }
                    i9 = i12;
                    i26 = 2048;
                    i27 = 0;
                    i11 = 4;
                    i10 = 14;
                }
            }
            i9 = i12;
            i26 = 2048;
            i27 = 0;
            i11 = 4;
            i10 = 14;
        }
    }
}
