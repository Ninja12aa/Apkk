package k0;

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
import c.AbstractBinderC0706b;
import c.C0705a;
import c.InterfaceC0707c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class q implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10445a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f10446b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f10447c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public HashSet f10448d = new HashSet();

    public q(Context context) {
        this.f10445a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f10446b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(p pVar) {
        boolean z2;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = pVar.f10440a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + pVar.f10443d.size() + " queued tasks");
        }
        if (pVar.f10443d.isEmpty()) {
            return;
        }
        if (pVar.f10441b) {
            z2 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f10445a;
            boolean bindService = context.bindService(component, this, 33);
            pVar.f10441b = bindService;
            if (bindService) {
                pVar.f10444e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z2 = pVar.f10441b;
        }
        if (!z2 || pVar.f10442c == null) {
            b(pVar);
            return;
        }
        while (true) {
            arrayDeque = pVar.f10443d;
            n nVar = (n) arrayDeque.peek();
            if (nVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + nVar);
                }
                nVar.a(pVar.f10442c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e6) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e6);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(pVar);
    }

    public final void b(p pVar) {
        Handler handler = this.f10446b;
        ComponentName componentName = pVar.f10440a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i5 = pVar.f10444e;
        int i6 = i5 + 1;
        pVar.f10444e = i6;
        if (i6 <= 6) {
            int i7 = (1 << i5) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i7 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i7);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = pVar.f10443d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(pVar.f10444e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i5 = message.what;
        InterfaceC0707c interfaceC0707c = null;
        if (i5 == 0) {
            n nVar = (n) message.obj;
            String string = Settings.Secure.getString(this.f10445a.getContentResolver(), "enabled_notification_listeners");
            synchronized (r.f10449b) {
                if (string != null) {
                    try {
                        if (!string.equals(r.f10450c)) {
                            String[] split = string.split(":", -1);
                            HashSet hashSet2 = new HashSet(split.length);
                            for (String str : split) {
                                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                                if (unflattenFromString != null) {
                                    hashSet2.add(unflattenFromString.getPackageName());
                                }
                            }
                            r.f10451d = hashSet2;
                            r.f10450c = string;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                hashSet = r.f10451d;
            }
            if (!hashSet.equals(this.f10448d)) {
                this.f10448d = hashSet;
                List<ResolveInfo> queryIntentServices = this.f10445a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.f10447c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.f10447c.put(componentName2, new p(componentName2));
                    }
                }
                Iterator it2 = this.f10447c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        p pVar = (p) entry.getValue();
                        if (pVar.f10441b) {
                            this.f10445a.unbindService(this);
                            pVar.f10441b = false;
                        }
                        pVar.f10442c = null;
                        it2.remove();
                    }
                }
            }
            for (p pVar2 : this.f10447c.values()) {
                pVar2.f10443d.add(nVar);
                a(pVar2);
            }
        } else if (i5 == 1) {
            o oVar = (o) message.obj;
            ComponentName componentName3 = oVar.f10438a;
            IBinder iBinder = oVar.f10439b;
            p pVar3 = (p) this.f10447c.get(componentName3);
            if (pVar3 != null) {
                int i6 = AbstractBinderC0706b.f6400c;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0707c.f6401a);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0707c)) {
                        C0705a c0705a = new C0705a();
                        c0705a.f6399c = iBinder;
                        interfaceC0707c = c0705a;
                    } else {
                        interfaceC0707c = (InterfaceC0707c) queryLocalInterface;
                    }
                }
                pVar3.f10442c = interfaceC0707c;
                pVar3.f10444e = 0;
                a(pVar3);
                return true;
            }
        } else if (i5 == 2) {
            p pVar4 = (p) this.f10447c.get((ComponentName) message.obj);
            if (pVar4 != null) {
                if (pVar4.f10441b) {
                    this.f10445a.unbindService(this);
                    pVar4.f10441b = false;
                }
                pVar4.f10442c = null;
                return true;
            }
        } else {
            if (i5 != 3) {
                return false;
            }
            p pVar5 = (p) this.f10447c.get((ComponentName) message.obj);
            if (pVar5 != null) {
                a(pVar5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f10446b.obtainMessage(1, new o(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f10446b.obtainMessage(2, componentName).sendToTarget();
    }
}
