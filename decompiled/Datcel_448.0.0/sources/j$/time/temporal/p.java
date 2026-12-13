package j$.time.temporal;

import j$.time.format.y;
import java.util.HashMap;

/* loaded from: classes2.dex */
public interface p {
    t C();

    t K(TemporalAccessor temporalAccessor);

    boolean V();

    boolean Y(TemporalAccessor temporalAccessor);

    Temporal q(Temporal temporal, long j9);

    long s(TemporalAccessor temporalAccessor);

    default TemporalAccessor U(HashMap hashMap, TemporalAccessor temporalAccessor, y yVar) {
        return null;
    }
}
