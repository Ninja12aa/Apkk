package com.easytrip.user.core.util;

import androidx.exifinterface.media.ExifInterface;
import com.stripe.android.model.PaymentMethodOptionsParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Resource.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 &*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0001&B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JL\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\tHÖ\u0001R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/easytrip/user/core/util/Resource;", ExifInterface.GPS_DIRECTION_TRUE, "", "status", "Lcom/easytrip/user/core/util/Status;", "data", "msgRes", "", "msg", "", PaymentMethodOptionsParams.Blik.PARAM_CODE, "(Lcom/easytrip/user/core/util/Status;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;I)V", "getCode", "()I", "setCode", "(I)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMsg", "()Ljava/lang/String;", "getMsgRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatus", "()Lcom/easytrip/user/core/util/Status;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/easytrip/user/core/util/Status;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/String;I)Lcom/easytrip/user/core/util/Resource;", "equals", "", "other", "hashCode", "toString", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Resource<T> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int code;
    private final T data;
    private final String msg;
    private final Integer msgRes;
    private final Status status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Resource copy$default(Resource resource, Status status, Object obj, Integer num, String str, int i, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            status = resource.status;
        }
        T t = obj;
        if ((i2 & 2) != 0) {
            t = resource.data;
        }
        T t2 = t;
        if ((i2 & 4) != 0) {
            num = resource.msgRes;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            str = resource.msg;
        }
        String str2 = str;
        if ((i2 & 16) != 0) {
            i = resource.code;
        }
        return resource.copy(status, t2, num2, str2, i);
    }

    /* renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    public final T component2() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getMsgRes() {
        return this.msgRes;
    }

    /* renamed from: component4, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* renamed from: component5, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    public final Resource<T> copy(Status status, T data, Integer msgRes, String msg, int code) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new Resource<>(status, data, msgRes, msg, code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resource)) {
            return false;
        }
        Resource resource = (Resource) other;
        return this.status == resource.status && Intrinsics.areEqual(this.data, resource.data) && Intrinsics.areEqual(this.msgRes, resource.msgRes) && Intrinsics.areEqual(this.msg, resource.msg) && this.code == resource.code;
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        T t = this.data;
        int hashCode2 = (hashCode + (t == null ? 0 : t.hashCode())) * 31;
        Integer num = this.msgRes;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.msg;
        return ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.code;
    }

    public String toString() {
        return "Resource(status=" + this.status + ", data=" + this.data + ", msgRes=" + this.msgRes + ", msg=" + this.msg + ", code=" + this.code + ")";
    }

    public Resource(Status status, T t, Integer num, String str, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.data = t;
        this.msgRes = num;
        this.msg = str;
        this.code = i;
    }

    public /* synthetic */ Resource(Status status, Object obj, Integer num, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, obj, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? 0 : i);
    }

    public final Status getStatus() {
        return this.status;
    }

    public final T getData() {
        return this.data;
    }

    public final Integer getMsgRes() {
        return this.msgRes;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    /* compiled from: Resource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JE\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u0001H\u00052\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u0001H\u0005¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\b\u0010\n\u001a\u0004\u0018\u0001H\u0005¢\u0006\u0002\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/easytrip/user/core/util/Resource$Companion;", "", "()V", "error", "Lcom/easytrip/user/core/util/Resource;", ExifInterface.GPS_DIRECTION_TRUE, "msg", "", "msgRes", "", "data", PaymentMethodOptionsParams.Blik.PARAM_CODE, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Object;I)Lcom/easytrip/user/core/util/Resource;", "loading", "(Ljava/lang/Object;)Lcom/easytrip/user/core/util/Resource;", "success", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> Resource<T> success(T data) {
            return new Resource<>(Status.SUCCESS, data, null, null, 0, 16, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Resource error$default(Companion companion, String str, Integer num, Object obj, int i, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                num = null;
            }
            if ((i2 & 4) != 0) {
                obj = null;
            }
            if ((i2 & 8) != 0) {
                i = 0;
            }
            return companion.error(str, num, obj, i);
        }

        public final <T> Resource<T> error(String msg, Integer msgRes, T data, int code) {
            return new Resource<>(Status.ERROR, data, msgRes, msg, code);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Resource loading$default(Companion companion, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = null;
            }
            return companion.loading(obj);
        }

        public final <T> Resource<T> loading(T data) {
            return new Resource<>(Status.LOADING, data, null, null, 0, 16, null);
        }
    }
}
