package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class CacheRetrievalResult {
    public static final Companion Companion = new Companion(null);
    private final CacheRetrievalError error;
    private final List<String> paths;
    private final CacheRetrievalType type;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CacheRetrievalResult fromList(List<? extends Object> list) {
            CacheRetrievalType cacheRetrievalType = (CacheRetrievalType) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.CacheRetrievalType");
            CacheRetrievalError cacheRetrievalError = (CacheRetrievalError) list.get(1);
            Object obj = list.get(2);
            l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new CacheRetrievalResult(cacheRetrievalType, cacheRetrievalError, (List) obj);
        }

        private Companion() {
        }
    }

    public CacheRetrievalResult(CacheRetrievalType type, CacheRetrievalError cacheRetrievalError, List<String> paths) {
        l.f(type, "type");
        l.f(paths, "paths");
        this.type = type;
        this.error = cacheRetrievalError;
        this.paths = paths;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CacheRetrievalResult copy$default(CacheRetrievalResult cacheRetrievalResult, CacheRetrievalType cacheRetrievalType, CacheRetrievalError cacheRetrievalError, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            cacheRetrievalType = cacheRetrievalResult.type;
        }
        if ((i5 & 2) != 0) {
            cacheRetrievalError = cacheRetrievalResult.error;
        }
        if ((i5 & 4) != 0) {
            list = cacheRetrievalResult.paths;
        }
        return cacheRetrievalResult.copy(cacheRetrievalType, cacheRetrievalError, list);
    }

    public final CacheRetrievalType component1() {
        return this.type;
    }

    public final CacheRetrievalError component2() {
        return this.error;
    }

    public final List<String> component3() {
        return this.paths;
    }

    public final CacheRetrievalResult copy(CacheRetrievalType type, CacheRetrievalError cacheRetrievalError, List<String> paths) {
        l.f(type, "type");
        l.f(paths, "paths");
        return new CacheRetrievalResult(type, cacheRetrievalError, paths);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(CacheRetrievalResult.class)) {
            if (this == obj) {
                return true;
            }
            CacheRetrievalResult cacheRetrievalResult = (CacheRetrievalResult) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.type, cacheRetrievalResult.type) && messagesPigeonUtils.deepEquals(this.error, cacheRetrievalResult.error) && messagesPigeonUtils.deepEquals(this.paths, cacheRetrievalResult.paths)) {
                return true;
            }
        }
        return false;
    }

    public final CacheRetrievalError getError() {
        return this.error;
    }

    public final List<String> getPaths() {
        return this.paths;
    }

    public final CacheRetrievalType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = CacheRetrievalResult.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.type)) * 31) + messagesPigeonUtils.deepHash(this.error)) * 31) + messagesPigeonUtils.deepHash(this.paths);
    }

    public final List<Object> toList() {
        return G4.l.f(this.type, this.error, this.paths);
    }

    public String toString() {
        return "CacheRetrievalResult(type=" + this.type + ", error=" + this.error + ", paths=" + this.paths + ")";
    }

    public /* synthetic */ CacheRetrievalResult(CacheRetrievalType cacheRetrievalType, CacheRetrievalError cacheRetrievalError, List list, int i5, kotlin.jvm.internal.f fVar) {
        this(cacheRetrievalType, (i5 & 2) != 0 ? null : cacheRetrievalError, list);
    }
}
