package com.huawei.hms.support.api.entity.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.core.aidl.f;

/* JADX INFO: loaded from: classes3.dex */
public class Scope implements f, Parcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22957a;

    public class a implements Parcelable.Creator<Scope> {
        @Override // android.os.Parcelable.Creator
        public final Scope createFromParcel(Parcel parcel) {
            return new Scope(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Scope[] newArray(int i10) {
            return new Scope[i10];
        }
    }

    public Scope() {
        this.f22957a = null;
    }

    public Scope(Parcel parcel) {
        this.f22957a = parcel.readString();
    }

    public Scope(String str) {
        this.f22957a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return Objects.equal(this.f22957a, ((Scope) obj).f22957a);
        }
        return false;
    }

    @Deprecated
    public boolean equeals(Object obj) {
        return equals(obj);
    }

    public String getScopeUri() {
        return this.f22957a;
    }

    public final int hashCode() {
        String str = this.f22957a;
        return str == null ? super.hashCode() : str.hashCode();
    }

    public final String toString() {
        return this.f22957a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f22957a);
    }
}
