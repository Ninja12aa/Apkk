package j$.util.stream;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* renamed from: j$.util.stream.m, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1281m {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11217a = 0;

    static {
        EnumC1266j enumC1266j = EnumC1266j.CONCURRENT;
        EnumC1266j enumC1266j2 = EnumC1266j.UNORDERED;
        EnumC1266j enumC1266j3 = EnumC1266j.IDENTITY_FINISH;
        Collections.unmodifiableSet(EnumSet.of(enumC1266j, enumC1266j2, enumC1266j3));
        Collections.unmodifiableSet(EnumSet.of(enumC1266j, enumC1266j2));
        Collections.unmodifiableSet(EnumSet.of(enumC1266j3));
        Collections.unmodifiableSet(EnumSet.of(enumC1266j2, enumC1266j3));
        Set set = Collections.EMPTY_SET;
        Collections.unmodifiableSet(EnumSet.of(enumC1266j2));
    }

    public static void a(double[] dArr, double d6) {
        double d7 = d6 - dArr[1];
        double d8 = dArr[0];
        double d9 = d8 + d7;
        dArr[1] = (d9 - d8) - d7;
        dArr[0] = d9;
    }
}
