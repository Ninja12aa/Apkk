package p333v;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.NonNull;
import p031c.b;

/* JADX INFO: compiled from: CustomTabsServiceConnection.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f36613a;

    /* JADX INFO: compiled from: CustomTabsServiceConnection.java */
    public class a extends n {
        public a(p pVar, b bVar, ComponentName componentName, Context context) {
            super(bVar, componentName, context);
        }
    }

    public abstract void a(@NonNull ComponentName componentName, @NonNull a aVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        b c0213a;
        if (this.f36613a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i10 = b.a.f16412e;
        if (iBinder == null) {
            c0213a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b.f16411b);
            c0213a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new b.a.C0213a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }
        a(componentName, new a(this, c0213a, componentName, this.f36613a));
    }
}
