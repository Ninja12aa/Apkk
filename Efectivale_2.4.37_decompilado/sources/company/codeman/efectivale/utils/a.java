package company.codeman.efectivale.utils;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Activity f11397a;

    /* renamed from: b, reason: collision with root package name */
    private ErrorResponseEnum f11398b;

    /* renamed from: c, reason: collision with root package name */
    private String f11399c;

    /* renamed from: d, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11400d = new DialogBuilder.SimpleAlertAction() { // from class: b5.c
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            company.codeman.efectivale.utils.a.this.c(dialogInterface, i6);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11401e = new DialogBuilder.SimpleAlertAction() { // from class: b5.d
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            company.codeman.efectivale.utils.a.this.d(dialogInterface, i6);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: company.codeman.efectivale.utils.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0126a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11402a;

        static {
            int[] iArr = new int[ErrorResponseEnum.values().length];
            f11402a = iArr;
            try {
                iArr[ErrorResponseEnum.INVALID_SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11402a[ErrorResponseEnum.LINK_EXPIRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(Activity activity, ErrorResponseEnum errorResponseEnum, String str) {
        this.f11397a = activity;
        this.f11398b = errorResponseEnum;
        this.f11399c = str;
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(DialogInterface dialogInterface, int i6) {
        if (EfectivaleApplication.d().c() != null) {
            EfectivaleApplication.d().e().a("KEY_DATA_USER");
            Intent intent = new Intent(this.f11397a, (Class<?>) AccessActivity.class);
            intent.addFlags(268468224);
            this.f11397a.startActivity(intent);
            this.f11397a.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(DialogInterface dialogInterface, int i6) {
        ((BaseActivityMVP) this.f11397a).getSupportFragmentManager().b1();
    }

    private void e() {
        int i6 = C0126a.f11402a[this.f11398b.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                DialogBuilder.a(this.f11399c, this.f11397a.getString(R.string.action_acept), this.f11397a, false);
                return;
            } else {
                DialogBuilder.b(this.f11399c, this.f11397a.getString(R.string.action_acept), this.f11397a, false, this.f11401e);
                return;
            }
        }
        DialogBuilder.b(this.f11399c, this.f11397a.getString(R.string.action_acept), this.f11397a, false, this.f11400d);
    }
}
