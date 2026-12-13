package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.base.zao;
import java.util.concurrent.atomic.AtomicReference;
import u3.C1283b;
import u3.C1287f;
import x.C1428f;

/* renamed from: com.google.android.gms.common.api.internal.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0565y extends AbstractC0552k implements DialogInterface.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f10080a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f10081b;

    /* renamed from: c, reason: collision with root package name */
    public final zao f10082c;

    /* renamed from: d, reason: collision with root package name */
    public final C1287f f10083d;

    /* renamed from: e, reason: collision with root package name */
    public final C1428f f10084e;

    /* renamed from: f, reason: collision with root package name */
    public final C0548g f10085f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogInterfaceOnCancelListenerC0565y(InterfaceC0553l interfaceC0553l, C0548g c0548g) {
        super(interfaceC0553l);
        C1287f c1287f = C1287f.f16542d;
        this.f10081b = new AtomicReference(null);
        this.f10082c = new zao(Looper.getMainLooper());
        this.f10083d = c1287f;
        this.f10084e = new C1428f(0);
        this.f10085f = c0548g;
        this.mLifecycleFragment.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onActivityResult(int i9, int i10, Intent intent) {
        AtomicReference atomicReference = this.f10081b;
        S s5 = (S) atomicReference.get();
        C0548g c0548g = this.f10085f;
        if (i9 != 1) {
            if (i9 == 2) {
                int c3 = this.f10083d.c(getActivity(), u3.g.f16543a);
                if (c3 == 0) {
                    atomicReference.set(null);
                    zao zaoVar = c0548g.f10056A;
                    zaoVar.sendMessage(zaoVar.obtainMessage(3));
                    return;
                } else {
                    if (s5 == null) {
                        return;
                    }
                    if (s5.f10031b.f16532b == 18 && c3 == 18) {
                        return;
                    }
                }
            }
        } else if (i10 == -1) {
            atomicReference.set(null);
            zao zaoVar2 = c0548g.f10056A;
            zaoVar2.sendMessage(zaoVar2.obtainMessage(3));
            return;
        } else if (i10 == 0) {
            if (s5 != null) {
                C1283b c1283b = new C1283b(1, intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, s5.f10031b.toString());
                atomicReference.set(null);
                c0548g.h(c1283b, s5.f10030a);
                return;
            }
            return;
        }
        if (s5 != null) {
            atomicReference.set(null);
            c0548g.h(s5.f10031b, s5.f10030a);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C1283b c1283b = new C1283b(13, null);
        AtomicReference atomicReference = this.f10081b;
        S s5 = (S) atomicReference.get();
        int i9 = s5 == null ? -1 : s5.f10030a;
        atomicReference.set(null);
        this.f10085f.h(c1283b, i9);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f10081b.set(bundle.getBoolean("resolving_error", false) ? new S(new C1283b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onResume() {
        super.onResume();
        if (this.f10084e.isEmpty()) {
            return;
        }
        this.f10085f.e(this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        S s5 = (S) this.f10081b.get();
        if (s5 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", s5.f10030a);
        C1283b c1283b = s5.f10031b;
        bundle.putInt("failed_status", c1283b.f16532b);
        bundle.putParcelable("failed_resolution", c1283b.f16533c);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onStart() {
        super.onStart();
        this.f10080a = true;
        if (this.f10084e.isEmpty()) {
            return;
        }
        this.f10085f.e(this);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0552k
    public final void onStop() {
        this.f10080a = false;
        C0548g c0548g = this.f10085f;
        c0548g.getClass();
        synchronized (C0548g.f10054E) {
            try {
                if (c0548g.f10068x == this) {
                    c0548g.f10068x = null;
                    c0548g.f10069y.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
