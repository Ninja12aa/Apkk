package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformPoint {
    public static final Companion Companion = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    private final long f10132x;

    /* renamed from: y, reason: collision with root package name */
    private final long f10133y;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformPoint fromList(List<? extends Object> list) {
            long longValue = ((Long) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Long")).longValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformPoint(longValue, ((Long) obj).longValue());
        }

        private Companion() {
        }
    }

    public PlatformPoint(long j, long j6) {
        this.f10132x = j;
        this.f10133y = j6;
    }

    public static /* synthetic */ PlatformPoint copy$default(PlatformPoint platformPoint, long j, long j6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j = platformPoint.f10132x;
        }
        if ((i5 & 2) != 0) {
            j6 = platformPoint.f10133y;
        }
        return platformPoint.copy(j, j6);
    }

    public final long component1() {
        return this.f10132x;
    }

    public final long component2() {
        return this.f10133y;
    }

    public final PlatformPoint copy(long j, long j6) {
        return new PlatformPoint(j, j6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformPoint.class)) {
            if (this == obj) {
                return true;
            }
            PlatformPoint platformPoint = (PlatformPoint) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.f10132x), Long.valueOf(platformPoint.f10132x)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.f10133y), Long.valueOf(platformPoint.f10133y))) {
                return true;
            }
        }
        return false;
    }

    public final long getX() {
        return this.f10132x;
    }

    public final long getY() {
        return this.f10133y;
    }

    public int hashCode() {
        int hashCode = PlatformPoint.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.f10132x))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.f10133y));
    }

    public final List<Object> toList() {
        return G4.l.f(Long.valueOf(this.f10132x), Long.valueOf(this.f10133y));
    }

    public String toString() {
        long j = this.f10132x;
        long j6 = this.f10133y;
        StringBuilder sb = new StringBuilder("PlatformPoint(x=");
        sb.append(j);
        sb.append(", y=");
        return android.support.v4.media.session.a.o(sb, j6, ")");
    }
}
