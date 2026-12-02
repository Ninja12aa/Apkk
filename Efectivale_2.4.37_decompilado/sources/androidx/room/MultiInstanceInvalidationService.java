package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.room.IMultiInstanceInvalidationService;
import java.util.HashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* renamed from: b, reason: collision with root package name */
    int f4319b = 0;

    /* renamed from: e, reason: collision with root package name */
    final HashMap f4320e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    final RemoteCallbackList f4321f = new a();

    /* renamed from: g, reason: collision with root package name */
    private final IMultiInstanceInvalidationService.a f4322g = new b();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends RemoteCallbackList {
        a() {
        }

        @Override // android.os.RemoteCallbackList
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, Object obj) {
            HashMap hashMap = MultiInstanceInvalidationService.this.f4320e;
            Integer num = (Integer) obj;
            num.intValue();
            hashMap.remove(num);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends IMultiInstanceInvalidationService.a {
        b() {
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public void A0(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i6) {
            synchronized (MultiInstanceInvalidationService.this.f4321f) {
                MultiInstanceInvalidationService.this.f4321f.unregister(iMultiInstanceInvalidationCallback);
                MultiInstanceInvalidationService.this.f4320e.remove(Integer.valueOf(i6));
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public int B(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f4321f) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i6 = multiInstanceInvalidationService.f4319b + 1;
                    multiInstanceInvalidationService.f4319b = i6;
                    if (multiInstanceInvalidationService.f4321f.register(iMultiInstanceInvalidationCallback, Integer.valueOf(i6))) {
                        MultiInstanceInvalidationService.this.f4320e.put(Integer.valueOf(i6), str);
                        return i6;
                    }
                    MultiInstanceInvalidationService multiInstanceInvalidationService2 = MultiInstanceInvalidationService.this;
                    multiInstanceInvalidationService2.f4319b--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        public void u0(int i6, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f4321f) {
                try {
                    String str = (String) MultiInstanceInvalidationService.this.f4320e.get(Integer.valueOf(i6));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int beginBroadcast = MultiInstanceInvalidationService.this.f4321f.beginBroadcast();
                    for (int i7 = 0; i7 < beginBroadcast; i7++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f4321f.getBroadcastCookie(i7);
                            int intValue = num.intValue();
                            String str2 = (String) MultiInstanceInvalidationService.this.f4320e.get(num);
                            if (i6 != intValue && str.equals(str2)) {
                                try {
                                    ((IMultiInstanceInvalidationCallback) MultiInstanceInvalidationService.this.f4321f.getBroadcastItem(i7)).q(strArr);
                                } catch (RemoteException e6) {
                                    Log.w("ROOM", "Error invoking a remote callback", e6);
                                }
                            }
                        } finally {
                            MultiInstanceInvalidationService.this.f4321f.finishBroadcast();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4322g;
    }
}
