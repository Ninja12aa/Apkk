package company.codeman.efectivale.utils.CustomDialogs;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.k;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.utils.CustomDialogs.SelectTravelDialogFragment;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SelectTravelDialogFragment extends k {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;

    @BindView
    ImageView ivGoogleMaps;

    @BindView
    ImageView ivWaze;

    /* renamed from: t, reason: collision with root package name */
    private Location f11376t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f11377u;

    /* renamed from: v, reason: collision with root package name */
    private int f11378v;

    /* renamed from: w, reason: collision with root package name */
    private View.OnClickListener f11379w = new View.OnClickListener() { // from class: c5.f
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SelectTravelDialogFragment.this.lambda$new$0(view);
        }
    };

    /* renamed from: x, reason: collision with root package name */
    private DialogBuilder.AlertAction f11380x = new a();

    /* JADX INFO: Access modifiers changed from: private */
    public void F(String str) {
        try {
            getActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(getString(R.string.format_open_play_store), str))));
        } catch (ActivityNotFoundException unused) {
            getActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(String.format(getString(R.string.format_force_open_play_store), str))));
        }
    }

    private void G(int i6) {
        if (i6 != 1) {
            if (i6 == 2) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format(getString(R.string.format_latlon_map_google), String.valueOf(this.f11376t.getLatitude()), String.valueOf(this.f11376t.getLongitude()))));
                    intent.setClassName("com.google.android.apps.maps", "com.google.android.maps.MapsActivity");
                    getActivity().startActivity(intent);
                    p();
                    return;
                } catch (Exception unused) {
                    F("com.google.android.apps.maps");
                    return;
                }
            }
            return;
        }
        try {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(String.format(getString(R.string.format_latlon_map_waze), String.valueOf(this.f11376t.getLatitude()), String.valueOf(this.f11376t.getLongitude()))));
            intent2.setPackage("com.waze");
            getActivity().startActivity(intent2);
            p();
        } catch (Exception unused2) {
            DialogBuilder.g(getString(R.string.label_not_found_waze), getString(R.string.action_acept), getString(R.string.action_cancels), getActivity(), true, this.f11380x);
        }
    }

    public static SelectTravelDialogFragment H(Location location) {
        SelectTravelDialogFragment selectTravelDialogFragment = new SelectTravelDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_DIALOG_TRAVEL_SELECT", location);
        selectTravelDialogFragment.setArguments(bundle);
        return selectTravelDialogFragment;
    }

    private void I(int i6) {
        this.f11378v = i6;
        this.f11377u = true;
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.ivWaze.setImageResource(2131231068);
            this.ivGoogleMaps.setImageResource(2131231021);
            return;
        }
        this.ivWaze.setImageResource(2131231069);
        this.ivGoogleMaps.setImageResource(2131231020);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        switch (view.getId()) {
            case R.id.btn_accept_select_travel /* 2131361911 */:
                if (this.f11377u) {
                    G(this.f11378v);
                    return;
                } else {
                    DialogBuilder.a(getString(R.string.label_select_type_travel), getString(R.string.action_acept), getActivity(), false);
                    return;
                }
            case R.id.btn_cancel_select_travel /* 2131361933 */:
                p();
                return;
            case R.id.iv_select_google_map /* 2131362292 */:
                I(2);
                return;
            case R.id.iv_select_waze /* 2131362293 */:
                I(1);
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.dialog_select_travel, viewGroup);
        ButterKnife.b(this, inflate);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        z(true);
        this.f11376t = (Location) getArguments().getParcelable("ARG_DIALOG_TRAVEL_SELECT");
        this.ivWaze.setOnClickListener(this.f11379w);
        this.ivGoogleMaps.setOnClickListener(this.f11379w);
        this.btnCancel.setOnClickListener(this.f11379w);
        this.btnAccept.setOnClickListener(this.f11379w);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DialogBuilder.AlertAction {
        a() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            SelectTravelDialogFragment.this.F("com.waze");
            SelectTravelDialogFragment.this.p();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    }
}
