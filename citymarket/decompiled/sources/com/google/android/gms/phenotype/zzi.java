package com.google.android.gms.phenotype;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.maps.android.BuildConfig;
import java.util.Arrays;
import java.util.Comparator;

@SafeParcelable.Class(creator = "FlagCreator")
@SafeParcelable.Reserved({1})
/* loaded from: classes2.dex */
public final class zzi extends AbstractSafeParcelable implements Comparable<zzi> {
    public static final Parcelable.Creator<zzi> CREATOR = new zzk();
    private static final Comparator<zzi> zzai = new zzj();

    @SafeParcelable.Field(id = 2)
    public final String name;

    @SafeParcelable.Field(id = 3)
    private final long zzab;

    @SafeParcelable.Field(id = 4)
    private final boolean zzac;

    @SafeParcelable.Field(id = 5)
    private final double zzad;

    @SafeParcelable.Field(id = 6)
    private final String zzae;

    @SafeParcelable.Field(id = 7)
    private final byte[] zzaf;

    @SafeParcelable.Field(id = 8)
    private final int zzag;

    @SafeParcelable.Field(id = 9)
    public final int zzah;

    @SafeParcelable.Constructor
    public zzi(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) long j10, @SafeParcelable.Param(id = 4) boolean z10, @SafeParcelable.Param(id = 5) double d10, @SafeParcelable.Param(id = 6) String str2, @SafeParcelable.Param(id = 7) byte[] bArr, @SafeParcelable.Param(id = 8) int i10, @SafeParcelable.Param(id = 9) int i11) {
        this.name = str;
        this.zzab = j10;
        this.zzac = z10;
        this.zzad = d10;
        this.zzae = str2;
        this.zzaf = bArr;
        this.zzag = i10;
        this.zzah = i11;
    }

    private static int compare(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(zzi zziVar) {
        zzi zziVar2 = zziVar;
        int compareTo = this.name.compareTo(zziVar2.name);
        if (compareTo != 0) {
            return compareTo;
        }
        int compare = compare(this.zzag, zziVar2.zzag);
        if (compare != 0) {
            return compare;
        }
        int i10 = this.zzag;
        if (i10 == 1) {
            long j10 = this.zzab;
            long j11 = zziVar2.zzab;
            if (j10 < j11) {
                return -1;
            }
            return j10 == j11 ? 0 : 1;
        }
        if (i10 == 2) {
            boolean z10 = this.zzac;
            if (z10 == zziVar2.zzac) {
                return 0;
            }
            return z10 ? 1 : -1;
        }
        if (i10 == 3) {
            return Double.compare(this.zzad, zziVar2.zzad);
        }
        if (i10 == 4) {
            String str = this.zzae;
            String str2 = zziVar2.zzae;
            if (str == str2) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }
        if (i10 != 5) {
            int i11 = this.zzag;
            StringBuilder sb2 = new StringBuilder(31);
            sb2.append("Invalid enum value: ");
            sb2.append(i11);
            throw new AssertionError(sb2.toString());
        }
        byte[] bArr = this.zzaf;
        byte[] bArr2 = zziVar2.zzaf;
        if (bArr == bArr2) {
            return 0;
        }
        if (bArr == null) {
            return -1;
        }
        if (bArr2 == null) {
            return 1;
        }
        for (int i12 = 0; i12 < Math.min(this.zzaf.length, zziVar2.zzaf.length); i12++) {
            int i13 = this.zzaf[i12] - zziVar2.zzaf[i12];
            if (i13 != 0) {
                return i13;
            }
        }
        return compare(this.zzaf.length, zziVar2.zzaf.length);
    }

    public final boolean equals(Object obj) {
        int i10;
        if (obj instanceof zzi) {
            zzi zziVar = (zzi) obj;
            if (zzn.equals(this.name, zziVar.name) && (i10 = this.zzag) == zziVar.zzag && this.zzah == zziVar.zzah) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return this.zzac == zziVar.zzac;
                    }
                    if (i10 == 3) {
                        return this.zzad == zziVar.zzad;
                    }
                    if (i10 == 4) {
                        return zzn.equals(this.zzae, zziVar.zzae);
                    }
                    if (i10 == 5) {
                        return Arrays.equals(this.zzaf, zziVar.zzaf);
                    }
                    int i11 = this.zzag;
                    StringBuilder sb2 = new StringBuilder(31);
                    sb2.append("Invalid enum value: ");
                    sb2.append(i11);
                    throw new AssertionError(sb2.toString());
                }
                if (this.zzab == zziVar.zzab) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Flag(");
        sb2.append(this.name);
        sb2.append(", ");
        int i10 = this.zzag;
        if (i10 == 1) {
            sb2.append(this.zzab);
        } else if (i10 == 2) {
            sb2.append(this.zzac);
        } else if (i10 != 3) {
            if (i10 == 4) {
                sb2.append("'");
                str = this.zzae;
            } else {
                if (i10 != 5) {
                    String str2 = this.name;
                    int i11 = this.zzag;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 27);
                    sb3.append("Invalid type: ");
                    sb3.append(str2);
                    sb3.append(", ");
                    sb3.append(i11);
                    throw new AssertionError(sb3.toString());
                }
                if (this.zzaf == null) {
                    sb2.append(BuildConfig.TRAVIS);
                } else {
                    sb2.append("'");
                    str = Base64.encodeToString(this.zzaf, 3);
                }
            }
            sb2.append(str);
            sb2.append("'");
        } else {
            sb2.append(this.zzad);
        }
        sb2.append(", ");
        sb2.append(this.zzag);
        sb2.append(", ");
        sb2.append(this.zzah);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzab);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzac);
        SafeParcelWriter.writeDouble(parcel, 5, this.zzad);
        SafeParcelWriter.writeString(parcel, 6, this.zzae, false);
        SafeParcelWriter.writeByteArray(parcel, 7, this.zzaf, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zzag);
        SafeParcelWriter.writeInt(parcel, 9, this.zzah);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }
}
