package company.codeman.efectivale.utils;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.utils.CustomDialogs.BaseUrlDialogFragment;
import company.codeman.efectivale.utils.CustomDialogs.BillingInformationDialogFragment;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class DialogBuilder {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface AlertAction {
        void NegativeMethod(DialogInterface dialogInterface, int i6);

        void PositiveMethod(DialogInterface dialogInterface, int i6);

        void onCancel();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface SelectAlertAction {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface SimpleAlertAction {
        void OnAcept(DialogInterface dialogInterface, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface SingleChoiceAlertAction {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            dialogInterface.cancel();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements DialogInterface.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ SimpleAlertAction f11393b;

        b(SimpleAlertAction simpleAlertAction) {
            this.f11393b = simpleAlertAction;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            this.f11393b.OnAcept(dialogInterface, i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements DialogInterface.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AlertAction f11394b;

        c(AlertAction alertAction) {
            this.f11394b = alertAction;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            this.f11394b.NegativeMethod(dialogInterface, i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements DialogInterface.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AlertAction f11395b;

        d(AlertAction alertAction) {
            this.f11395b = alertAction;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i6) {
            this.f11395b.PositiveMethod(dialogInterface, i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements DialogInterface.OnCancelListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AlertAction f11396b;

        e(AlertAction alertAction) {
            this.f11396b = alertAction;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.f11396b.onCancel();
        }
    }

    public static AlertDialog a(String str, String str2, Context context, boolean z6) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(str).setPositiveButton(str2, new a());
        AlertDialog create = builder.create();
        create.setCancelable(z6);
        create.show();
        return create;
    }

    public static AlertDialog b(String str, String str2, Context context, boolean z6, SimpleAlertAction simpleAlertAction) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(str).setCancelable(false).setPositiveButton(str2, new b(simpleAlertAction));
        AlertDialog create = builder.create();
        create.setCancelable(z6);
        create.show();
        return create;
    }

    public static BaseUrlDialogFragment c(FragmentManager fragmentManager) {
        BaseUrlDialogFragment E = BaseUrlDialogFragment.E();
        E.C(fragmentManager, "BaseUrlDialogFragment");
        return E;
    }

    public static BillingInformationDialogFragment d(FragmentManager fragmentManager) {
        BillingInformationDialogFragment E = BillingInformationDialogFragment.E();
        E.C(fragmentManager, "BillingInformationDialogFragment");
        return E;
    }

    public static ProgressDialog e(String str, Context context, boolean z6) {
        return ProgressDialog.show(context, "", str, z6);
    }

    public static ProgressDialog f(String str, Context context, int i6) {
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.setProgressStyle(1);
        progressDialog.setMessage(str);
        progressDialog.setCancelable(false);
        progressDialog.setMax(i6);
        progressDialog.show();
        return progressDialog;
    }

    public static AlertDialog g(String str, String str2, String str3, Context context, boolean z6, AlertAction alertAction) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setMessage(str).setCancelable(false).setPositiveButton(str2, new d(alertAction)).setNegativeButton(str3, new c(alertAction));
        AlertDialog create = builder.create();
        create.setCancelable(z6);
        if (z6) {
            create.setOnCancelListener(new e(alertAction));
        }
        create.show();
        return create;
    }

    public static void h(String str) {
        Toast.makeText(EfectivaleApplication.d().getApplicationContext(), str, 0).show();
    }
}
