package com.huawei.hms.common.webserverpic;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class WebServerPic {
    public static final Parcelable.Creator<WebServerPic> CREATOR = new WebServerPicCreator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f22841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22843c;

    public WebServerPic(Uri uri) {
        this(uri, 0, 0);
    }

    public WebServerPic(Uri uri, int i10, int i11) {
        this.f22841a = uri;
        this.f22842b = i10;
        this.f22843c = i11;
        if (uri == null) {
            throw new IllegalArgumentException("url is not able to be null");
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("width and height should be positive or 0");
        }
    }

    public final int getHeight() {
        return this.f22843c;
    }

    public final Uri getUrl() {
        return this.f22841a;
    }

    public final int getWidth() {
        return this.f22842b;
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        return "Image " + this.f22842b + "x" + this.f22843c + " " + this.f22841a.toString();
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        Preconditions.checkNotNull(parcel);
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, getUrl(), i10, false);
        SafeParcelWriter.writeInt(parcel, 2, getWidth());
        SafeParcelWriter.writeInt(parcel, 3, getHeight());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
