package f0;

import B0.RunnableC0053p;
import O2.AbstractC0379w5;
import O2.D6;
import U1.y;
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
import io.sentry.util.q;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0932e {

    /* renamed from: a, reason: collision with root package name */
    public static final D6 f7372a;

    /* renamed from: b, reason: collision with root package name */
    public static final Y.j f7373b;

    /* renamed from: c, reason: collision with root package name */
    public static Paint f7374c;

    static {
        Trace.beginSection(AbstractC0379w5.d("TypefaceCompat static init"));
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            f7372a = new D6();
        } else if (i6 >= 29) {
            f7372a = new D6();
        } else if (i6 >= 28) {
            f7372a = new h();
        } else if (i6 >= 26) {
            f7372a = new h();
        } else {
            Method method = g.f7382c;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f7372a = new D6();
            } else {
                f7372a = new D6();
            }
        }
        f7373b = new Y.j(16);
        f7374c = null;
        Trace.endSection();
    }

    public static Typeface a(Context context, e0.d dVar, Resources resources, int i6, String str, int i7, int i8, E4.b bVar) {
        Typeface a6;
        Typeface build;
        FontFamily build2;
        boolean z3;
        Handler handler;
        int i9 = 3;
        if (dVar instanceof e0.g) {
            e0.g gVar = (e0.g) dVar;
            String str2 = gVar.f7282d;
            a6 = null;
            int i10 = 1;
            boolean z4 = false;
            if (TextUtils.isEmpty(str2) || (build = c(str2)) == null) {
                ArrayList arrayList = gVar.f7279a;
                if (arrayList.size() == 1) {
                    build = c(((k0.c) arrayList.get(0)).f11394e);
                } else {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i11 = 0;
                        while (true) {
                            if (i11 < arrayList.size()) {
                                if (c(((k0.c) arrayList.get(i11)).f11394e) == null) {
                                    break;
                                }
                                i11++;
                            } else {
                                Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                                int i12 = 0;
                                while (true) {
                                    if (i12 >= arrayList.size()) {
                                        break;
                                    }
                                    k0.c cVar = (k0.c) arrayList.get(i12);
                                    if (i12 == arrayList.size() - 1 && TextUtils.isEmpty(cVar.f11395f)) {
                                        customFallbackBuilder.setSystemFallback(cVar.f11394e);
                                        break;
                                    }
                                    String str3 = cVar.f11394e;
                                    String str4 = cVar.f11395f;
                                    Font d6 = d(c(str3));
                                    if (d6 == null) {
                                        Log.w("TypefaceCompat", "Unable identify the primary font for " + cVar.f11394e + ". Falling back to provider font.");
                                        break;
                                    }
                                    if (TextUtils.isEmpty(str4)) {
                                        try {
                                            build2 = new FontFamily.Builder(AbstractC0931d.a(d6).setFontVariationSettings(str4).build()).build();
                                        } catch (IOException unused) {
                                            Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                        }
                                    } else {
                                        build2 = new FontFamily.Builder(d6).build();
                                    }
                                    if (customFallbackBuilder == null) {
                                        customFallbackBuilder = new Typeface.CustomFallbackBuilder(build2);
                                    } else {
                                        customFallbackBuilder.addCustomFallback(build2);
                                    }
                                    i12++;
                                }
                                build = customFallbackBuilder.build();
                            }
                        }
                    }
                    build = null;
                }
            }
            if (build != null) {
                new Handler(Looper.getMainLooper()).post(new y(bVar, i9, build));
                f7373b.b(b(resources, i6, str, i7, i8), build);
                return build;
            }
            if (gVar.f7281c == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i13 = gVar.f7280b;
            Handler handler2 = new Handler(Looper.getMainLooper());
            A2.f fVar = new A2.f(23, z4);
            fVar.f35L = bVar;
            ArrayList arrayList2 = gVar.f7279a;
            J.e eVar = new J.e(handler2);
            q qVar = new q(fVar, i10, eVar);
            int i14 = 6;
            if (z3) {
                if (arrayList2.size() <= 1) {
                    k0.c cVar2 = (k0.c) arrayList2.get(0);
                    Y.j jVar = k0.f.f11404a;
                    ArrayList arrayList3 = new ArrayList(1);
                    Object obj = new Object[]{cVar2}[0];
                    Objects.requireNonNull(obj);
                    arrayList3.add(obj);
                    String a7 = k0.f.a(i8, Collections.unmodifiableList(arrayList3));
                    Typeface typeface = (Typeface) k0.f.f11404a.a(a7);
                    if (typeface != null) {
                        eVar.execute(new K.h(fVar, i14, typeface));
                        a6 = typeface;
                    } else if (i13 == -1) {
                        ArrayList arrayList4 = new ArrayList(1);
                        Object obj2 = new Object[]{cVar2}[0];
                        Objects.requireNonNull(obj2);
                        arrayList4.add(obj2);
                        k0.e b6 = k0.f.b(a7, context, Collections.unmodifiableList(arrayList4), i8);
                        qVar.v(b6);
                        a6 = b6.f11402a;
                    } else {
                        try {
                            try {
                                try {
                                    try {
                                        k0.e eVar2 = (k0.e) k0.f.f11405b.submit(new k0.d(a7, context, cVar2, i8, 0)).get(i13, TimeUnit.MILLISECONDS);
                                        qVar.v(eVar2);
                                        a6 = eVar2.f11402a;
                                    } catch (TimeoutException unused2) {
                                        throw new InterruptedException("timeout");
                                    }
                                } catch (ExecutionException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (InterruptedException e6) {
                                throw e6;
                            }
                        } catch (InterruptedException unused3) {
                            ((J.e) qVar.f10418M).execute(new RunnableC0053p((A2.f) qVar.f10417L, -3));
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
            } else {
                String a8 = k0.f.a(i8, arrayList2);
                Typeface typeface2 = (Typeface) k0.f.f11404a.a(a8);
                if (typeface2 != null) {
                    eVar.execute(new K.h(fVar, i14, typeface2));
                    a6 = typeface2;
                } else {
                    P.d dVar2 = new P.d(1, qVar);
                    synchronized (k0.f.f11406c) {
                        try {
                            Y.k kVar = k0.f.f11407d;
                            ArrayList arrayList5 = (ArrayList) kVar.get(a8);
                            if (arrayList5 != null) {
                                arrayList5.add(dVar2);
                            } else {
                                ArrayList arrayList6 = new ArrayList();
                                arrayList6.add(dVar2);
                                kVar.put(a8, arrayList6);
                                k0.d dVar3 = new k0.d(a8, context, arrayList2, i8, 1);
                                ThreadPoolExecutor threadPoolExecutor = k0.f.f11405b;
                                P.d dVar4 = new P.d(2, a8);
                                if (Looper.myLooper() == null) {
                                    handler = new Handler(Looper.getMainLooper());
                                } else {
                                    handler = new Handler();
                                }
                                k0.i iVar = new k0.i();
                                iVar.f11416L = dVar3;
                                iVar.f11417M = dVar4;
                                iVar.f11418Q = handler;
                                threadPoolExecutor.execute(iVar);
                            }
                        } finally {
                        }
                    }
                }
            }
        } else {
            a6 = f7372a.a(context, (e0.e) dVar, resources, i8);
            if (a6 != null) {
                new Handler(Looper.getMainLooper()).post(new y(bVar, i9, a6));
            } else {
                bVar.a();
            }
        }
        if (a6 != null) {
            f7373b.b(b(resources, i6, str, i7, i8), a6);
        }
        return a6;
    }

    public static String b(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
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
        if (f7374c == null) {
            f7374c = new Paint();
        }
        f7374c.setTextSize(10.0f);
        f7374c.setTypeface(typeface);
        PositionedGlyphs shapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f7374c);
        if (shapeTextRun.glyphCount() == 0) {
            return null;
        }
        return shapeTextRun.getFont(0);
    }
}
