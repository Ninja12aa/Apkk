package z3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import o3.s;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;

/* loaded from: classes.dex */
public final class d extends c {
    public static final Parcelable.Creator<d> CREATOR = new s(29);

    /* renamed from: a, reason: collision with root package name */
    public final int f18029a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcel f18030b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18031c;

    /* renamed from: d, reason: collision with root package name */
    public final h f18032d;

    /* renamed from: e, reason: collision with root package name */
    public final String f18033e;

    /* renamed from: f, reason: collision with root package name */
    public int f18034f;

    /* renamed from: t, reason: collision with root package name */
    public int f18035t;

    public d(int i9, Parcel parcel, h hVar) {
        this.f18029a = i9;
        D.g(parcel);
        this.f18030b = parcel;
        this.f18031c = 2;
        this.f18032d = hVar;
        this.f18033e = hVar == null ? null : hVar.f18044c;
        this.f18034f = 2;
    }

    public static void e(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel obtain;
        BigInteger[] bigIntegerArr;
        long[] createLongArray;
        float[] createFloatArray;
        double[] createDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] createBooleanArray;
        String[] createStringArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((C1554a) entry.getValue()).f18024t, entry);
        }
        sb.append('{');
        int Y3 = AbstractC1032b.Y(parcel);
        boolean z8 = false;
        while (parcel.dataPosition() < Y3) {
            int readInt = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) readInt);
            if (entry2 != null) {
                if (z8) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                C1554a c1554a = (C1554a) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                y3.a aVar = c1554a.f18028x;
                int i9 = c1554a.f18021d;
                if (aVar != null) {
                    switch (i9) {
                        case 0:
                            g(sb, c1554a, b.zaD(c1554a, Integer.valueOf(AbstractC1032b.N(readInt, parcel))));
                            break;
                        case 1:
                            int R8 = AbstractC1032b.R(readInt, parcel);
                            int dataPosition = parcel.dataPosition();
                            if (R8 == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] createByteArray = parcel.createByteArray();
                                parcel.setDataPosition(dataPosition + R8);
                                bigInteger2 = new BigInteger(createByteArray);
                            }
                            g(sb, c1554a, b.zaD(c1554a, bigInteger2));
                            break;
                        case 2:
                            g(sb, c1554a, b.zaD(c1554a, Long.valueOf(AbstractC1032b.P(readInt, parcel))));
                            break;
                        case 3:
                            AbstractC1032b.a0(parcel, readInt, 4);
                            g(sb, c1554a, b.zaD(c1554a, Float.valueOf(parcel.readFloat())));
                            break;
                        case 4:
                            AbstractC1032b.a0(parcel, readInt, 8);
                            g(sb, c1554a, b.zaD(c1554a, Double.valueOf(parcel.readDouble())));
                            break;
                        case 5:
                            g(sb, c1554a, b.zaD(c1554a, AbstractC1032b.d(readInt, parcel)));
                            break;
                        case 6:
                            g(sb, c1554a, b.zaD(c1554a, Boolean.valueOf(AbstractC1032b.L(readInt, parcel))));
                            break;
                        case 7:
                            g(sb, c1554a, b.zaD(c1554a, AbstractC1032b.k(readInt, parcel)));
                            break;
                        case 8:
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            g(sb, c1554a, b.zaD(c1554a, AbstractC1032b.f(readInt, parcel)));
                            break;
                        case 10:
                            Bundle e9 = AbstractC1032b.e(readInt, parcel);
                            HashMap hashMap = new HashMap();
                            for (String str2 : e9.keySet()) {
                                String string = e9.getString(str2);
                                D.g(string);
                                hashMap.put(str2, string);
                            }
                            g(sb, c1554a, b.zaD(c1554a, hashMap));
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 25);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i9);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else {
                    boolean z9 = c1554a.f18022e;
                    String str3 = c1554a.f18026v;
                    if (z9) {
                        sb.append("[");
                        switch (i9) {
                            case 0:
                                int[] h9 = AbstractC1032b.h(readInt, parcel);
                                int length = h9.length;
                                for (int i10 = 0; i10 < length; i10++) {
                                    if (i10 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(h9[i10]);
                                }
                                break;
                            case 1:
                                int R9 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition2 = parcel.dataPosition();
                                if (R9 == 0) {
                                    bigIntegerArr = null;
                                } else {
                                    int readInt2 = parcel.readInt();
                                    bigIntegerArr = new BigInteger[readInt2];
                                    for (int i11 = 0; i11 < readInt2; i11++) {
                                        bigIntegerArr[i11] = new BigInteger(parcel.createByteArray());
                                    }
                                    parcel.setDataPosition(dataPosition2 + R9);
                                }
                                int length2 = bigIntegerArr.length;
                                for (int i12 = 0; i12 < length2; i12++) {
                                    if (i12 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(bigIntegerArr[i12]);
                                }
                                break;
                            case 2:
                                int R10 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition3 = parcel.dataPosition();
                                if (R10 == 0) {
                                    createLongArray = null;
                                } else {
                                    createLongArray = parcel.createLongArray();
                                    parcel.setDataPosition(dataPosition3 + R10);
                                }
                                int length3 = createLongArray.length;
                                for (int i13 = 0; i13 < length3; i13++) {
                                    if (i13 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(createLongArray[i13]);
                                }
                                break;
                            case 3:
                                int R11 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition4 = parcel.dataPosition();
                                if (R11 == 0) {
                                    createFloatArray = null;
                                } else {
                                    createFloatArray = parcel.createFloatArray();
                                    parcel.setDataPosition(dataPosition4 + R11);
                                }
                                int length4 = createFloatArray.length;
                                for (int i14 = 0; i14 < length4; i14++) {
                                    if (i14 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(createFloatArray[i14]);
                                }
                                break;
                            case 4:
                                int R12 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition5 = parcel.dataPosition();
                                if (R12 == 0) {
                                    createDoubleArray = null;
                                } else {
                                    createDoubleArray = parcel.createDoubleArray();
                                    parcel.setDataPosition(dataPosition5 + R12);
                                }
                                int length5 = createDoubleArray.length;
                                for (int i15 = 0; i15 < length5; i15++) {
                                    if (i15 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(createDoubleArray[i15]);
                                }
                                break;
                            case 5:
                                int R13 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition6 = parcel.dataPosition();
                                if (R13 == 0) {
                                    bigDecimalArr = null;
                                } else {
                                    int readInt3 = parcel.readInt();
                                    bigDecimalArr = new BigDecimal[readInt3];
                                    for (int i16 = 0; i16 < readInt3; i16++) {
                                        bigDecimalArr[i16] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                    }
                                    parcel.setDataPosition(dataPosition6 + R13);
                                }
                                int length6 = bigDecimalArr.length;
                                for (int i17 = 0; i17 < length6; i17++) {
                                    if (i17 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(bigDecimalArr[i17]);
                                }
                                break;
                            case 6:
                                int R14 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition7 = parcel.dataPosition();
                                if (R14 == 0) {
                                    createBooleanArray = null;
                                } else {
                                    createBooleanArray = parcel.createBooleanArray();
                                    parcel.setDataPosition(dataPosition7 + R14);
                                }
                                int length7 = createBooleanArray.length;
                                for (int i18 = 0; i18 < length7; i18++) {
                                    if (i18 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append(createBooleanArray[i18]);
                                }
                                break;
                            case 7:
                                int R15 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition8 = parcel.dataPosition();
                                if (R15 == 0) {
                                    createStringArray = null;
                                } else {
                                    createStringArray = parcel.createStringArray();
                                    parcel.setDataPosition(dataPosition8 + R15);
                                }
                                int length8 = createStringArray.length;
                                for (int i19 = 0; i19 < length8; i19++) {
                                    if (i19 != 0) {
                                        sb.append(",");
                                    }
                                    sb.append("\"");
                                    sb.append(createStringArray[i19]);
                                    sb.append("\"");
                                }
                                break;
                            case 8:
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            case 10:
                                throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                int R16 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition9 = parcel.dataPosition();
                                if (R16 == 0) {
                                    parcelArr = null;
                                } else {
                                    int readInt4 = parcel.readInt();
                                    Parcel[] parcelArr2 = new Parcel[readInt4];
                                    for (int i20 = 0; i20 < readInt4; i20++) {
                                        int readInt5 = parcel.readInt();
                                        if (readInt5 != 0) {
                                            int dataPosition10 = parcel.dataPosition();
                                            Parcel obtain2 = Parcel.obtain();
                                            obtain2.appendFrom(parcel, dataPosition10, readInt5);
                                            parcelArr2[i20] = obtain2;
                                            parcel.setDataPosition(dataPosition10 + readInt5);
                                        } else {
                                            parcelArr2[i20] = null;
                                        }
                                    }
                                    parcel.setDataPosition(dataPosition9 + R16);
                                    parcelArr = parcelArr2;
                                }
                                int length9 = parcelArr.length;
                                for (int i21 = 0; i21 < length9; i21++) {
                                    if (i21 > 0) {
                                        sb.append(",");
                                    }
                                    parcelArr[i21].setDataPosition(0);
                                    D.g(str3);
                                    D.g(c1554a.f18027w);
                                    Map map2 = (Map) c1554a.f18027w.f18043b.get(str3);
                                    D.g(map2);
                                    e(sb, map2, parcelArr[i21]);
                                }
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out.");
                        }
                        sb.append("]");
                    } else {
                        switch (i9) {
                            case 0:
                                sb.append(AbstractC1032b.N(readInt, parcel));
                                break;
                            case 1:
                                int R17 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition11 = parcel.dataPosition();
                                if (R17 == 0) {
                                    bigInteger = null;
                                } else {
                                    byte[] createByteArray2 = parcel.createByteArray();
                                    parcel.setDataPosition(dataPosition11 + R17);
                                    bigInteger = new BigInteger(createByteArray2);
                                }
                                sb.append(bigInteger);
                                break;
                            case 2:
                                sb.append(AbstractC1032b.P(readInt, parcel));
                                break;
                            case 3:
                                AbstractC1032b.a0(parcel, readInt, 4);
                                sb.append(parcel.readFloat());
                                break;
                            case 4:
                                AbstractC1032b.a0(parcel, readInt, 8);
                                sb.append(parcel.readDouble());
                                break;
                            case 5:
                                sb.append(AbstractC1032b.d(readInt, parcel));
                                break;
                            case 6:
                                sb.append(AbstractC1032b.L(readInt, parcel));
                                break;
                            case 7:
                                String k2 = AbstractC1032b.k(readInt, parcel);
                                sb.append("\"");
                                sb.append(B3.c.a(k2));
                                sb.append("\"");
                                break;
                            case 8:
                                byte[] f9 = AbstractC1032b.f(readInt, parcel);
                                sb.append("\"");
                                sb.append(f9 == null ? null : Base64.encodeToString(f9, 0));
                                sb.append("\"");
                                break;
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                byte[] f10 = AbstractC1032b.f(readInt, parcel);
                                sb.append("\"");
                                sb.append(f10 == null ? null : Base64.encodeToString(f10, 10));
                                sb.append("\"");
                                break;
                            case 10:
                                Bundle e10 = AbstractC1032b.e(readInt, parcel);
                                Set<String> keySet = e10.keySet();
                                sb.append("{");
                                boolean z10 = true;
                                for (String str4 : keySet) {
                                    if (!z10) {
                                        sb.append(",");
                                    }
                                    sb.append("\"");
                                    sb.append(str4);
                                    sb.append("\":\"");
                                    sb.append(B3.c.a(e10.getString(str4)));
                                    sb.append("\"");
                                    z10 = false;
                                }
                                sb.append("}");
                                break;
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                int R18 = AbstractC1032b.R(readInt, parcel);
                                int dataPosition12 = parcel.dataPosition();
                                if (R18 == 0) {
                                    obtain = null;
                                } else {
                                    obtain = Parcel.obtain();
                                    obtain.appendFrom(parcel, dataPosition12, R18);
                                    parcel.setDataPosition(dataPosition12 + R18);
                                }
                                obtain.setDataPosition(0);
                                D.g(str3);
                                D.g(c1554a.f18027w);
                                Map map3 = (Map) c1554a.f18027w.f18043b.get(str3);
                                D.g(map3);
                                e(sb, map3, obtain);
                                break;
                            default:
                                throw new IllegalStateException("Unknown field type out");
                        }
                    }
                }
                z8 = true;
            }
        }
        if (parcel.dataPosition() == Y3) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(Y3).length() + 26);
        sb3.append("Overread allowed size end=");
        sb3.append(Y3);
        throw new B6.b(sb3.toString(), parcel);
    }

    public static final void f(StringBuilder sb, int i9, Object obj) {
        switch (i9) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                D.g(obj);
                sb.append(B3.c.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                return;
            case 10:
                D.g(obj);
                B3.b.f(sb, (HashMap) obj);
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(String.valueOf(i9).length() + 15);
                sb2.append("Unknown type = ");
                sb2.append(i9);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    public static final void g(StringBuilder sb, C1554a c1554a, Object obj) {
        boolean z8 = c1554a.f18020c;
        int i9 = c1554a.f18019b;
        if (!z8) {
            f(sb, i9, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb.append(",");
            }
            f(sb, i9, arrayList.get(i10));
        }
        sb.append("]");
    }

    @Override // z3.b
    public final void addConcreteTypeArrayInternal(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        ArrayList arrayList2 = new ArrayList();
        D.g(arrayList);
        arrayList.size();
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList2.add(((d) ((b) arrayList.get(i9))).c());
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        int size2 = arrayList2.size();
        parcel.writeInt(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            Parcel parcel2 = (Parcel) arrayList2.get(i11);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void addConcreteTypeInternal(C1554a c1554a, String str, b bVar) {
        d(c1554a);
        Parcel c3 = ((d) bVar).c();
        Parcel parcel = this.f18030b;
        int i9 = c1554a.f18024t;
        if (c3 == null) {
            p8.a.Q(parcel, i9, 0);
            return;
        }
        int R8 = p8.a.R(i9, parcel);
        parcel.appendFrom(c3, 0, c3.dataSize());
        p8.a.S(R8, parcel);
    }

    public final Parcel c() {
        int i9 = this.f18034f;
        Parcel parcel = this.f18030b;
        if (i9 != 0) {
            if (i9 != 1) {
                return parcel;
            }
            p8.a.S(this.f18035t, parcel);
            this.f18034f = 2;
            return parcel;
        }
        int R8 = p8.a.R(20293, parcel);
        this.f18035t = R8;
        p8.a.S(R8, parcel);
        this.f18034f = 2;
        return parcel;
    }

    public final void d(C1554a c1554a) {
        if (c1554a.f18024t == -1) {
            throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
        }
        Parcel parcel = this.f18030b;
        if (parcel == null) {
            throw new IllegalStateException("Internal Parcel object is null.");
        }
        int i9 = this.f18034f;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
            }
        } else {
            this.f18035t = p8.a.R(20293, parcel);
            this.f18034f = 1;
        }
    }

    @Override // z3.b
    public final Map getFieldMappings() {
        h hVar = this.f18032d;
        if (hVar == null) {
            return null;
        }
        String str = this.f18033e;
        D.g(str);
        return (Map) hVar.f18043b.get(str);
    }

    @Override // z3.c, z3.b
    public final Object getValueObject(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // z3.c, z3.b
    public final boolean isPrimitiveFieldSet(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // z3.b
    public final void setBooleanInternal(C1554a c1554a, String str, boolean z8) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        p8.a.Q(parcel, c1554a.f18024t, 4);
        parcel.writeInt(z8 ? 1 : 0);
    }

    @Override // z3.b
    public final void setDecodedBytesInternal(C1554a c1554a, String str, byte[] bArr) {
        d(c1554a);
        p8.a.F(this.f18030b, c1554a.f18024t, bArr, true);
    }

    @Override // z3.b
    public final void setIntegerInternal(C1554a c1554a, String str, int i9) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        p8.a.Q(parcel, c1554a.f18024t, 4);
        parcel.writeInt(i9);
    }

    @Override // z3.b
    public final void setLongInternal(C1554a c1554a, String str, long j9) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        p8.a.Q(parcel, c1554a.f18024t, 8);
        parcel.writeLong(j9);
    }

    @Override // z3.b
    public final void setStringInternal(C1554a c1554a, String str, String str2) {
        d(c1554a);
        p8.a.L(this.f18030b, c1554a.f18024t, str2, true);
    }

    @Override // z3.b
    public final void setStringMapInternal(C1554a c1554a, String str, Map map) {
        d(c1554a);
        Bundle bundle = new Bundle();
        D.g(map);
        for (String str2 : map.keySet()) {
            bundle.putString(str2, (String) map.get(str2));
        }
        p8.a.E(this.f18030b, c1554a.f18024t, bundle, true);
    }

    @Override // z3.b
    public final void setStringsInternal(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i9 = 0; i9 < size; i9++) {
            strArr[i9] = (String) arrayList.get(i9);
        }
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(c1554a.f18024t, parcel);
        parcel.writeStringArray(strArr);
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final String toString() {
        h hVar = this.f18032d;
        D.h(hVar, "Cannot convert to JSON on client side.");
        Parcel c3 = c();
        c3.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.f18033e;
        D.g(str);
        Map map = (Map) hVar.f18043b.get(str);
        D.g(map);
        e(sb, map, c3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f18029a);
        Parcel c3 = c();
        if (c3 != null) {
            int R9 = p8.a.R(2, parcel);
            parcel.appendFrom(c3, 0, c3.dataSize());
            p8.a.S(R9, parcel);
        }
        p8.a.K(parcel, 3, this.f18031c != 0 ? this.f18032d : null, i9, false);
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zaA(C1554a c1554a, String str, BigDecimal bigDecimal) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        int i9 = c1554a.f18024t;
        if (bigDecimal == null) {
            p8.a.Q(parcel, i9, 0);
            return;
        }
        int R8 = p8.a.R(i9, parcel);
        parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
        parcel.writeInt(bigDecimal.scale());
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zaB(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        BigDecimal[] bigDecimalArr = new BigDecimal[size];
        for (int i9 = 0; i9 < size; i9++) {
            bigDecimalArr[i9] = (BigDecimal) arrayList.get(i9);
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeByteArray(bigDecimalArr[i11].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i11].scale());
        }
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zaC(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        boolean[] zArr = new boolean[size];
        for (int i9 = 0; i9 < size; i9++) {
            zArr[i9] = ((Boolean) arrayList.get(i9)).booleanValue();
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeBooleanArray(zArr);
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zas(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr[i9] = ((Integer) arrayList.get(i9)).intValue();
        }
        p8.a.H(this.f18030b, c1554a.f18024t, iArr, true);
    }

    @Override // z3.b
    public final void zat(C1554a c1554a, String str, BigInteger bigInteger) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        int i9 = c1554a.f18024t;
        if (bigInteger == null) {
            p8.a.Q(parcel, i9, 0);
            return;
        }
        int R8 = p8.a.R(i9, parcel);
        parcel.writeByteArray(bigInteger.toByteArray());
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zau(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        BigInteger[] bigIntegerArr = new BigInteger[size];
        for (int i9 = 0; i9 < size; i9++) {
            bigIntegerArr[i9] = (BigInteger) arrayList.get(i9);
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeInt(size);
        for (int i11 = 0; i11 < size; i11++) {
            parcel.writeByteArray(bigIntegerArr[i11].toByteArray());
        }
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zav(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        long[] jArr = new long[size];
        for (int i9 = 0; i9 < size; i9++) {
            jArr[i9] = ((Long) arrayList.get(i9)).longValue();
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeLongArray(jArr);
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zaw(C1554a c1554a, String str, float f9) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        p8.a.Q(parcel, c1554a.f18024t, 4);
        parcel.writeFloat(f9);
    }

    @Override // z3.b
    public final void zax(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i9 = 0; i9 < size; i9++) {
            fArr[i9] = ((Float) arrayList.get(i9)).floatValue();
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeFloatArray(fArr);
        p8.a.S(R8, parcel);
    }

    @Override // z3.b
    public final void zay(C1554a c1554a, String str, double d4) {
        d(c1554a);
        Parcel parcel = this.f18030b;
        p8.a.Q(parcel, c1554a.f18024t, 8);
        parcel.writeDouble(d4);
    }

    @Override // z3.b
    public final void zaz(C1554a c1554a, String str, ArrayList arrayList) {
        d(c1554a);
        D.g(arrayList);
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i9 = 0; i9 < size; i9++) {
            dArr[i9] = ((Double) arrayList.get(i9)).doubleValue();
        }
        int i10 = c1554a.f18024t;
        Parcel parcel = this.f18030b;
        int R8 = p8.a.R(i10, parcel);
        parcel.writeDoubleArray(dArr);
        p8.a.S(R8, parcel);
    }
}
