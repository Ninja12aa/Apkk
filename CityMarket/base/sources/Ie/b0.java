package Ie;

import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.BooleanCompanionObject;
import p174kotlin.jvm.internal.ByteCompanionObject;
import p174kotlin.jvm.internal.CharCompanionObject;
import p174kotlin.jvm.internal.DoubleCompanionObject;
import p174kotlin.jvm.internal.FloatCompanionObject;
import p174kotlin.jvm.internal.IntCompanionObject;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.LongCompanionObject;
import p174kotlin.jvm.internal.ShortCompanionObject;
import p174kotlin.jvm.internal.StringCompanionObject;
import p174kotlin.time.Duration;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p013ad.d f3298a;

    static {
        p013ad.d builder = new p013ad.d();
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        builder.put(k10.b(String.class), Fe.a.b(StringCompanionObject.f31225a));
        p174kotlin.reflect.c cVarB = k10.b(Character.TYPE);
        Intrinsics.checkNotNullParameter(CharCompanionObject.f31250a, "<this>");
        builder.put(cVarB, C0672o.f3333a);
        builder.put(k10.b(char[].class), C0671n.f3331c);
        p174kotlin.reflect.c cVarB2 = k10.b(Double.TYPE);
        Intrinsics.checkNotNullParameter(DoubleCompanionObject.f31255a, "<this>");
        builder.put(cVarB2, C0676t.f3348a);
        builder.put(k10.b(double[].class), C0675s.f3345c);
        p174kotlin.reflect.c cVarB3 = k10.b(Float.TYPE);
        Intrinsics.checkNotNullParameter(FloatCompanionObject.f31256a, "<this>");
        builder.put(cVarB3, C0681y.f3367a);
        builder.put(k10.b(float[].class), C0680x.f3366c);
        p174kotlin.reflect.c cVarB4 = k10.b(Long.TYPE);
        Intrinsics.checkNotNullParameter(LongCompanionObject.f31258a, "<this>");
        builder.put(cVarB4, L.f3262a);
        builder.put(k10.b(long[].class), K.f3261c);
        p174kotlin.reflect.c cVarB5 = k10.b(ULong.class);
        Intrinsics.checkNotNullParameter(ULong.f10373b, "<this>");
        builder.put(cVarB5, r0.f3343a);
        p174kotlin.reflect.c cVarB6 = k10.b(Integer.TYPE);
        Intrinsics.checkNotNullParameter(IntCompanionObject.f31257a, "<this>");
        builder.put(cVarB6, F.f3254a);
        builder.put(k10.b(int[].class), E.f3253c);
        p174kotlin.reflect.c cVarB7 = k10.b(UInt.class);
        Intrinsics.checkNotNullParameter(UInt.f10368b, "<this>");
        builder.put(cVarB7, o0.f3335a);
        p174kotlin.reflect.c cVarB8 = k10.b(Short.TYPE);
        Intrinsics.checkNotNullParameter(ShortCompanionObject.f31223a, "<this>");
        builder.put(cVarB8, g0.f3309a);
        builder.put(k10.b(short[].class), f0.f3307c);
        p174kotlin.reflect.c cVarB9 = k10.b(UShort.class);
        Intrinsics.checkNotNullParameter(UShort.f10328b, "<this>");
        builder.put(cVarB9, u0.f3353a);
        p174kotlin.reflect.c cVarB10 = k10.b(Byte.TYPE);
        Intrinsics.checkNotNullParameter(ByteCompanionObject.f31248a, "<this>");
        builder.put(cVarB10, C0668k.f3322a);
        builder.put(k10.b(byte[].class), C0667j.f3319c);
        p174kotlin.reflect.c cVarB11 = k10.b(UByte.class);
        Intrinsics.checkNotNullParameter(UByte.f10363b, "<this>");
        builder.put(cVarB11, l0.f3325a);
        p174kotlin.reflect.c cVarB12 = k10.b(Boolean.TYPE);
        Intrinsics.checkNotNullParameter(BooleanCompanionObject.f31247a, "<this>");
        builder.put(cVarB12, C0665h.f3311a);
        builder.put(k10.b(boolean[].class), C0664g.f3308c);
        p174kotlin.reflect.c cVarB13 = k10.b(Unit.class);
        Intrinsics.checkNotNullParameter(Unit.f31176a, "<this>");
        builder.put(cVarB13, v0.f3360b);
        builder.put(k10.b(Void.class), Q.f3273a);
        try {
            p174kotlin.reflect.c cVarB14 = k10.b(Duration.class);
            Intrinsics.checkNotNullParameter(Duration.f32970b, "<this>");
            builder.put(cVarB14, C0677u.f3351a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            builder.put(p174kotlin.jvm.internal.J.f31221a.b(ULongArray.class), q0.f3340c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            builder.put(p174kotlin.jvm.internal.J.f31221a.b(UIntArray.class), n0.f3332c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            builder.put(p174kotlin.jvm.internal.J.f31221a.b(UShortArray.class), t0.f3350c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            builder.put(p174kotlin.jvm.internal.J.f31221a.b(UByteArray.class), k0.f3324c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            p174kotlin.reflect.c cVarB15 = p174kotlin.jvm.internal.J.f31221a.b(p284re.a.class);
            Intrinsics.checkNotNullParameter(p284re.a.f35701c, "<this>");
            builder.put(cVarB15, w0.f3364a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        f3298a = builder.c();
    }
}
