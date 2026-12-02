package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UShort implements Comparable {
    public static final Companion Companion = new Companion(null);
    private final short data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m493boximpl(short s) {
        return new UShort(s);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static short m494constructorimpl(short s) {
        return s;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m495equalsimpl(short s, Object obj) {
        return (obj instanceof UShort) && s == ((UShort) obj).m498unboximpl();
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m496hashCodeimpl(short s) {
        return s;
    }

    public boolean equals(Object obj) {
        return m495equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m496hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m498unboximpl() {
        return this.data;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.compare(m498unboximpl() & 65535, ((UShort) obj).m498unboximpl() & 65535);
    }

    private /* synthetic */ UShort(short s) {
        this.data = s;
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m497toStringimpl(short s) {
        return String.valueOf(s & 65535);
    }

    public String toString() {
        return m497toStringimpl(this.data);
    }
}
