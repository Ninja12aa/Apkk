package com.easytrip.user.cases.billCancel;

import com.easytrip.user.core.models.Balance$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelBillFormState.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J<\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/easytrip/user/cases/billCancel/CancelBillFormState;", "", "idError", "", "reasonsError", "commentError", "isDataValid", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "getCommentError", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIdError", "()Z", "getReasonsError", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/easytrip/user/cases/billCancel/CancelBillFormState;", "equals", "other", "hashCode", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CancelBillFormState {
    private final Integer commentError;
    private final Integer idError;
    private final boolean isDataValid;
    private final Integer reasonsError;

    public CancelBillFormState() {
        this(null, null, null, false, 15, null);
    }

    public static /* synthetic */ CancelBillFormState copy$default(CancelBillFormState cancelBillFormState, Integer num, Integer num2, Integer num3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = cancelBillFormState.idError;
        }
        if ((i & 2) != 0) {
            num2 = cancelBillFormState.reasonsError;
        }
        if ((i & 4) != 0) {
            num3 = cancelBillFormState.commentError;
        }
        if ((i & 8) != 0) {
            z = cancelBillFormState.isDataValid;
        }
        return cancelBillFormState.copy(num, num2, num3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getIdError() {
        return this.idError;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getReasonsError() {
        return this.reasonsError;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getCommentError() {
        return this.commentError;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsDataValid() {
        return this.isDataValid;
    }

    public final CancelBillFormState copy(Integer idError, Integer reasonsError, Integer commentError, boolean isDataValid) {
        return new CancelBillFormState(idError, reasonsError, commentError, isDataValid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelBillFormState)) {
            return false;
        }
        CancelBillFormState cancelBillFormState = (CancelBillFormState) other;
        return Intrinsics.areEqual(this.idError, cancelBillFormState.idError) && Intrinsics.areEqual(this.reasonsError, cancelBillFormState.reasonsError) && Intrinsics.areEqual(this.commentError, cancelBillFormState.commentError) && this.isDataValid == cancelBillFormState.isDataValid;
    }

    public int hashCode() {
        Integer num = this.idError;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.reasonsError;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.commentError;
        return ((hashCode2 + (num3 != null ? num3.hashCode() : 0)) * 31) + Balance$$ExternalSyntheticBackport0.m(this.isDataValid);
    }

    public String toString() {
        return "CancelBillFormState(idError=" + this.idError + ", reasonsError=" + this.reasonsError + ", commentError=" + this.commentError + ", isDataValid=" + this.isDataValid + ")";
    }

    public CancelBillFormState(Integer num, Integer num2, Integer num3, boolean z) {
        this.idError = num;
        this.reasonsError = num2;
        this.commentError = num3;
        this.isDataValid = z;
    }

    public /* synthetic */ CancelBillFormState(Integer num, Integer num2, Integer num3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? false : z);
    }

    public final Integer getIdError() {
        return this.idError;
    }

    public final Integer getReasonsError() {
        return this.reasonsError;
    }

    public final Integer getCommentError() {
        return this.commentError;
    }

    public final boolean isDataValid() {
        return this.isDataValid;
    }
}
