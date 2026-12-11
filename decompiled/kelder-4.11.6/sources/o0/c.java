package o0;

import H.k;
import X2.AbstractC0239e4;
import Y2.AbstractC0375b0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import h0.C1438i;
import h0.C1439j;
import i1.n;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import n0.C1626e;
import n0.C1628g;
import n0.InterfaceC1625d;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC0375b0 f11400a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1438i f11401b;

    /* renamed from: c, reason: collision with root package name */
    public static Paint f11402c;

    static {
        Trace.beginSection(AbstractC0239e4.d("TypefaceCompat static init"));
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 31) {
            f11400a = new i();
        } else if (i5 >= 29) {
            f11400a = new h();
        } else if (i5 >= 28) {
            f11400a = new g();
        } else if (i5 >= 26) {
            f11400a = new f();
        } else {
            Method method = e.f11410c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f11400a = new e();
            } else {
                f11400a = new d();
            }
        }
        f11401b = new C1438i(16);
        f11402c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, InterfaceC1625d interfaceC1625d, Resources resources, int i5, String str, int i6, int i7, Z3.b bVar) {
        Typeface a3;
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        int i8 = 23;
        int i9 = 9;
        if (interfaceC1625d instanceof C1628g) {
            C1628g c1628g = (C1628g) interfaceC1625d;
            String str2 = c1628g.f11258d;
            a3 = null;
            if (TextUtils.isEmpty(str2) || (build = c(str2)) == null) {
                ArrayList arrayList = c1628g.f11255a;
                if (arrayList.size() == 1) {
                    build = c(((t0.c) arrayList.get(0)).f11788e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        break;
                                    }
                                    t0.c cVar = (t0.c) arrayList.get(i11);
                                    if (i11 == arrayList.size() - 1 && TextUtils.isEmpty(cVar.f11789f)) {
                                        customFallbackBuilder.setSystemFallback(cVar.f11788e);
                                        break;
                                    }
                                    Font d4 = d(c(cVar.f11788e));
                                    if (d4 == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + cVar.f11788e + ". Falling back to provider font.");
                                        break;
                                    }
                                    String str3 = cVar.f11789f;
                                    if (TextUtils.isEmpty(str3)) {
                                        build3 = io.flutter.plugin.platform.e.f(d4).build();
                                    } else {
                                        try {
                                            io.flutter.plugin.platform.e.o();
                                            io.flutter.plugin.platform.e.y();
                                            fontVariationSettings = D2.e.f(d4).setFontVariationSettings(str3);
                                            build2 = fontVariationSettings.build();
                                            build3 = io.flutter.plugin.platform.e.f(build2).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = io.flutter.plugin.platform.e.b(build3);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build3);
                                    }
                                    i11++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (c(((t0.c) arrayList.get(i10)).f11788e) == null) {
                                    break;
                                }
                                i10++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                new Handler(Looper.getMainLooper()).post(new e.c(i9, bVar, build));
                f11401b.c(b(resources, i5, str, i6, i7), build);
                return build;
            }
            boolean z2 = c1628g.f11257c == 0;
            int i12 = c1628g.f11256b;
            Handler handler = new Handler(Looper.getMainLooper());
            n nVar = new n(12);
            nVar.f9994T = bVar;
            ArrayList arrayList2 = c1628g.f11255a;
            G.a aVar = new G.a(handler, 3);
            n2.g gVar = new n2.g(5, nVar, aVar);
            if (!z2) {
                String a6 = t0.f.a(arrayList2, i7);
                Typeface typeface = (Typeface) t0.f.f11798a.b(a6);
                if (typeface != null) {
                    aVar.execute(new k(i8, nVar, typeface));
                    a3 = typeface;
                } else {
                    M.g gVar2 = new M.g(1, gVar);
                    synchronized (t0.f.f11800c) {
                        try {
                            C1439j c1439j = t0.f.f11801d;
                            ArrayList arrayList3 = (ArrayList) c1439j.get(a6);
                            if (arrayList3 != null) {
                                arrayList3.add(gVar2);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(gVar2);
                                c1439j.put(a6, arrayList4);
                                t0.d dVar = new t0.d(a6, context, arrayList2, i7, 1);
                                ThreadPoolExecutor threadPoolExecutor = t0.f.f11799b;
                                M.g gVar3 = new M.g(2, a6);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                B2.k kVar = new B2.k();
                                kVar.f347T = dVar;
                                kVar.f348U = gVar3;
                                kVar.f349V = handler2;
                                threadPoolExecutor.execute(kVar);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                t0.c cVar2 = (t0.c) arrayList2.get(0);
                C1438i c1438i = t0.f.f11798a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{cVar2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String a7 = t0.f.a(Collections.unmodifiableList(arrayList5), i7);
                Typeface typeface2 = (Typeface) t0.f.f11798a.b(a7);
                if (typeface2 != null) {
                    aVar.execute(new k(i8, nVar, typeface2));
                    a3 = typeface2;
                } else if (i12 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = new Object[]{cVar2}[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    t0.e b2 = t0.f.b(a7, context, Collections.unmodifiableList(arrayList6), i7);
                    gVar.n(b2);
                    a3 = b2.f11796a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    t0.e eVar = (t0.e) t0.f.f11799b.submit(new t0.d(a7, context, cVar2, i7, 0)).get(i12, TimeUnit.MILLISECONDS);
                                    gVar.n(eVar);
                                    a3 = eVar.f11796a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e6) {
                                throw e6;
                            }
                        } catch (ExecutionException e7) {
                            throw new RuntimeException(e7);
                        }
                    } catch (InterruptedException unused3) {
                        ((G.a) gVar.f11325U).execute(new A3.a((n) gVar.f11324T, -3));
                    }
                }
            }
        } else {
            a3 = f11400a.a(context, (C1626e) interfaceC1625d, resources, i7);
            if (a3 != null) {
                new Handler(Looper.getMainLooper()).post(new e.c(i9, bVar, a3));
            } else {
                bVar.a();
            }
        }
        if (a3 != null) {
            f11401b.c(b(resources, i5, str, i6, i7), a3);
        }
        return a3;
    }

    public static String b(Resources resources, int i5, String str, int i6, int i7) {
        return resources.getResourcePackageName(i5) + '-' + str + '-' + i6 + '-' + i5 + '-' + i7;
    }

    public static Typeface c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }

    public static Font d(Typeface typeface) {
        PositionedGlyphs shapeTextRun;
        int glyphCount;
        Font font;
        if (f11402c == null) {
            f11402c = new Paint();
        }
        f11402c.setTextSize(10.0f);
        f11402c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f11402c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
