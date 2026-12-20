package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2397v;
import com.google.common.collect.C2385i;
import com.google.common.collect.MapMaker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public class CycleDetectingLockFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f20986a;

    public enum Policies implements d {
        THROW { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.1
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(e eVar) {
                throw eVar;
            }
        },
        WARN { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.2
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(e eVar) {
                CycleDetectingLockFactory.f20986a.log(Level.SEVERE, "Detected potential deadlock", (Throwable) eVar);
            }
        },
        DISABLED { // from class: com.google.common.util.concurrent.CycleDetectingLockFactory.Policies.3
            @Override // com.google.common.util.concurrent.CycleDetectingLockFactory.Policies
            public void handlePotentialDeadlock(e eVar) {
            }
        };

        /* synthetic */ Policies(a aVar) {
            this();
        }

        public abstract /* synthetic */ void handlePotentialDeadlock(e eVar);
    }

    public class a extends ThreadLocal<ArrayList<c>> {
        @Override // java.lang.ThreadLocal
        public final ArrayList<c> initialValue() {
            C2385i.b(3, "initialArraySize");
            return new ArrayList<>(3);
        }
    }

    public static class b extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final StackTraceElement[] f20987a = new StackTraceElement[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final AbstractC2397v<String> f20988b = AbstractC2397v.p(3, CycleDetectingLockFactory.class.getName(), b.class.getName(), c.class.getName());

        /* JADX WARN: Illegal instructions before constructor call */
        public b(c cVar, c cVar2) {
            String str = cVar.f20989a;
            String str2 = cVar2.f20989a;
            super(androidx.camera.camera2.pipe.internal.j.k(p183l7.i.e(p183l7.i.e(4, str), str2), str, " -> ", str2));
            StackTraceElement[] stackTrace = getStackTrace();
            int length = stackTrace.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (f.class.getName().equals(stackTrace[i10].getClassName())) {
                    setStackTrace(f20987a);
                    return;
                }
                if (!f20988b.contains(stackTrace[i10].getClassName())) {
                    setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10, length));
                    return;
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f20989a;

        public c(String str) {
            MapMaker mapMaker = new MapMaker();
            mapMaker.d();
            mapMaker.c();
            MapMaker mapMaker2 = new MapMaker();
            mapMaker2.d();
            mapMaker2.c();
            str.getClass();
            this.f20989a = str;
        }
    }

    public interface d {
    }

    public static final class e extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f20990c;

        private e(c cVar, c cVar2, b bVar) {
            super(cVar, cVar2);
            this.f20990c = bVar;
            initCause(bVar);
        }

        public /* synthetic */ e(c cVar, c cVar2, b bVar, a aVar) {
            this(cVar, cVar2, bVar);
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb2 = new StringBuilder(message);
            for (Throwable cause = this.f20990c; cause != null; cause = cause.getCause()) {
                sb2.append(", ");
                sb2.append(cause.getMessage());
            }
            return sb2.toString();
        }
    }

    public static final class f<E extends Enum<E>> extends CycleDetectingLockFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<E, c> f20991b;

        public f(d dVar, Map<E, c> map) {
            super(dVar, null);
            this.f20991b = map;
        }
    }

    static {
        MapMaker mapMaker = new MapMaker();
        mapMaker.d();
        mapMaker.c();
        f20986a = Logger.getLogger(CycleDetectingLockFactory.class.getName());
        new a();
    }

    private CycleDetectingLockFactory(d dVar) {
        dVar.getClass();
    }

    public /* synthetic */ CycleDetectingLockFactory(d dVar, a aVar) {
        this(dVar);
    }
}
