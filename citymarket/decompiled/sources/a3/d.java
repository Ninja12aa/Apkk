package a3;

import android.content.Context;
import org.sqldroid.ISQLDroidData;
import u3.g0;

/* loaded from: classes.dex */
public class d implements ISQLDroidData {

    /* renamed from: a, reason: collision with root package name */
    private Context f463a;

    public d(Context context) {
        this.f463a = context;
    }

    @Override // org.sqldroid.ISQLDroidData
    public String getSQLDroidData() {
        g0.f34465j.b("getSQLDroidData called, getDeviceStorageValue");
        return new e(this.f463a).a();
    }
}
