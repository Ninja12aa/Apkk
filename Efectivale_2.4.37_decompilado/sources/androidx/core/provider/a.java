package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final FontsContractCompat.FontRequestCallback f2812a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f2813b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.core.provider.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0024a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ FontsContractCompat.FontRequestCallback f2814b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Typeface f2815e;

        RunnableC0024a(FontsContractCompat.FontRequestCallback fontRequestCallback, Typeface typeface) {
            this.f2814b = fontRequestCallback;
            this.f2815e = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2814b.b(this.f2815e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ FontsContractCompat.FontRequestCallback f2817b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f2818e;

        b(FontsContractCompat.FontRequestCallback fontRequestCallback, int i6) {
            this.f2817b = fontRequestCallback;
            this.f2818e = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2817b.a(this.f2818e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(FontsContractCompat.FontRequestCallback fontRequestCallback, Handler handler) {
        this.f2812a = fontRequestCallback;
        this.f2813b = handler;
    }

    private void a(int i6) {
        this.f2813b.post(new b(this.f2812a, i6));
    }

    private void c(Typeface typeface) {
        this.f2813b.post(new RunnableC0024a(this.f2812a, typeface));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f2841a);
        } else {
            a(eVar.f2842b);
        }
    }
}
