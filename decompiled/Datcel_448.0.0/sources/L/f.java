package L;

import D0.m;
import I.RunnableC0054c;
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
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.tika.utils.StringUtils;
import x.C1431i;
import x.C1432j;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final t2.c f4127a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1431i f4128b;

    /* renamed from: c, reason: collision with root package name */
    public static Paint f4129c;

    static {
        Trace.beginSection(android.support.v4.media.session.b.B("TypefaceCompat static init"));
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 31) {
            f4127a = new l();
        } else if (i9 >= 29) {
            f4127a = new k();
        } else if (i9 >= 28) {
            f4127a = new j();
        } else if (i9 >= 26) {
            f4127a = new i();
        } else {
            Method method = h.l;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f4127a = new h();
            } else {
                f4127a = new g();
            }
        }
        f4128b = new C1431i(16);
        f4129c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, K.d dVar, Resources resources, int i9, String str, int i10, int i11, K.b bVar, boolean z8) {
        Typeface b9;
        Typeface build;
        Font.Builder fontVariationSettings;
        Font build2;
        FontFamily build3;
        int i12 = 4;
        int i13 = 18;
        int i14 = 0;
        int i15 = 1;
        int i16 = -3;
        if (dVar instanceof K.g) {
            K.g gVar = (K.g) dVar;
            String str2 = gVar.f4006d;
            b9 = null;
            if (TextUtils.isEmpty(str2) || (build = c(str2)) == null) {
                ArrayList arrayList = gVar.f4003a;
                if (arrayList.size() == 1) {
                    build = c(((R.d) arrayList.get(0)).f5636e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i17 = 0;
                        while (true) {
                            if (i17 >= arrayList.size()) {
                                int i18 = 0;
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                while (true) {
                                    if (i18 >= arrayList.size()) {
                                        break;
                                    }
                                    R.d dVar2 = (R.d) arrayList.get(i18);
                                    if (i18 == arrayList.size() - 1 && TextUtils.isEmpty(dVar2.f5637f)) {
                                        customFallbackBuilder.setSystemFallback(dVar2.f5636e);
                                        break;
                                    }
                                    Font d4 = d(c(dVar2.f5636e));
                                    if (d4 == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + dVar2.f5636e + ". Falling back to provider font.");
                                        break;
                                    }
                                    String str3 = dVar2.f5637f;
                                    if (TextUtils.isEmpty(str3)) {
                                        try {
                                            A3.a.l();
                                            A3.a.B();
                                            fontVariationSettings = m.i(d4).setFontVariationSettings(str3);
                                            build2 = fontVariationSettings.build();
                                            build3 = A3.a.f(build2).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    } else {
                                        build3 = A3.a.f(d4).build();
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = A3.a.b(build3);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build3);
                                    }
                                    i18++;
                                }
                                build = customFallbackBuilder.build();
                            } else {
                                if (c(((R.d) arrayList.get(i17)).f5636e) == null) {
                                    break;
                                }
                                i17++;
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new A6.l(i13, bVar, build));
                }
                f4128b.put(b(resources, i9, str, i10, i11), build);
                return build;
            }
            boolean z9 = !z8 ? bVar != null : gVar.f4005c != 0;
            int i19 = z8 ? gVar.f4004b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            L5.c cVar = new L5.c();
            cVar.f4340a = bVar;
            ArrayList arrayList2 = gVar.f4003a;
            Q.b bVar2 = new Q.b(handler, 1);
            A0.l lVar = new A0.l(29, cVar, bVar2);
            if (!z9) {
                String a2 = R.h.a(i11, arrayList2);
                Typeface typeface = (Typeface) R.h.f5648a.get(a2);
                if (typeface != null) {
                    bVar2.execute(new RunnableC0054c(i12, cVar, typeface));
                    b9 = typeface;
                } else {
                    R.f fVar = new R.f(lVar, i14);
                    synchronized (R.h.f5650c) {
                        try {
                            C1432j c1432j = R.h.f5651d;
                            ArrayList arrayList3 = (ArrayList) c1432j.get(a2);
                            if (arrayList3 != null) {
                                arrayList3.add(fVar);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(fVar);
                                c1432j.put(a2, arrayList4);
                                R.e eVar = new R.e(a2, context, arrayList2, i11, 1);
                                ThreadPoolExecutor threadPoolExecutor = R.h.f5649b;
                                R.f fVar2 = new R.f(a2, i15);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                D6.m mVar = new D6.m();
                                mVar.f1576b = eVar;
                                mVar.f1577c = fVar2;
                                mVar.f1578d = handler2;
                                threadPoolExecutor.execute(mVar);
                            }
                        } finally {
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                R.d dVar3 = (R.d) arrayList2.get(0);
                C1431i c1431i = R.h.f5648a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{dVar3}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String a4 = R.h.a(i11, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) R.h.f5648a.get(a4);
                if (typeface2 != null) {
                    bVar2.execute(new RunnableC0054c(i12, cVar, typeface2));
                    b9 = typeface2;
                } else if (i19 == -1) {
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = new Object[]{dVar3}[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    R.g b10 = R.h.b(a4, context, Collections.unmodifiableList(arrayList6), i11);
                    lVar.W(b10);
                    b9 = b10.f5646a;
                } else {
                    try {
                        try {
                            try {
                                R.g gVar2 = (R.g) R.h.f5649b.submit(new R.e(a4, context, dVar3, i11, 0)).get(i19, TimeUnit.MILLISECONDS);
                                lVar.W(gVar2);
                                b9 = gVar2.f5646a;
                            } catch (InterruptedException e9) {
                                throw e9;
                            }
                        } catch (ExecutionException e10) {
                            throw new RuntimeException(e10);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((Q.b) lVar.f51c).execute(new R.a((L5.c) lVar.f50b, i16, i14));
                    }
                }
            }
        } else {
            b9 = f4127a.b(context, (K.e) dVar, resources, i11);
            if (bVar != null) {
                if (b9 != null) {
                    new Handler(Looper.getMainLooper()).post(new A6.l(i13, bVar, b9));
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (b9 != null) {
            f4128b.put(b(resources, i9, str, i10, i11), b9);
        }
        return b9;
    }

    public static String b(Resources resources, int i9, String str, int i10, int i11) {
        return resources.getResourcePackageName(i9) + '-' + str + '-' + i10 + '-' + i9 + '-' + i11;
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
        if (f4129c == null) {
            f4129c = new Paint();
        }
        f4129c.setTextSize(10.0f);
        f4129c.setTypeface(typeface);
        shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) StringUtils.SPACE, 0, 1, 0, 1, 0.0f, 0.0f, false, f4129c);
        glyphCount = shapeTextRun.glyphCount();
        if (glyphCount == 0) {
            return null;
        }
        font = shapeTextRun.getFont(0);
        return font;
    }
}
