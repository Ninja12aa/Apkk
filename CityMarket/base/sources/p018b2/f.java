package p018b2;

import com.baseflow.geolocator.errors.ErrorCodes;
import io.flutter.plugin.common.MethodChannel;
import p034c2.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f16204a;

    @Override // p034c2.a
    public void b(ErrorCodes errorCodes) {
        this.f16204a.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }
}
