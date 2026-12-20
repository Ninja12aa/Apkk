package com.google.mlkit.vision.common.internal;

import android.graphics.Matrix;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class VisionImageMetadataParcel extends a {

    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new zzg();
    public final int height;
    public final int rotation;
    public final long timestampMillis;
    public final int width;
    public final int zza;

    public VisionImageMetadataParcel(int i10, int i11, int i12, long j10, int i13) {
        this.width = i10;
        this.height = i11;
        this.zza = i12;
        this.timestampMillis = j10;
        this.rotation = i13;
    }

    public Matrix getUprightRotationMatrix() {
        return ImageUtils.getInstance().getUprightRotationMatrix(this.width, this.height, this.rotation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        int i11 = this.width;
        c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        int i12 = this.height;
        c.o(parcel, 2, 4);
        parcel.writeInt(i12);
        int i13 = this.zza;
        c.o(parcel, 3, 4);
        parcel.writeInt(i13);
        long j10 = this.timestampMillis;
        c.o(parcel, 4, 8);
        parcel.writeLong(j10);
        int i14 = this.rotation;
        c.o(parcel, 5, 4);
        parcel.writeInt(i14);
        c.q(iP, parcel);
    }
}
