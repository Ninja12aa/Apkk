package o;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final Object f32069a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final a.b f32070b;

    /* renamed from: c, reason: collision with root package name */
    private final a.a f32071c;

    /* renamed from: d, reason: collision with root package name */
    private final ComponentName f32072d;

    e(a.b bVar, a.a aVar, ComponentName componentName) {
        this.f32070b = bVar;
        this.f32071c = aVar;
        this.f32072d = componentName;
    }

    IBinder a() {
        return this.f32071c.asBinder();
    }

    ComponentName b() {
        return this.f32072d;
    }

    public boolean c(Uri uri, Bundle bundle, List list) {
        try {
            return this.f32070b.g(this.f32071c, uri, bundle, list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
