package I;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.linn.datcel.R;

/* renamed from: I.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0072v extends J {

    /* renamed from: e, reason: collision with root package name */
    public int f3004e;

    /* renamed from: f, reason: collision with root package name */
    public U f3005f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f3006g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f3007h;

    /* renamed from: i, reason: collision with root package name */
    public PendingIntent f3008i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3009j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f3010k;
    public Integer l;
    public IconCompat m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f3011n;

    @Override // I.J
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.f3004e);
        bundle.putBoolean("android.callIsVideo", this.f3009j);
        U u6 = this.f3005f;
        if (u6 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", AbstractC0070t.b(L.d(u6)));
            } else {
                bundle.putParcelable("android.callPersonCompat", u6.b());
            }
        }
        IconCompat iconCompat = this.m;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", AbstractC0069s.a(iconCompat.j(this.f2891a.f2980a)));
        }
        bundle.putCharSequence("android.verificationText", this.f3011n);
        bundle.putParcelable("android.answerIntent", this.f3006g);
        bundle.putParcelable("android.declineIntent", this.f3007h);
        bundle.putParcelable("android.hangUpIntent", this.f3008i);
        Integer num = this.f3010k;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.l;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // I.J
    public final void b(H1.E e9) {
        int i9 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) e9.f2521d;
        String str = null;
        r5 = null;
        Notification.CallStyle a2 = null;
        if (i9 < 31) {
            U u6 = this.f3005f;
            builder.setContentTitle(u6 != null ? u6.f2917a : null);
            Bundle bundle = this.f2891a.f3002y;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.f2891a.f3002y.getCharSequence("android.text");
            if (charSequence == null) {
                int i10 = this.f3004e;
                if (i10 == 1) {
                    str = this.f2891a.f2980a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i10 == 2) {
                    str = this.f2891a.f2980a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i10 == 3) {
                    str = this.f2891a.f2980a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = str;
            }
            builder.setContentText(charSequence);
            U u9 = this.f3005f;
            if (u9 != null) {
                IconCompat iconCompat = u9.f2918b;
                if (iconCompat != null) {
                    AbstractC0069s.b(builder, iconCompat.j(this.f2891a.f2980a));
                }
                if (i9 >= 28) {
                    U u10 = this.f3005f;
                    u10.getClass();
                    AbstractC0070t.a(builder, L.d(u10));
                } else {
                    r.a(builder, this.f3005f.f2919c);
                }
            }
            r.b(builder, "call");
            return;
        }
        int i11 = this.f3004e;
        if (i11 == 1) {
            U u11 = this.f3005f;
            u11.getClass();
            a2 = AbstractC0071u.a(L.d(u11), this.f3007h, this.f3006g);
        } else if (i11 == 2) {
            U u12 = this.f3005f;
            u12.getClass();
            a2 = AbstractC0071u.b(L.d(u12), this.f3008i);
        } else if (i11 == 3) {
            U u13 = this.f3005f;
            u13.getClass();
            a2 = AbstractC0071u.c(L.d(u13), this.f3008i, this.f3006g);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f3004e));
        }
        if (a2 != null) {
            a2.setBuilder(builder);
            Integer num = this.f3010k;
            if (num != null) {
                AbstractC0071u.d(a2, num.intValue());
            }
            Integer num2 = this.l;
            if (num2 != null) {
                AbstractC0071u.e(a2, num2.intValue());
            }
            AbstractC0071u.h(a2, this.f3011n);
            IconCompat iconCompat2 = this.m;
            if (iconCompat2 != null) {
                AbstractC0071u.g(a2, iconCompat2.j(this.f2891a.f2980a));
            }
            AbstractC0071u.f(a2, this.f3009j);
        }
    }

    @Override // I.J
    public final String c() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // I.J
    public final void d(Bundle bundle) {
        super.d(bundle);
        this.f3004e = bundle.getInt("android.callType");
        this.f3009j = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f3005f = L.b(B3.d.f(bundle.getParcelable("android.callPerson")));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f3005f = U.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.m = IconCompat.d((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.m = IconCompat.c(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f3011n = bundle.getCharSequence("android.verificationText");
        this.f3006g = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f3007h = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f3008i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f3010k = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.l = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }

    public final C0062k e(int i9, int i10, Integer num, int i11, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.f2891a.f2980a.getColor(i11));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f2891a.f2980a.getResources().getString(i10));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.f2891a.f2980a;
        PorterDuff.Mode mode = IconCompat.f8819k;
        context.getClass();
        C0062k a2 = new C0061j(IconCompat.g(context.getResources(), context.getPackageName(), i9), spannableStringBuilder, pendingIntent).a();
        a2.f2956a.putBoolean("key_action_priority", true);
        return a2;
    }
}
