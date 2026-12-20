package P6;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: P6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1011a implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f5919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5920f;

    public C1011a(IBinder iBinder, String str) {
        this.f5919e = iBinder;
        this.f5920f = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5919e;
    }
}
