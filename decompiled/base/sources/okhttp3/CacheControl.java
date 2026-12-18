package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;

/* compiled from: CacheControl.kt */
/* loaded from: classes2.dex */
public final class CacheControl {
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;
    public static final Companion Companion = new Companion(null);
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    public /* synthetic */ CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }

    public static final CacheControl parse(Headers headers) {
        return Companion.parse(headers);
    }

    private CacheControl(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPrivate = z3;
        this.isPublic = z4;
        this.mustRevalidate = z5;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z6;
        this.noTransform = z7;
        this.immutable = z8;
        this.headerValue = str;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.noCache) {
            sb.append("no-cache, ");
        }
        if (this.noStore) {
            sb.append("no-store, ");
        }
        if (this.maxAgeSeconds != -1) {
            sb.append("max-age=");
            sb.append(this.maxAgeSeconds);
            sb.append(", ");
        }
        if (this.sMaxAgeSeconds != -1) {
            sb.append("s-maxage=");
            sb.append(this.sMaxAgeSeconds);
            sb.append(", ");
        }
        if (this.isPrivate) {
            sb.append("private, ");
        }
        if (this.isPublic) {
            sb.append("public, ");
        }
        if (this.mustRevalidate) {
            sb.append("must-revalidate, ");
        }
        if (this.maxStaleSeconds != -1) {
            sb.append("max-stale=");
            sb.append(this.maxStaleSeconds);
            sb.append(", ");
        }
        if (this.minFreshSeconds != -1) {
            sb.append("min-fresh=");
            sb.append(this.minFreshSeconds);
            sb.append(", ");
        }
        if (this.onlyIfCached) {
            sb.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb.append("no-transform, ");
        }
        if (this.immutable) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = sb2;
        return sb2;
    }

    /* compiled from: CacheControl.kt */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j) {
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        public final Builder maxStale(int i, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i < 0) {
                throw new IllegalArgumentException(("maxStale < 0: " + i).toString());
            }
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }

        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }

        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }
    }

    /* compiled from: CacheControl.kt */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00e6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final CacheControl parse(Headers headers) {
            int i;
            int i2;
            String str;
            int i3;
            String str2;
            Headers headers2 = headers;
            Intrinsics.checkNotNullParameter(headers2, "headers");
            int size = headers2.size();
            boolean z = true;
            boolean z2 = true;
            int i4 = 0;
            String str3 = null;
            boolean z3 = false;
            boolean z4 = false;
            int i5 = -1;
            int i6 = -1;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            int i7 = -1;
            int i8 = -1;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            while (i4 < size) {
                String name = headers2.name(i4);
                String value = headers2.value(i4);
                if (StringsKt.equals(name, "Cache-Control", z)) {
                    if (str3 == null) {
                        str3 = value;
                        i = 0;
                        while (i < value.length()) {
                            int indexOfElement = indexOfElement(value, "=,;", i);
                            String substring = value.substring(i, indexOfElement);
                            boolean z11 = z;
                            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String obj = StringsKt.trim(substring).toString();
                            if (indexOfElement != value.length()) {
                                i2 = size;
                                if (value.charAt(indexOfElement) != ',' && value.charAt(indexOfElement) != ';') {
                                    int indexOfNonWhitespace = Util.indexOfNonWhitespace(value, indexOfElement + 1);
                                    if (indexOfNonWhitespace < value.length() && value.charAt(indexOfNonWhitespace) == '\"') {
                                        int i9 = indexOfNonWhitespace + 1;
                                        String str4 = value;
                                        int indexOf$default = StringsKt.indexOf$default((CharSequence) str4, '\"', i9, false, 4, (Object) null);
                                        str = str4;
                                        String substring2 = str.substring(i9, indexOf$default);
                                        Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                        i3 = indexOf$default + 1;
                                        str2 = substring2;
                                    } else {
                                        str = value;
                                        i3 = indexOfElement(str, ",;", indexOfNonWhitespace);
                                        String substring3 = str.substring(indexOfNonWhitespace, i3);
                                        Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                        str2 = StringsKt.trim(substring3).toString();
                                    }
                                    if (!StringsKt.equals("no-cache", obj, z11)) {
                                        i = i3;
                                        z = z11;
                                        z3 = z;
                                    } else if (StringsKt.equals("no-store", obj, z11)) {
                                        i = i3;
                                        z = z11;
                                        z4 = z;
                                    } else {
                                        if (StringsKt.equals("max-age", obj, z11)) {
                                            i5 = Util.toNonNegativeInt(str2, -1);
                                        } else if (StringsKt.equals("s-maxage", obj, z11)) {
                                            i6 = Util.toNonNegativeInt(str2, -1);
                                        } else if (StringsKt.equals("private", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z5 = z;
                                        } else if (StringsKt.equals("public", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z6 = z;
                                        } else if (StringsKt.equals("must-revalidate", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z7 = z;
                                        } else if (StringsKt.equals("max-stale", obj, z11)) {
                                            i7 = Util.toNonNegativeInt(str2, Integer.MAX_VALUE);
                                        } else if (StringsKt.equals("min-fresh", obj, z11)) {
                                            i8 = Util.toNonNegativeInt(str2, -1);
                                        } else if (StringsKt.equals("only-if-cached", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z8 = z;
                                        } else if (StringsKt.equals("no-transform", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z9 = z;
                                        } else if (StringsKt.equals("immutable", obj, z11)) {
                                            i = i3;
                                            z = z11;
                                            z10 = z;
                                        }
                                        i = i3;
                                        z = z11;
                                    }
                                    value = str;
                                    size = i2;
                                }
                            } else {
                                i2 = size;
                            }
                            str = value;
                            i3 = indexOfElement + 1;
                            str2 = null;
                            if (!StringsKt.equals("no-cache", obj, z11)) {
                            }
                            value = str;
                            size = i2;
                        }
                        i4++;
                        headers2 = headers;
                        z = z;
                        size = size;
                    }
                } else if (!StringsKt.equals(name, "Pragma", z)) {
                    i4++;
                    headers2 = headers;
                    z = z;
                    size = size;
                }
                z2 = false;
                i = 0;
                while (i < value.length()) {
                }
                i4++;
                headers2 = headers;
                z = z;
                size = size;
            }
            return new CacheControl(z3, z4, i5, i6, z5, z6, z7, i7, i8, z8, z9, z10, !z2 ? null : str3, null);
        }

        private final int indexOfElement(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                if (StringsKt.contains$default((CharSequence) str2, str.charAt(i), false, 2, (Object) null)) {
                    return i;
                }
                i++;
            }
            return str.length();
        }
    }
}
