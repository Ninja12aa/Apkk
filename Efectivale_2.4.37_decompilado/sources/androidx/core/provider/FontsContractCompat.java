package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class FontsContractCompat {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class FontRequestCallback {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes.dex */
        public @interface FontRequestFailReason {
        }

        public abstract void a(int i6);

        public abstract void b(Typeface typeface);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f2805a;

        /* renamed from: b, reason: collision with root package name */
        private final b[] f2806b;

        public a(int i6, b[] bVarArr) {
            this.f2805a = i6;
            this.f2806b = bVarArr;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static a a(int i6, b[] bVarArr) {
            return new a(i6, bVarArr);
        }

        public b[] b() {
            return this.f2806b;
        }

        public int c() {
            return this.f2805a;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f2807a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2808b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2809c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f2810d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2811e;

        public b(Uri uri, int i6, int i7, boolean z6, int i8) {
            this.f2807a = (Uri) androidx.core.util.f.f(uri);
            this.f2808b = i6;
            this.f2809c = i7;
            this.f2810d = z6;
            this.f2811e = i8;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static b a(Uri uri, int i6, int i7, boolean z6, int i8) {
            return new b(uri, i6, i7, z6, i8);
        }

        public int b() {
            return this.f2811e;
        }

        public int c() {
            return this.f2808b;
        }

        public Uri d() {
            return this.f2807a;
        }

        public int e() {
            return this.f2809c;
        }

        public boolean f() {
            return this.f2810d;
        }
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return i.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, eVar, cancellationSignal);
    }

    public static Typeface c(Context context, e eVar, int i6, boolean z6, int i7, Handler handler, FontRequestCallback fontRequestCallback) {
        androidx.core.provider.a aVar = new androidx.core.provider.a(fontRequestCallback, handler);
        if (z6) {
            return f.e(context, eVar, aVar, i6, i7);
        }
        return f.d(context, eVar, i6, null, aVar);
    }
}
