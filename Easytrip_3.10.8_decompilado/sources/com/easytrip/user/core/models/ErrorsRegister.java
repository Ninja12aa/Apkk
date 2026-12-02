package com.easytrip.user.core.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ErrorsRegister.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/core/models/ErrorsRegister;", "", "email", "", "", "accept", "(Ljava/util/List;Ljava/util/List;)V", "getAccept", "()Ljava/util/List;", "getEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ErrorsRegister {
    private final List<String> accept;
    private final List<String> email;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorsRegister copy$default(ErrorsRegister errorsRegister, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = errorsRegister.email;
        }
        if ((i & 2) != 0) {
            list2 = errorsRegister.accept;
        }
        return errorsRegister.copy(list, list2);
    }

    public final List<String> component1() {
        return this.email;
    }

    public final List<String> component2() {
        return this.accept;
    }

    public final ErrorsRegister copy(List<String> email, List<String> accept) {
        return new ErrorsRegister(email, accept);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorsRegister)) {
            return false;
        }
        ErrorsRegister errorsRegister = (ErrorsRegister) other;
        return Intrinsics.areEqual(this.email, errorsRegister.email) && Intrinsics.areEqual(this.accept, errorsRegister.accept);
    }

    public int hashCode() {
        List<String> list = this.email;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.accept;
        return hashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "ErrorsRegister(email=" + this.email + ", accept=" + this.accept + ")";
    }

    public ErrorsRegister(List<String> list, List<String> list2) {
        this.email = list;
        this.accept = list2;
    }

    public final List<String> getEmail() {
        return this.email;
    }

    public final List<String> getAccept() {
        return this.accept;
    }
}
