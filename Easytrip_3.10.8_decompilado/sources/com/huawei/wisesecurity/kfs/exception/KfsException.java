package com.huawei.wisesecurity.kfs.exception;

import com.huawei.wisesecurity.ucs_credential.f;

/* loaded from: classes5.dex */
public class KfsException extends Exception {
    private final int errorCode;

    public KfsException(int i, String str) {
        super(str);
        this.errorCode = i;
    }

    public KfsException(String str) {
        super(str);
        this.errorCode = KfsErrorCode.COMMON_INNER_ERROR;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder a = f.a("[errorCode:");
        a.append(this.errorCode);
        a.append(" message:");
        a.append(getMessage());
        a.append("]");
        return a.toString();
    }
}
