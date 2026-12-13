package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* loaded from: classes.dex */
public class StandardIntegrityException extends com.google.android.gms.common.api.j {

    /* renamed from: a, reason: collision with root package name */
    private final Throwable f10617a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardIntegrityException(int i9, Throwable th) {
        super(new Status(i9, "Standard Integrity API error (" + i9 + "): " + com.google.android.play.core.integrity.model.b.a(i9) + ".", null, null));
        Locale locale = Locale.ROOT;
        if (i9 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f10617a = th;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f10617a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
