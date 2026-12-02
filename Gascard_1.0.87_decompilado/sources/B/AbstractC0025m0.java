package B;

import H.N0;
import H.P0;
import O2.C0315q0;
import O2.EnumC0334s0;
import O2.InterfaceC0344t0;
import P2.C0426a;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.google.crypto.tink.shaded.protobuf.C0884l;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0025m0 {
    public static int A(int i6, int i7, int i8) {
        return C0884l.h(i6) + i7 + i8;
    }

    public static int B(int i6, int i7, int i8, int i9) {
        return C0884l.i(i6) + i7 + i8 + i9;
    }

    public static String C(String str, String str2) {
        return str + str2;
    }

    public static String D(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static int a(int i6, int i7, int i8) {
        return com.google.android.gms.internal.mlkit_vision_barcode_bundled.U.r(i6) + i7 + i8;
    }

    public static int b(int i6, int i7, int i8, int i9) {
        return com.google.android.gms.internal.mlkit_vision_barcode_bundled.U.r(i6) + i7 + i8 + i9;
    }

    public static A3.c c(int i6, EnumC0334s0 enumC0334s0, io.sentry.internal.debugmeta.b bVar) {
        Map unmodifiableMap;
        C0315q0 c0315q0 = new C0315q0(i6, enumC0334s0);
        if (((HashMap) bVar.f9934M) == null) {
            bVar.f9934M = new HashMap();
        }
        ((HashMap) bVar.f9934M).put(InterfaceC0344t0.class, c0315q0);
        String str = (String) bVar.f9933L;
        if (((HashMap) bVar.f9934M) == null) {
            unmodifiableMap = Collections.EMPTY_MAP;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new HashMap((HashMap) bVar.f9934M));
        }
        return new A3.c(str, unmodifiableMap);
    }

    public static H.K0 d(N0 n02, H.L0 l02, H.K0 k02, ArrayList arrayList, H.K0 k03) {
        k02.a(P0.a(n02, l02));
        arrayList.add(k03);
        return new H.K0();
    }

    public static H.K0 e(ArrayList arrayList, H.K0 k02) {
        arrayList.add(k02);
        return new H.K0();
    }

    public static ClassCastException f(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException g(ArrayList arrayList, int i6) {
        arrayList.get(i6).getClass();
        return new ClassCastException();
    }

    public static String h(int i6, int i7, String str, String str2) {
        return str + i6 + str2 + i7;
    }

    public static String i(int i6, String str) {
        return str + i6;
    }

    public static /* synthetic */ String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " ");
            }
        }
        return sb.toString();
    }

    public static String k(String str, int i6, String str2) {
        return str + i6 + str2;
    }

    public static String l(String str, String str2) {
        return str + str2;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String n(StringBuilder sb, int i6, String str) {
        sb.append(i6);
        sb.append(str);
        return sb.toString();
    }

    public static String o(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder p(String str, int i6, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i6);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static HashMap r(Class cls, D3.a aVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, aVar);
        return hashMap;
    }

    public static HashMap s(Class cls, C0315q0 c0315q0) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c0315q0);
        return hashMap;
    }

    public static HashMap t(Class cls, C0426a c0426a) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c0426a);
        return hashMap;
    }

    public static Map u(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static void v(N0 n02, H.L0 l02, H.K0 k02, N0 n03, H.L0 l03) {
        k02.a(P0.a(n02, l02));
        k02.a(P0.a(n03, l03));
    }

    public static /* synthetic */ void w(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z3 = false;
                while (!isTerminated) {
                    try {
                        isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z3) {
                            executorService.shutdownNow();
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    Thread.currentThread().interrupt();
                    return;
                }
                return;
            }
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
        } else if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
        } else {
            if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public static /* synthetic */ void x(Object obj) {
        if (obj == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public static void y(HashMap hashMap) {
        Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static void z(ConcurrentHashMap concurrentHashMap, String str, ObjectWriter objectWriter, String str2, ILogger iLogger) {
        Object obj = concurrentHashMap.get(str);
        objectWriter.H(str2);
        objectWriter.v(iLogger, obj);
    }
}
