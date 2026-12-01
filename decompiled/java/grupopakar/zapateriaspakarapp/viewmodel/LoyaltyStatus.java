package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.google.firebase.messaging.Constants;
import com.grupopakar.zapateriaspakarapp.dto.LoyaltyClientDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "", "<init>", "()V", "Loading", "NotRegistered", "Success", "Error", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Error;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Loading;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$NotRegistered;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Success;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class LoyaltyStatus {
    public static final int $stable = 0;

    public /* synthetic */ LoyaltyStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: UserViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Loading;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "<init>", "()V", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Loading extends LoyaltyStatus {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    private LoyaltyStatus() {
    }

    /* compiled from: UserViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$NotRegistered;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "<init>", "()V", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotRegistered extends LoyaltyStatus {
        public static final int $stable = 0;
        public static final NotRegistered INSTANCE = new NotRegistered();

        private NotRegistered() {
            super(null);
        }
    }

    /* compiled from: UserViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Success;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;)V", "getData", "()Lcom/grupopakar/zapateriaspakarapp/dto/LoyaltyClientDTO;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Success extends LoyaltyStatus {
        public static final int $stable = 8;
        private final LoyaltyClientDTO data;

        public static /* synthetic */ Success copy$default(Success success, LoyaltyClientDTO loyaltyClientDTO, int i, Object obj) {
            if ((i & 1) != 0) {
                loyaltyClientDTO = success.data;
            }
            return success.copy(loyaltyClientDTO);
        }

        /* renamed from: component1, reason: from getter */
        public final LoyaltyClientDTO getData() {
            return this.data;
        }

        public final Success copy(LoyaltyClientDTO data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(LoyaltyClientDTO data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public final LoyaltyClientDTO getData() {
            return this.data;
        }
    }

    /* compiled from: UserViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus$Error;", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/LoyaltyStatus;", "<init>", "()V", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Error extends LoyaltyStatus {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }
}
