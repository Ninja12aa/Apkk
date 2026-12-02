package com.easytrip.user.core.models.loginsocialfacebook;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ErrorsLoginFacebook.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/core/models/loginsocialfacebook/ErrorsLoginFacebook;", "", "email", "", "", "(Ljava/util/List;)V", "getEmail", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ErrorsLoginFacebook {
    private final List<String> email;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorsLoginFacebook copy$default(ErrorsLoginFacebook errorsLoginFacebook, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = errorsLoginFacebook.email;
        }
        return errorsLoginFacebook.copy(list);
    }

    public final List<String> component1() {
        return this.email;
    }

    public final ErrorsLoginFacebook copy(List<String> email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return new ErrorsLoginFacebook(email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ErrorsLoginFacebook) && Intrinsics.areEqual(this.email, ((ErrorsLoginFacebook) other).email);
    }

    public int hashCode() {
        return this.email.hashCode();
    }

    public String toString() {
        return "ErrorsLoginFacebook(email=" + this.email + ")";
    }

    public ErrorsLoginFacebook(List<String> email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.email = email;
    }

    public final List<String> getEmail() {
        return this.email;
    }
}
