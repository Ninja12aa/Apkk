package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes2.dex */
public final class UInt implements Comparable {
    public static final Companion Companion = new Companion(null);
    private final int data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m449boximpl(int i) {
        return new UInt(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m450constructorimpl(int i) {
        return i;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m451equalsimpl(int i, Object obj) {
        return (obj instanceof UInt) && i == ((UInt) obj).m454unboximpl();
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m452hashCodeimpl(int i) {
        return i;
    }

    public boolean equals(Object obj) {
        return m451equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m452hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m454unboximpl() {
        return this.data;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return UnsignedKt.uintCompare(m454unboximpl(), ((UInt) obj).m454unboximpl());
    }

    private /* synthetic */ UInt(int i) {
        this.data = i;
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
    public static String m453toStringimpl(int i) {
        return String.valueOf(i & 4294967295L);
    }

    public String toString() {
        return m453toStringimpl(this.data);
    }
}
