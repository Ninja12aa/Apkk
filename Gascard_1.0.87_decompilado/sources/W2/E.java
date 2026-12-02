package W2;

import X2.C0649b;
import X2.C0650c;
import X2.C0651d;
import X2.C0652e;
import X2.C0653f;
import X2.C0654g;
import X2.C0655h;
import X2.C0656i;
import X2.I;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4827a;

    public /* synthetic */ E(int i6) {
        this.f4827a = i6;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: CFG modification limit reached, blocks count: 664
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:64)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    @Override // android.os.Parcelable.Creator
    public final java.lang.Object createFromParcel(android.os.Parcel r30) {
        /*
            Method dump skipped, instructions count: 2456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W2.E.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f4827a) {
            case 0:
                return new C[i6];
            case 1:
                return new C0645d[i6];
            case 2:
                return new C0647f[i6];
            case 3:
                return new k[i6];
            case 4:
                return new LatLngBounds[i6];
            case 5:
                return new LatLng[i6];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new m[i6];
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new o[i6];
            case 8:
                return new p[i6];
            case 9:
                return new t[i6];
            case 10:
                return new v[i6];
            case 11:
                return new I[i6];
            case 12:
                return new C0650c[i6];
            case 13:
                return new C0651d[i6];
            case 14:
                return new C0652e[i6];
            case 15:
                return new C0653f[i6];
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                return new C0654g[i6];
            case 17:
                return new C0655h[i6];
            case 18:
                return new C0656i[i6];
            case 19:
                return new X2.j[i6];
            case 20:
                return new X2.k[i6];
            case 21:
                return new X2.l[i6];
            case 22:
                return new C0649b[i6];
            case 23:
                return new X2.m[i6];
            case 24:
                return new X2.n[i6];
            case 25:
                return new X2.o[i6];
            case 26:
                return new X2.p[i6];
            case 27:
                return new X2.q[i6];
            case 28:
                return new X2.r[i6];
            default:
                return new X2.s[i6];
        }
    }
}
