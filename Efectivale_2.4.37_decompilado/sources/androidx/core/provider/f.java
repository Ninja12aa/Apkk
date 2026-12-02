package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.core.graphics.i;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    static final k.e f2827a = new k.e(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f2828b = g.a("fonts-androidx", 10, 10000);

    /* renamed from: c, reason: collision with root package name */
    static final Object f2829c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final k.g f2830d = new k.g();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2831b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f2832e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.e f2833f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2834g;

        a(String str, Context context, androidx.core.provider.e eVar, int i6) {
            this.f2831b = str;
            this.f2832e = context;
            this.f2833f = eVar;
            this.f2834g = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f2831b, this.f2832e, this.f2833f, this.f2834g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Consumer {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.a f2835a;

        b(androidx.core.provider.a aVar) {
            this.f2835a = aVar;
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f2835a.b(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Callable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2836b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f2837e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.core.provider.e f2838f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f2839g;

        c(String str, Context context, androidx.core.provider.e eVar, int i6) {
            this.f2836b = str;
            this.f2837e = context;
            this.f2838f = eVar;
            this.f2839g = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f2836b, this.f2837e, this.f2838f, this.f2839g);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements Consumer {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2840a;

        d(String str) {
            this.f2840a = str;
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f2829c) {
                try {
                    k.g gVar = f.f2830d;
                    ArrayList arrayList = (ArrayList) gVar.get(this.f2840a);
                    if (arrayList == null) {
                        return;
                    }
                    gVar.remove(this.f2840a);
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        ((Consumer) arrayList.get(i6)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(androidx.core.provider.e eVar, int i6) {
        return eVar.d() + "-" + i6;
    }

    private static int b(FontsContractCompat.a aVar) {
        int i6 = 1;
        if (aVar.c() != 0) {
            if (aVar.c() != 1) {
                return -3;
            }
            return -2;
        }
        FontsContractCompat.b[] b7 = aVar.b();
        if (b7 != null && b7.length != 0) {
            i6 = 0;
            for (FontsContractCompat.b bVar : b7) {
                int b8 = bVar.b();
                if (b8 != 0) {
                    if (b8 < 0) {
                        return -3;
                    }
                    return b8;
                }
            }
        }
        return i6;
    }

    static e c(String str, Context context, androidx.core.provider.e eVar, int i6) {
        k.e eVar2 = f2827a;
        Typeface typeface = (Typeface) eVar2.c(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            FontsContractCompat.a e6 = androidx.core.provider.d.e(context, eVar, null);
            int b7 = b(e6);
            if (b7 != 0) {
                return new e(b7);
            }
            Typeface b8 = i.b(context, null, e6.b(), i6);
            if (b8 != null) {
                eVar2.d(str, b8);
                return new e(b8);
            }
            return new e(-3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface d(Context context, androidx.core.provider.e eVar, int i6, Executor executor, androidx.core.provider.a aVar) {
        String a7 = a(eVar, i6);
        Typeface typeface = (Typeface) f2827a.c(a7);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f2829c) {
            try {
                k.g gVar = f2830d;
                ArrayList arrayList = (ArrayList) gVar.get(a7);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                gVar.put(a7, arrayList2);
                c cVar = new c(a7, context, eVar, i6);
                if (executor == null) {
                    executor = f2828b;
                }
                g.b(executor, cVar, new d(a7));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Typeface e(Context context, androidx.core.provider.e eVar, androidx.core.provider.a aVar, int i6, int i7) {
        String a7 = a(eVar, i6);
        Typeface typeface = (Typeface) f2827a.c(a7);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i7 == -1) {
            e c7 = c(a7, context, eVar, i6);
            aVar.b(c7);
            return c7.f2841a;
        }
        try {
            e eVar2 = (e) g.c(f2828b, new a(a7, context, eVar, i6), i7);
            aVar.b(eVar2);
            return eVar2.f2841a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        final Typeface f2841a;

        /* renamed from: b, reason: collision with root package name */
        final int f2842b;

        e(int i6) {
            this.f2841a = null;
            this.f2842b = i6;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a() {
            if (this.f2842b == 0) {
                return true;
            }
            return false;
        }

        e(Typeface typeface) {
            this.f2841a = typeface;
            this.f2842b = 0;
        }
    }
}
