package a;

import A7.b;
import A7.c;
import I7.p;
import J2.N;
import P7.h;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import j0.C0849b;
import j0.C0850c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.v;
import org.apache.tika.utils.StringUtils;
import org.json.JSONObject;
import u2.e;
import v2.C1387c;
import v2.C1389e;
import x1.C1436a;
import y0.InterfaceC1511f;
import z7.InterfaceC1572f;
import z7.l;

/* renamed from: a.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0345a {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] b(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            jArr[i9] = iArr[i9];
        }
        return jArr;
    }

    public static void c(C0849b c0849b, C0850c c0850c, int i9) {
        byte[] bArr = new byte[8192];
        while (i9 > 0) {
            int min = Math.min(i9, 8192);
            int read = c0849b.read(bArr, 0, min);
            if (read != min) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i9 -= read;
            c0850c.write(bArr, 0, read);
        }
    }

    public static void d(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1572f e(p pVar, InterfaceC1572f interfaceC1572f, InterfaceC1572f interfaceC1572f2) {
        k.f(pVar, "<this>");
        if (pVar instanceof B7.a) {
            return ((B7.a) pVar).create(interfaceC1572f, interfaceC1572f2);
        }
        z7.k context = interfaceC1572f2.getContext();
        return context == l.f18074a ? new b(pVar, interfaceC1572f2, interfaceC1572f) : new c(interfaceC1572f2, context, pVar, interfaceC1572f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d9, code lost:
    
        if (r7.getClass().getSimpleName().equals((java.lang.String) r10.get(r10.size() - 1)) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e9, code lost:
    
        if (r1.f17095c != r7.getId()) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0109, code lost:
    
        if (kotlin.jvm.internal.k.a(r5, r4) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0137, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, r5) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0157, code lost:
    
        if (kotlin.jvm.internal.k.a(r6, r5) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0181, code lost:
    
        if (kotlin.jvm.internal.k.a(r1, r10) == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f(View view, List path, int i9, int i10, String mapKey) {
        k.f(path, "path");
        k.f(mapKey, "mapKey");
        String str = mapKey + '.' + i10;
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            int i11 = 0;
            if (i9 >= path.size()) {
                arrayList.add(new e(view, str));
            } else {
                C1387c c1387c = (C1387c) path.get(i9);
                if (k.a(c1387c.f17093a, "..")) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        ArrayList g2 = g((ViewGroup) parent);
                        int size = g2.size();
                        while (i11 < size) {
                            arrayList.addAll(f((View) g2.get(i11), path, i9 + 1, i11, str));
                            i11++;
                        }
                    }
                } else {
                    String input = c1387c.f17093a;
                    if (k.a(input, ".")) {
                        arrayList.add(new e(view, str));
                        return arrayList;
                    }
                    int i12 = c1387c.f17094b;
                    if (i12 == -1 || i10 == i12) {
                        if (!k.a(view.getClass().getCanonicalName(), input)) {
                            Pattern compile = Pattern.compile(".*android\\..*");
                            k.e(compile, "compile(...)");
                            k.f(input, "input");
                            if (compile.matcher(input).matches()) {
                                List O5 = h.O(input, new String[]{"."}, 0, 6);
                                if (!O5.isEmpty()) {
                                }
                            }
                        }
                        int i13 = c1387c.f17100h;
                        if ((i13 & 1) > 0) {
                        }
                        if ((i13 & 2) > 0) {
                            String i14 = C1389e.i(view);
                            String e9 = N.e(N.N(i14));
                            String str2 = c1387c.f17096d;
                            if (!k.a(str2, i14)) {
                            }
                        }
                        int i15 = i13 & 8;
                        String str3 = StringUtils.EMPTY;
                        if (i15 > 0) {
                            String obj = view.getContentDescription() == null ? StringUtils.EMPTY : view.getContentDescription().toString();
                            String e10 = N.e(N.N(obj));
                            String str4 = c1387c.f17098f;
                            if (!k.a(str4, obj)) {
                            }
                        }
                        if ((i13 & 16) > 0) {
                            String g9 = C1389e.g(view);
                            String e11 = N.e(N.N(g9));
                            String str5 = c1387c.f17099g;
                            if (!k.a(str5, g9)) {
                            }
                        }
                        if ((i13 & 4) > 0) {
                            if (view.getTag() != null) {
                                str3 = view.getTag().toString();
                            }
                            String e12 = N.e(N.N(str3));
                            String str6 = c1387c.f17097e;
                            if (!k.a(str6, str3)) {
                            }
                        }
                        if (i9 == path.size() - 1) {
                            arrayList.add(new e(view, str));
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ArrayList g10 = g((ViewGroup) view);
                int size2 = g10.size();
                while (i11 < size2) {
                    arrayList.addAll(f((View) g10.get(i11), path, i9 + 1, i11, str));
                    i11++;
                }
            }
        }
        return arrayList;
    }

    public static ArrayList g(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = viewGroup.getChildAt(i9);
            if (childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public static final Class h(kotlin.jvm.internal.e eVar) {
        Class a2 = eVar.a();
        k.d(a2, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return a2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class i(N7.c cVar) {
        k.f(cVar, "<this>");
        Class a2 = ((d) cVar).a();
        if (a2.isPrimitive()) {
            String name = a2.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return a2;
    }

    public static String j(String str, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    public static Object k(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Q.a.b(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static int l(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay.getWidth() == defaultDisplay.getHeight()) {
            return 3;
        }
        return defaultDisplay.getWidth() < defaultDisplay.getHeight() ? 1 : 2;
    }

    public static InterfaceC1572f m(InterfaceC1572f interfaceC1572f) {
        InterfaceC1572f intercepted;
        k.f(interfaceC1572f, "<this>");
        B7.c cVar = interfaceC1572f instanceof B7.c ? (B7.c) interfaceC1572f : null;
        return (cVar == null || (intercepted = cVar.intercepted()) == null) ? interfaceC1572f : intercepted;
    }

    public static boolean n(byte b9) {
        return b9 > -65;
    }

    public static void o(x1.d dVar, int i9, InterfaceC1511f interfaceC1511f) {
        long b9 = dVar.b(i9);
        List c3 = dVar.c(b9);
        if (c3.isEmpty()) {
            return;
        }
        if (i9 == dVar.d() - 1) {
            throw new IllegalStateException();
        }
        long b10 = dVar.b(i9 + 1) - dVar.b(i9);
        if (b10 > 0) {
            interfaceC1511f.accept(new C1436a(b9, b10, c3));
        }
    }

    public static void r(Drawable drawable, int i9) {
        drawable.setTint(i9);
    }

    public static boolean s(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr.length >= bArr2.length) {
            for (int i9 = 0; i9 < bArr2.length; i9++) {
                if (bArr[i9] == bArr2[i9]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(x1.d dVar, x1.k kVar, InterfaceC1511f interfaceC1511f) {
        int a2;
        boolean z8;
        int i9;
        long j9 = kVar.f17464a;
        if (j9 == -9223372036854775807L) {
            a2 = 0;
        } else {
            a2 = dVar.a(j9);
            if (a2 == -1) {
                a2 = dVar.d();
            }
            if (a2 > 0 && dVar.b(a2 - 1) == j9) {
                a2--;
            }
        }
        if (j9 != -9223372036854775807L && a2 < dVar.d()) {
            List c3 = dVar.c(j9);
            long b9 = dVar.b(a2);
            if (!c3.isEmpty()) {
                long j10 = kVar.f17464a;
                if (j10 < b9) {
                    interfaceC1511f.accept(new C1436a(j10, b9 - j10, c3));
                    z8 = true;
                    for (i9 = a2; i9 < dVar.d(); i9++) {
                        o(dVar, i9, interfaceC1511f);
                    }
                    if (kVar.f17465b) {
                        return;
                    }
                    if (z8) {
                        a2--;
                    }
                    for (int i10 = 0; i10 < a2; i10++) {
                        o(dVar, i10, interfaceC1511f);
                    }
                    if (z8) {
                        interfaceC1511f.accept(new C1436a(dVar.b(a2), j9 - dVar.b(a2), dVar.c(j9)));
                        return;
                    }
                    return;
                }
            }
        }
        z8 = false;
        while (i9 < dVar.d()) {
        }
        if (kVar.f17465b) {
        }
    }

    public static ArrayList v(Exception exc) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(exc.toString());
        arrayList.add(exc.getClass().getSimpleName());
        arrayList.add("Cause: " + exc.getCause() + ", Stacktrace: " + Log.getStackTraceString(exc));
        return arrayList;
    }

    public static ArrayList w(Throwable th) {
        ArrayList arrayList = new ArrayList(3);
        if (th instanceof l7.d) {
            l7.d dVar = (l7.d) th;
            arrayList.add(dVar.f14212a);
            arrayList.add(dVar.getMessage());
            arrayList.add(null);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    public static Object x(p pVar, Object obj, InterfaceC1572f interfaceC1572f) {
        k.f(pVar, "<this>");
        z7.k context = interfaceC1572f.getContext();
        Object dVar = context == l.f18074a ? new A7.d(interfaceC1572f) : new A7.e(interfaceC1572f, context);
        v.b(2, pVar);
        return pVar.invoke(obj, dVar);
    }

    public abstract void q(boolean z8);

    public abstract void u(ArrayList arrayList);

    public void p(boolean z8) {
    }
}
