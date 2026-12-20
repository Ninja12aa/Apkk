package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.Y0;
import com.google.android.gms.internal.measurement.Z0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Y0<MessageType extends Z0<MessageType, BuilderType>, BuilderType extends Y0<MessageType, BuilderType>> implements InterfaceC1789o2 {
    public static void i(int i10, List list) {
        int size = list.size() - i10;
        StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 26);
        sb2.append("Element at index ");
        sb2.append(size);
        sb2.append(" is null.");
        String string = sb2.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(string);
            }
            list.remove(size2);
        }
    }

    @Override // 
    public abstract J1 j();

    public Y0 k(int i10, byte[] bArr) {
        throw null;
    }

    public Y0 l(byte[] bArr, int i10, A1 a10) {
        throw null;
    }
}
