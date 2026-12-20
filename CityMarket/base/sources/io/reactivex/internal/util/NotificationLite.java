package io.reactivex.internal.util;

import Fc.q;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public enum NotificationLite {
    COMPLETE;

    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Gc.b f30464a;

        public a(Gc.b bVar) {
            this.f30464a = bVar;
        }

        public final String toString() {
            return "NotificationLite.Disposable[" + this.f30464a + "]";
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f30465a;

        public b(Throwable th) {
            this.f30465a = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return io.reactivex.internal.functions.a.a(this.f30465a, ((b) obj).f30465a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f30465a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f30465a + "]";
        }
    }

    public static final class c implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ue.c f30466a;

        public c(Ue.c cVar) {
            this.f30466a = cVar;
        }

        public final String toString() {
            return "NotificationLite.Subscription[" + this.f30466a + "]";
        }
    }

    public static <T> boolean accept(Object obj, q<? super T> qVar) {
        if (obj == COMPLETE) {
            qVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            qVar.onError(((b) obj).f30465a);
            return true;
        }
        qVar.onNext(obj);
        return false;
    }

    public static <T> boolean accept(Object obj, Ue.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            bVar.onError(((b) obj).f30465a);
            return true;
        }
        bVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, q<? super T> qVar) {
        if (obj == COMPLETE) {
            qVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            qVar.onError(((b) obj).f30465a);
            return true;
        }
        if (obj instanceof a) {
            qVar.onSubscribe(((a) obj).f30464a);
            return false;
        }
        qVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, Ue.b<? super T> bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            bVar.onError(((b) obj).f30465a);
            return true;
        }
        if (obj instanceof c) {
            bVar.onSubscribe(((c) obj).f30466a);
            return false;
        }
        bVar.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(Gc.b bVar) {
        return new a(bVar);
    }

    public static Object error(Throwable th) {
        return new b(th);
    }

    public static Gc.b getDisposable(Object obj) {
        return ((a) obj).f30464a;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).f30465a;
    }

    public static Ue.c getSubscription(Object obj) {
        return ((c) obj).f30466a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static <T> Object next(T t10) {
        return t10;
    }

    public static Object subscription(Ue.c cVar) {
        return new c(cVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
