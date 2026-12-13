package com.google.android.gms.common.api.internal;

import S0.C0272w;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.AbstractBinderC0566a;
import com.google.android.gms.common.internal.InterfaceC0578m;
import com.google.android.gms.internal.base.zao;
import java.util.Objects;
import java.util.Set;
import org.apache.tika.utils.StringUtils;
import u3.C1283b;
import u3.C1287f;

/* loaded from: classes.dex */
public final class T implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10032a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10033b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10034c;

    public T(C0272w c0272w, C1283b c1283b) {
        this.f10033b = c1283b;
        Objects.requireNonNull(c0272w);
        this.f10034c = c0272w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0578m interfaceC0578m;
        Set set;
        InterfaceC0578m interfaceC0578m2 = null;
        switch (this.f10032a) {
            case 0:
                DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y = (DialogInterfaceOnCancelListenerC0565y) this.f10034c;
                if (dialogInterfaceOnCancelListenerC0565y.f10080a) {
                    S s5 = (S) this.f10033b;
                    C1283b c1283b = s5.f10031b;
                    if ((c1283b.f16532b == 0 || c1283b.f16533c == null) ? false : true) {
                        InterfaceC0553l interfaceC0553l = dialogInterfaceOnCancelListenerC0565y.mLifecycleFragment;
                        Activity activity = dialogInterfaceOnCancelListenerC0565y.getActivity();
                        PendingIntent pendingIntent = c1283b.f16533c;
                        com.google.android.gms.common.internal.D.g(pendingIntent);
                        int i9 = s5.f10030a;
                        int i10 = GoogleApiActivity.f9970b;
                        Intent intent = new Intent(activity, (Class<?>) GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i9);
                        intent.putExtra("notify_manager", false);
                        interfaceC0553l.startActivityForResult(intent, 1);
                        return;
                    }
                    Activity activity2 = dialogInterfaceOnCancelListenerC0565y.getActivity();
                    int i11 = c1283b.f16532b;
                    C1287f c1287f = dialogInterfaceOnCancelListenerC0565y.f10083d;
                    if (c1287f.a(i11, activity2, null) != null) {
                        c1287f.f(dialogInterfaceOnCancelListenerC0565y.getActivity(), dialogInterfaceOnCancelListenerC0565y.mLifecycleFragment, c1283b.f16532b, dialogInterfaceOnCancelListenerC0565y);
                        return;
                    }
                    if (c1283b.f16532b != 18) {
                        int i12 = s5.f10030a;
                        dialogInterfaceOnCancelListenerC0565y.f10081b.set(null);
                        dialogInterfaceOnCancelListenerC0565y.f10085f.h(c1283b, i12);
                        return;
                    }
                    Activity activity3 = dialogInterfaceOnCancelListenerC0565y.getActivity();
                    ProgressBar progressBar = new ProgressBar(activity3, null, R.attr.progressBarStyleLarge);
                    progressBar.setIndeterminate(true);
                    progressBar.setVisibility(0);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity3);
                    builder.setView(progressBar);
                    builder.setMessage(com.google.android.gms.common.internal.w.b(activity3, 18));
                    builder.setPositiveButton(StringUtils.EMPTY, (DialogInterface.OnClickListener) null);
                    AlertDialog create = builder.create();
                    C1287f.h(activity3, create, "GooglePlayServicesUpdatingDialog", dialogInterfaceOnCancelListenerC0565y);
                    Context applicationContext = dialogInterfaceOnCancelListenerC0565y.getActivity().getApplicationContext();
                    C0564x c0564x = new C0564x(this, create);
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                    intentFilter.addDataScheme("package");
                    J5.E e9 = new J5.E(c0564x);
                    J.d.d(applicationContext, e9, intentFilter);
                    e9.f3841c = applicationContext;
                    if (u3.j.b(applicationContext)) {
                        return;
                    }
                    DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y2 = (DialogInterfaceOnCancelListenerC0565y) this.f10034c;
                    dialogInterfaceOnCancelListenerC0565y2.f10081b.set(null);
                    zao zaoVar = dialogInterfaceOnCancelListenerC0565y2.f10085f.f10056A;
                    zaoVar.sendMessage(zaoVar.obtainMessage(3));
                    if (create.isShowing()) {
                        create.dismiss();
                    }
                    synchronized (e9) {
                        try {
                            Context context = (Context) e9.f3841c;
                            if (context != null) {
                                context.unregisterReceiver(e9);
                            }
                            e9.f3841c = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
            case 1:
                C0272w c0272w = (C0272w) this.f10034c;
                A a2 = (A) ((C0548g) c0272w.f6190f).f10067w.get((C0542a) c0272w.f6187c);
                if (a2 == null) {
                    return;
                }
                C1283b c1283b2 = (C1283b) this.f10033b;
                if (!c1283b2.h()) {
                    a2.o(c1283b2, null);
                    return;
                }
                c0272w.f6185a = true;
                com.google.android.gms.common.api.g gVar = (com.google.android.gms.common.api.g) c0272w.f6186b;
                if (gVar.requiresSignIn()) {
                    if (!c0272w.f6185a || (interfaceC0578m = (InterfaceC0578m) c0272w.f6188d) == null) {
                        return;
                    }
                    gVar.getRemoteService(interfaceC0578m, (Set) c0272w.f6189e);
                    return;
                }
                try {
                    gVar.getRemoteService(null, gVar.getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException e10) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
                    gVar.disconnect("Failed to get service from broker.");
                    a2.o(new C1283b(10), null);
                    return;
                }
            default:
                I i13 = (I) this.f10034c;
                i13.getClass();
                M3.g gVar2 = (M3.g) this.f10033b;
                C1283b c1283b3 = gVar2.f4379b;
                if (c1283b3.h()) {
                    com.google.android.gms.common.internal.A a4 = gVar2.f4380c;
                    com.google.android.gms.common.internal.D.g(a4);
                    C1283b c1283b4 = a4.f10096c;
                    if (!c1283b4.h()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c1283b4)), new Exception());
                        i13.f10018k.c(c1283b4);
                        i13.f10017f.disconnect();
                        return;
                    }
                    C0272w c0272w2 = i13.f10018k;
                    IBinder iBinder = a4.f10095b;
                    if (iBinder != null) {
                        int i14 = AbstractBinderC0566a.f10144a;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        interfaceC0578m2 = queryLocalInterface instanceof InterfaceC0578m ? (InterfaceC0578m) queryLocalInterface : new com.google.android.gms.common.internal.S(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                    }
                    c0272w2.getClass();
                    if (interfaceC0578m2 == null || (set = i13.f10015d) == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        c0272w2.c(new C1283b(4));
                    } else {
                        c0272w2.f6188d = interfaceC0578m2;
                        c0272w2.f6189e = set;
                        if (c0272w2.f6185a) {
                            ((com.google.android.gms.common.api.g) c0272w2.f6186b).getRemoteService(interfaceC0578m2, set);
                        }
                    }
                } else {
                    i13.f10018k.c(c1283b3);
                }
                i13.f10017f.disconnect();
                return;
        }
    }

    public T(DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y, S s5) {
        Objects.requireNonNull(dialogInterfaceOnCancelListenerC0565y);
        this.f10034c = dialogInterfaceOnCancelListenerC0565y;
        this.f10033b = s5;
    }

    public T(I i9, M3.g gVar) {
        this.f10033b = gVar;
        Objects.requireNonNull(i9);
        this.f10034c = i9;
    }
}
