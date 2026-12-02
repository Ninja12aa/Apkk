package com.easytrip.user.ui.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.easytrip.user.R;
import com.easytrip.user.databinding.ActivitySplashScreenBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: SplashScreenActivity.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\f\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/activities/SplashScreenActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "_binding", "Lcom/easytrip/user/databinding/ActivitySplashScreenBinding;", "delayChangeActivity", "", "miliseconds", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "reSizeImageView", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SplashScreenActivity extends AppCompatActivity {
    private ActivitySplashScreenBinding _binding;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySplashScreenBinding inflate = ActivitySplashScreenBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this._binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        reSizeImageView();
        delayChangeActivity(3000L);
    }

    private final void delayChangeActivity(long miliseconds) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SplashScreenActivity$delayChangeActivity$1(miliseconds, this, null), 3, null);
    }

    private final void reSizeImageView() {
        ActivitySplashScreenBinding activitySplashScreenBinding = null;
        try {
            RequestBuilder error = Glide.with((FragmentActivity) this).asBitmap().load(Integer.valueOf(R.drawable.splash_img)).dontAnimate().override(562, 1217).error(R.drawable.ic_image_info);
            ActivitySplashScreenBinding activitySplashScreenBinding2 = this._binding;
            if (activitySplashScreenBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                activitySplashScreenBinding2 = null;
            }
            error.into(activitySplashScreenBinding2.imgSplashScreen);
        } catch (Exception unused) {
            RequestBuilder dontAnimate = Glide.with((FragmentActivity) this).load(Integer.valueOf(R.drawable.ic_image_info)).dontAnimate();
            ActivitySplashScreenBinding activitySplashScreenBinding3 = this._binding;
            if (activitySplashScreenBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                activitySplashScreenBinding = activitySplashScreenBinding3;
            }
            dontAnimate.into(activitySplashScreenBinding.imgSplashScreen);
        }
    }
}
