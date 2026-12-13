package u8;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes.dex */
public class d extends DialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public boolean f16727a = false;

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (getParentFragment() != null) {
            getParentFragment();
            getParentFragment();
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        io.flutter.plugin.platform.c cVar = new io.flutter.plugin.platform.c(getArguments());
        c cVar2 = new c();
        cVar2.f16725a = getActivity();
        cVar2.f16726b = cVar;
        Activity activity = getActivity();
        int i9 = cVar.f12775a;
        return (i9 > 0 ? new AlertDialog.Builder(activity, i9) : new AlertDialog.Builder(activity)).setCancelable(false).setPositiveButton((String) cVar.f12777c, cVar2).setNegativeButton((String) cVar.f12778d, cVar2).setMessage((String) cVar.f12779e).create();
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        this.f16727a = true;
        super.onSaveInstanceState(bundle);
    }
}
