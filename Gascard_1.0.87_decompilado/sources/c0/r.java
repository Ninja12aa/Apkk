package c0;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC0746E {

    /* renamed from: e, reason: collision with root package name */
    public int f6391e;

    /* renamed from: f, reason: collision with root package name */
    public O f6392f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f6393g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f6394h;

    /* renamed from: i, reason: collision with root package name */
    public PendingIntent f6395i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f6396k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f6397l;

    /* renamed from: m, reason: collision with root package name */
    public IconCompat f6398m;

    /* renamed from: n, reason: collision with root package name */
    public CharSequence f6399n;

    @Override // c0.AbstractC0746E
    public final void a(Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.f6391e);
        bundle.putBoolean("android.callIsVideo", this.j);
        O o6 = this.f6392f;
        if (o6 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", AbstractC0767p.b(AbstractC0747F.u(o6)));
            } else {
                bundle.putParcelable("android.callPersonCompat", o6.b());
            }
        }
        IconCompat iconCompat = this.f6398m;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", AbstractC0766o.a(iconCompat.h(this.f6288a.f6366a)));
        }
        bundle.putCharSequence("android.verificationText", this.f6399n);
        bundle.putParcelable("android.answerIntent", this.f6393g);
        bundle.putParcelable("android.declineIntent", this.f6394h);
        bundle.putParcelable("android.hangUpIntent", this.f6395i);
        Integer num = this.f6396k;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f6397l;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // c0.AbstractC0746E
    public final void b(C0750I c0750i) {
        CharSequence charSequence;
        CharSequence charSequence2;
        Notification.Builder builder = c0750i.f6293b;
        int i6 = Build.VERSION.SDK_INT;
        String str = null;
        r5 = null;
        Notification.CallStyle a6 = null;
        if (i6 >= 31) {
            int i7 = this.f6391e;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (Log.isLoggable("NotifCompat", 3)) {
                            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f6391e));
                        }
                    } else {
                        O o6 = this.f6392f;
                        o6.getClass();
                        a6 = AbstractC0768q.c(AbstractC0747F.u(o6), this.f6395i, this.f6393g);
                    }
                } else {
                    O o7 = this.f6392f;
                    o7.getClass();
                    a6 = AbstractC0768q.b(AbstractC0747F.u(o7), this.f6395i);
                }
            } else {
                O o8 = this.f6392f;
                o8.getClass();
                a6 = AbstractC0768q.a(AbstractC0747F.u(o8), this.f6394h, this.f6393g);
            }
            if (a6 != null) {
                a6.setBuilder(builder);
                Integer num = this.f6396k;
                if (num != null) {
                    AbstractC0768q.d(a6, num.intValue());
                }
                Integer num2 = this.f6397l;
                if (num2 != null) {
                    AbstractC0768q.e(a6, num2.intValue());
                }
                AbstractC0768q.h(a6, this.f6399n);
                IconCompat iconCompat = this.f6398m;
                if (iconCompat != null) {
                    AbstractC0768q.g(a6, iconCompat.h(this.f6288a.f6366a));
                }
                AbstractC0768q.f(a6, this.j);
                return;
            }
            return;
        }
        O o9 = this.f6392f;
        if (o9 != null) {
            charSequence = o9.f6319a;
        } else {
            charSequence = null;
        }
        builder.setContentTitle(charSequence);
        Bundle bundle = this.f6288a.f6389y;
        if (bundle != null && bundle.containsKey("android.text")) {
            charSequence2 = this.f6288a.f6389y.getCharSequence("android.text");
        } else {
            charSequence2 = null;
        }
        if (charSequence2 == null) {
            int i8 = this.f6391e;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 == 3) {
                        str = this.f6288a.f6366a.getResources().getString(R.string.call_notification_screening_text);
                    }
                } else {
                    str = this.f6288a.f6366a.getResources().getString(R.string.call_notification_ongoing_text);
                }
            } else {
                str = this.f6288a.f6366a.getResources().getString(R.string.call_notification_incoming_text);
            }
            charSequence2 = str;
        }
        builder.setContentText(charSequence2);
        O o10 = this.f6392f;
        if (o10 != null) {
            IconCompat iconCompat2 = o10.f6320b;
            if (iconCompat2 != null) {
                AbstractC0766o.b(builder, iconCompat2.h(this.f6288a.f6366a));
            }
            if (i6 >= 28) {
                O o11 = this.f6392f;
                o11.getClass();
                AbstractC0767p.a(builder, AbstractC0747F.u(o11));
            } else {
                AbstractC0765n.a(builder, this.f6392f.f6321c);
            }
        }
        AbstractC0765n.b(builder, "call");
    }

    @Override // c0.AbstractC0746E
    public final String d() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // c0.AbstractC0746E
    public final void e(Bundle bundle) {
        Integer num;
        super.e(bundle);
        this.f6391e = bundle.getInt("android.callType");
        this.j = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f6392f = AbstractC0747F.e((Person) bundle.getParcelable("android.callPerson"));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f6392f = O.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f6398m = IconCompat.b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f6398m = IconCompat.a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f6399n = bundle.getCharSequence("android.verificationText");
        this.f6393g = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f6394h = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f6395i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        Integer num2 = null;
        if (bundle.containsKey("android.answerColor")) {
            num = Integer.valueOf(bundle.getInt("android.answerColor"));
        } else {
            num = null;
        }
        this.f6396k = num;
        if (bundle.containsKey("android.declineColor")) {
            num2 = Integer.valueOf(bundle.getInt("android.declineColor"));
        }
        this.f6397l = num2;
    }

    public final C0758g f(int i6, int i7, Integer num, int i8, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.f6288a.f6366a.getColor(i8));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f6288a.f6366a.getResources().getString(i7));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.f6288a.f6366a;
        PorterDuff.Mode mode = IconCompat.f5797k;
        context.getClass();
        C0758g a6 = new C0757f(IconCompat.e(context.getResources(), context.getPackageName(), i6), spannableStringBuilder, pendingIntent).a();
        a6.f6342a.putBoolean("key_action_priority", true);
        return a6;
    }
}
