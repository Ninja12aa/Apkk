package com.huawei.hms.support.api.entity.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.core.aidl.f;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionInfo implements f, Parcelable {
    public static final Parcelable.Creator<PermissionInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @p373x8.a
    public String f22954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @p373x8.a
    public String f22955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @p373x8.a
    public String f22956c;

    public class a implements Parcelable.Creator<PermissionInfo> {
        @Override // android.os.Parcelable.Creator
        public final PermissionInfo createFromParcel(Parcel parcel) {
            return new PermissionInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PermissionInfo[] newArray(int i10) {
            return new PermissionInfo[i10];
        }
    }

    public PermissionInfo() {
    }

    public PermissionInfo(Parcel parcel) {
        if (parcel == null) {
            return;
        }
        this.f22954a = parcel.readString();
        this.f22955b = parcel.readString();
        this.f22956c = parcel.readString();
    }

    public PermissionInfo(String str, String str2, String str3) {
        this.f22954a = str;
        this.f22955b = str2;
        this.f22956c = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermissionInfo)) {
            return false;
        }
        PermissionInfo permissionInfo = (PermissionInfo) obj;
        return Objects.equal(this.f22954a, permissionInfo.f22954a) && Objects.equal(this.f22955b, permissionInfo.f22955b) && Objects.equal(this.f22956c, permissionInfo.f22956c);
    }

    public String getAppID() {
        return this.f22954a;
    }

    public String getPackageName() {
        return this.f22955b;
    }

    public String getPermission() {
        return this.f22956c;
    }

    public int hashCode() {
        return Objects.hashCode(this.f22954a, this.f22955b, this.f22956c);
    }

    public void setAppID(String str) {
        this.f22954a = str;
    }

    public void setPackageName(String str) {
        this.f22955b = str;
    }

    public void setPermission(String str) {
        this.f22956c = str;
    }

    public PermissionInfo setPermissionUri(String str) {
        this.f22956c = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        if (parcel == null) {
            return;
        }
        parcel.writeString(this.f22954a);
        parcel.writeString(this.f22955b);
        parcel.writeString(this.f22956c);
    }
}
