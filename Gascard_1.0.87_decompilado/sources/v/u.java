package v;

import E1.x;
import O3.y;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.camera.camera2.internal.compat.quirk.ExcludedSupportedSizesQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f0.AbstractC0930c;
import io.flutter.plugins.googlemaps.K0;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import w0.C1858d;
import w0.InterfaceC1860f;
import w0.InterfaceC1867m;
import x.AbstractC1880a;
import x0.C1882a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public Object f13680a;

    /* renamed from: b, reason: collision with root package name */
    public Object f13681b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13682c;

    public u(Method method, Method method2, Method method3) {
        this.f13680a = method;
        this.f13681b = method2;
        this.f13682c = method3;
    }

    public static boolean a(Editable editable, KeyEvent keyEvent, boolean z3) {
        w0.t[] tVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (tVarArr = (w0.t[]) editable.getSpans(selectionStart, selectionEnd, w0.t.class)) != null && tVarArr.length > 0) {
                for (w0.t tVar : tVarArr) {
                    int spanStart = editable.getSpanStart(tVar);
                    int spanEnd = editable.getSpanEnd(tVar);
                    if ((z3 && spanStart == selectionStart) || ((!z3 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Size[] b(int i6) {
        ArrayList arrayList;
        List list;
        Size[] sizeArr;
        HashMap hashMap = (HashMap) this.f13682c;
        Size[] sizeArr2 = null;
        if (hashMap.containsKey(Integer.valueOf(i6))) {
            if (((Size[]) hashMap.get(Integer.valueOf(i6))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) hashMap.get(Integer.valueOf(i6))).clone();
        }
        try {
            sizeArr2 = ((StreamConfigurationMap) ((io.flutter.plugin.editing.a) this.f13680a).f7823L).getOutputSizes(i6);
        } catch (Throwable th) {
            x.n("StreamConfigurationMapCompat", "Failed to get output sizes for " + i6, th);
        }
        if (sizeArr2 != null && sizeArr2.length != 0) {
            io.sentry.util.q qVar = (io.sentry.util.q) this.f13681b;
            qVar.getClass();
            ArrayList arrayList2 = new ArrayList(Arrays.asList(sizeArr2));
            if (((ExtraSupportedOutputSizeQuirk) qVar.f10417L) != null) {
                if (i6 == 34 && "motorola".equalsIgnoreCase(Build.BRAND) && "moto e5 play".equalsIgnoreCase(Build.MODEL)) {
                    sizeArr = new Size[]{new Size(1440, 1080), new Size(960, 720)};
                } else {
                    sizeArr = new Size[0];
                }
                if (sizeArr.length > 0) {
                    arrayList2.addAll(Arrays.asList(sizeArr));
                }
            }
            U3.g gVar = (U3.g) qVar.f10418M;
            gVar.getClass();
            if (((ExcludedSupportedSizesQuirk) AbstractC1880a.f13997a.b(ExcludedSupportedSizesQuirk.class)) == null) {
                list = new ArrayList();
            } else {
                String str = gVar.f4443H;
                String str2 = Build.BRAND;
                if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i6 == 256) {
                        arrayList.add(new Size(4160, 3120));
                        arrayList.add(new Size(4000, 3000));
                    }
                } else if ("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i6 == 256) {
                        arrayList.add(new Size(4160, 3120));
                        arrayList.add(new Size(4000, 3000));
                    }
                } else if ("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && (i6 == 34 || i6 == 35)) {
                        arrayList.add(new Size(720, 720));
                        arrayList.add(new Size(400, 400));
                    }
                } else if (ExcludedSupportedSizesQuirk.e()) {
                    arrayList = new ArrayList();
                    if (str.equals("0")) {
                        if (i6 != 34) {
                            if (i6 == 35) {
                                arrayList.add(new Size(4128, 2322));
                                arrayList.add(new Size(3088, 3088));
                                arrayList.add(new Size(3264, 2448));
                                arrayList.add(new Size(3264, 1836));
                                arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                                arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                            arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals("1") && (i6 == 34 || i6 == 35)) {
                        arrayList.add(new Size(3264, 2448));
                        arrayList.add(new Size(3264, 1836));
                        arrayList.add(new Size(2448, 2448));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                        arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if (ExcludedSupportedSizesQuirk.d()) {
                    arrayList = new ArrayList();
                    if (str.equals("0")) {
                        if (i6 != 34) {
                            if (i6 == 35) {
                                arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                                arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                                arrayList.add(new Size(1920, 1080));
                            }
                        } else {
                            arrayList.add(new Size(4128, 3096));
                            arrayList.add(new Size(4128, 2322));
                            arrayList.add(new Size(3088, 3088));
                            arrayList.add(new Size(3264, 2448));
                            arrayList.add(new Size(3264, 1836));
                            arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                            arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                            arrayList.add(new Size(1920, 1080));
                        }
                    } else if (str.equals("1") && (i6 == 34 || i6 == 35)) {
                        arrayList.add(new Size(2576, 1932));
                        arrayList.add(new Size(2560, 1440));
                        arrayList.add(new Size(1920, 1920));
                        arrayList.add(new Size(RecognitionOptions.PDF417, 1536));
                        arrayList.add(new Size(RecognitionOptions.PDF417, 1152));
                        arrayList.add(new Size(1920, 1080));
                    }
                } else if ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE)) {
                    arrayList = new ArrayList();
                    if (str.equals("0") && i6 == 256) {
                        arrayList.add(new Size(9280, 6944));
                    }
                } else if (ExcludedSupportedSizesQuirk.c()) {
                    ArrayList arrayList3 = new ArrayList();
                    list = arrayList3;
                    if (i6 == 35) {
                        arrayList3.add(new Size(3840, 2160));
                        arrayList3.add(new Size(3264, 2448));
                        arrayList3.add(new Size(3200, 2400));
                        arrayList3.add(new Size(2688, 1512));
                        arrayList3.add(new Size(2592, 1944));
                        arrayList3.add(new Size(2592, 1940));
                        arrayList3.add(new Size(1920, 1440));
                        list = arrayList3;
                    }
                } else if (ExcludedSupportedSizesQuirk.b()) {
                    ArrayList arrayList4 = new ArrayList();
                    list = arrayList4;
                    if (i6 == 35) {
                        arrayList4.add(new Size(4032, 3024));
                        arrayList4.add(new Size(4000, 3000));
                        arrayList4.add(new Size(3264, 2448));
                        arrayList4.add(new Size(3200, 2400));
                        arrayList4.add(new Size(3024, 3024));
                        arrayList4.add(new Size(2976, 2976));
                        arrayList4.add(new Size(2448, 2448));
                        list = arrayList4;
                    }
                } else {
                    x.m("ExcludedSupportedSizesQuirk", "Cannot retrieve list of supported sizes to exclude on this device.");
                    list = Collections.EMPTY_LIST;
                }
                list = arrayList;
            }
            if (!list.isEmpty()) {
                arrayList2.removeAll(list);
            }
            if (arrayList2.isEmpty()) {
                x.m("OutputSizesCorrector", "Sizes array becomes empty after excluding problematic output sizes.");
            }
            Size[] sizeArr3 = (Size[]) arrayList2.toArray(new Size[0]);
            hashMap.put(Integer.valueOf(i6), sizeArr3);
            return (Size[]) sizeArr3.clone();
        }
        x.m("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i6);
        return sizeArr2;
    }

    public boolean c(CharSequence charSequence, int i6, int i7, w0.s sVar) {
        int i8;
        if ((sVar.f13915c & 3) == 0) {
            InterfaceC1860f interfaceC1860f = (InterfaceC1860f) this.f13682c;
            C1882a b6 = sVar.b();
            int a6 = b6.a(8);
            if (a6 != 0) {
                ((ByteBuffer) b6.f12100Q).getShort(a6 + b6.f12097H);
            }
            C1858d c1858d = (C1858d) interfaceC1860f;
            c1858d.getClass();
            ThreadLocal threadLocal = C1858d.f13878b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i6 < i7) {
                sb.append(charSequence.charAt(i6));
                i6++;
            }
            TextPaint textPaint = c1858d.f13879a;
            String sb2 = sb.toString();
            int i9 = AbstractC0930c.f7371a;
            boolean hasGlyph = textPaint.hasGlyph(sb2);
            int i10 = sVar.f13915c & 4;
            if (hasGlyph) {
                i8 = i10 | 2;
            } else {
                i8 = i10 | 1;
            }
            sVar.f13915c = i8;
        }
        if ((sVar.f13915c & 3) != 2) {
            return false;
        }
        return true;
    }

    public Object d(CharSequence charSequence, int i6, int i7, int i8, boolean z3, InterfaceC1867m interfaceC1867m) {
        int i9;
        w0.p pVar;
        char c6;
        K0 k02 = new K0((w0.p) ((y) this.f13681b).f3286M);
        int codePointAt = Character.codePointAt(charSequence, i6);
        int i10 = 0;
        boolean z4 = true;
        int i11 = i6;
        loop0: while (true) {
            i9 = i11;
            while (i11 < i7 && i10 < i8 && z4) {
                SparseArray sparseArray = ((w0.p) k02.f8054e).f13906a;
                if (sparseArray == null) {
                    pVar = null;
                } else {
                    pVar = (w0.p) sparseArray.get(codePointAt);
                }
                if (k02.f8050a != 2) {
                    if (pVar == null) {
                        k02.c();
                        c6 = 1;
                    } else {
                        k02.f8050a = 2;
                        k02.f8054e = pVar;
                        k02.f8052c = 1;
                        c6 = 2;
                    }
                } else {
                    if (pVar != null) {
                        k02.f8054e = pVar;
                        k02.f8052c++;
                    } else {
                        if (codePointAt == 65038) {
                            k02.c();
                        } else if (codePointAt != 65039) {
                            w0.p pVar2 = (w0.p) k02.f8054e;
                            if (pVar2.f13907b != null) {
                                if (k02.f8052c == 1) {
                                    if (k02.d()) {
                                        k02.f8055f = (w0.p) k02.f8054e;
                                        k02.c();
                                    } else {
                                        k02.c();
                                    }
                                } else {
                                    k02.f8055f = pVar2;
                                    k02.c();
                                }
                                c6 = 3;
                            } else {
                                k02.c();
                            }
                        }
                        c6 = 1;
                    }
                    c6 = 2;
                }
                k02.f8051b = codePointAt;
                if (c6 != 1) {
                    if (c6 != 2) {
                        if (c6 == 3) {
                            if (z3 || !c(charSequence, i9, i11, ((w0.p) k02.f8055f).f13907b)) {
                                z4 = interfaceC1867m.f(charSequence, i9, i11, ((w0.p) k02.f8055f).f13907b);
                                i10++;
                            }
                        }
                    } else {
                        int charCount = Character.charCount(codePointAt) + i11;
                        if (charCount < i7) {
                            codePointAt = Character.codePointAt(charSequence, charCount);
                        }
                        i11 = charCount;
                    }
                } else {
                    i11 = Character.charCount(Character.codePointAt(charSequence, i9)) + i9;
                    if (i11 < i7) {
                        codePointAt = Character.codePointAt(charSequence, i11);
                    }
                }
            }
        }
        if (k02.f8050a == 2 && ((w0.p) k02.f8054e).f13907b != null && ((k02.f8052c > 1 || k02.d()) && i10 < i8 && z4 && (z3 || !c(charSequence, i9, i11, ((w0.p) k02.f8054e).f13907b)))) {
            interfaceC1867m.f(charSequence, i9, i11, ((w0.p) k02.f8054e).f13907b);
        }
        return interfaceC1867m.e();
    }
}
