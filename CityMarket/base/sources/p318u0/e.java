package p318u0;

import B0.c;
import B0.f;
import B0.i;
import B0.j;
import B0.m;
import B0.o;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p080f0.g;
import p080f0.h;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f36484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g<String, Typeface> f36485b;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t0.g.e f36486a;

        public a(t0.g.e eVar) {
            this.f36486a = eVar;
        }

        @Override // B0.m
        public final void a(int i10) {
            t0.g.e eVar = this.f36486a;
            if (eVar != null) {
                eVar.b(i10);
            }
        }

        @Override // B0.m
        public final void b(@NonNull Typeface typeface) {
            t0.g.e eVar = this.f36486a;
            if (eVar != null) {
                eVar.c(typeface);
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f36484a = new i();
        } else if (i10 >= 28) {
            f36484a = new h();
        } else {
            f36484a = new g();
        }
        f36485b = new g<>(16);
    }

    private e() {
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    public static Typeface a(@NonNull Context context, @NonNull t0.e.b bVar, @NonNull Resources resources, int i10, String str, int i11, int i12, t0.g.e eVar, boolean z10) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        int i13 = 13;
        if (bVar instanceof p302t0.e.C0463e) {
            p302t0.e.C0463e c0463e = (p302t0.e.C0463e) bVar;
            String str2 = c0463e.f35999d;
            typefaceA = null;
            boolean z11 = false;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (eVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC2457z(i13, eVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            if (!z10 ? eVar == null : c0463e.f35998c == 0) {
                z11 = true;
            }
            int i14 = z10 ? c0463e.f35997b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a aVar = new a(eVar);
            B0.e eVar2 = c0463e.f35996a;
            c cVar = new c(aVar, handler);
            if (z11) {
                g<String, Typeface> gVar = j.f336a;
                String str3 = eVar2.f325f + "-" + i12;
                Typeface typefaceB = j.f336a.b(str3);
                if (typefaceB != null) {
                    cVar.a(new j.a(typefaceB));
                    typefaceA = typefaceB;
                } else if (i14 == -1) {
                    j.a aVarA = j.a(str3, context, eVar2, i12);
                    cVar.a(aVarA);
                    typefaceA = aVarA.f340a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    j.a aVar2 = (j.a) j.f337b.submit(new f(str3, context, eVar2, i12)).get(i14, TimeUnit.MILLISECONDS);
                                    cVar.a(aVar2);
                                    typefaceA = aVar2.f340a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e10) {
                                throw e10;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        }
                    } catch (InterruptedException unused2) {
                        cVar.a(new j.a(-3));
                    }
                }
            } else {
                g<String, Typeface> gVar2 = j.f336a;
                String str4 = eVar2.f325f + "-" + i12;
                Typeface typefaceB2 = j.f336a.b(str4);
                if (typefaceB2 != null) {
                    cVar.a(new j.a(typefaceB2));
                    typefaceA = typefaceB2;
                } else {
                    B0.g gVar3 = new B0.g(cVar);
                    synchronized (j.f338c) {
                        try {
                            h<String, ArrayList<D0.a<j.a>>> hVar = j.f339d;
                            ArrayList<D0.a<j.a>> arrayList = hVar.get(str4);
                            if (arrayList != null) {
                                arrayList.add(gVar3);
                            } else {
                                ArrayList<D0.a<j.a>> arrayList2 = new ArrayList<>();
                                arrayList2.add(gVar3);
                                hVar.put(str4, arrayList2);
                                j.f337b.execute(new o(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new B0.h(str4, context, eVar2, i12), new i(str4)));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceA = f36484a.a(context, (t0.e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC2457z(i13, eVar, typefaceA));
                } else {
                    eVar.a(-3);
                }
            }
        }
        if (typefaceA != null) {
            f36485b.c(b(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static String b(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }
}
