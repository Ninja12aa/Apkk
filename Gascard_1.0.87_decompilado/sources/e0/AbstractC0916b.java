package e0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import b0.AbstractC0732a;
import f0.AbstractC0928a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0916b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f7267a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    public static final float[][] f7268b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f7269c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    public static final float[][] f7270d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    public static int a(Context context, int i6, int i7) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i6, typedValue, true);
        if (typedValue.resourceId != 0) {
            return i6;
        }
        return i7;
    }

    public static int b(float f2) {
        float f6;
        boolean z3;
        float f7;
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f8 = (f2 + 16.0f) / 116.0f;
        if (f2 > 8.0f) {
            f6 = f8 * f8 * f8;
        } else {
            f6 = f2 / 903.2963f;
        }
        float f9 = f8 * f8 * f8;
        if (f9 > 0.008856452f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            f7 = f9;
        } else {
            f7 = ((f8 * 116.0f) - 16.0f) / 903.2963f;
        }
        if (!z3) {
            f9 = ((f8 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f7269c;
        return AbstractC0928a.a(f7 * fArr[0], f6 * fArr[1], f9 * fArr[2]);
    }

    public static float c(int i6) {
        float pow;
        float f2 = i6 / 255.0f;
        if (f2 <= 0.04045f) {
            pow = f2 / 12.92f;
        } else {
            pow = (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
        }
        return pow * 100.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d d(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        String str;
        String str2;
        ?? r32;
        long j;
        Throwable th;
        TypedArray typedArray;
        boolean isTerminated;
        do {
            next = xmlResourceParser.next();
            i6 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            xmlResourceParser.require(2, null, "font-family");
            if (xmlResourceParser.getName().equals("font-family")) {
                TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0732a.f6177b);
                int i11 = 0;
                String string = obtainAttributes.getString(0);
                String string2 = obtainAttributes.getString(5);
                String string3 = obtainAttributes.getString(6);
                String string4 = obtainAttributes.getString(2);
                int resourceId = obtainAttributes.getResourceId(1, 0);
                int i12 = 3;
                int integer = obtainAttributes.getInteger(3, 1);
                int integer2 = obtainAttributes.getInteger(4, 500);
                String string5 = obtainAttributes.getString(7);
                obtainAttributes.recycle();
                if (string != null && string2 != null) {
                    List e5 = e(resources, resourceId);
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != i12) {
                        if (xmlResourceParser.getEventType() == i6) {
                            if (xmlResourceParser.getName().equals("fallback")) {
                                TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0732a.f6179d);
                                int i13 = integer;
                                try {
                                    String string6 = obtainAttributes2.getString(i11);
                                    String string7 = obtainAttributes2.getString(1);
                                    String string8 = obtainAttributes2.getString(i6);
                                    if (string6 != null) {
                                        while (xmlResourceParser.next() != 3) {
                                            try {
                                                f(xmlResourceParser);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                typedArray = obtainAttributes2;
                                                j = 1;
                                            }
                                        }
                                        try {
                                            r32 = obtainAttributes2;
                                            str2 = string4;
                                            i10 = i13;
                                            str = string3;
                                            j = 1;
                                            try {
                                                k0.c cVar = new k0.c(string, string2, string6, e5, string7, string8);
                                                if (r32 instanceof AutoCloseable) {
                                                    ((AutoCloseable) r32).close();
                                                } else if (r32 instanceof ExecutorService) {
                                                    ExecutorService executorService = (ExecutorService) r32;
                                                    if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                                                        executorService.shutdown();
                                                        boolean z4 = false;
                                                        while (!isTerminated) {
                                                            try {
                                                                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                                            } catch (InterruptedException unused) {
                                                                if (!z4) {
                                                                    executorService.shutdownNow();
                                                                    z4 = true;
                                                                }
                                                            }
                                                        }
                                                        if (z4) {
                                                            Thread.currentThread().interrupt();
                                                        }
                                                    }
                                                } else {
                                                    r32.recycle();
                                                }
                                                arrayList.add(cVar);
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            r32 = obtainAttributes2;
                                            j = 1;
                                            th = th;
                                            typedArray = r32;
                                            if (typedArray == null) {
                                            }
                                        }
                                    } else {
                                        r32 = obtainAttributes2;
                                        j = 1;
                                        throw new XmlPullParserException("query attribute must be set in fallback element");
                                    }
                                    th = th3;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r32 = obtainAttributes2;
                                }
                                th = th;
                                typedArray = r32;
                                if (typedArray == null) {
                                    try {
                                        if (!(typedArray instanceof AutoCloseable)) {
                                            if (typedArray instanceof ExecutorService) {
                                                ExecutorService executorService2 = (ExecutorService) typedArray;
                                                if (executorService2 != ForkJoinPool.commonPool()) {
                                                    boolean isTerminated2 = executorService2.isTerminated();
                                                    if (!isTerminated2) {
                                                        executorService2.shutdown();
                                                        boolean z6 = false;
                                                        while (!isTerminated2) {
                                                            try {
                                                                isTerminated2 = executorService2.awaitTermination(j, TimeUnit.DAYS);
                                                            } catch (InterruptedException unused2) {
                                                                if (!z6) {
                                                                    executorService2.shutdownNow();
                                                                    z6 = true;
                                                                }
                                                            }
                                                        }
                                                        if (z6) {
                                                            Thread.currentThread().interrupt();
                                                            throw th;
                                                        }
                                                        throw th;
                                                    }
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                            typedArray.recycle();
                                            throw th;
                                        }
                                        typedArray.close();
                                        throw th;
                                    } catch (Throwable th6) {
                                        th.addSuppressed(th6);
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                            i10 = integer;
                            str = string3;
                            str2 = string4;
                            f(xmlResourceParser);
                            integer = i10;
                            string3 = str;
                            string4 = str2;
                            i6 = 2;
                            i11 = 0;
                            i12 = 3;
                        }
                    }
                    int i14 = integer;
                    String str3 = string3;
                    String str4 = string4;
                    if (!arrayList.isEmpty()) {
                        return new g(arrayList, i14, integer2, string5);
                    }
                    if (str3 != null) {
                        arrayList.add(new k0.c(string, string2, str3, e5, null, null));
                        if (str4 != null) {
                            arrayList.add(new k0.c(string, string2, str4, e5, null, null));
                        }
                        return new g(arrayList, i14, integer2, string5);
                    }
                    throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
                }
                ArrayList arrayList2 = new ArrayList();
                while (xmlResourceParser.next() != 3) {
                    if (xmlResourceParser.getEventType() == 2) {
                        if (xmlResourceParser.getName().equals("font")) {
                            TypedArray obtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0732a.f6178c);
                            int i15 = 8;
                            if (!obtainAttributes3.hasValue(8)) {
                                i15 = 1;
                            }
                            int i16 = obtainAttributes3.getInt(i15, 400);
                            if (obtainAttributes3.hasValue(6)) {
                                i7 = 6;
                            } else {
                                i7 = 2;
                            }
                            if (1 == obtainAttributes3.getInt(i7, 0)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            int i17 = 9;
                            if (!obtainAttributes3.hasValue(9)) {
                                i17 = 3;
                            }
                            if (obtainAttributes3.hasValue(7)) {
                                i8 = 7;
                            } else {
                                i8 = 4;
                            }
                            String string9 = obtainAttributes3.getString(i8);
                            int i18 = obtainAttributes3.getInt(i17, 0);
                            if (obtainAttributes3.hasValue(5)) {
                                i9 = 5;
                            } else {
                                i9 = 0;
                            }
                            int resourceId2 = obtainAttributes3.getResourceId(i9, 0);
                            String string10 = obtainAttributes3.getString(i9);
                            obtainAttributes3.recycle();
                            while (xmlResourceParser.next() != 3) {
                                f(xmlResourceParser);
                            }
                            arrayList2.add(new f(i16, i18, resourceId2, string10, string9, z3));
                        } else {
                            f(xmlResourceParser);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    return null;
                }
                return new e((f[]) arrayList2.toArray(new f[0]));
            }
            f(xmlResourceParser);
            return null;
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List e(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i7 = 0; i7 < obtainTypedArray.length(); i7++) {
                    int resourceId = obtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i6);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static void f(XmlPullParser xmlPullParser) {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next != 2) {
                if (next == 3) {
                    i6--;
                }
            } else {
                i6++;
            }
        }
    }

    public static float g() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }
}
