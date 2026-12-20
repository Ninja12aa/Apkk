package p238p0;

import C0.e;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public H f34342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PendingIntent f34343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f34344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PendingIntent f34345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f34347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f34348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IconCompat f34349m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f34350n;

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class a {
        private a() {
        }

        public static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        public static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {
        private b() {
        }

        public static Parcelable a(Icon icon) {
            return icon;
        }

        public static Notification.Action.Builder b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        public static void c(Notification.Builder builder, Icon icon) {
            builder.setLargeIcon(icon);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class c {
        private c() {
        }

        public static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        public static Parcelable b(Person person) {
            return person;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class d {
        private d() {
        }

        public static Notification.CallStyle a(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
            return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
        }

        public static Notification.CallStyle b(@NonNull Person person, @NonNull PendingIntent pendingIntent) {
            return Notification.CallStyle.forOngoingCall(person, pendingIntent);
        }

        public static Notification.CallStyle c(@NonNull Person person, @NonNull PendingIntent pendingIntent, @NonNull PendingIntent pendingIntent2) {
            return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
        }

        public static Notification.CallStyle d(Notification.CallStyle callStyle, int i10) {
            return callStyle.setAnswerButtonColorHint(i10);
        }

        public static Notification.Action.Builder e(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        public static Notification.CallStyle f(Notification.CallStyle callStyle, int i10) {
            return callStyle.setDeclineButtonColorHint(i10);
        }

        public static Notification.CallStyle g(Notification.CallStyle callStyle, boolean z10) {
            return callStyle.setIsVideo(z10);
        }

        public static Notification.CallStyle h(Notification.CallStyle callStyle, Icon icon) {
            return callStyle.setVerificationIcon(icon);
        }

        public static Notification.CallStyle i(Notification.CallStyle callStyle, CharSequence charSequence) {
            return callStyle.setVerificationText(charSequence);
        }
    }

    public x() {
    }

    private x(int i10, @NonNull H h10, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
        if (h10 == null || TextUtils.isEmpty(h10.f34205a)) {
            throw new IllegalArgumentException("person must have a non-empty a name");
        }
        this.f34341e = i10;
        this.f34342f = h10;
        this.f34343g = pendingIntent3;
        this.f34344h = pendingIntent2;
        this.f34345i = pendingIntent;
    }

    public x(w wVar) {
        g(wVar);
    }

    @Override // p238p0.B
    public final void a(@NonNull Bundle bundle) {
        super.a(bundle);
        bundle.putInt("android.callType", this.f34341e);
        bundle.putBoolean("android.callIsVideo", this.f34346j);
        H h10 = this.f34342f;
        if (h10 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", c.b(H.a.b(h10)));
            } else {
                bundle.putParcelable("android.callPersonCompat", h10.b());
            }
        }
        IconCompat iconCompat = this.f34349m;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", b.a(IconCompat.a.g(iconCompat, this.f34174a.f34315a)));
        }
        bundle.putCharSequence("android.verificationText", this.f34350n);
        bundle.putParcelable("android.answerIntent", this.f34343g);
        bundle.putParcelable("android.declineIntent", this.f34344h);
        bundle.putParcelable("android.hangUpIntent", this.f34345i);
        Integer num = this.f34347k;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f34348l;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // p238p0.B
    public final void b(C c10) {
        int i10 = Build.VERSION.SDK_INT;
        Notification.Builder builder = c10.f34179b;
        String string = null;
        callStyleA = null;
        Notification.CallStyle callStyleA = null;
        if (i10 < 31) {
            H h10 = this.f34342f;
            builder.setContentTitle(h10 != null ? h10.f34205a : null);
            Bundle bundle = this.f34174a.f34299B;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.f34174a.f34299B.getCharSequence("android.text");
            if (charSequence == null) {
                int i11 = this.f34341e;
                if (i11 == 1) {
                    string = this.f34174a.f34315a.getResources().getString(R.string.call_notification_incoming_text);
                } else if (i11 == 2) {
                    string = this.f34174a.f34315a.getResources().getString(R.string.call_notification_ongoing_text);
                } else if (i11 == 3) {
                    string = this.f34174a.f34315a.getResources().getString(R.string.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            H h11 = this.f34342f;
            if (h11 != null) {
                IconCompat iconCompat = h11.f34206b;
                if (iconCompat != null) {
                    b.c(builder, IconCompat.a.g(iconCompat, this.f34174a.f34315a));
                }
                if (i10 >= 28) {
                    H h12 = this.f34342f;
                    h12.getClass();
                    c.a(builder, H.a.b(h12));
                } else {
                    a.a(builder, this.f34342f.f34207c);
                }
            }
            a.b(builder, "call");
            return;
        }
        int i12 = this.f34341e;
        if (i12 == 1) {
            H h13 = this.f34342f;
            h13.getClass();
            callStyleA = d.a(H.a.b(h13), this.f34344h, this.f34343g);
        } else if (i12 == 2) {
            H h14 = this.f34342f;
            h14.getClass();
            callStyleA = d.b(H.a.b(h14), this.f34345i);
        } else if (i12 == 3) {
            H h15 = this.f34342f;
            h15.getClass();
            callStyleA = d.c(H.a.b(h15), this.f34345i, this.f34343g);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f34341e));
        }
        if (callStyleA != null) {
            callStyleA.setBuilder(builder);
            Integer num = this.f34347k;
            if (num != null) {
                d.d(callStyleA, num.intValue());
            }
            Integer num2 = this.f34348l;
            if (num2 != null) {
                d.f(callStyleA, num2.intValue());
            }
            d.i(callStyleA, this.f34350n);
            IconCompat iconCompat2 = this.f34349m;
            if (iconCompat2 != null) {
                d.h(callStyleA, IconCompat.a.g(iconCompat2, this.f34174a.f34315a));
            }
            d.g(callStyleA, this.f34346j);
        }
    }

    @Override // p238p0.B
    @NonNull
    public final String e() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // p238p0.B
    public final void f(@NonNull Bundle bundle) {
        super.f(bundle);
        this.f34341e = bundle.getInt("android.callType");
        this.f34346j = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f34342f = H.a.a(e.e(bundle.getParcelable("android.callPerson")));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f34342f = H.a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            Icon icon = (Icon) bundle.getParcelable("android.verificationIcon");
            PorterDuff.Mode mode = IconCompat.f14560k;
            this.f34349m = IconCompat.a.a(icon);
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f34349m = IconCompat.b(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f34350n = bundle.getCharSequence("android.verificationText");
        this.f34343g = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f34344h = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f34345i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f34347k = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.f34348l = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }

    @NonNull
    public final p h(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(r0.a.b.a(this.f34174a.f34315a, i12));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.f34174a.f34315a.getResources().getString(i11));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.f34174a.f34315a;
        PorterDuff.Mode mode = IconCompat.f14560k;
        context.getClass();
        p pVarA = new p.a(IconCompat.d(context.getResources(), context.getPackageName(), i10), spannableStringBuilder, pendingIntent).a();
        pVarA.f34258a.putBoolean("key_action_priority", true);
        return pVarA;
    }
}
