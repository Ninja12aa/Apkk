package com.freshchat.consumer.sdk.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.a.d;
import com.freshchat.consumer.sdk.a.e;
import com.freshchat.consumer.sdk.activity.PictureAttachmentActivity;
import com.freshchat.consumer.sdk.beans.CalendarDay;
import com.freshchat.consumer.sdk.beans.CalendarMessageMeta;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Conversation;
import com.freshchat.consumer.sdk.beans.Csat;
import com.freshchat.consumer.sdk.beans.CsatResponse;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.Participant;
import com.freshchat.consumer.sdk.beans.config.RemoteConfig;
import com.freshchat.consumer.sdk.beans.fragment.AudioFragment;
import com.freshchat.consumer.sdk.beans.fragment.CallbackButtonFragment;
import com.freshchat.consumer.sdk.beans.fragment.CarouselCardDefaultFragment;
import com.freshchat.consumer.sdk.beans.fragment.CollectionFragment;
import com.freshchat.consumer.sdk.beans.fragment.ImageFragment;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyButtonFragment;
import com.freshchat.consumer.sdk.beans.fragment.QuickReplyDropDownFragment;
import com.freshchat.consumer.sdk.beans.fragment.TextFragment;
import com.freshchat.consumer.sdk.beans.reqres.CsatResponseRequest;
import com.freshchat.consumer.sdk.j.az;
import com.freshchat.consumer.sdk.j.by;
import com.freshchat.consumer.sdk.j.cj;
import com.freshchat.consumer.sdk.j.cm;
import com.freshchat.consumer.sdk.j.cy;
import com.freshchat.consumer.sdk.j.h;
import com.freshchat.consumer.sdk.l.c;
import com.freshchat.consumer.sdk.m.f;
import com.freshchat.consumer.sdk.service.e.b;
import com.freshchat.consumer.sdk.service.e.d;
import com.freshchat.consumer.sdk.ui.CarouselCardView;
import com.freshchat.consumer.sdk.ui.FlowLayout;
import com.huawei.location.lite.common.util.PermissionUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class ConversationDetailActivity extends b implements com.freshchat.consumer.sdk.j.ax, f.a {
    public static final String TAG = "com.freshchat.consumer.sdk.activity.ConversationDetailActivity";
    private static long aS;
    private View aA;
    private RecyclerView aB;
    private EditText aC;
    private View aD;
    private View aE;
    private View aF;
    private View aG;
    private ProgressBar aH;
    private TextView aI;
    private LinearLayoutManager aJ;
    private String aK;
    private Conversation aL;
    private boolean aO;
    private com.freshchat.consumer.sdk.a.d aQ;
    private String aR;
    private CountDownTimer aT;
    private AlertDialog aU;
    private com.freshchat.consumer.sdk.b.e aq;
    private com.freshchat.consumer.sdk.c.g av;
    private ClipboardManager aw;
    private com.freshchat.consumer.sdk.j.h ax;
    private View ay;
    private View az;
    private RecyclerView ba;
    private View bf;
    private View bg;
    private View bi;
    private com.freshchat.consumer.sdk.k.g bj;
    private View bp;
    private TextView bq;
    private com.freshchat.consumer.sdk.m.f cT;
    private long channelId;
    private String channelType;
    private com.freshchat.consumer.sdk.c.e eT;
    private ConnectivityManager.NetworkCallback hE;
    private boolean jo;
    private String[] lE;
    private View le;
    private View lf;
    private RemoteConfig lg;
    private com.freshchat.consumer.sdk.k.c lz;
    private int orientation;
    private List<Message> aM = new ArrayList();
    private Map<String, Participant> aN = new HashMap();
    private long jn = -1;
    private CarouselCardView.a bn = new CarouselCardView.a() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.12
        @Override // com.freshchat.consumer.sdk.ui.CarouselCardView.a
        public void a(CarouselCardDefaultFragment carouselCardDefaultFragment) {
            ConversationDetailActivity.this.ao();
            Message a = ConversationDetailActivity.this.lz.a(ConversationDetailActivity.this.G().bj(), carouselCardDefaultFragment, ConversationDetailActivity.this.af(), ConversationDetailActivity.this.channelId, ConversationDetailActivity.this.lz.E(ConversationDetailActivity.this.aM));
            if (a != null) {
                ConversationDetailActivity.this.a(a);
                com.freshchat.consumer.sdk.j.bg.a(ConversationDetailActivity.this.getContext(), carouselCardDefaultFragment);
            }
        }
    };
    private d.f bo = new d.f() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.15
        @Override // com.freshchat.consumer.sdk.a.d.f
        public void f(Message message) {
            if (message == null) {
                return;
            }
            ConversationDetailActivity.this.lz.y(message.getId());
        }
    };
    final d.g cU = new d.g() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.16
        @Override // com.freshchat.consumer.sdk.a.d.g
        public void a(Message message, boolean z) {
            if (!com.freshchat.consumer.sdk.j.aw.eS() || ConversationDetailActivity.this.J() == null || message == null) {
                return;
            }
            String string = ConversationDetailActivity.this.getString(R.string.freshchat_message_content_copied_to_clipboard);
            String a = com.freshchat.consumer.sdk.service.d.c.a(ConversationDetailActivity.this.getContext(), message, z);
            if (com.freshchat.consumer.sdk.j.as.a(a)) {
                ConversationDetailActivity.this.J().setPrimaryClip(ClipData.newPlainText(a, a));
                Toast.makeText(ConversationDetailActivity.this.getContext(), string, 1).show();
            }
        }
    };
    private TextWatcher aV = new TextWatcher() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.19
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z = editable != null && editable.length() > 0;
            ConversationDetailActivity.this.aE.setAlpha(z ? 1.0f : 0.6f);
            ConversationDetailActivity.this.a(true ^ z);
            if (ConversationDetailActivity.this.dH()) {
                ConversationDetailActivity.this.onUserInteraction();
            }
            if (editable == null || !com.freshchat.consumer.sdk.j.p.aD(ConversationDetailActivity.this.getContext())) {
                return;
            }
            com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), ConversationDetailActivity.this.aC);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    };
    private DialogInterface.OnClickListener aW = new DialogInterface.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.20
        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                ConversationDetailActivity.this.aa();
            } else {
                if (i != 1) {
                    return;
                }
                ConversationDetailActivity.this.Z();
            }
        }
    };
    private View.OnClickListener aX = new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.21
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ConversationDetailActivity.this.Y();
            com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), (View) ConversationDetailActivity.this.aC);
        }
    };
    private View.OnClickListener aY = new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), (View) ConversationDetailActivity.this.aC);
            ConversationDetailActivity.this.T();
        }
    };
    private View.OnLongClickListener aZ = new View.OnLongClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.3
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), (View) ConversationDetailActivity.this.aC);
            ConversationDetailActivity.this.T();
            return true;
        }
    };
    private View.OnClickListener bk = new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.freshchat.consumer.sdk.b.i.c(view);
            ConversationDetailActivity.this.gW();
        }
    };
    private e.a bl = new e.a() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.5
        @Override // com.freshchat.consumer.sdk.a.e.a
        public void a(QuickReplyButtonFragment quickReplyButtonFragment, long j) {
            ConversationDetailActivity.this.ao();
            Message a = ConversationDetailActivity.this.lz.a(ConversationDetailActivity.this.G().bj(), quickReplyButtonFragment, ConversationDetailActivity.this.af(), ConversationDetailActivity.this.channelId, j);
            if (a != null) {
                ConversationDetailActivity.this.a(a);
                com.freshchat.consumer.sdk.j.bg.a(ConversationDetailActivity.this.getContext(), quickReplyButtonFragment);
            }
        }
    };
    private LoaderManager.LoaderCallbacks<List<Message>> bb = new AnonymousClass6();
    private c.b cW = new AnonymousClass7();
    private LoaderManager.LoaderCallbacks<Channel> bh = new LoaderManager.LoaderCallbacks<Channel>() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.11
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Channel> loader, Channel channel) {
            if (channel == null) {
                ConversationDetailActivity.this.finish();
                com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), com.freshchat.consumer.sdk.b.c.CHANNEL_INFO_INVALID);
                return;
            }
            if (channel.isHidden()) {
                com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), R.string.freshchat_channel_disabled);
                ConversationDetailActivity.this.finish();
                return;
            }
            ConversationDetailActivity.this.channelId = channel.getId();
            ConversationDetailActivity.this.aK = channel.getName();
            ConversationDetailActivity.this.channelType = channel.getChannelType();
            long unused = ConversationDetailActivity.aS = ConversationDetailActivity.this.channelId;
            if (ConversationDetailActivity.this.getSupportActionBar() != null) {
                ConversationDetailActivity.this.getSupportActionBar().setTitle(ConversationDetailActivity.this.aK);
                ConversationDetailActivity.this.ae();
            }
            if (ConversationDetailActivity.this.ag()) {
                ConversationDetailActivity.this.ah();
            }
            if (loader instanceof com.freshchat.consumer.sdk.g.g) {
                ConversationDetailActivity.this.aL = ((com.freshchat.consumer.sdk.g.g) loader).dg();
            }
            ConversationDetailActivity.this.et();
            ConversationDetailActivity.this.U();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Channel> onCreateLoader(int i, Bundle bundle) {
            return bundle != null ? new com.freshchat.consumer.sdk.g.g(ConversationDetailActivity.this.getApplicationContext(), bundle.getBoolean("EXTRA_FORCE_CLEAN_UP_EXPIRED_CSAT"), bundle.getLong("CHANNEL_ID")) : new com.freshchat.consumer.sdk.g.g(ConversationDetailActivity.this.getApplicationContext(), false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Channel> loader) {
            ConversationDetailActivity.this.channelId = 0L;
            ConversationDetailActivity.this.aK = "";
            ConversationDetailActivity.this.channelType = null;
            ConversationDetailActivity.this.aL = null;
        }
    };
    private View.OnClickListener bc = new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.13
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String obj = ConversationDetailActivity.this.aC.getText().toString();
            ConversationDetailActivity.this.aC.setText("");
            ConversationDetailActivity.this.aC.requestFocus();
            ConversationDetailActivity.this.g(obj);
            com.freshchat.consumer.sdk.j.ay.c(ConversationDetailActivity.this.getContext(), ConversationDetailActivity.this.aM);
        }
    };
    View.OnClickListener bd = new f(this);
    private final cj.a cX = new u(this);

    /* renamed from: com.freshchat.consumer.sdk.activity.ConversationDetailActivity$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass6 implements LoaderManager.LoaderCallbacks<List<Message>> {
        AnonymousClass6() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<List<Message>> loader, List<Message> list) {
            DiffUtil.DiffResult b = ConversationDetailActivity.this.lz.b(ConversationDetailActivity.this.aM, list);
            ConversationDetailActivity.this.aM.clear();
            ConversationDetailActivity.this.aM.addAll(list);
            ConversationDetailActivity.this.aN.clear();
            com.freshchat.consumer.sdk.g.i iVar = (com.freshchat.consumer.sdk.g.i) loader;
            List<Participant> participants = iVar.getParticipants();
            if (com.freshchat.consumer.sdk.j.k.a(participants)) {
                for (Participant participant : participants) {
                    ConversationDetailActivity.this.aN.put(participant.getAlias(), participant);
                }
            }
            b.dispatchUpdatesTo(new r(this, ConversationDetailActivity.this.aQ));
            boolean av = ConversationDetailActivity.this.av();
            ConversationDetailActivity.this.I().x(av);
            ConversationDetailActivity.this.K();
            if (loader instanceof com.freshchat.consumer.sdk.g.i) {
                ConversationDetailActivity.this.aO = iVar.di();
            }
            ConversationDetailActivity.this.aj();
            ConversationDetailActivity conversationDetailActivity = ConversationDetailActivity.this;
            if (av) {
                conversationDetailActivity.ap();
                ConversationDetailActivity.this.an();
                ConversationDetailActivity.this.aq();
                ConversationDetailActivity.this.as();
                ConversationDetailActivity.this.gC();
                ConversationDetailActivity.this.gS();
                com.freshchat.consumer.sdk.j.bg.k(ConversationDetailActivity.this.getContext(), ConversationDetailActivity.this.channelId);
            } else {
                conversationDetailActivity.aX();
            }
            ConversationDetailActivity.this.lz.a(ConversationDetailActivity.this.channelId, ConversationDetailActivity.this.cW);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<List<Message>> onCreateLoader(int i, Bundle bundle) {
            return new com.freshchat.consumer.sdk.g.i(ConversationDetailActivity.this.getApplicationContext(), bundle.getLong("CHANNEL_ID"), ConversationDetailActivity.this.aM, ConversationDetailActivity.this.ff());
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<List<Message>> loader) {
            ConversationDetailActivity.this.aM.clear();
            ConversationDetailActivity.this.aN.clear();
            ConversationDetailActivity.this.I().notifyDataSetChanged();
            ConversationDetailActivity.this.aO = false;
        }
    }

    /* renamed from: com.freshchat.consumer.sdk.activity.ConversationDetailActivity$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass7 implements c.b {
        AnonymousClass7() {
        }

        @Override // com.freshchat.consumer.sdk.l.c.b
        public void hu() {
            com.freshchat.consumer.sdk.b.i.c(ConversationDetailActivity.this.bp);
        }

        @Override // com.freshchat.consumer.sdk.l.c.b
        public void o(Message message) {
            String z = ConversationDetailActivity.this.lz.z(message);
            Uri w = ConversationDetailActivity.this.lz.w(message);
            if (!com.freshchat.consumer.sdk.j.as.a(z) || w == null) {
                com.freshchat.consumer.sdk.b.i.c(ConversationDetailActivity.this.bp);
                return;
            }
            ConversationDetailActivity.this.bq.setText(z);
            ConversationDetailActivity.this.bp.setOnClickListener(new s(this, w));
            com.freshchat.consumer.sdk.b.i.b(ConversationDetailActivity.this.bp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.freshchat.consumer.sdk.b.e G() {
        if (this.aq == null) {
            this.aq = com.freshchat.consumer.sdk.b.e.i(getApplicationContext());
        }
        return this.aq;
    }

    public static long H() {
        return aS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.freshchat.consumer.sdk.a.d I() {
        if (this.aQ == null) {
            com.freshchat.consumer.sdk.a.d dVar = new com.freshchat.consumer.sdk.a.d(this, this.aM, this.aN, this.cU, this.cX);
            this.aQ = dVar;
            dVar.a(this.bn);
            this.aQ.a(this.bo);
        }
        return this.aQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ClipboardManager J() {
        if (this.aw == null && com.freshchat.consumer.sdk.j.aw.eS()) {
            this.aw = (ClipboardManager) getContext().getSystemService("clipboard");
        }
        return this.aw;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        O();
        N();
        c(getIntent());
    }

    private void L() {
        if (this.ax != null) {
            if (M()) {
                this.ax.eh();
            }
            this.ax.el();
        }
    }

    private boolean M() {
        com.freshchat.consumer.sdk.j.h hVar = this.ax;
        return (hVar == null || hVar.ek() == null || !this.ax.ek().M()) ? false : true;
    }

    private void N() {
        if (ac().m(this.channelId) <= 0 || !at()) {
            return;
        }
        com.freshchat.consumer.sdk.j.b.b(getContext(), this.channelId, this.aL.getConversationId());
    }

    private void O() {
        try {
            Set<Long> i = ac().i(this.channelId);
            com.freshchat.consumer.sdk.j.ai.d(TAG, "Unread marketing Ids for channel " + this.channelId + " are " + i);
            Iterator<Long> it = i.iterator();
            while (it.hasNext()) {
                long longValue = it.next().longValue();
                com.freshchat.consumer.sdk.j.aa.g(getApplicationContext(), longValue);
                com.freshchat.consumer.sdk.h.b.a(getContext(), 0L, longValue);
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    private com.freshchat.consumer.sdk.c.e P() {
        if (this.eT == null) {
            this.eT = new com.freshchat.consumer.sdk.c.e(getApplicationContext());
        }
        return this.eT;
    }

    private boolean Q() {
        return com.freshchat.consumer.sdk.j.am.a(this, com.freshchat.consumer.sdk.j.am.iE);
    }

    private void R() {
        if (Q()) {
            S();
        } else {
            this.aD.setOnClickListener(this.aY);
            this.aD.setOnLongClickListener(this.aZ);
        }
    }

    private void S() {
        this.ax = new com.freshchat.consumer.sdk.j.h(getApplicationContext(), this, this.channelId);
        setVolumeControlStream(3);
        com.freshchat.consumer.sdk.f.b bVar = new com.freshchat.consumer.sdk.f.b(this, this.ax);
        this.aH = (ProgressBar) findViewById(R.id.freshchat_conv_detail_voice_reply_progressbar);
        this.aI = (TextView) findViewById(R.id.freshchat_conv_detail_voice_reply_time_elapsed_text);
        this.aD.setOnClickListener(null);
        this.aD.setOnLongClickListener(null);
        this.aD.setOnTouchListener(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        String str;
        int i;
        if (com.freshchat.consumer.sdk.j.aw.fa()) {
            com.freshchat.consumer.sdk.j.ai.i(TAG, "Permissions required for voice messaging has NOT been granted. Requesting permission.");
            boolean shouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO");
            boolean shouldShowRequestPermissionRationale2 = shouldShowRequestPermissionRationale(PermissionUtil.WRITE_EXTERNAL_PERMISSION);
            if (shouldShowRequestPermissionRationale && shouldShowRequestPermissionRationale2) {
                i = R.string.freshchat_chat_voice_messaging_permissions_rationale;
            } else if (shouldShowRequestPermissionRationale2) {
                i = R.string.freshchat_chat_voice_messaging_write_storage_permission_rationale;
            } else {
                if (!shouldShowRequestPermissionRationale) {
                    str = "";
                    com.freshchat.consumer.sdk.b.i.e(getContext(), str);
                    requestPermissions(com.freshchat.consumer.sdk.j.am.b(getContext(), com.freshchat.consumer.sdk.j.am.iE), 100);
                }
                i = R.string.freshchat_chat_voice_messaging_audio_recording_permission_rationale;
            }
            str = getString(i);
            com.freshchat.consumer.sdk.b.i.e(getContext(), str);
            requestPermissions(com.freshchat.consumer.sdk.j.am.b(getContext(), com.freshchat.consumer.sdk.j.am.iE), 100);
        }
    }

    private void W() {
        if (G().bn()) {
            try {
                com.freshchat.consumer.sdk.i.c.dW();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        }
    }

    private void X() {
        if (G().isGallerySelectionEnabled() || G().isCameraCaptureEnabled()) {
            com.freshchat.consumer.sdk.b.i.b(this.aF);
        } else {
            com.freshchat.consumer.sdk.b.i.c(this.aF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        boolean isCameraCaptureEnabled = G().isCameraCaptureEnabled();
        boolean isGallerySelectionEnabled = G().isGallerySelectionEnabled();
        if (isCameraCaptureEnabled && isGallerySelectionEnabled) {
            ab();
        } else if (isCameraCaptureEnabled) {
            aa();
        } else if (isGallerySelectionEnabled) {
            Z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        Intent intent = new Intent();
        intent.setType(az.b.TYPE_IMAGE.getType());
        intent.setAction((com.freshchat.consumer.sdk.j.aw.eY() && getResources().getBoolean(R.bool.freshchat_document_provider_enabled)) ? "android.intent.action.OPEN_DOCUMENT" : "android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        startActivityForResult(intent, 125);
    }

    private static void a(Context context, long j, long j2, boolean z, int i, String str) {
        if (j == 0 || j2 == 0) {
            return;
        }
        new com.freshchat.consumer.sdk.c.e(context).U(Long.toString(j));
        com.freshchat.consumer.sdk.service.e.t tVar = new com.freshchat.consumer.sdk.service.e.t();
        CsatResponseRequest csatResponseRequest = new CsatResponseRequest();
        CsatResponse conversationId = new CsatResponse().setCsatId(j2).setIssueResolved(z).setConversationId(j);
        if (i > 0) {
            conversationId.setStars(i);
        }
        if (!com.freshchat.consumer.sdk.j.as.isEmpty(str)) {
            conversationId.setResponse(str);
        }
        csatResponseRequest.setCsatResponse(conversationId);
        tVar.a(csatResponseRequest);
        com.freshchat.consumer.sdk.service.d.d.b(context, tVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri, int i) {
        startActivityForResult(PictureAttachmentActivity.a(getContext(), uri, i, this.aC.getText().toString()), 127);
    }

    private void a(MenuItem menuItem, boolean z) {
        Context context;
        int i;
        if (G().bo()) {
            int a = com.freshchat.consumer.sdk.j.aq.a(getContext(), R.attr.freshchatSpeakerIcon, false);
            if (a <= 0) {
                return;
            }
            menuItem.setVisible(true);
            menuItem.setIcon(a);
            if (!z) {
                return;
            }
            context = getContext();
            i = R.string.freshchat_speaker_phone_on;
        } else {
            int a2 = com.freshchat.consumer.sdk.j.aq.a(getContext(), R.attr.freshchatEarpieceIcon, false);
            if (a2 <= 0) {
                return;
            }
            menuItem.setVisible(true);
            menuItem.setIcon(a2);
            if (!z) {
                return;
            }
            context = getContext();
            i = R.string.freshchat_speaker_phone_off;
        }
        com.freshchat.consumer.sdk.b.i.a(context, i);
    }

    private void a(CalendarMessageMeta calendarMessageMeta, CalendarDay.TimeSlot timeSlot, int i) {
        Message a = this.lz.a(calendarMessageMeta, timeSlot, i, af(), this.channelId);
        if (a != null) {
            a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Csat csat, boolean z) {
        a(csat, z, 0, (String) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Csat csat, boolean z, int i, String str) {
        a(getApplicationContext(), this.aL.getConversationId(), csat.getCsatId(), z, i, str);
        ad();
        com.freshchat.consumer.sdk.b.i.e(this.aC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        if (message == null) {
            return;
        }
        this.jo = true;
        com.freshchat.consumer.sdk.j.bg.l(getContext(), this.channelId);
        if (!com.freshchat.consumer.sdk.j.al.aS(getContext())) {
            com.freshchat.consumer.sdk.b.i.a(getContext(), R.string.freshchat_error_send_message_when_no_internet);
        }
        com.freshchat.consumer.sdk.b.i.e(this.aC);
        List<Message> K = this.lz.K(this.aM);
        if (com.freshchat.consumer.sdk.j.k.a(K)) {
            ac().a(K, this.channelId);
            message.setAlias(cy.b(K.get(0).getCreatedMillis(), com.freshchat.consumer.sdk.j.k.b(K)));
        }
        if (!ac().b(message)) {
            com.freshchat.consumer.sdk.b.i.a(getContext(), com.freshchat.consumer.sdk.b.c.MESSAGE_SENDING_FAILED);
            return;
        }
        cm.a(getContext(), message, this.channelId);
        V();
        if (!com.freshchat.consumer.sdk.service.a.c.bd(getContext())) {
            com.freshchat.consumer.sdk.j.b.a(getContext(), message, new com.freshchat.consumer.sdk.service.a<com.freshchat.consumer.sdk.service.e.r>() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.18
                @Override // com.freshchat.consumer.sdk.service.a
                public void a(com.freshchat.consumer.sdk.service.e.r rVar) {
                    if (rVar.isSuccess()) {
                        ConversationDetailActivity.this.aj();
                    }
                }
            });
        } else {
            com.freshchat.consumer.sdk.service.a.c.d(getContext(), message);
            com.freshchat.consumer.sdk.j.b.M(getContext());
        }
    }

    private void a(String str, int i, int i2, String str2) {
        try {
            Message h = h(str2);
            ImageFragment imageFragment = new ImageFragment();
            imageFragment.setContent(str);
            imageFragment.setContentType("image/jpeg");
            imageFragment.setHeight(i2);
            imageFragment.setWidth(i);
            h.addMessageFragment(imageFragment);
            a(h);
            f("image");
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        View view;
        if (z && G().bn()) {
            com.freshchat.consumer.sdk.b.i.b(this.aD);
            view = this.aE;
        } else {
            com.freshchat.consumer.sdk.b.i.b(this.aE);
            view = this.aD;
        }
        com.freshchat.consumer.sdk.b.i.c(view);
    }

    private View aI(String str) {
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.freshchat_message_chip_text, (ViewGroup) null);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(str);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0033, code lost:
    
        if (r0 == com.freshchat.consumer.sdk.b.k.CALLBACK) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void aX() {
        ad();
        com.freshchat.consumer.sdk.b.k C = this.lz.C(this.aM);
        if (C != com.freshchat.consumer.sdk.b.k.NORMAL) {
            gC();
        }
        if (C != com.freshchat.consumer.sdk.b.k.DROP_DOWN) {
            gS();
        }
        if (C != com.freshchat.consumer.sdk.b.k.NORMAL) {
            if (C == com.freshchat.consumer.sdk.b.k.DROP_DOWN) {
                fS();
            } else if (C == com.freshchat.consumer.sdk.b.k.CAROUSEL) {
                ap();
            }
            if (this.lz.I(this.aM)) {
                return;
            }
            ap();
            return;
        }
        cu();
        if (this.lz.I(this.aM)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aY() {
        I().x(false);
        aX();
        if (this.lz.C(this.aM) == com.freshchat.consumer.sdk.b.k.CAROUSEL) {
            this.aB.post(new q(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r2 = r3.getStringExtra("ERROR_MESSAGE");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void aa() {
        if (com.freshchat.consumer.sdk.j.aw.fa() && !com.freshchat.consumer.sdk.j.am.aX(getContext())) {
            if (shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                Toast.makeText(this, getString(R.string.freshchat_chat_camera_permissions_rationale), 1).show();
            }
            requestPermissions(new String[]{"android.permission.CAMERA"}, 101);
            return;
        }
        try {
            this.aR = null;
            File aF = com.freshchat.consumer.sdk.j.x.aF(getContext());
            Intent a = com.freshchat.consumer.sdk.j.an.a(getContext(), aF);
            if (a != null && !a.hasExtra("HAS_ERRORS")) {
                this.aR = aF.getAbsolutePath();
                startActivityForResult(a, 126);
                return;
            }
            String str = "";
            if (com.freshchat.consumer.sdk.j.as.isEmpty(str)) {
                str = com.freshchat.consumer.sdk.b.c.PICTURE_ATTACHMENT_FAILED.toString();
            }
            Toast.makeText(getContext(), str, 1).show();
        } catch (Exception e) {
            this.aR = null;
            com.freshchat.consumer.sdk.j.ai.e("FRESHCHAT", "Exception while initiating camera capture", e);
        }
    }

    private void ab() {
        com.freshchat.consumer.sdk.b.i.m(this).setItems(new String[]{getString(R.string.freshchat_chat_capture_from_camera), getString(R.string.freshchat_chat_select_from_gallery)}, this.aW).show();
    }

    private com.freshchat.consumer.sdk.c.g ac() {
        if (this.av == null) {
            this.av = new com.freshchat.consumer.sdk.c.g(getApplicationContext());
        }
        return this.av;
    }

    private void ad() {
        if (M()) {
            return;
        }
        if (ag()) {
            ah();
            return;
        }
        ao();
        an();
        ar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() {
        if (this.aq.isResponseExpectationEnabled()) {
            String d = com.freshchat.consumer.sdk.j.r.d(this, this.channelId);
            if (getSupportActionBar() == null || !com.freshchat.consumer.sdk.j.as.a(d)) {
                return;
            }
            getSupportActionBar().setSubtitle(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long af() {
        if (at()) {
            return this.aL.getConversationId();
        }
        if (com.freshchat.consumer.sdk.j.k.a(this.aM)) {
            for (Message message : this.aM) {
                if (!com.freshchat.consumer.sdk.service.d.c.i(message) && message.getConversationId() != 0) {
                    long conversationId = message.getConversationId();
                    this.aL = new Conversation(conversationId).setChannelId(this.channelId);
                    return conversationId;
                }
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ag() {
        return Channel.CHANNEL_TYPE_AGENT_ONLY.equals(this.channelType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ah() {
        ap();
        an();
        ar();
        this.aJ.setReverseLayout(false);
        List<Message> list = this.aM;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.aB.scrollToPosition(this.aM.size() - 1);
    }

    private boolean ai() {
        return this.aO && com.freshchat.consumer.sdk.j.k.b(this.aM) > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aj() {
        try {
            if (ai()) {
                b(gg().getRefreshIntervals().getActiveConvMinFetchInterval());
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    private void ak() {
        CountDownTimer countDownTimer = this.aT;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq() {
        com.freshchat.consumer.sdk.b.i.a(getContext(), (View) this.aC);
        b(this.aA);
    }

    private void ar() {
        c(this.aA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void as() {
        View view = this.aA;
        if (view != null) {
            View findViewById = view.findViewById(R.id.freshchat_chat_resolution_positive_btn);
            if (findViewById != null) {
                findViewById.setOnClickListener(this.bd);
            }
            View findViewById2 = this.aA.findViewById(R.id.freshchat_chat_resolution_negative_btn);
            if (findViewById2 != null) {
                findViewById2.setOnClickListener(this.bd);
            }
        }
    }

    private boolean at() {
        Conversation conversation = this.aL;
        return conversation != null && conversation.getConversationId() > 0;
    }

    private boolean au() {
        return at() && this.aL.getCsat() != null && this.aL.getCsat().getCsatId() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean av() {
        Csat csat = (au() && this.aL.hasPendingCsat()) ? this.aL.getCsat() : null;
        if (csat == null) {
            return false;
        }
        boolean z = csat.getStatus() == Csat.CSatStatus.NOT_RATED;
        if (com.freshchat.consumer.sdk.j.au.a(gg()) && com.freshchat.consumer.sdk.j.au.a(gg(), csat)) {
            long af = af();
            P().t(af);
            com.freshchat.consumer.sdk.j.bg.c(getContext(), af, this.channelId);
            z = false;
        }
        return (!z || aw() || M()) ? false : true;
    }

    private boolean aw() {
        EditText editText = this.aC;
        return editText != null && com.freshchat.consumer.sdk.j.as.a(editText.getText());
    }

    private boolean ax() {
        AlertDialog alertDialog = this.aU;
        return alertDialog != null && alertDialog.isShowing();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message b(CallbackButtonFragment callbackButtonFragment) {
        Message h = h(callbackButtonFragment.getLabel());
        h.setMessageType(Message.MessageType.POSTBACK_MESSAGE.getIntValue());
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final long j) {
        try {
            ak();
            final double activeConvFetchBackoffRatio = gg().getConversationConfig().getActiveConvFetchBackoffRatio();
            final long activeConvMaxFetchInterval = gg().getRefreshIntervals().getActiveConvMaxFetchInterval();
            CountDownTimer countDownTimer = new CountDownTimer(j, j) { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.14
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (com.freshchat.consumer.sdk.j.al.aS(ConversationDetailActivity.this.getApplicationContext())) {
                        com.freshchat.consumer.sdk.j.b.a(ConversationDetailActivity.this.getApplicationContext(), com.freshchat.consumer.sdk.j.as.a(ConversationDetailActivity.this.G().bP()) ? 11 : 12, d.a.IMMEDIATE);
                        com.freshchat.consumer.sdk.j.ai.d("FRESHCHAT", "Polling for new Messages");
                    }
                    ConversationDetailActivity.this.b(Math.min((long) (j * activeConvFetchBackoffRatio), activeConvMaxFetchInterval));
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                }
            };
            this.aT = countDownTimer;
            countDownTimer.start();
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    private void b(Intent intent) {
        if (!intent.hasExtra("CHANNEL_ID")) {
            finish();
            com.freshchat.consumer.sdk.b.i.a(this, com.freshchat.consumer.sdk.b.c.CHANNEL_ID_MISSING);
            return;
        }
        this.channelId = intent.getLongExtra("CHANNEL_ID", 0L);
        if (intent.hasExtra("UNFETCHED_CHANNEL")) {
            finish();
            startActivity(new Intent(getContext(), (Class<?>) ChannelListActivity.class));
        }
        if (intent.hasExtra("CHANNEL_NAME") && !com.freshchat.consumer.sdk.j.as.isEmpty(intent.getStringExtra("CHANNEL_NAME"))) {
            this.aK = intent.getStringExtra("CHANNEL_NAME");
        }
        if (intent.hasExtra("CHANNEL_TYPE") && !com.freshchat.consumer.sdk.j.as.isEmpty(intent.getStringExtra("CHANNEL_TYPE"))) {
            this.channelType = intent.getStringExtra("CHANNEL_TYPE");
        }
        this.lE = intent.getStringArrayExtra("INPUT_TAGS");
    }

    private void b(View view) {
        runOnUiThread(new d(this, view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        Csat csat;
        boolean z2;
        Conversation conversation = this.aL;
        if (conversation == null || (csat = conversation.getCsat()) == null || ax()) {
            return;
        }
        AlertDialog.Builder b = com.freshchat.consumer.sdk.b.i.b(this, R.attr.freshchatCustomerSurveyDialog);
        View inflate = LayoutInflater.from(this).inflate(R.layout.freshchat_dialog_customer_survey, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.freshchat_custsurvey_question_text);
        RatingBar ratingBar = (RatingBar) inflate.findViewById(R.id.freshchat_custsurvey_rating_bar);
        EditText editText = (EditText) inflate.findViewById(R.id.freshchat_custsurvey_user_comment);
        if (z) {
            String string = getString(R.string.freshchat_chat_resolution_survey_question);
            if (com.freshchat.consumer.sdk.j.as.isEmpty(string)) {
                string = csat.getQuestion();
            }
            textView.setText(com.freshchat.consumer.sdk.j.as.fromHtml(string));
            z2 = csat.isMobileUserCommentsAllowed();
        } else {
            textView.setText(getString(R.string.freshchat_chat_resolution_suggestions_prompt));
            z2 = true;
        }
        if (z) {
            b(ratingBar);
        } else {
            c(ratingBar);
        }
        if (z2) {
            b(editText);
        } else {
            c(editText);
        }
        b.setPositiveButton(R.string.freshchat_chat_rating_submit, new m(this, z, ratingBar, editText, csat, z));
        b.setOnCancelListener(new n(this, csat, z));
        b.setView(inflate);
        this.aU = b.create();
        ratingBar.setOnRatingBarChangeListener(new o(this, z));
        this.aU.setOnShowListener(new p(this, z));
        this.aU.show();
    }

    private void c() {
        this.ay = findViewById(R.id.freshchat_conv_detail_text_reply_layout);
        this.az = findViewById(R.id.freshchat_conv_detail_voice_reply_layout);
        this.aA = findViewById(R.id.freshchat_chat_resolution_confirmation_layout);
        this.aB = (RecyclerView) findViewById(R.id.freshchat_conv_detail_list);
        this.aC = (EditText) findViewById(R.id.freshchat_conv_detail_reply_text);
        this.aD = findViewById(R.id.freshchat_conv_detail_record_voice_reply_button);
        this.aE = findViewById(R.id.freshchat_conv_detail_send_reply_button);
        this.aF = findViewById(R.id.freshchat_conv_detail_attach_image);
        this.aG = findViewById(R.id.freshchat_conversation_banner_message_text);
        this.le = findViewById(R.id.freshchat_activity_conversation_detail_progressbar);
        this.lf = findViewById(R.id.freshchat_activity_conversation_detail_content);
        this.bf = findViewById(R.id.freshchat_quick_reply_container);
        this.bi = findViewById(R.id.freshchat_drop_down_input_frame);
        this.ba = (RecyclerView) findViewById(R.id.freshchat_drop_down_recycler_view);
        this.bg = findViewById(R.id.freshchat_drop_down_recycler_view_container);
        this.bp = findViewById(R.id.freshchat_conversation_meeting_banner);
        this.bq = (TextView) findViewById(R.id.freshchat_meeting_banner_date_text);
    }

    private void c(Intent intent) {
        if (intent != null) {
            try {
                long longExtra = intent.getLongExtra("MARKETING_ID", -1L);
                if (intent.getBooleanExtra("NOTIFICATION_CLICKED", false)) {
                    com.freshchat.consumer.sdk.j.aa.h(getApplicationContext(), longExtra);
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        }
    }

    private void c(final Uri uri, final int i) {
        com.freshchat.consumer.sdk.j.az.a(getContext(), uri, az.b.TYPE_IMAGE, new az.a() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.17
            @Override // com.freshchat.consumer.sdk.j.az.a
            public void a(az.c cVar) {
                int i2 = bl.jz[cVar.ordinal()];
                com.freshchat.consumer.sdk.b.i.a(ConversationDetailActivity.this.getContext(), i2 != 1 ? i2 != 2 ? com.freshchat.consumer.sdk.b.c.PICTURE_ATTACHMENT_INVALID_PARAMS_ERROR : com.freshchat.consumer.sdk.b.c.PICTURE_ATTACHMENT_UNKNOWN_TYPE_ERROR : com.freshchat.consumer.sdk.b.c.PICTURE_ATTACHMENT_NON_IMAGE_URI_ERROR);
            }

            @Override // com.freshchat.consumer.sdk.j.az.a
            public void fQ() {
                ConversationDetailActivity.this.a(uri, i);
            }
        });
    }

    private void c(View view) {
        runOnUiThread(new e(this, view));
    }

    private void cu() {
        boolean z;
        CollectionFragment M = this.lz.C(this.aM) == com.freshchat.consumer.sdk.b.k.CALLBACK ? this.lz.M(this.aM) : this.lz.B(this.aM);
        if (M == null) {
            return;
        }
        FlowLayout flowLayout = (FlowLayout) findViewById(R.id.freshchat_chips_flowlayout);
        flowLayout.setRtl(com.freshchat.consumer.sdk.j.p.aD(getContext()));
        flowLayout.removeAllViews();
        boolean z2 = false;
        if (com.freshchat.consumer.sdk.j.k.a(M.getFragments())) {
            boolean z3 = false;
            for (final MessageFragment messageFragment : M.getFragments()) {
                if (messageFragment instanceof QuickReplyButtonFragment) {
                    final com.freshchat.consumer.sdk.k.e eVar = new com.freshchat.consumer.sdk.k.e(this);
                    eVar.b((QuickReplyButtonFragment) messageFragment);
                    String jL = eVar.jL();
                    if (!com.freshchat.consumer.sdk.j.as.isEmpty(jL)) {
                        View aI = aI(jL);
                        flowLayout.addView(aI);
                        aI.setOnClickListener(new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.8
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                ConversationDetailActivity.this.g(eVar.hb());
                            }
                        });
                        z3 = true;
                    }
                } else if (messageFragment instanceof TextFragment) {
                    z2 = true;
                } else if (messageFragment instanceof CallbackButtonFragment) {
                    String label = ((CallbackButtonFragment) messageFragment).getLabel();
                    if (!com.freshchat.consumer.sdk.j.as.isEmpty(label)) {
                        View aI2 = aI(label);
                        flowLayout.addView(aI2);
                        aI2.setOnClickListener(new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.9
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                ConversationDetailActivity.this.lz.a(ConversationDetailActivity.this.aM, (CallbackButtonFragment) messageFragment);
                                ConversationDetailActivity.this.a(ConversationDetailActivity.this.b((CallbackButtonFragment) messageFragment));
                            }
                        });
                        z3 = true;
                    }
                }
            }
            z = z2;
            z2 = z3;
        } else {
            z = false;
        }
        if (z2) {
            this.bf.setVisibility(4);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.bf.getLayoutParams();
            layoutParams.height = -2;
            this.bf.setLayoutParams(layoutParams);
            if (!z) {
                ap();
            }
            an();
            TypedValue typedValue = new TypedValue();
            getResources().getValue(R.dimen.freshchat_quick_reply_view_max_height_percentage, typedValue, true);
            final float f = typedValue.getFloat() / 100.0f;
            this.bf.post(new Runnable() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.10
                @Override // java.lang.Runnable
                public void run() {
                    float height = ConversationDetailActivity.this.findViewById(R.id.freshchat_message_container).getHeight();
                    float height2 = ConversationDetailActivity.this.bf.getHeight();
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ConversationDetailActivity.this.bf.getLayoutParams();
                    float f2 = height2 / height;
                    float f3 = f;
                    layoutParams2.height = f2 > f3 ? (int) (height * f3) : -2;
                    ConversationDetailActivity.this.bf.setLayoutParams(layoutParams2);
                    ConversationDetailActivity.this.gB();
                }
            });
        }
    }

    private ConnectivityManager eB() {
        try {
            return (ConnectivityManager) getSystemService("connectivity");
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void et() {
        if (this.jn >= 0 || !at()) {
            return;
        }
        this.jn = this.aL.getStatus();
    }

    private void f(String str) {
    }

    private void fS() {
        QuickReplyDropDownFragment A = this.lz.A(this.aM);
        if (A == null) {
            return;
        }
        com.freshchat.consumer.sdk.k.g gVar = new com.freshchat.consumer.sdk.k.g(this);
        this.bj = gVar;
        gVar.a(A);
        List<MessageFragment> he = this.bj.he();
        if (com.freshchat.consumer.sdk.j.k.isEmpty(he)) {
            return;
        }
        ap();
        setDropDownHeight(getResources().getConfiguration().orientation);
        gT();
        long E = this.lz.E(this.aM);
        this.lz.x(E);
        this.ba.setAdapter(new com.freshchat.consumer.sdk.a.e(this, he, this.bl, E));
    }

    private boolean fT() {
        return com.freshchat.consumer.sdk.j.aw.fc() && com.freshchat.consumer.sdk.j.g.ah(getContext()) >= 24;
    }

    private void fU() {
        try {
            if (fT()) {
                this.hE = new t(this);
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                ConnectivityManager eB = eB();
                if (eB != null) {
                    eB.registerNetworkCallback(builder.build(), this.hE);
                }
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    private void fV() {
        ConnectivityManager eB;
        ConnectivityManager.NetworkCallback networkCallback;
        try {
            if (!fT() || (eB = eB()) == null || (networkCallback = this.hE) == null) {
                return;
            }
            eB.unregisterNetworkCallback(networkCallback);
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ff() {
        return at() && this.jo && this.aL.getStatus() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str) {
        try {
            if (com.freshchat.consumer.sdk.j.as.isEmpty(str)) {
                return;
            }
            a(h(str));
            f("text");
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gB() {
        com.freshchat.consumer.sdk.b.i.b(this.bf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gC() {
        com.freshchat.consumer.sdk.b.i.c(this.bf);
    }

    private void ga() {
        this.lz = new com.freshchat.consumer.sdk.k.c(getContext());
    }

    private void gb() {
        x();
    }

    private void gf() {
        this.aJ = (LinearLayoutManager) this.aB.getLayoutManager();
        ad();
        this.aB.setAdapter(I());
        this.aE.setOnClickListener(this.bc);
        X();
        this.aF.setOnClickListener(this.aX);
        this.aC.addTextChangedListener(this.aV);
        this.bi.setOnClickListener(new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.ConversationDetailActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ConversationDetailActivity.this.gV();
            }
        });
        this.bg.setOnClickListener(this.bk);
        this.ba.setLayoutManager(new LinearLayoutManager(this));
        a(true);
        R();
        String string = G().getString("CONFIG_CONVERSATION_BANNER_MESSAGE");
        if (!com.freshchat.consumer.sdk.j.as.a(string)) {
            com.freshchat.consumer.sdk.b.i.c(this.aG);
            return;
        }
        com.freshchat.consumer.sdk.b.i.b(this.aG);
        View view = this.aG;
        if (view instanceof TextView) {
            ((TextView) view).setText(string);
        }
    }

    private RemoteConfig gg() {
        if (this.lg == null) {
            this.lg = com.freshchat.consumer.sdk.j.ap.bD(getContext());
        }
        return this.lg;
    }

    private void gv() {
        com.freshchat.consumer.sdk.m.f fVar = this.cT;
        if (fVar != null) {
            fVar.dismiss();
            this.cT = null;
        }
    }

    private Message h(String str) {
        Message a = com.freshchat.consumer.sdk.service.d.c.a(G().bj(), str, af(), this.channelId);
        a.setConversationId(af());
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(Message message) {
        CalendarMessageMeta x = this.lz.x(message);
        com.freshchat.consumer.sdk.m.f a = com.freshchat.consumer.sdk.m.f.a(this.orientation, x, this.lz.a(x, this.aN));
        this.cT = a;
        a.show(getSupportFragmentManager(), "CalendarBottomSheet");
    }

    private void p() {
        try {
            if (isTaskRoot()) {
                String bT = G().bT();
                if (com.freshchat.consumer.sdk.j.as.a(bT)) {
                    com.freshchat.consumer.sdk.j.aa.k(getContext(), bT);
                } else {
                    startActivity(getPackageManager().getLaunchIntentForPackage(getPackageName()));
                }
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    private void setDropDownHeight(int i) {
        Resources resources;
        int i2;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.freshchat_drop_down_item_height);
        if (this.bj == null) {
            return;
        }
        if (i == 2) {
            resources = getResources();
            i2 = R.integer.freshchat_drop_down_max_display_items_landscape;
        } else {
            resources = getResources();
            i2 = R.integer.freshchat_drop_down_max_display_items_portrait;
        }
        int integer = resources.getInteger(i2);
        com.freshchat.consumer.sdk.b.i.b(this.ba, this.lz.a(this.bj.hf(), integer, dimensionPixelSize));
    }

    private void x() {
        int i = bl.ld[this.lz.gq().ordinal()];
        if (i == 1) {
            com.freshchat.consumer.sdk.b.i.b(this.le);
            com.freshchat.consumer.sdk.b.i.c(this.lf);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            al();
        } else {
            by.gN().d(getContext(), true);
            com.freshchat.consumer.sdk.b.i.c(this.le);
            com.freshchat.consumer.sdk.b.i.b(this.lf);
            if (this.bi.getVisibility() == 0) {
                this.lz.z(this.aM);
            }
        }
    }

    public void U() {
        Bundle bundle = new Bundle();
        bundle.putLong("CHANNEL_ID", this.channelId);
        getSupportLoaderManager().restartLoader(0, bundle, this.bb);
    }

    public void V() {
        Bundle bundle = new Bundle();
        bundle.putLong("CHANNEL_ID", this.channelId);
        bundle.putBoolean("EXTRA_FORCE_CLEAN_UP_EXPIRED_CSAT", true);
        getSupportLoaderManager().restartLoader(0, bundle, this.bh);
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public void a(Context context, Intent intent) {
        String action = intent.getAction();
        com.freshchat.consumer.sdk.j.ag.a("FRESHCHAT", intent);
        if ("com.freshchat.consumer.sdk.actions.ExpectedConversationResponseTimeUpdated".equals(action)) {
            ae();
            return;
        }
        if (!"com.freshchat.consumer.sdk.actions.ChannelsUpdated".equals(action) && !"com.freshchat.consumer.sdk.actions.MessagesUpdated".equals(action) && !"com.freshchat.consumer.sdk.actions.MessageStatusChanged".equals(action)) {
            if ("com.freshchat.consumer.sdk.actions.JwtIdTokenStateChanged".equalsIgnoreCase(action) || "com.freshchat.consumer.sdk.actions.RemoteConfigUpdated".equalsIgnoreCase(action) || ("com.freshchat.consumer.sdk.actions.JwtModeEnabledForAccount".equalsIgnoreCase(action) && com.freshchat.consumer.sdk.j.ap.aZ(getContext()) && com.freshchat.consumer.sdk.j.o.bB(getContext()))) {
                gb();
                return;
            }
            return;
        }
        if ("com.freshchat.consumer.sdk.actions.MessageStatusChanged".equals(action) && com.freshchat.consumer.sdk.j.ag.d(intent, "CHANNEL_ID") == this.channelId && !intent.getBooleanExtra("STATUS_SUCCESS", true)) {
            com.freshchat.consumer.sdk.b.i.a(getContext(), R.string.freshchat_message_sending_failed);
            return;
        }
        V();
        if (this.aC.hasFocus()) {
            this.aC.requestFocus();
        } else {
            this.aB.requestFocus();
        }
    }

    public void a(CalendarMessageMeta calendarMessageMeta) {
        Message a = this.lz.a(calendarMessageMeta, af(), this.channelId);
        if (a != null) {
            a(a);
            this.lz.B(a);
        }
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void a(h.a aVar) {
        if (aVar != null) {
            try {
                if (aVar.er() != null && !com.freshchat.consumer.sdk.j.as.isEmpty(aVar.er().getAbsolutePath())) {
                    Message h = h("");
                    AudioFragment audioFragment = new AudioFragment();
                    audioFragment.setContent(aVar.er().getAbsolutePath());
                    audioFragment.setContentType("audio/mpeg3");
                    audioFragment.setDuration(aVar.es());
                    h.addMessageFragment(audioFragment);
                    com.freshchat.consumer.sdk.b.i.a(getContext(), (View) this.aC);
                    a(h);
                    f("audio");
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public String[] a() {
        return new String[]{"com.freshchat.consumer.sdk.actions.JwtModeEnabledForAccount", "com.freshchat.consumer.sdk.actions.MessagesUpdated", "com.freshchat.consumer.sdk.actions.ChannelsUpdated", "com.freshchat.consumer.sdk.actions.MessageStatusChanged", "com.freshchat.consumer.sdk.actions.ExpectedConversationResponseTimeUpdated", "com.freshchat.consumer.sdk.actions.JwtIdTokenStateChanged", "com.freshchat.consumer.sdk.actions.TokenWaitTimeout", "com.freshchat.consumer.sdk.actions.RemoteConfigUpdated"};
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void am() {
        b(this.az);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void an() {
        c(this.az);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void ao() {
        gS();
        b(this.ay);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void ap() {
        c(this.ay);
        com.freshchat.consumer.sdk.b.i.a(getContext(), this.ay);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void b(int i) {
        runOnUiThread(new h(this, i));
    }

    @Override // com.freshchat.consumer.sdk.m.f.a
    public void b(CalendarMessageMeta calendarMessageMeta) {
        a(calendarMessageMeta);
    }

    @Override // com.freshchat.consumer.sdk.m.f.a
    public void b(CalendarMessageMeta calendarMessageMeta, CalendarDay.TimeSlot timeSlot, int i) {
        a(calendarMessageMeta, timeSlot, i);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void c(int i) {
        runOnUiThread(new i(this, i));
    }

    public void gS() {
        gU();
        gW();
        this.bj = null;
    }

    public void gT() {
        com.freshchat.consumer.sdk.b.i.b(this.bi);
    }

    public void gU() {
        com.freshchat.consumer.sdk.b.i.c(this.bi);
    }

    public void gV() {
        com.freshchat.consumer.sdk.b.i.b(this.bg);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.freshchat_slide_up);
        loadAnimation.setDuration(300L);
        this.ba.startAnimation(loadAnimation);
        this.ba.setVisibility(0);
        this.ba.bringToFront();
    }

    public void gW() {
        com.freshchat.consumer.sdk.b.i.c(this.bg);
        this.ba.setVisibility(8);
    }

    @Override // com.freshchat.consumer.sdk.j.ax
    public void i(String str) {
        runOnUiThread(new l(this, str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        try {
            if (i == 125 && i2 == -1) {
                com.freshchat.consumer.sdk.j.ai.d(TAG, "onActivityResult::REQUEST_CODE_GALLERY");
                c(intent.getData(), i);
            } else if (i == 126 && i2 == -1) {
                String str = TAG;
                com.freshchat.consumer.sdk.j.ai.d(str, "onActivityResult::REQUEST_CODE_CAMERA");
                if (this.aR != null) {
                    com.freshchat.consumer.sdk.j.ai.d(str, "Found Pic From Camera : " + this.aR);
                    a(Uri.parse(this.aR), i);
                    this.aR = null;
                }
            } else {
                if (i != 127 || i2 != -1) {
                    com.freshchat.consumer.sdk.j.ai.d(TAG, "onActivityResult::Request Code " + i + ", Result: " + i2);
                    return;
                }
                this.aC.setText("");
                PictureAttachmentActivity.a aVar = new PictureAttachmentActivity.a();
                aVar.d(intent);
                a(aVar.aK(), aVar.getWidth(), aVar.getHeight(), aVar.aL());
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.b, com.freshchat.consumer.sdk.activity.a, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (com.freshchat.consumer.sdk.b.i.f(this.ba)) {
            gW();
            return;
        }
        W();
        p();
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDropDownHeight(configuration.orientation);
        this.orientation = configuration.orientation;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.freshchat.consumer.sdk.j.b.M(getContext());
        ga();
        b(getIntent());
        setContentView(R.layout.freshchat_activity_conversation_detail);
        e(com.freshchat.consumer.sdk.j.as.isEmpty(this.aK) ? "Support" : this.aK);
        C();
        this.orientation = getResources().getConfiguration().orientation;
        c();
        gf();
        com.freshchat.consumer.sdk.j.bg.a(getContext(), this.channelId, this.lE);
        fU();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.freshchat_conversation_detail, menu);
        MenuItem findItem = menu.findItem(R.id.freshchat_menu_item_toggle_speakerphone);
        if (G().bn()) {
            a(findItem, false);
            return true;
        }
        findItem.setVisible(false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.freshchat.consumer.sdk.j.ai.d(TAG, "Feedback activity is being destroyed");
        fV();
    }

    @Override // com.freshchat.consumer.sdk.activity.a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.freshchat_menu_item_toggle_speakerphone) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (G().bo()) {
            G().h(false);
        } else {
            G().h(true);
        }
        a(menuItem, true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.b, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        aS = 0L;
        ak();
        try {
            if (ax()) {
                this.aU.cancel();
            }
            gv();
            L();
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        String str;
        int i2;
        if (i == 100) {
            str = TAG;
            com.freshchat.consumer.sdk.j.ai.i(str, "Received response for audio recording permission request.");
            if (com.freshchat.consumer.sdk.j.am.a(iArr)) {
                com.freshchat.consumer.sdk.j.ai.i(str, getString(R.string.freshchat_chat_voice_messaging_permissions_granted));
                S();
                return;
            }
            i2 = R.string.freshchat_chat_voice_messaging_permissions_not_granted;
        } else if (i != 101) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        } else if (com.freshchat.consumer.sdk.j.am.a(iArr)) {
            com.freshchat.consumer.sdk.j.ai.i(TAG, getString(R.string.freshchat_chat_camera_permissions_granted));
            aa();
            return;
        } else {
            str = TAG;
            i2 = R.string.freshchat_chat_camera_permissions_not_granted;
        }
        com.freshchat.consumer.sdk.j.ai.d(this, str, getString(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.b, com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        aS = this.channelId;
        try {
            com.freshchat.consumer.sdk.j.b.a(getApplicationContext(), b.a.NORMAL);
            com.freshchat.consumer.sdk.j.b.a(getApplicationContext(), 4, d.a.NORMAL);
            com.freshchat.consumer.sdk.j.b.V(getApplicationContext());
            com.freshchat.consumer.sdk.j.b.L(getContext());
            com.freshchat.consumer.sdk.h.b.a(getContext(), this.channelId, 0L);
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        gb();
        V();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.freshchat.consumer.sdk.j.ai.d(TAG, "Conversation Detail activity is being stopped");
    }
}
