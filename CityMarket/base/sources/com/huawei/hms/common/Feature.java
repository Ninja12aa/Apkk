package com.huawei.hms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import io.flutter.plugins.firebase.analytics.Constants;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class Feature extends AbstractSafeParcelable {
    public static final int ARGS_NAME = 1;
    public static final int ARGS_SVC_VER = 2;
    public static final int ARGS_VER = 3;
    public static final Parcelable.Creator<Feature> CREATOR = new FeatureCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public final int f22689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22690c;

    public Feature(String str, int i10, long j10) {
        this.f22688a = str;
        this.f22689b = i10;
        this.f22690c = j10;
    }

    public Feature(String str, long j10) {
        this(str, -1, j10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Feature)) {
            return false;
        }
        Feature feature = (Feature) obj;
        return this.f22688a.equals(feature.getName()) && getVersion() == feature.getVersion();
    }

    public String getName() {
        return this.f22688a;
    }

    public long getVersion() {
        long j10 = this.f22690c;
        return -1 == j10 ? this.f22689b : j10;
    }

    public int hashCode() {
        return Objects.hashCode(getName(), Long.valueOf(getVersion()));
    }

    public String toString() {
        return Objects.toStringHelper(this).add(Constants.NAME, getName()).add("version", Long.valueOf(getVersion())).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        if (parcel == null) {
            return;
        }
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getName(), false);
        SafeParcelWriter.writeInt(parcel, 2, this.f22689b);
        SafeParcelWriter.writeLong(parcel, 3, getVersion());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
