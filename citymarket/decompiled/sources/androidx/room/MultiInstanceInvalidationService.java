package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.c;
import java.util.HashMap;

/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: a, reason: collision with root package name */
    int f4450a = 0;

    /* renamed from: b, reason: collision with root package name */
    final HashMap f4451b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final RemoteCallbackList f4452c = new a();

    /* renamed from: d, reason: collision with root package name */
    private final c.a f4453d = new b();

    class a extends RemoteCallbackList {
        a() {
        }

        @Override // android.os.RemoteCallbackList
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(androidx.room.b bVar, Object obj) {
            MultiInstanceInvalidationService.this.f4451b.remove(Integer.valueOf(((Integer) obj).intValue()));
        }
    }

    class b extends c.a {
        b() {
        }

        @Override // androidx.room.c
        public int b(androidx.room.b bVar, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f4452c) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i10 = multiInstanceInvalidationService.f4450a + 1;
                    multiInstanceInvalidationService.f4450a = i10;
                    if (multiInstanceInvalidationService.f4452c.register(bVar, Integer.valueOf(i10))) {
                        MultiInstanceInvalidationService.this.f4451b.put(Integer.valueOf(i10), str);
                        return i10;
                    }
                    MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                    multiInstanceInvalidationService2.f4450a--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.c
        public void j(int i10, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f4452c) {
                try {
                    String str = (String) MultiInstanceInvalidationService.this.f4451b.get(Integer.valueOf(i10));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int beginBroadcast = MultiInstanceInvalidationService.this.f4452c.beginBroadcast();
                    for (int i11 = 0; i11 < beginBroadcast; i11++) {
                        try {
                            int intValue = ((Integer) MultiInstanceInvalidationService.this.f4452c.getBroadcastCookie(i11)).intValue();
                            String str2 = (String) MultiInstanceInvalidationService.this.f4451b.get(Integer.valueOf(intValue));
                            if (i10 != intValue && str.equals(str2)) {
                                try {
                                    ((androidx.room.b) MultiInstanceInvalidationService.this.f4452c.getBroadcastItem(i11)).a(strArr);
                                } catch (RemoteException e10) {
                                    Log.w("ROOM", "Error invoking a remote callback", e10);
                                }
                            }
                        } finally {
                            MultiInstanceInvalidationService.this.f4452c.finishBroadcast();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.c
        public void n(androidx.room.b bVar, int i10) {
            synchronized (MultiInstanceInvalidationService.this.f4452c) {
                MultiInstanceInvalidationService.this.f4452c.unregister(bVar);
                MultiInstanceInvalidationService.this.f4451b.remove(Integer.valueOf(i10));
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4453d;
    }
}
