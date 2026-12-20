package P5;

import android.os.IInterface;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: renamed from: P5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1006a extends IInterface {
    @NonNull
    A5.b D(@NonNull LatLngBounds latLngBounds, int i10);

    @NonNull
    A5.b K(float f10);

    @NonNull
    A5.b L0(@NonNull LatLng latLng);

    @NonNull
    A5.b P2();

    @NonNull
    A5.b f1();

    @NonNull
    A5.b j3(float f10);

    @NonNull
    A5.b k2(int i10, int i11, float f10);

    @NonNull
    A5.b x2(@NonNull CameraPosition cameraPosition);

    @NonNull
    A5.b x3(@NonNull LatLng latLng, float f10);

    @NonNull
    A5.b y3(float f10, float f11);
}
