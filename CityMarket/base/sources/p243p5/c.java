package p243p5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p275r5.C3246o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = s.f34452a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f34409d = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f34410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34412c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public f f34413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f34414b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f34415c;

        @NonNull
        public final c a() {
            c cVar = new c(this.f34413a, this.f34414b);
            cVar.f34412c = this.f34415c;
            return cVar;
        }
    }

    static {
        a aVar = new a();
        aVar.f34415c = true;
        aVar.a();
    }

    public c(f fVar, boolean z10) {
        this.f34410a = fVar;
        this.f34411b = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return C3246o.a(this.f34410a, cVar.f34410a) && this.f34412c == cVar.f34412c && this.f34411b == cVar.f34411b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34410a, Boolean.valueOf(this.f34412c), Boolean.valueOf(this.f34411b)});
    }

    @NonNull
    public final String toString() {
        String strValueOf = String.valueOf(this.f34410a);
        return Dc.a.m(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        if (this.f34412c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 1, this.f34410a, i10);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f34411b ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
