package p022b6;

import android.animation.TypeEvaluator;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;

/* JADX INFO: compiled from: ArgbEvaluatorCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements TypeEvaluator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16268a = new d();

    @Override // android.animation.TypeEvaluator
    @NonNull
    public final Integer evaluate(float f10, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f11 = ((iIntValue >> 24) & C2606t1.f25309c) / 255.0f;
        float f12 = ((iIntValue >> 16) & C2606t1.f25309c) / 255.0f;
        float f13 = ((iIntValue >> 8) & C2606t1.f25309c) / 255.0f;
        float f14 = (iIntValue & C2606t1.f25309c) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f15 = ((iIntValue2 >> 24) & C2606t1.f25309c) / 255.0f;
        float f16 = ((iIntValue2 >> 16) & C2606t1.f25309c) / 255.0f;
        float f17 = ((iIntValue2 >> 8) & C2606t1.f25309c) / 255.0f;
        float f18 = (iIntValue2 & C2606t1.f25309c) / 255.0f;
        float fPow = (float) Math.pow(f12, 2.2d);
        float fPow2 = (float) Math.pow(f13, 2.2d);
        float fPow3 = (float) Math.pow(f14, 2.2d);
        float fPow4 = (float) Math.pow(f16, 2.2d);
        float fPow5 = ((((float) Math.pow(f17, 2.2d)) - fPow2) * f10) + fPow2;
        float fPow6 = ((((float) Math.pow(f18, 2.2d)) - fPow3) * f10) + fPow3;
        float f19 = (((f15 - f11) * f10) + f11) * 255.0f;
        return Integer.valueOf((Math.round(((float) Math.pow(((fPow4 - fPow) * f10) + fPow, 0.45454545454545453d)) * 255.0f) << 16) | (Math.round(f19) << 24) | (Math.round(((float) Math.pow(fPow5, 0.45454545454545453d)) * 255.0f) << 8) | Math.round(((float) Math.pow(fPow6, 0.45454545454545453d)) * 255.0f));
    }
}
