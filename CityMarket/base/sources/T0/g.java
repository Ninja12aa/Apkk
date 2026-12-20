package T0;

import P0.C0984d;
import P0.n0;
import P0.z0;
import androidx.datastore.preferences.PreferencesProto$Value;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.AbstractC1447i;
import androidx.datastore.preferences.protobuf.AbstractC1450l;
import androidx.datastore.preferences.protobuf.C1463z;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreferencesFileSerializer.jvmAndroid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LT0/g;", "LP0/n0;", "LT0/f;", "<init>", "()V", "datastore-preferences-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class g implements n0<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final g f7918a = new g();

    /* JADX INFO: compiled from: PreferencesFileSerializer.jvmAndroid.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7919a;

        static {
            int[] iArr = new int[PreferencesProto$Value.ValueCase.values().length];
            try {
                iArr[PreferencesProto$Value.ValueCase.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PreferencesProto$Value.ValueCase.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f7919a = iArr;
        }
    }

    private g() {
    }

    @Override // P0.n0
    public final f a() {
        return new b(null, true, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P0.n0
    @Nullable
    public final Object b(@NotNull FileInputStream input) throws C0984d {
        Object obj;
        S0.d.f6727a.getClass();
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            S0.f fVarA = S0.f.A(input);
            Intrinsics.checkNotNullExpressionValue(fVarA, "{\n                Prefer…From(input)\n            }");
            f.b[] pairs = new f.b[0];
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            b bVar = new b(null, false, 1, null);
            f.b[] pairs2 = (f.b[]) Arrays.copyOf(pairs, 0);
            Intrinsics.checkNotNullParameter(pairs2, "pairs");
            bVar.c();
            for (f.b bVar2 : pairs2) {
                bVar.f(bVar2.f7916a, bVar2.f7917b);
            }
            Map<String, PreferencesProto$Value> mapY = fVarA.y();
            Intrinsics.checkNotNullExpressionValue(mapY, "preferencesProto.preferencesMap");
            for (Map.Entry<String, PreferencesProto$Value> entry : mapY.entrySet()) {
                String name = entry.getKey();
                PreferencesProto$Value value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Intrinsics.checkNotNullExpressionValue(value, "value");
                f7918a.getClass();
                PreferencesProto$Value.ValueCase valueCaseO = value.O();
                switch (valueCaseO == null ? -1 : a.f7919a[valueCaseO.ordinal()]) {
                    case -1:
                        throw new C0984d("Value case is null.", null, 2, null);
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        f.a<?> key = h.a(name);
                        Object objValueOf = Boolean.valueOf(value.F());
                        Intrinsics.checkNotNullParameter(key, "key");
                        bVar.f(key, objValueOf);
                        break;
                    case 2:
                        Intrinsics.checkNotNullParameter(name, "name");
                        f.a<?> key2 = new f.a<>(name);
                        Object objValueOf2 = Float.valueOf(value.J());
                        Intrinsics.checkNotNullParameter(key2, "key");
                        bVar.f(key2, objValueOf2);
                        break;
                    case 3:
                        Intrinsics.checkNotNullParameter(name, "name");
                        f.a<?> key3 = new f.a<>(name);
                        Object objValueOf3 = Double.valueOf(value.I());
                        Intrinsics.checkNotNullParameter(key3, "key");
                        bVar.f(key3, objValueOf3);
                        break;
                    case 4:
                        Intrinsics.checkNotNullParameter(name, "name");
                        f.a<?> key4 = new f.a<>(name);
                        Object objValueOf4 = Integer.valueOf(value.K());
                        Intrinsics.checkNotNullParameter(key4, "key");
                        bVar.f(key4, objValueOf4);
                        break;
                    case 5:
                        f.a<?> key5 = h.b(name);
                        Object objValueOf5 = Long.valueOf(value.L());
                        Intrinsics.checkNotNullParameter(key5, "key");
                        bVar.f(key5, objValueOf5);
                        break;
                    case 6:
                        f.a<?> key6 = h.c(name);
                        Object objM = value.M();
                        Intrinsics.checkNotNullExpressionValue(objM, "value.string");
                        Intrinsics.checkNotNullParameter(key6, "key");
                        bVar.f(key6, objM);
                        break;
                    case 7:
                        f.a<?> key7 = h.d(name);
                        C1463z.d dVarZ = value.N().z();
                        Intrinsics.checkNotNullExpressionValue(dVarZ, "value.stringSet.stringsList");
                        Object objL0 = CollectionsKt.l0(dVarZ);
                        Intrinsics.checkNotNullParameter(key7, "key");
                        bVar.f(key7, objL0);
                        break;
                    case 8:
                        Intrinsics.checkNotNullParameter(name, "name");
                        f.a<?> key8 = new f.a<>(name);
                        AbstractC1447i abstractC1447iG = value.G();
                        int size = abstractC1447iG.size();
                        if (size == 0) {
                            obj = C1463z.f14838b;
                        } else {
                            byte[] bArr = new byte[size];
                            abstractC1447iG.e(size, bArr);
                            obj = bArr;
                        }
                        Intrinsics.checkNotNullExpressionValue(obj, "value.bytes.toByteArray()");
                        Intrinsics.checkNotNullParameter(key8, "key");
                        bVar.f(key8, obj);
                        break;
                    case 9:
                        throw new C0984d("Value not set.", null, 2, null);
                }
            }
            return new b(I.q(bVar.a()), true);
        } catch (A e10) {
            throw new C0984d("Unable to parse preferences proto.", e10);
        }
    }

    @Override // P0.n0
    public final Unit c(Object obj, z0 z0Var) throws IOException {
        PreferencesProto$Value preferencesProto$ValueM;
        Map<f.a<?>, Object> mapA = ((f) obj).a();
        S0.f.a aVarZ = S0.f.z();
        for (Map.Entry<f.a<?>, Object> entry : mapA.entrySet()) {
            f.a<?> key = entry.getKey();
            Object value = entry.getValue();
            String str = key.f7915a;
            if (value instanceof Boolean) {
                PreferencesProto$Value.a aVarP = PreferencesProto$Value.P();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                aVarP.o();
                PreferencesProto$Value.C((PreferencesProto$Value) aVarP.f14637b, zBooleanValue);
                preferencesProto$ValueM = aVarP.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setBoolean(value).build()");
            } else if (value instanceof Float) {
                PreferencesProto$Value.a aVarP2 = PreferencesProto$Value.P();
                float fFloatValue = ((Number) value).floatValue();
                aVarP2.o();
                PreferencesProto$Value.D((PreferencesProto$Value) aVarP2.f14637b, fFloatValue);
                preferencesProto$ValueM = aVarP2.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setFloat(value).build()");
            } else if (value instanceof Double) {
                PreferencesProto$Value.a aVarP3 = PreferencesProto$Value.P();
                double dDoubleValue = ((Number) value).doubleValue();
                aVarP3.o();
                PreferencesProto$Value.z((PreferencesProto$Value) aVarP3.f14637b, dDoubleValue);
                preferencesProto$ValueM = aVarP3.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setDouble(value).build()");
            } else if (value instanceof Integer) {
                PreferencesProto$Value.a aVarP4 = PreferencesProto$Value.P();
                int iIntValue = ((Number) value).intValue();
                aVarP4.o();
                PreferencesProto$Value.E((PreferencesProto$Value) aVarP4.f14637b, iIntValue);
                preferencesProto$ValueM = aVarP4.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setInteger(value).build()");
            } else if (value instanceof Long) {
                PreferencesProto$Value.a aVarP5 = PreferencesProto$Value.P();
                long jLongValue = ((Number) value).longValue();
                aVarP5.o();
                PreferencesProto$Value.w((PreferencesProto$Value) aVarP5.f14637b, jLongValue);
                preferencesProto$ValueM = aVarP5.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setLong(value).build()");
            } else if (value instanceof String) {
                PreferencesProto$Value.a aVarP6 = PreferencesProto$Value.P();
                aVarP6.o();
                PreferencesProto$Value.x((PreferencesProto$Value) aVarP6.f14637b, (String) value);
                preferencesProto$ValueM = aVarP6.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setString(value).build()");
            } else if (value instanceof Set) {
                PreferencesProto$Value.a aVarP7 = PreferencesProto$Value.P();
                androidx.datastore.preferences.a.C0186a c0186aA = androidx.datastore.preferences.a.A();
                Intrinsics.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                c0186aA.o();
                androidx.datastore.preferences.a.x((androidx.datastore.preferences.a) c0186aA.f14637b, (Set) value);
                aVarP7.o();
                PreferencesProto$Value.y((PreferencesProto$Value) aVarP7.f14637b, c0186aA.m());
                preferencesProto$ValueM = aVarP7.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder()\n           …                 .build()");
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                PreferencesProto$Value.a aVarP8 = PreferencesProto$Value.P();
                byte[] bArr = (byte[]) value;
                AbstractC1447i.h hVar = AbstractC1447i.f14717b;
                AbstractC1447i.h hVarD = AbstractC1447i.d(0, bArr.length, bArr);
                aVarP8.o();
                PreferencesProto$Value.A((PreferencesProto$Value) aVarP8.f14637b, hVarD);
                preferencesProto$ValueM = aVarP8.m();
                Intrinsics.checkNotNullExpressionValue(preferencesProto$ValueM, "newBuilder().setBytes(By….copyFrom(value)).build()");
            }
            aVarZ.getClass();
            str.getClass();
            aVarZ.o();
            S0.f.x((S0.f) aVarZ.f14637b).put(str, preferencesProto$ValueM);
        }
        S0.f fVarM = aVarZ.m();
        int iE = fVarM.e(null);
        Logger logger = AbstractC1450l.f14774b;
        if (iE > 4096) {
            iE = 4096;
        }
        AbstractC1450l.e eVar = new AbstractC1450l.e(z0Var, iE);
        fVarM.j(eVar);
        if (eVar.f14779f > 0) {
            eVar.c0();
        }
        return Unit.f31176a;
    }
}
