package io.flutter.plugins.imagepicker;

import java.util.List;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class CacheRetrievalError {
    public static final Companion Companion = new Companion(null);
    private final String code;
    private final String message;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final CacheRetrievalError fromList(List<? extends Object> list) {
            return new CacheRetrievalError((String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String"), (String) list.get(1));
        }

        private Companion() {
        }
    }

    public CacheRetrievalError(String code, String str) {
        l.f(code, "code");
        this.code = code;
        this.message = str;
    }

    public static /* synthetic */ CacheRetrievalError copy$default(CacheRetrievalError cacheRetrievalError, String str, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = cacheRetrievalError.code;
        }
        if ((i5 & 2) != 0) {
            str2 = cacheRetrievalError.message;
        }
        return cacheRetrievalError.copy(str, str2);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final CacheRetrievalError copy(String code, String str) {
        l.f(code, "code");
        return new CacheRetrievalError(code, str);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(CacheRetrievalError.class)) {
            if (this == obj) {
                return true;
            }
            CacheRetrievalError cacheRetrievalError = (CacheRetrievalError) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.code, cacheRetrievalError.code) && messagesPigeonUtils.deepEquals(this.message, cacheRetrievalError.message)) {
                return true;
            }
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode = CacheRetrievalError.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.code)) * 31) + messagesPigeonUtils.deepHash(this.message);
    }

    public final List<Object> toList() {
        return G4.l.f(this.code, this.message);
    }

    public String toString() {
        return AbstractC1781v.e("CacheRetrievalError(code=", this.code, ", message=", this.message, ")");
    }

    public /* synthetic */ CacheRetrievalError(String str, String str2, int i5, kotlin.jvm.internal.f fVar) {
        this(str, (i5 & 2) != 0 ? null : str2);
    }
}
