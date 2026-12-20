package X5;

import android.app.Activity;
import android.app.Fragment;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class G extends Fragment {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f9437d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public F f9439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9440c;

    public final void a(Task task) {
        if (this.f9440c) {
            return;
        }
        int i10 = 1;
        this.f9440c = true;
        Activity activity = getActivity();
        activity.getFragmentManager().beginTransaction().remove(this).commit();
        if (task == null) {
            C1262b.a(activity, this.f9438a, 0, new Intent());
            return;
        }
        int i11 = this.f9438a;
        int i12 = C1262b.f9445c;
        if (activity.isFinishing()) {
            if (Log.isLoggable("AutoResolveHelper", 3)) {
                Log.d("AutoResolveHelper", "Ignoring task result for, Activity is finishing.");
                return;
            }
            return;
        }
        Exception exception = task.getException();
        if (exception instanceof p243p5.m) {
            try {
                ((p243p5.m) exception).a(activity, i11);
                return;
            } catch (IntentSender.SendIntentException e10) {
                if (Log.isLoggable("AutoResolveHelper", 6)) {
                    Log.e("AutoResolveHelper", "Error starting pending intent!", e10);
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent();
        if (task.isSuccessful()) {
            ((InterfaceC1261a) task.getResult()).d(intent);
            i10 = -1;
        } else if (exception instanceof p243p5.b) {
            p243p5.b bVar = (p243p5.b) exception;
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(bVar.f34408a.f17122a, bVar.getMessage(), (PendingIntent) null));
        } else {
            if (Log.isLoggable("AutoResolveHelper", 6)) {
                Log.e("AutoResolveHelper", "Unexpected non API exception!", exception);
            }
            intent.putExtra("com.google.android.gms.common.api.AutoResolveHelper.status", new Status(8, "Unexpected non API exception when trying to deliver the task result to an activity!"));
        }
        C1262b.a(activity, i11, i10, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9438a = getArguments().getInt("requestCode");
        if (C1262b.f9444b != getArguments().getLong("initializationElapsedRealtime")) {
            this.f9439b = null;
        } else {
            this.f9439b = (F) F.f9432e.get(getArguments().getInt("resolveCallId"));
        }
        boolean z10 = false;
        if (bundle != null && bundle.getBoolean("delivered")) {
            z10 = true;
        }
        this.f9440c = z10;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        F f10 = this.f9439b;
        if (f10 == null || f10.f9435b != this) {
            return;
        }
        f10.f9435b = null;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        F f10 = this.f9439b;
        if (f10 != null) {
            f10.f9435b = this;
            f10.a();
        } else {
            if (Log.isLoggable("AutoResolveHelper", 5)) {
                Log.w("AutoResolveHelper", "Sending canceled result for garbage collected task!");
            }
            a(null);
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("delivered", this.f9440c);
        F f10 = this.f9439b;
        if (f10 == null || f10.f9435b != this) {
            return;
        }
        f10.f9435b = null;
    }
}
