package io.sentry.android.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.github.dart_lang.jni.R;
import h.C1028b;
import io.sentry.Attachment;
import io.sentry.C1149d1;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.InterfaceC1101a1;
import io.sentry.Sentry;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E0 extends AlertDialog {

    /* renamed from: H, reason: collision with root package name */
    public boolean f8882H;

    /* renamed from: L, reason: collision with root package name */
    public SentryId f8883L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryId f8884M;

    /* renamed from: Q, reason: collision with root package name */
    public DialogInterface.OnDismissListener f8885Q;

    /* renamed from: X, reason: collision with root package name */
    public final SentryFeedbackOptions f8886X;

    /* renamed from: Y, reason: collision with root package name */
    public A0 f8887Y;

    /* renamed from: Z, reason: collision with root package name */
    public D0 f8888Z;

    /* renamed from: a0, reason: collision with root package name */
    public Q f8889a0;

    /* renamed from: b0, reason: collision with root package name */
    public Uri f8890b0;

    /* JADX WARN: Type inference failed for: r5v1, types: [io.sentry.SentryFeedbackOptions, java.lang.Object] */
    public E0(Context context, SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        super(context, 0);
        Activity a6;
        this.f8882H = false;
        this.f8884M = sentryId;
        SentryFeedbackOptions feedbackOptions = Sentry.getCurrentScopes().getOptions().getFeedbackOptions();
        ?? obj = new Object();
        obj.f8667a = false;
        obj.f8668b = true;
        obj.f8669c = false;
        obj.f8670d = true;
        obj.f8671e = true;
        obj.f8672f = true;
        obj.f8673g = false;
        obj.f8674h = true;
        obj.f8675i = "Report a Bug";
        obj.j = "Send Bug Report";
        obj.f8676k = "Cancel";
        obj.f8677l = "Name";
        obj.f8678m = "Your Name";
        obj.f8679n = "Email";
        obj.f8680o = "your.email@example.org";
        obj.f8681p = " (Required)";
        obj.f8682q = "Description";
        obj.f8683r = "What's the bug? What did you expect?";
        obj.f8684s = "Thank you for your report!";
        obj.f8685t = "Add a screenshot";
        obj.f8686u = "Remove screenshot";
        obj.f8687v = "Screenshot is too large";
        obj.f8667a = feedbackOptions.f8667a;
        obj.f8668b = feedbackOptions.f8668b;
        obj.f8669c = feedbackOptions.f8669c;
        obj.f8670d = feedbackOptions.f8670d;
        obj.f8671e = feedbackOptions.f8671e;
        obj.f8672f = feedbackOptions.f8672f;
        obj.f8673g = feedbackOptions.f8673g;
        obj.f8674h = feedbackOptions.f8674h;
        obj.f8675i = feedbackOptions.f8675i;
        obj.j = feedbackOptions.j;
        obj.f8676k = feedbackOptions.f8676k;
        obj.f8677l = feedbackOptions.f8677l;
        obj.f8678m = feedbackOptions.f8678m;
        obj.f8679n = feedbackOptions.f8679n;
        obj.f8680o = feedbackOptions.f8680o;
        obj.f8681p = feedbackOptions.f8681p;
        obj.f8682q = feedbackOptions.f8682q;
        obj.f8683r = feedbackOptions.f8683r;
        obj.f8684s = feedbackOptions.f8684s;
        obj.f8685t = feedbackOptions.f8685t;
        obj.f8686u = feedbackOptions.f8686u;
        obj.f8687v = feedbackOptions.f8687v;
        obj.f8688w = feedbackOptions.f8688w;
        obj.f8689x = feedbackOptions.f8689x;
        obj.f8690y = feedbackOptions.f8690y;
        this.f8886X = obj;
        if (optionsConfigurator != null) {
            optionsConfigurator.a();
        }
        C1149d1.d().a("UserFeedbackWidget");
        SentryFeedbackOptions feedbackOptions2 = Sentry.getCurrentScopes().getOptions().getFeedbackOptions();
        if (obj.f8673g && !feedbackOptions2.f8689x.isOnShakeEnabled() && (a6 = a(context)) != null) {
            this.f8887Y = new A0(Sentry.getCurrentScopes().getOptions().getLogger());
            WeakReference weakReference = new WeakReference(a6);
            this.f8887Y.c(a6, new A.h(this, 22, weakReference));
            Application application = a6.getApplication();
            D0 d02 = new D0(this, weakReference);
            this.f8888Z = d02;
            application.registerActivityLifecycleCallbacks(d02);
        }
    }

    public static Activity a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static FeedbackShakeIntegration b() {
        InterfaceC1101a1 interfaceC1101a1 = Sentry.getCurrentScopes().getOptions().getFeedbackOptions().f8689x;
        if (interfaceC1101a1 instanceof FeedbackShakeIntegration) {
            return (FeedbackShakeIntegration) interfaceC1101a1;
        }
        return null;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        User user;
        super.onCreate(bundle);
        setContentView(R.layout.sentry_dialog_user_feedback);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(131072);
        }
        setCancelable(this.f8882H);
        TextView textView = (TextView) findViewById(R.id.sentry_dialog_user_feedback_title);
        ImageView imageView = (ImageView) findViewById(R.id.sentry_dialog_user_feedback_logo);
        final TextView textView2 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_name);
        final EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_name);
        final TextView textView3 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_email);
        final EditText editText2 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_email);
        final TextView textView4 = (TextView) findViewById(R.id.sentry_dialog_user_feedback_txt_description);
        final EditText editText3 = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_send);
        Button button2 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_cancel);
        final Button button3 = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        button3.setVisibility(8);
        final SentryFeedbackOptions sentryFeedbackOptions = this.f8886X;
        button3.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.B0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [g.j, java.lang.Object] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                E0 e02 = E0.this;
                if (e02.f8890b0 == null) {
                    Q q6 = e02.f8889a0;
                    if (q6 != null) {
                        try {
                            g.g gVar = (g.g) q6.f8967a;
                            C1028b c1028b = C1028b.f7653a;
                            ?? obj = new Object();
                            obj.f7597a = c1028b;
                            gVar.a(obj);
                            return;
                        } catch (LinkageError e5) {
                            Sentry.getCurrentScopes().getOptions().getLogger().E(SentryLevel.ERROR, "Failed to launch the screenshot picker.", e5);
                            return;
                        } catch (Throwable th) {
                            io.sentry.util.a.t(th);
                            Sentry.getCurrentScopes().getOptions().getLogger().E(SentryLevel.ERROR, "Failed to launch the screenshot picker.", th);
                            return;
                        }
                    }
                    return;
                }
                e02.f8890b0 = null;
                button3.setText(sentryFeedbackOptions.f8685t);
            }
        });
        boolean z3 = sentryFeedbackOptions.f8672f;
        CharSequence charSequence = sentryFeedbackOptions.f8681p;
        if (z3) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        if (!sentryFeedbackOptions.f8668b && !sentryFeedbackOptions.f8667a) {
            textView2.setVisibility(8);
            editText.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            editText.setVisibility(0);
            textView2.setText(sentryFeedbackOptions.f8677l);
            editText.setHint(sentryFeedbackOptions.f8678m);
            if (sentryFeedbackOptions.f8667a) {
                textView2.append(charSequence);
            }
        }
        if (!sentryFeedbackOptions.f8670d && !sentryFeedbackOptions.f8669c) {
            textView3.setVisibility(8);
            editText2.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            editText2.setVisibility(0);
            textView3.setText(sentryFeedbackOptions.f8679n);
            editText2.setHint(sentryFeedbackOptions.f8680o);
            if (sentryFeedbackOptions.f8669c) {
                textView3.append(charSequence);
            }
        }
        if (sentryFeedbackOptions.f8671e && (user = Sentry.getCurrentScopes().getScope().getUser()) != null) {
            editText.setText(user.getUsername());
            editText2.setText(user.getEmail());
        }
        textView4.setText(sentryFeedbackOptions.f8682q);
        textView4.append(charSequence);
        editText3.setHint(sentryFeedbackOptions.f8683r);
        textView.setText(sentryFeedbackOptions.f8675i);
        button.setText(sentryFeedbackOptions.j);
        button.setOnClickListener(new View.OnClickListener() { // from class: io.sentry.android.core.C0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditText editText4 = editText;
                String trim = editText4.getText().toString().trim();
                EditText editText5 = editText2;
                String trim2 = editText5.getText().toString().trim();
                EditText editText6 = editText3;
                String trim3 = editText6.getText().toString().trim();
                boolean isEmpty = trim.isEmpty();
                SentryFeedbackOptions sentryFeedbackOptions2 = sentryFeedbackOptions;
                if (isEmpty && sentryFeedbackOptions2.f8667a) {
                    editText4.setError(textView2.getText());
                    return;
                }
                if (trim2.isEmpty() && sentryFeedbackOptions2.f8669c) {
                    editText5.setError(textView3.getText());
                    return;
                }
                if (trim3.isEmpty()) {
                    editText6.setError(textView4.getText());
                    return;
                }
                Feedback feedback = new Feedback(trim3);
                feedback.f10010M = trim;
                feedback.f10009L = trim2;
                E0 e02 = E0.this;
                SentryId sentryId = e02.f8884M;
                if (sentryId != null) {
                    feedback.f10011Q = sentryId;
                }
                SentryId sentryId2 = e02.f8883L;
                if (sentryId2 != null) {
                    feedback.f10012X = sentryId2;
                }
                Hint hint = new Hint();
                Uri uri = e02.f8890b0;
                if (uri != null) {
                    try {
                        ContentResolver contentResolver = e02.getContext().getContentResolver();
                        String type = contentResolver.getType(uri);
                        if (type == null) {
                            type = "image/png";
                        }
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type);
                        if (extensionFromMimeType == null) {
                            extensionFromMimeType = "png";
                        }
                        hint.addAttachment(new Attachment(new M1.G(contentResolver, 11, uri), "screenshot.".concat(extensionFromMimeType), type));
                    } catch (Throwable th) {
                        io.sentry.util.a.t(th);
                        Sentry.getCurrentScopes().getOptions().getLogger().E(SentryLevel.ERROR, "Failed to attach image to feedback.", th);
                    }
                }
                if (!Sentry.feedback().e(feedback, hint).equals(SentryId.EMPTY_ID)) {
                    Toast.makeText(e02.getContext(), sentryFeedbackOptions2.f8684s, 0).show();
                } else {
                    sentryFeedbackOptions2.getClass();
                }
                e02.cancel();
            }
        });
        button2.setText(sentryFeedbackOptions.f8676k);
        button2.setOnClickListener(new M1.W(this, 2));
        setOnDismissListener(this.f8885Q);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FeedbackShakeIntegration b6 = b();
        if (b6 != null) {
            b6.b(this);
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        EditText editText = (EditText) findViewById(R.id.sentry_dialog_user_feedback_edt_description);
        editText.getText().clear();
        editText.setError(null);
        SentryOptions options = Sentry.getCurrentScopes().getOptions();
        Button button = (Button) findViewById(R.id.sentry_dialog_user_feedback_btn_add_screenshot);
        this.f8890b0 = null;
        SentryFeedbackOptions sentryFeedbackOptions = this.f8886X;
        button.setText(sentryFeedbackOptions.f8685t);
        if (sentryFeedbackOptions.f8674h) {
            Activity a6 = a(getContext());
            if (a6 != null) {
                sentryFeedbackOptions.f8690y.getClass();
                if (io.sentry.util.g.k("androidx.activity.ComponentActivity", options) && io.sentry.util.g.k("androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia", options)) {
                    try {
                        this.f8889a0 = Q.c(a6, new C1110e(this, options, button));
                    } catch (LinkageError e5) {
                        options.getLogger().E(SentryLevel.INFO, "androidx.activity is too old for the screenshot picker.", e5);
                    } catch (Throwable th) {
                        io.sentry.util.a.t(th);
                        options.getLogger().E(SentryLevel.ERROR, "Failed to register the screenshot picker.", th);
                    }
                }
            }
            if (this.f8889a0 != null) {
                button.setVisibility(0);
            } else {
                button.setVisibility(8);
                options.getLogger().r(SentryLevel.WARNING, "Feedback screenshot button won't be shown. It requires the androidx.activity dependency and the feedback form being shown from a ComponentActivity.", new Object[0]);
            }
        }
        SentryFeedbackOptions feedbackOptions = options.getFeedbackOptions();
        FeedbackShakeIntegration b6 = b();
        Activity a7 = a(getContext());
        if (b6 != null && a7 != null) {
            b6.f8910Y.add(new C1103a0(a7, this));
            b6.f8906L.d();
        }
        feedbackOptions.getClass();
        options.getReplayController().captureReplay(Boolean.FALSE);
        this.f8883L = options.getReplayController().getReplayId();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Q q6 = this.f8889a0;
        if (q6 != null) {
            ((g.g) q6.f8967a).b();
            this.f8889a0 = null;
        }
        FeedbackShakeIntegration b6 = b();
        if (b6 != null) {
            b6.b(this);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z3) {
        super.setCancelable(z3);
        this.f8882H = z3;
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.f8885Q = onDismissListener;
        Sentry.getCurrentScopes().getOptions().getFeedbackOptions().getClass();
        super.setOnDismissListener(this.f8885Q);
    }

    @Override // android.app.Dialog
    public final void show() {
        IScopes currentScopes = Sentry.getCurrentScopes();
        SentryOptions options = currentScopes.getOptions();
        if (currentScopes.isEnabled() && options.isEnabled()) {
            super.show();
        } else {
            options.getLogger().r(SentryLevel.WARNING, "Sentry is disabled. Feedback dialog won't be shown.", new Object[0]);
        }
    }
}
