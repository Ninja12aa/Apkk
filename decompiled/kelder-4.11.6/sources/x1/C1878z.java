package x1;

import Y2.O4;
import Y2.R4;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* renamed from: x1.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1878z extends StandardMessageCodec {

    /* renamed from: a, reason: collision with root package name */
    public static final C1878z f12594a = new C1878z();

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final Object readValueOfType(byte b2, ByteBuffer buffer) {
        c0 c0Var;
        V v3;
        U u3;
        long longValue;
        kotlin.jvm.internal.l.f(buffer, "buffer");
        int i5 = 0;
        V v4 = null;
        if (b2 == Byte.MIN_VALUE) {
            Object readValue = readValue(buffer);
            List list = readValue instanceof List ? (List) readValue : null;
            if (list != null) {
                Object obj = list.get(0);
                if (obj instanceof Integer) {
                    longValue = ((Number) obj).intValue();
                } else {
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Long");
                    longValue = ((Long) obj).longValue();
                }
                return new C1862i(longValue);
            }
        } else if (b2 == -127) {
            Object readValue2 = readValue(buffer);
            List list2 = readValue2 instanceof List ? (List) readValue2 : null;
            if (list2 != null) {
                return O4.a(list2);
            }
        } else if (b2 == -126) {
            Object readValue3 = readValue(buffer);
            List list3 = readValue3 instanceof List ? (List) readValue3 : null;
            if (list3 != null) {
                return R4.a(list3);
            }
        } else if (b2 == -125) {
            Object readValue4 = readValue(buffer);
            List list4 = readValue4 instanceof List ? (List) readValue4 : null;
            if (list4 != null) {
                Object obj2 = list4.get(0);
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                return new L(((Boolean) obj2).booleanValue());
            }
        } else if (b2 == -124) {
            Object readValue5 = readValue(buffer);
            List list5 = readValue5 instanceof List ? (List) readValue5 : null;
            if (list5 != null) {
                C1870q c1870q = U.f12477T;
                Object obj3 = list5.get(0);
                kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj3).intValue();
                c1870q.getClass();
                U[] values = U.values();
                int length = values.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        u3 = null;
                        break;
                    }
                    u3 = values[i6];
                    if (u3.f12481S == intValue) {
                        break;
                    }
                    i6++;
                }
                kotlin.jvm.internal.l.c(u3);
                C1870q c1870q2 = V.f12482T;
                Object obj4 = list5.get(1);
                kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) obj4).intValue();
                c1870q2.getClass();
                V[] values2 = V.values();
                int length2 = values2.length;
                while (true) {
                    if (i5 >= length2) {
                        break;
                    }
                    V v6 = values2[i5];
                    if (v6.f12484S == intValue2) {
                        v4 = v6;
                        break;
                    }
                    i5++;
                }
                kotlin.jvm.internal.l.c(v4);
                return new T(u3, v4, (String) list5.get(2));
            }
        } else if (b2 == -123) {
            Object readValue6 = readValue(buffer);
            List list6 = readValue6 instanceof List ? (List) readValue6 : null;
            if (list6 != null) {
                C1870q c1870q3 = V.f12482T;
                Object obj5 = list6.get(0);
                kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Int");
                int intValue3 = ((Integer) obj5).intValue();
                c1870q3.getClass();
                V[] values3 = V.values();
                int length3 = values3.length;
                while (true) {
                    if (i5 >= length3) {
                        v3 = null;
                        break;
                    }
                    V v7 = values3[i5];
                    if (v7.f12484S == intValue3) {
                        v3 = v7;
                        break;
                    }
                    i5++;
                }
                kotlin.jvm.internal.l.c(v3);
                Object obj6 = list6.get(1);
                kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj6;
                Object obj7 = list6.get(2);
                kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                double doubleValue = ((Double) obj7).doubleValue();
                Object obj8 = list6.get(3);
                kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj8).booleanValue();
                Object obj9 = list6.get(4);
                kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.String");
                return new X(v3, str, doubleValue, booleanValue, (String) obj9);
            }
        } else if (b2 == -122) {
            Object readValue7 = readValue(buffer);
            List list7 = readValue7 instanceof List ? (List) readValue7 : null;
            if (list7 != null) {
                Object obj10 = list7.get(0);
                kotlin.jvm.internal.l.d(obj10, "null cannot be cast to non-null type kotlin.Double");
                double doubleValue2 = ((Double) obj10).doubleValue();
                Object obj11 = list7.get(1);
                kotlin.jvm.internal.l.d(obj11, "null cannot be cast to non-null type kotlin.Double");
                return new Z(doubleValue2, ((Double) obj11).doubleValue());
            }
        } else if (b2 == -121) {
            Object readValue8 = readValue(buffer);
            List list8 = readValue8 instanceof List ? (List) readValue8 : null;
            if (list8 != null) {
                Object obj12 = list8.get(0);
                kotlin.jvm.internal.l.d(obj12, "null cannot be cast to non-null type kotlin.Double");
                double doubleValue3 = ((Double) obj12).doubleValue();
                Object obj13 = list8.get(1);
                kotlin.jvm.internal.l.d(obj13, "null cannot be cast to non-null type kotlin.Double");
                return new Z(doubleValue3, ((Double) obj13).doubleValue());
            }
        } else {
            if (b2 != -120) {
                return super.readValueOfType(b2, buffer);
            }
            Object readValue9 = readValue(buffer);
            List list9 = readValue9 instanceof List ? (List) readValue9 : null;
            if (list9 != null) {
                Object obj14 = list9.get(0);
                kotlin.jvm.internal.l.d(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue2 = ((Boolean) obj14).booleanValue();
                Integer num = (Integer) list9.get(1);
                if (num != null) {
                    int intValue4 = num.intValue();
                    c0.f12515T.getClass();
                    c0[] values4 = c0.values();
                    int length4 = values4.length;
                    while (i5 < length4) {
                        c0Var = values4[i5];
                        if (c0Var.f12517S == intValue4) {
                            break;
                        }
                        i5++;
                    }
                }
                c0Var = null;
                List list10 = (List) list9.get(2);
                C1863j a3 = list10 != null ? O4.a(list10) : null;
                List list11 = (List) list9.get(3);
                return new b0(booleanValue2, c0Var, a3, list11 != null ? R4.a(list11) : null);
            }
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final void writeValue(ByteArrayOutputStream stream, Object obj) {
        List list;
        kotlin.jvm.internal.l.f(stream, "stream");
        if (obj instanceof C1862i) {
            stream.write(128);
            writeValue(stream, G4.l.e(Long.valueOf(((C1862i) obj).f12532a)));
            return;
        }
        if (obj instanceof C1863j) {
            stream.write(129);
            C1863j c1863j = (C1863j) obj;
            a0 a0Var = c1863j.f12534b;
            writeValue(stream, G4.l.f(c1863j.f12533a, a0Var != null ? Integer.valueOf(a0Var.f12503S) : null));
            return;
        }
        if (obj instanceof K) {
            stream.write(130);
            writeValue(stream, ((K) obj).a());
            return;
        }
        if (obj instanceof L) {
            stream.write(131);
            writeValue(stream, G4.l.e(Boolean.valueOf(((L) obj).f12450a)));
            return;
        }
        if (obj instanceof T) {
            stream.write(132);
            T t3 = (T) obj;
            writeValue(stream, G4.l.f(Integer.valueOf(t3.f12474a.f12481S), Integer.valueOf(t3.f12475b.f12484S), t3.f12476c));
            return;
        }
        if (obj instanceof X) {
            stream.write(133);
            X x6 = (X) obj;
            writeValue(stream, G4.l.f(Integer.valueOf(x6.f12485a.f12484S), x6.f12486b, Double.valueOf(x6.f12487c), Boolean.valueOf(x6.f12488d), x6.f12489e));
            return;
        }
        boolean z2 = obj instanceof Z;
        if (z2) {
            stream.write(134);
            Z z6 = (Z) obj;
            writeValue(stream, G4.l.f(Double.valueOf(z6.f12495a), Double.valueOf(z6.f12496b)));
            return;
        }
        if (z2) {
            stream.write(135);
            Z z7 = (Z) obj;
            writeValue(stream, G4.l.f(Double.valueOf(z7.f12495a), Double.valueOf(z7.f12496b)));
            return;
        }
        if (!(obj instanceof b0)) {
            super.writeValue(stream, obj);
            return;
        }
        stream.write(136);
        b0 b0Var = (b0) obj;
        Boolean valueOf = Boolean.valueOf(b0Var.f12509a);
        c0 c0Var = b0Var.f12510b;
        Integer valueOf2 = c0Var != null ? Integer.valueOf(c0Var.f12517S) : null;
        C1863j c1863j2 = b0Var.f12511c;
        if (c1863j2 != null) {
            a0 a0Var2 = c1863j2.f12534b;
            list = G4.l.f(c1863j2.f12533a, a0Var2 != null ? Integer.valueOf(a0Var2.f12503S) : null);
        } else {
            list = null;
        }
        K k6 = b0Var.f12512d;
        writeValue(stream, G4.l.f(valueOf, valueOf2, list, k6 != null ? k6.a() : null));
    }
}
