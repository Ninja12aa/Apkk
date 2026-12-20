package com.google.android.libraries.places.widget;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.RecentlyNonNull;
import androidx.appcompat.app.d;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;
import com.google.android.libraries.places.internal.zzev;
import com.google.android.libraries.places.internal.zzfl;
import com.google.android.libraries.places.internal.zzha;
import com.google.android.libraries.places.widget.internal.ui.AutocompleteImplFragment;
import com.google.android.libraries.places.widget.listener.PlaceSelectionListener;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* loaded from: classes2.dex */
public class AutocompleteActivity extends d implements PlaceSelectionListener {
    public static final int RESULT_ERROR = 2;
    static boolean zza = true;
    private int zzb;
    private int zzc;
    private boolean zzd;

    public AutocompleteActivity() {
        super(R.layout.places_autocomplete_activity);
        this.zzd = false;
    }

    private final void zzc(int i10, Place place, Status status) {
        try {
            Intent intent = new Intent();
            if (place != null) {
                intent.putExtra("places/selected_place", place);
            }
            intent.putExtra("places/status", status);
            setResult(i10, intent);
            finish();
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e A[Catch: RuntimeException -> 0x001e, Error -> 0x0021, TRY_LEAVE, TryCatch #2 {Error -> 0x0021, RuntimeException -> 0x001e, blocks: (B:2:0x0000, B:4:0x000f, B:7:0x0018, B:9:0x0024, B:11:0x0033, B:15:0x0052, B:18:0x0077, B:20:0x009e, B:25:0x0042, B:26:0x0048, B:27:0x004b), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i10;
        try {
            zzha.zzi(Places.isInitialized(), "Places must be initialized.");
            if (zza) {
                zzha.zzi(getCallingActivity() != null, "Cannot find caller. startActivityForResult should be used.");
            }
            zzfl zzflVar = (zzfl) getIntent().getParcelableExtra("places/AutocompleteOptions");
            zzflVar.getClass();
            AutocompleteActivityMode autocompleteActivityMode = AutocompleteActivityMode.FULLSCREEN;
            int ordinal = zzflVar.zzh().ordinal();
            if (ordinal == 0) {
                this.zzb = R.layout.places_autocomplete_impl_fragment_fullscreen;
                i10 = R.style.PlacesAutocompleteFullscreen;
            } else {
                if (ordinal != 1) {
                    getSupportFragmentManager().m1(new com.google.android.libraries.places.widget.internal.ui.zzh(this.zzb, this, zzflVar));
                    setTheme(this.zzc);
                    super.onCreate(bundle);
                    final AutocompleteImplFragment autocompleteImplFragment = (AutocompleteImplFragment) getSupportFragmentManager().h0(R.id.places_autocomplete_content);
                    zzha.zzh(autocompleteImplFragment != null);
                    autocompleteImplFragment.zzh(this);
                    final View findViewById = findViewById(android.R.id.content);
                    findViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.libraries.places.widget.zzb
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return AutocompleteActivity.this.zzb(autocompleteImplFragment, findViewById, view, motionEvent);
                        }
                    });
                    findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zza
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AutocompleteActivity.this.zza(view);
                        }
                    });
                    if (zzflVar.zzj().isEmpty()) {
                        return;
                    }
                    zzc(2, null, new Status(PlacesStatusCodes.INVALID_REQUEST, "Place Fields must not be empty."));
                    return;
                }
                this.zzb = R.layout.places_autocomplete_impl_fragment_overlay;
                i10 = R.style.PlacesAutocompleteOverlay;
            }
            this.zzc = i10;
            getSupportFragmentManager().m1(new com.google.android.libraries.places.widget.internal.ui.zzh(this.zzb, this, zzflVar));
            setTheme(this.zzc);
            super.onCreate(bundle);
            final AutocompleteImplFragment autocompleteImplFragment2 = (AutocompleteImplFragment) getSupportFragmentManager().h0(R.id.places_autocomplete_content);
            zzha.zzh(autocompleteImplFragment2 != null);
            autocompleteImplFragment2.zzh(this);
            final View findViewById2 = findViewById(android.R.id.content);
            findViewById2.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.libraries.places.widget.zzb
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return AutocompleteActivity.this.zzb(autocompleteImplFragment2, findViewById2, view, motionEvent);
                }
            });
            findViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.zza
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AutocompleteActivity.this.zza(view);
                }
            });
            if (zzflVar.zzj().isEmpty()) {
            }
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onError(@RecentlyNonNull Status status) {
        zzc(true != status.isCanceled() ? 2 : 0, null, status);
    }

    @Override // com.google.android.libraries.places.widget.listener.PlaceSelectionListener
    public void onPlaceSelected(@RecentlyNonNull Place place) {
        zzc(-1, place, Status.RESULT_SUCCESS);
    }

    final /* synthetic */ void zza(View view) {
        if (this.zzd) {
            zzc(0, null, new Status(16));
        }
    }

    final /* synthetic */ boolean zzb(AutocompleteImplFragment autocompleteImplFragment, View view, View view2, MotionEvent motionEvent) {
        this.zzd = false;
        if (autocompleteImplFragment.getView() == null || motionEvent.getY() <= r1.getBottom()) {
            return false;
        }
        this.zzd = true;
        view.performClick();
        return true;
    }
}
