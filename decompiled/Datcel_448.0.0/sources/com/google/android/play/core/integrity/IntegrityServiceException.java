package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* loaded from: classes.dex */
public class IntegrityServiceException extends com.google.android.gms.common.api.j {

    /* renamed from: a, reason: collision with root package name */
    private final Throwable f10616a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegrityServiceException(int i9, Throwable th) {
        super(new Status(i9, "Integrity API error (" + i9 + "): " + com.google.android.play.core.integrity.model.a.a(i9) + ".", null, null));
        Locale locale = Locale.ROOT;
        if (i9 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f10616a = th;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f10616a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
