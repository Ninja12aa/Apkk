package L7;

import android.content.Context;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;

/* JADX INFO: compiled from: HeartBeatInfoStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0.f.a<Long> f4566b = T0.h.b("fire-global");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final T0.f.a<Long> f4567c = T0.h.b("fire-count");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T0.f.a<String> f4568d = T0.h.c("last-used-date");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D7.g f4569a;

    public k(D7.g gVar) {
        this.f4569a = gVar;
    }

    public k(Context context, String str) {
        this.f4569a = new D7.g(context, B.l.k("FirebaseHeartBeat", str));
    }

    public static String b(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static T0.f.a c(T0.b bVar, String str) {
        for (Map.Entry<T0.f.a<?>, Object> entry : bVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return T0.h.d(entry.getKey().f7915a);
                    }
                }
            }
        }
        return null;
    }

    public static void d(T0.b bVar, String str) {
        T0.f.a<?> key = c(bVar, str);
        if (key == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) D7.h.a(bVar, key, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            bVar.d(key);
        } else {
            Intrinsics.checkNotNullParameter(key, "key");
            bVar.f(key, hashSet);
        }
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            D7.g gVar = this.f4569a;
            gVar.getClass();
            for (Map.Entry entry : ((Map) C3279g.g(EmptyCoroutineContext.f31215a, new D7.d(gVar, null))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new a(((T0.f.a) entry.getKey()).f7915a, new ArrayList(hashSet)));
                    }
                }
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f4569a.a(new Function1() { // from class: L7.i
                    @Override // p174kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        ((T0.b) obj).e(k.f4566b, Long.valueOf(jCurrentTimeMillis));
                        return null;
                    }
                });
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized boolean e(T0.f.a<Long> key, long j10) {
        if (b(((Long) this.f4569a.b(key, -1L)).longValue()).equals(b(j10))) {
            return false;
        }
        D7.g gVar = this.f4569a;
        Long lValueOf = Long.valueOf(j10);
        gVar.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return true;
    }
}
