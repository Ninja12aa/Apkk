package org.spongycastle.crypto;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import p107gc.L;

/* JADX INFO: loaded from: classes3.dex */
public enum PasswordConverter {
    ASCII { // from class: org.spongycastle.crypto.PasswordConverter.1
        @Override // org.spongycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            int length = cArr.length;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 != length; i10++) {
                bArr[i10] = (byte) cArr[i10];
            }
            return bArr;
        }

        @Override // org.spongycastle.crypto.PasswordConverter
        public String getType() {
            return "ASCII";
        }
    },
    UTF8 { // from class: org.spongycastle.crypto.PasswordConverter.2
        @Override // org.spongycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            if (cArr == null) {
                return new byte[0];
            }
            int i10 = L.f27828a;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                L.a(cArr, byteArrayOutputStream);
                return byteArrayOutputStream.toByteArray();
            } catch (IOException unused) {
                throw new IllegalStateException("cannot encode string to byte array!");
            }
        }

        @Override // org.spongycastle.crypto.PasswordConverter
        public String getType() {
            return "UTF8";
        }
    },
    PKCS12 { // from class: org.spongycastle.crypto.PasswordConverter.3
        @Override // org.spongycastle.crypto.PasswordConverter
        public byte[] convert(char[] cArr) {
            if (cArr == null || cArr.length <= 0) {
                return new byte[0];
            }
            byte[] bArr = new byte[(cArr.length + 1) * 2];
            for (int i10 = 0; i10 != cArr.length; i10++) {
                int i11 = i10 * 2;
                char c10 = cArr[i10];
                bArr[i11] = (byte) (c10 >>> '\b');
                bArr[i11 + 1] = (byte) c10;
            }
            return bArr;
        }

        @Override // org.spongycastle.crypto.PasswordConverter
        public String getType() {
            return "PKCS12";
        }
    };

    public abstract /* synthetic */ byte[] convert(char[] cArr);

    public abstract /* synthetic */ String getType();
}
