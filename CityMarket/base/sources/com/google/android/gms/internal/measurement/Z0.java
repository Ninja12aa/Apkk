package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.internal.measurement.Y0;
import com.google.android.gms.internal.measurement.Z0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Z0<MessageType extends Z0<MessageType, BuilderType>, BuilderType extends Y0<MessageType, BuilderType>> implements InterfaceC1806p2 {
    protected transient int zza = 0;

    public static void i(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof InterfaceC1620e2) {
            List listZza = ((InterfaceC1620e2) iterable).zza();
            InterfaceC1620e2 interfaceC1620e2 = (InterfaceC1620e2) list;
            int size = list.size();
            for (Object obj : listZza) {
                if (obj == null) {
                    int size2 = interfaceC1620e2.size() - size;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb2.append("Element at index ");
                    sb2.append(size2);
                    sb2.append(" is null.");
                    String string = sb2.toString();
                    int size3 = interfaceC1620e2.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        interfaceC1620e2.remove(size3);
                    }
                } else if (obj instanceof AbstractC1754m1) {
                    interfaceC1620e2.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    AbstractC1754m1.i(0, bArr.length, bArr);
                    interfaceC1620e2.zzb();
                } else {
                    interfaceC1620e2.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC1958y2) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof A2) {
                A2 a10 = (A2) list;
                int i10 = ((A2) list).f17271c + size4;
                int length = a10.f17270b.length;
                if (i10 > length) {
                    if (length != 0) {
                        while (length < i10) {
                            length = C1443e.i(length, 3, 2, 1);
                        }
                        a10.f17270b = Arrays.copyOf(a10.f17270b, length);
                    } else {
                        a10.f17270b = new Object[Math.max(i10, 10)];
                    }
                }
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    Y0.i(size5, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i11 = 0; i11 < size6; i11++) {
            Object obj3 = list2.get(i11);
            if (obj3 == null) {
                Y0.i(size5, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public final byte[] b() {
        try {
            int iE = ((O1) this).e(null);
            if (iE == 0) {
                return W1.f17788a;
            }
            byte[] bArr = new byte[iE];
            C1838r1 c1838r1 = new C1838r1(bArr, 0, iE, null);
            ((O1) this).d(c1838r1);
            c1838r1.b();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            Dc.a.q(sb2, "Serializing ", name, " to a ", "byte array");
            sb2.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1806p2
    public final void c(OutputStream outputStream) {
        O1 o10 = (O1) this;
        int iE = o10.e(null);
        if (iE > 4096) {
            iE = 4096;
        }
        C1906v1 c1906v1 = new C1906v1(outputStream, iE);
        o10.d(c1906v1);
        if (c1906v1.f18426d > 0) {
            c1906v1.D();
        }
    }

    public int e(C2 c10) {
        throw null;
    }
}
