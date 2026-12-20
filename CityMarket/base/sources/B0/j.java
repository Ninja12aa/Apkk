package B0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p080f0.g<String, Typeface> f336a = new p080f0.g<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p080f0.h<String, ArrayList<D0.a<a>>> f339d;

    /* JADX INFO: compiled from: FontRequestWorker.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f341b;

        public a(int i10) {
            this.f340a = null;
            this.f341b = i10;
        }

        @SuppressLint({"WrongConstant"})
        public a(@NonNull Typeface typeface) {
            this.f340a = typeface;
            this.f341b = 0;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n("fonts-androidx", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f337b = threadPoolExecutor;
        f338c = new Object();
        f339d = new p080f0.h<>();
    }

    private j() {
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[EDGE_INSN: B:10:0x001e->B:24:0x003b BREAK  A[LOOP:0: B:17:0x002b->B:23:0x0038]] */
    @NonNull
    public static a a(@NonNull String str, @NonNull Context context, @NonNull e eVar, int i10) {
        p080f0.g<String, Typeface> gVar = f336a;
        Typeface typefaceB = gVar.b(str);
        if (typefaceB != null) {
            return new a(typefaceB);
        }
        try {
            k kVarA = d.a(context, eVar);
            int i11 = 1;
            l[] lVarArr = kVarA.f343b;
            int i12 = kVarA.f342a;
            if (i12 != 0) {
                if (i12 != 1) {
                    i11 = -3;
                    break;
                }
                i11 = -2;
            } else if (lVarArr != null && lVarArr.length != 0) {
                i11 = 0;
                for (l lVar : lVarArr) {
                    int i13 = lVar.f348e;
                    if (i13 != 0) {
                        if (i13 >= 0) {
                            i11 = i13;
                            break;
                        }
                        i11 = -3;
                        break;
                    }
                }
            }
            if (i11 != 0) {
                return new a(i11);
            }
            Typeface typefaceB2 = p318u0.e.f36484a.b(context, lVarArr, i10);
            if (typefaceB2 == null) {
                return new a(-3);
            }
            gVar.c(str, typefaceB2);
            return new a(typefaceB2);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }
}
