package S3;

import B.AbstractC0025m0;
import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4055a;

    public /* synthetic */ i(int i6) {
        this.f4055a = i6;
    }

    public static n c(C0673b c0673b, EnumC0674c enumC0674c) {
        int i6 = V3.A.f4564a[enumC0674c.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 6) {
                        c0673b.N();
                        return p.f4068H;
                    }
                    throw new IllegalStateException("Unexpected token: " + enumC0674c);
                }
                return new s(Boolean.valueOf(c0673b.H()));
            }
            return new s(c0673b.j());
        }
        return new s(new U3.k(c0673b.j()));
    }

    public static n d(C0673b c0673b, EnumC0674c enumC0674c) {
        int i6 = V3.A.f4564a[enumC0674c.ordinal()];
        if (i6 != 4) {
            if (i6 != 5) {
                return null;
            }
            c0673b.d();
            return new q();
        }
        c0673b.J();
        return new m();
    }

    public static void e(C0675d c0675d, n nVar) {
        if (nVar != null && !(nVar instanceof p)) {
            boolean z3 = nVar instanceof s;
            if (z3) {
                if (z3) {
                    s sVar = (s) nVar;
                    Serializable serializable = sVar.f4070H;
                    if (serializable instanceof Number) {
                        c0675d.N(sVar.g());
                        return;
                    } else if (serializable instanceof Boolean) {
                        c0675d.Q(sVar.d());
                        return;
                    } else {
                        c0675d.P(sVar.f());
                        return;
                    }
                }
                throw new IllegalStateException("Not a JSON Primitive: " + nVar);
            }
            boolean z4 = nVar instanceof m;
            if (z4) {
                c0675d.J();
                if (z4) {
                    Iterator it = ((m) nVar).f4067H.iterator();
                    while (it.hasNext()) {
                        e(c0675d, (n) it.next());
                    }
                    c0675d.F();
                    return;
                }
                throw new IllegalStateException("Not a JSON Array: " + nVar);
            }
            if (nVar instanceof q) {
                c0675d.d();
                Iterator it2 = ((U3.m) nVar.e().f4069H.entrySet()).iterator();
                while (((U3.l) it2).hasNext()) {
                    U3.n b6 = ((U3.l) it2).b();
                    c0675d.c((String) b6.getKey());
                    e(c0675d, (n) b6.getValue());
                }
                c0675d.f();
                return;
            }
            throw new IllegalArgumentException("Couldn't write " + nVar.getClass());
        }
        c0675d.q();
    }

    @Override // S3.D
    public final Object a(C0673b c0673b) {
        String str;
        String str2;
        String str3;
        boolean z3;
        switch (this.f4055a) {
            case 0:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Double.valueOf(c0673b.nextDouble());
            case 1:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Float.valueOf((float) c0673b.nextDouble());
            case 2:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Long.valueOf(c0673b.nextLong());
            case 3:
                ArrayList arrayList = new ArrayList();
                c0673b.J();
                while (c0673b.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(c0673b.nextInt()));
                    } catch (NumberFormatException e5) {
                        throw new RuntimeException(e5);
                    }
                }
                c0673b.F();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
                }
                return atomicIntegerArray;
            case 4:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                try {
                    return Long.valueOf(c0673b.nextLong());
                } catch (NumberFormatException e6) {
                    throw new RuntimeException(e6);
                }
            case 5:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Float.valueOf((float) c0673b.nextDouble());
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Double.valueOf(c0673b.nextDouble());
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j = c0673b.j();
                if (j.length() == 1) {
                    return Character.valueOf(j.charAt(0));
                }
                StringBuilder q6 = AbstractC0025m0.q("Expecting character, got: ", j, "; at ");
                q6.append(c0673b.t());
                throw new RuntimeException(q6.toString());
            case 8:
                EnumC0674c R3 = c0673b.R();
                if (R3 == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                if (R3 == EnumC0674c.BOOLEAN) {
                    return Boolean.toString(c0673b.H());
                }
                return c0673b.j();
            case 9:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j6 = c0673b.j();
                try {
                    return new BigDecimal(j6);
                } catch (NumberFormatException e7) {
                    StringBuilder q7 = AbstractC0025m0.q("Failed parsing '", j6, "' as BigDecimal; at path ");
                    q7.append(c0673b.t());
                    throw new RuntimeException(q7.toString(), e7);
                }
            case 10:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j7 = c0673b.j();
                try {
                    return new BigInteger(j7);
                } catch (NumberFormatException e8) {
                    StringBuilder q8 = AbstractC0025m0.q("Failed parsing '", j7, "' as BigInteger; at path ");
                    q8.append(c0673b.t());
                    throw new RuntimeException(q8.toString(), e8);
                }
            case 11:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return new U3.k(c0673b.j());
            case 12:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return new StringBuilder(c0673b.j());
            case 13:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 14:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return new StringBuffer(c0673b.j());
            case 15:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j8 = c0673b.j();
                if ("null".equals(j8)) {
                    return null;
                }
                return new URL(j8);
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                try {
                    String j9 = c0673b.j();
                    if ("null".equals(j9)) {
                        return null;
                    }
                    return new URI(j9);
                } catch (URISyntaxException e9) {
                    throw new RuntimeException(e9);
                }
            case 17:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return InetAddress.getByName(c0673b.j());
            case 18:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j10 = c0673b.j();
                try {
                    return UUID.fromString(j10);
                } catch (IllegalArgumentException e10) {
                    StringBuilder q9 = AbstractC0025m0.q("Failed parsing '", j10, "' as UUID; at path ");
                    q9.append(c0673b.t());
                    throw new RuntimeException(q9.toString(), e10);
                }
            case 19:
                String j11 = c0673b.j();
                try {
                    return Currency.getInstance(j11);
                } catch (IllegalArgumentException e11) {
                    StringBuilder q10 = AbstractC0025m0.q("Failed parsing '", j11, "' as Currency; at path ");
                    q10.append(c0673b.t());
                    throw new RuntimeException(q10.toString(), e11);
                }
            case 20:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                c0673b.d();
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (c0673b.R() != EnumC0674c.END_OBJECT) {
                    String M6 = c0673b.M();
                    int nextInt = c0673b.nextInt();
                    if ("year".equals(M6)) {
                        i7 = nextInt;
                    } else if ("month".equals(M6)) {
                        i8 = nextInt;
                    } else if ("dayOfMonth".equals(M6)) {
                        i9 = nextInt;
                    } else if ("hourOfDay".equals(M6)) {
                        i10 = nextInt;
                    } else if ("minute".equals(M6)) {
                        i11 = nextInt;
                    } else if ("second".equals(M6)) {
                        i12 = nextInt;
                    }
                }
                c0673b.f();
                return new GregorianCalendar(i7, i8, i9, i10, i11, i12);
            case 21:
                String str4 = null;
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c0673b.j(), "_");
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                } else {
                    str = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str2 = stringTokenizer.nextToken();
                } else {
                    str2 = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str4 = stringTokenizer.nextToken();
                }
                if (str2 == null && str4 == null) {
                    return new Locale(str);
                }
                if (str4 == null) {
                    return new Locale(str, str2);
                }
                return new Locale(str, str2, str4);
            case 22:
                if (c0673b instanceof V3.h) {
                    V3.h hVar = (V3.h) c0673b;
                    EnumC0674c R6 = hVar.R();
                    if (R6 != EnumC0674c.NAME && R6 != EnumC0674c.END_ARRAY && R6 != EnumC0674c.END_OBJECT && R6 != EnumC0674c.END_DOCUMENT) {
                        n nVar = (n) hVar.c0();
                        hVar.m();
                        return nVar;
                    }
                    throw new IllegalStateException("Unexpected " + R6 + " when reading a JsonElement.");
                }
                EnumC0674c R7 = c0673b.R();
                n d6 = d(c0673b, R7);
                if (d6 == null) {
                    return c(c0673b, R7);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (c0673b.hasNext()) {
                        if (d6 instanceof q) {
                            str3 = c0673b.M();
                        } else {
                            str3 = null;
                        }
                        EnumC0674c R8 = c0673b.R();
                        n d7 = d(c0673b, R8);
                        if (d7 != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (d7 == null) {
                            d7 = c(c0673b, R8);
                        }
                        if (d6 instanceof m) {
                            ((m) d6).f4067H.add(d7);
                        } else {
                            ((q) d6).f4069H.put(str3, d7);
                        }
                        if (z3) {
                            arrayDeque.addLast(d6);
                            d6 = d7;
                        }
                    } else {
                        if (d6 instanceof m) {
                            c0673b.F();
                        } else {
                            c0673b.f();
                        }
                        if (arrayDeque.isEmpty()) {
                            return d6;
                        }
                        d6 = (n) arrayDeque.removeLast();
                    }
                }
                break;
            case 23:
                BitSet bitSet = new BitSet();
                c0673b.J();
                EnumC0674c R9 = c0673b.R();
                int i13 = 0;
                while (R9 != EnumC0674c.END_ARRAY) {
                    int i14 = V3.A.f4564a[R9.ordinal()];
                    boolean z4 = true;
                    if (i14 != 1 && i14 != 2) {
                        if (i14 == 3) {
                            z4 = c0673b.H();
                        } else {
                            throw new RuntimeException("Invalid bitset value type: " + R9 + "; at path " + c0673b.o());
                        }
                    } else {
                        int nextInt2 = c0673b.nextInt();
                        if (nextInt2 == 0) {
                            z4 = false;
                        } else if (nextInt2 != 1) {
                            StringBuilder p6 = AbstractC0025m0.p("Invalid bitset value ", nextInt2, ", expected 0 or 1; at path ");
                            p6.append(c0673b.t());
                            throw new RuntimeException(p6.toString());
                        }
                    }
                    if (z4) {
                        bitSet.set(i13);
                    }
                    i13++;
                    R9 = c0673b.R();
                }
                c0673b.F();
                return bitSet;
            case 24:
                EnumC0674c R10 = c0673b.R();
                if (R10 == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                if (R10 == EnumC0674c.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(c0673b.j()));
                }
                return Boolean.valueOf(c0673b.H());
            case 25:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                return Boolean.valueOf(c0673b.j());
            case 26:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                try {
                    int nextInt3 = c0673b.nextInt();
                    if (nextInt3 <= 255 && nextInt3 >= -128) {
                        return Byte.valueOf((byte) nextInt3);
                    }
                    StringBuilder p7 = AbstractC0025m0.p("Lossy conversion from ", nextInt3, " to byte; at path ");
                    p7.append(c0673b.t());
                    throw new RuntimeException(p7.toString());
                } catch (NumberFormatException e12) {
                    throw new RuntimeException(e12);
                }
            case 27:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                try {
                    int nextInt4 = c0673b.nextInt();
                    if (nextInt4 <= 65535 && nextInt4 >= -32768) {
                        return Short.valueOf((short) nextInt4);
                    }
                    StringBuilder p8 = AbstractC0025m0.p("Lossy conversion from ", nextInt4, " to short; at path ");
                    p8.append(c0673b.t());
                    throw new RuntimeException(p8.toString());
                } catch (NumberFormatException e13) {
                    throw new RuntimeException(e13);
                }
            default:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                try {
                    return Integer.valueOf(c0673b.nextInt());
                } catch (NumberFormatException e14) {
                    throw new RuntimeException(e14);
                }
        }
    }

    @Override // S3.D
    public final void b(C0675d c0675d, Object obj) {
        String valueOf;
        String sb;
        String stringBuffer;
        String externalForm;
        String aSCIIString;
        String hostAddress;
        String uuid;
        String locale;
        String bool;
        switch (this.f4055a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    c0675d.q();
                    return;
                }
                double doubleValue = number.doubleValue();
                l.a(doubleValue);
                c0675d.E(doubleValue);
                return;
            case 1:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    c0675d.q();
                    return;
                }
                float floatValue = number2.floatValue();
                l.a(floatValue);
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(floatValue);
                }
                c0675d.N(number2);
                return;
            case 2:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.P(number3.toString());
                    return;
                }
            case 3:
                c0675d.J();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i6 = 0; i6 < length; i6++) {
                    c0675d.H(r6.get(i6));
                }
                c0675d.F();
                return;
            case 4:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.H(number4.longValue());
                    return;
                }
            case 5:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    c0675d.q();
                    return;
                }
                if (!(number5 instanceof Float)) {
                    number5 = Float.valueOf(number5.floatValue());
                }
                c0675d.N(number5);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.E(number6.doubleValue());
                    return;
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                Character ch = (Character) obj;
                if (ch == null) {
                    valueOf = null;
                } else {
                    valueOf = String.valueOf(ch);
                }
                c0675d.P(valueOf);
                return;
            case 8:
                c0675d.P((String) obj);
                return;
            case 9:
                c0675d.N((BigDecimal) obj);
                return;
            case 10:
                c0675d.N((BigInteger) obj);
                return;
            case 11:
                c0675d.N((U3.k) obj);
                return;
            case 12:
                StringBuilder sb2 = (StringBuilder) obj;
                if (sb2 == null) {
                    sb = null;
                } else {
                    sb = sb2.toString();
                }
                c0675d.P(sb);
                return;
            case 13:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 14:
                StringBuffer stringBuffer2 = (StringBuffer) obj;
                if (stringBuffer2 == null) {
                    stringBuffer = null;
                } else {
                    stringBuffer = stringBuffer2.toString();
                }
                c0675d.P(stringBuffer);
                return;
            case 15:
                URL url = (URL) obj;
                if (url == null) {
                    externalForm = null;
                } else {
                    externalForm = url.toExternalForm();
                }
                c0675d.P(externalForm);
                return;
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                URI uri = (URI) obj;
                if (uri == null) {
                    aSCIIString = null;
                } else {
                    aSCIIString = uri.toASCIIString();
                }
                c0675d.P(aSCIIString);
                return;
            case 17:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress == null) {
                    hostAddress = null;
                } else {
                    hostAddress = inetAddress.getHostAddress();
                }
                c0675d.P(hostAddress);
                return;
            case 18:
                UUID uuid2 = (UUID) obj;
                if (uuid2 == null) {
                    uuid = null;
                } else {
                    uuid = uuid2.toString();
                }
                c0675d.P(uuid);
                return;
            case 19:
                c0675d.P(((Currency) obj).getCurrencyCode());
                return;
            case 20:
                if (((Calendar) obj) == null) {
                    c0675d.q();
                    return;
                }
                c0675d.d();
                c0675d.c("year");
                c0675d.H(r6.get(1));
                c0675d.c("month");
                c0675d.H(r6.get(2));
                c0675d.c("dayOfMonth");
                c0675d.H(r6.get(5));
                c0675d.c("hourOfDay");
                c0675d.H(r6.get(11));
                c0675d.c("minute");
                c0675d.H(r6.get(12));
                c0675d.c("second");
                c0675d.H(r6.get(13));
                c0675d.f();
                return;
            case 21:
                Locale locale2 = (Locale) obj;
                if (locale2 == null) {
                    locale = null;
                } else {
                    locale = locale2.toString();
                }
                c0675d.P(locale);
                return;
            case 22:
                e(c0675d, (n) obj);
                return;
            case 23:
                BitSet bitSet = (BitSet) obj;
                c0675d.J();
                int length2 = bitSet.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    c0675d.H(bitSet.get(i7) ? 1L : 0L);
                }
                c0675d.F();
                return;
            case 24:
                c0675d.L((Boolean) obj);
                return;
            case 25:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null) {
                    bool = "null";
                } else {
                    bool = bool2.toString();
                }
                c0675d.P(bool);
                return;
            case 26:
                if (((Number) obj) == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.H(r6.byteValue());
                    return;
                }
            case 27:
                if (((Number) obj) == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.H(r6.shortValue());
                    return;
                }
            default:
                if (((Number) obj) == null) {
                    c0675d.q();
                    return;
                } else {
                    c0675d.H(r6.intValue());
                    return;
                }
        }
    }
}
