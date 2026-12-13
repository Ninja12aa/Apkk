package z3;

import android.util.Base64;
import com.google.android.gms.common.internal.D;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public abstract class b {
    public static final void b(StringBuilder sb, C1554a c1554a, Object obj) {
        int i9 = c1554a.f18019b;
        if (i9 == 11) {
            Class cls = c1554a.f18025u;
            D.g(cls);
            sb.append(((b) cls.cast(obj)).toString());
        } else {
            if (i9 != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(B3.c.a((String) obj));
            sb.append("\"");
        }
    }

    public static final Object zaD(C1554a c1554a, Object obj) {
        y3.a aVar = c1554a.f18028x;
        if (aVar != null) {
            obj = (String) aVar.f17833c.get(((Integer) obj).intValue());
            if (obj == null && aVar.f17832b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C1554a c1554a, Object obj) {
        y3.a aVar = c1554a.f18028x;
        D.g(aVar);
        HashMap hashMap = aVar.f17832b;
        Integer num = (Integer) hashMap.get((String) obj);
        Integer num2 = num;
        if (num == null) {
            num2 = (Integer) hashMap.get("gms_unknown");
        }
        D.g(num2);
        int i9 = c1554a.f18021d;
        String str = c1554a.f18023f;
        switch (i9) {
            case 0:
                setIntegerInternal(c1554a, str, num2.intValue());
                return;
            case 1:
                zat(c1554a, str, (BigInteger) num2);
                return;
            case 2:
                setLongInternal(c1554a, str, ((Long) num2).longValue());
                return;
            case 3:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 33);
                sb.append("Unsupported type for conversion: ");
                sb.append(i9);
                throw new IllegalStateException(sb.toString());
            case 4:
                zay(c1554a, str, ((Double) num2).doubleValue());
                return;
            case 5:
                zaA(c1554a, str, (BigDecimal) num2);
                return;
            case 6:
                setBooleanInternal(c1554a, str, ((Boolean) num2).booleanValue());
                return;
            case 7:
                setStringInternal(c1554a, str, (String) num2);
                return;
            case 8:
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                setDecodedBytesInternal(c1554a, str, (byte[]) num2);
                return;
        }
    }

    public <T extends b> void addConcreteTypeArrayInternal(C1554a c1554a, String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends b> void addConcreteTypeInternal(C1554a c1554a, String str, T t5) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    public abstract Map<String, C1554a> getFieldMappings();

    public Object getFieldValue(C1554a c1554a) {
        String str = c1554a.f18023f;
        if (c1554a.f18025u == null) {
            return getValueObject(str);
        }
        if (!(getValueObject(str) == null)) {
            throw new IllegalStateException(U4.e.h("Concrete field shouldn't be value object: ", str));
        }
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String substring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(upperCase).length() + 3 + String.valueOf(substring).length());
            sb.append("get");
            sb.append(upperCase);
            sb.append(substring);
            return getClass().getMethod(sb.toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e9) {
            throw new RuntimeException(e9);
        }
    }

    public abstract Object getValueObject(String str);

    public boolean isFieldSet(C1554a c1554a) {
        if (c1554a.f18021d != 11) {
            return isPrimitiveFieldSet(c1554a.f18023f);
        }
        if (c1554a.f18022e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    public abstract boolean isPrimitiveFieldSet(String str);

    public void setBooleanInternal(C1554a c1554a, String str, boolean z8) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(C1554a c1554a, String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(C1554a c1554a, String str, int i9) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(C1554a c1554a, String str, long j9) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(C1554a c1554a, String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(C1554a c1554a, String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(C1554a c1554a, String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    public String toString() {
        Map<String, C1554a> fieldMappings = getFieldMappings();
        StringBuilder sb = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            C1554a c1554a = fieldMappings.get(str);
            if (isFieldSet(c1554a)) {
                Object zaD = zaD(c1554a, getFieldValue(c1554a));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (zaD != null) {
                    switch (c1554a.f18021d) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) zaD, 0));
                            sb.append("\"");
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) zaD, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            B3.b.f(sb, (HashMap) zaD);
                            break;
                        default:
                            if (c1554a.f18020c) {
                                ArrayList arrayList = (ArrayList) zaD;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (i9 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i9);
                                    if (obj != null) {
                                        b(sb, c1554a, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                b(sb, c1554a, zaD);
                                break;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    public void zaA(C1554a c1554a, String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public void zaB(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public void zaC(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zaa(C1554a c1554a, int i9) {
        if (c1554a.f18028x != null) {
            a(c1554a, Integer.valueOf(i9));
        } else {
            setIntegerInternal(c1554a, c1554a.f18023f, i9);
        }
    }

    public final void zab(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zas(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zac(C1554a c1554a, BigInteger bigInteger) {
        if (c1554a.f18028x != null) {
            a(c1554a, bigInteger);
        } else {
            zat(c1554a, c1554a.f18023f, bigInteger);
        }
    }

    public final void zad(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zau(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zae(C1554a c1554a, long j9) {
        if (c1554a.f18028x != null) {
            a(c1554a, Long.valueOf(j9));
        } else {
            setLongInternal(c1554a, c1554a.f18023f, j9);
        }
    }

    public final void zaf(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zav(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zag(C1554a c1554a, float f9) {
        if (c1554a.f18028x != null) {
            a(c1554a, Float.valueOf(f9));
        } else {
            zaw(c1554a, c1554a.f18023f, f9);
        }
    }

    public final void zah(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zax(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zai(C1554a c1554a, double d4) {
        if (c1554a.f18028x != null) {
            a(c1554a, Double.valueOf(d4));
        } else {
            zay(c1554a, c1554a.f18023f, d4);
        }
    }

    public final void zaj(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zaz(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zak(C1554a c1554a, BigDecimal bigDecimal) {
        if (c1554a.f18028x != null) {
            a(c1554a, bigDecimal);
        } else {
            zaA(c1554a, c1554a.f18023f, bigDecimal);
        }
    }

    public final void zal(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zaB(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zam(C1554a c1554a, boolean z8) {
        if (c1554a.f18028x != null) {
            a(c1554a, Boolean.valueOf(z8));
        } else {
            setBooleanInternal(c1554a, c1554a.f18023f, z8);
        }
    }

    public final void zan(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            zaC(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zao(C1554a c1554a, String str) {
        if (c1554a.f18028x != null) {
            a(c1554a, str);
        } else {
            setStringInternal(c1554a, c1554a.f18023f, str);
        }
    }

    public final void zap(C1554a c1554a, ArrayList arrayList) {
        if (c1554a.f18028x != null) {
            a(c1554a, arrayList);
        } else {
            setStringsInternal(c1554a, c1554a.f18023f, arrayList);
        }
    }

    public final void zaq(C1554a c1554a, byte[] bArr) {
        if (c1554a.f18028x != null) {
            a(c1554a, bArr);
        } else {
            setDecodedBytesInternal(c1554a, c1554a.f18023f, bArr);
        }
    }

    public final void zar(C1554a c1554a, Map map) {
        if (c1554a.f18028x != null) {
            a(c1554a, map);
        } else {
            setStringMapInternal(c1554a, c1554a.f18023f, map);
        }
    }

    public void zas(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public void zat(C1554a c1554a, String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public void zau(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public void zav(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    public void zaw(C1554a c1554a, String str, float f9) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public void zax(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public void zay(C1554a c1554a, String str, double d4) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public void zaz(C1554a c1554a, String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }
}
