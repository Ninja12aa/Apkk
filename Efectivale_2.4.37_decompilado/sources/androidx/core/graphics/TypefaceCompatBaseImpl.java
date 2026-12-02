package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class TypefaceCompatBaseImpl {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f2734a = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface StyleExtractor<T> {
        int a(Object obj);

        boolean b(Object obj);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements StyleExtractor {
        a() {
        }

        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(FontsContractCompat.b bVar) {
            return bVar.e();
        }

        @Override // androidx.core.graphics.TypefaceCompatBaseImpl.StyleExtractor
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(FontsContractCompat.b bVar) {
            return bVar.f();
        }
    }

    private static Object e(Object[] objArr, int i6, StyleExtractor styleExtractor) {
        int i7;
        boolean z6;
        if ((i6 & 1) == 0) {
            i7 = 400;
        } else {
            i7 = 700;
        }
        if ((i6 & 2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        return f(objArr, i7, z6, styleExtractor);
    }

    private static Object f(Object[] objArr, int i6, boolean z6, StyleExtractor styleExtractor) {
        int i7;
        Object obj = null;
        int i8 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int abs = Math.abs(styleExtractor.a(obj2) - i6) * 2;
            if (styleExtractor.b(obj2) == z6) {
                i7 = 0;
            } else {
                i7 = 1;
            }
            int i9 = abs + i7;
            if (obj == null || i8 > i9) {
                obj = obj2;
                i8 = i9;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, FontResourcesParserCompat.b bVar, Resources resources, int i6);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, FontsContractCompat.b[] bVarArr, int i6);

    /* JADX INFO: Access modifiers changed from: protected */
    public Typeface c(Context context, InputStream inputStream) {
        File e6 = o.e(context);
        if (e6 == null) {
            return null;
        }
        try {
            if (!o.d(e6, inputStream)) {
                return null;
            }
            return Typeface.createFromFile(e6.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e6.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        File e6 = o.e(context);
        if (e6 == null) {
            return null;
        }
        try {
            if (!o.c(e6, resources, i6)) {
                return null;
            }
            return Typeface.createFromFile(e6.getPath());
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e6.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FontsContractCompat.b g(FontsContractCompat.b[] bVarArr, int i6) {
        return (FontsContractCompat.b) e(bVarArr, i6, new a());
    }
}
