package c0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import c.AbstractBinderC0740b;
import c.InterfaceC0741c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6308a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f6309b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6310c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public HashSet f6311d = new HashSet();

    public M(Context context) {
        this.f6308a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f6309b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(L l4) {
        boolean z3;
        ArrayDeque arrayDeque = l4.f6306d;
        ComponentName componentName = l4.f6303a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (!arrayDeque.isEmpty()) {
            if (l4.f6304b) {
                z3 = true;
            } else {
                Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
                Context context = this.f6308a;
                boolean bindService = context.bindService(component, this, 33);
                l4.f6304b = bindService;
                if (bindService) {
                    l4.f6307e = 0;
                } else {
                    Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                    context.unbindService(this);
                }
                z3 = l4.f6304b;
            }
            if (z3 && l4.f6305c != null) {
                while (true) {
                    C0751J c0751j = (C0751J) arrayDeque.peek();
                    if (c0751j == null) {
                        break;
                    }
                    try {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Sending task " + c0751j);
                        }
                        c0751j.a(l4.f6305c);
                        arrayDeque.remove();
                    } catch (DeadObjectException unused) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Remote service has died: " + componentName);
                        }
                    } catch (RemoteException e5) {
                        Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e5);
                    }
                }
                if (!arrayDeque.isEmpty()) {
                    b(l4);
                    return;
                }
                return;
            }
            b(l4);
        }
    }

    public final void b(L l4) {
        ComponentName componentName = l4.f6303a;
        ArrayDeque arrayDeque = l4.f6306d;
        Handler handler = this.f6309b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i6 = l4.f6307e;
        int i7 = i6 + 1;
        l4.f6307e = i7;
        if (i7 > 6) {
            Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + l4.f6307e + " retries");
            arrayDeque.clear();
            return;
        }
        int i8 = (1 << i6) * 1000;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Scheduling retry for " + i8 + " ms");
        }
        handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i8);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [c.a, java.lang.Object] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i6 = message.what;
        InterfaceC0741c interfaceC0741c = null;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        return false;
                    }
                    L l4 = (L) this.f6310c.get((ComponentName) message.obj);
                    if (l4 != null) {
                        a(l4);
                        return true;
                    }
                } else {
                    L l6 = (L) this.f6310c.get((ComponentName) message.obj);
                    if (l6 != null) {
                        if (l6.f6304b) {
                            this.f6308a.unbindService(this);
                            l6.f6304b = false;
                        }
                        l6.f6305c = null;
                        return true;
                    }
                }
            } else {
                K k6 = (K) message.obj;
                ComponentName componentName = k6.f6301a;
                IBinder iBinder = k6.f6302b;
                L l7 = (L) this.f6310c.get(componentName);
                if (l7 != null) {
                    int i7 = AbstractBinderC0740b.f6273e;
                    if (iBinder != null) {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0741c.f6274c);
                        if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0741c)) {
                            interfaceC0741c = (InterfaceC0741c) queryLocalInterface;
                        } else {
                            ?? obj = new Object();
                            obj.f6272e = iBinder;
                            interfaceC0741c = obj;
                        }
                    }
                    l7.f6305c = interfaceC0741c;
                    l7.f6307e = 0;
                    a(l7);
                    return true;
                }
            }
        } else {
            C0751J c0751j = (C0751J) message.obj;
            String string = Settings.Secure.getString(this.f6308a.getContentResolver(), "enabled_notification_listeners");
            synchronized (N.f6312c) {
                if (string != null) {
                    try {
                        if (!string.equals(N.f6313d)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            N.f6314e = hashSet2;
                            N.f6313d = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = N.f6314e;
            }
            if (!hashSet.equals(this.f6311d)) {
                this.f6311d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f6308a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName2);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName3 = (ComponentName) it.next();
                    if (!this.f6310c.containsKey(componentName3)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                        }
                        this.f6310c.put(componentName3, new L(componentName3));
                    }
                }
                Iterator it2 = this.f6310c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        L l8 = (L) entry.getValue();
                        if (l8.f6304b) {
                            this.f6308a.unbindService(this);
                            l8.f6304b = false;
                        }
                        l8.f6305c = null;
                        it2.remove();
                    }
                }
            }
            for (L l9 : this.f6310c.values()) {
                l9.f6306d.add(c0751j);
                a(l9);
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f6309b.obtainMessage(1, new K(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f6309b.obtainMessage(2, componentName).sendToTarget();
    }
}
