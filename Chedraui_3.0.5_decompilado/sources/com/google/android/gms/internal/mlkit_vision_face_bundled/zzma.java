package com.google.android.gms.internal.mlkit_vision_face_bundled;

import com.google.android.gms.internal.mlkit_vision_face_bundled.zzlz;
import com.google.android.gms.internal.mlkit_vision_face_bundled.zzma;
import java.io.IOException;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public abstract class zzma<MessageType extends zzma<MessageType, BuilderType>, BuilderType extends zzlz<MessageType, BuilderType>> implements zzov {
    protected int zza = 0;

    public final byte[] zzJ() {
        try {
            byte[] bArr = new byte[zzt()];
            zzmy zzF = zzmy.zzF(bArr);
            zzI(zzF);
            zzF.zzG();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int zzp() {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_face_bundled.zzov
    public final zzmr zzq() {
        try {
            int zzt = zzt();
            zzmr zzmrVar = zzmr.zzb;
            byte[] bArr = new byte[zzt];
            zzmy zzF = zzmy.zzF(bArr);
            zzI(zzF);
            zzF.zzG();
            return new zzmp(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzr(int i) {
        throw null;
    }
}
